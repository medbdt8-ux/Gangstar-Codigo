package com.google.android.gms.internal.gtm;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
final class zzhp implements zzhd {
    private static final String zza = String.format("CREATE TABLE IF NOT EXISTS %s ('%s' TEXT UNIQUE);", "gtm_hit_unique_ids", "hit_unique_id");
    private static final String zzb = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL, '%s' TEXT UNIQUE, '%s' TEXT, '%s' TEXT);", "gtm_hits", "hit_id", "hit_time", "hit_url", "hit_first_send_time", "hit_method", "hit_unique_id", "hit_headers", "hit_body");
    private static final String zzc = String.format("CREATE TRIGGER IF NOT EXISTS %s DELETE ON %s FOR EACH ROW WHEN OLD.%s NOTNULL BEGIN     INSERT OR IGNORE INTO %s (%s) VALUES (OLD.%s); END;", "save_unique_on_delete", "gtm_hits", "hit_unique_id", "gtm_hit_unique_ids", "hit_unique_id", "hit_unique_id");
    private static final String zzd = String.format("CREATE TRIGGER IF NOT EXISTS %s BEFORE INSERT ON %s FOR EACH ROW WHEN NEW.%s NOT NULL BEGIN     SELECT RAISE(ABORT, 'Duplicate unique ID.')     WHERE EXISTS (SELECT 1 FROM %s WHERE %s = NEW.%s); END;", "check_unique_on_insert", "gtm_hits", "hit_unique_id", "gtm_hit_unique_ids", "hit_unique_id", "hit_unique_id");
    private final zzho zze;
    private volatile zzgw zzf;
    private final Context zzg;
    private final String zzh;
    private long zzi;
    private final Clock zzj;
    private final int zzk;
    private final zzie zzl;

    zzhp(zzie zzieVar, Context context, byte[] bArr) {
        Context applicationContext = context.getApplicationContext();
        this.zzg = applicationContext;
        this.zzh = "gtm_urls.db";
        this.zzl = zzieVar;
        this.zzj = DefaultClock.getInstance();
        this.zze = new zzho(this, applicationContext, "gtm_urls.db");
        this.zzf = new zzin(applicationContext, new zzhn(this));
        this.zzi = 0L;
        this.zzk = 2000;
    }

    static /* bridge */ /* synthetic */ void zzl(zzhp zzhpVar, long j10, long j11) {
        SQLiteDatabase sQLiteDatabaseZzn = zzhpVar.zzn("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzn == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_first_send_time", Long.valueOf(j11));
        try {
            sQLiteDatabaseZzn.update("gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j10)});
        } catch (SQLiteException e10) {
            String message = e10.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 70);
            sb2.append("Error setting HIT_FIRST_DISPATCH_TIME for hitId ");
            sb2.append(j10);
            sb2.append(": ");
            sb2.append(message);
            zzhl.zze(sb2.toString());
            zzhpVar.zzo(j10);
        }
    }

    private final SQLiteDatabase zzn(String str) {
        try {
            return this.zze.getWritableDatabase();
        } catch (SQLiteException e10) {
            Context context = this.zzg;
            zzhl.zzf(str, e10);
            if (CrashUtils.addDynamiteErrorToDropBox(context, e10)) {
                zzhl.zzd("Crash reported successfully.");
                return null;
            }
            zzhl.zzd("Failed to report crash");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzo(long j10) {
        zzm(new String[]{String.valueOf(j10)});
    }

    private final void zzp(long j10, String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map, @Nullable String str4) {
        SQLiteDatabase sQLiteDatabaseZzn = zzn("Error opening database for putHit");
        if (sQLiteDatabaseZzn == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_time", Long.valueOf(j10));
        contentValues.put("hit_url", str);
        contentValues.put("hit_first_send_time", (Integer) 0);
        if (str2 == null) {
            str2 = "GET";
        }
        contentValues.put("hit_method", str2);
        contentValues.put("hit_unique_id", str3);
        contentValues.put("hit_headers", map == null ? null : new JSONObject(map).toString());
        contentValues.put("hit_body", str4);
        try {
            sQLiteDatabaseZzn.insertOrThrow("gtm_hits", null, contentValues);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 19);
            sb2.append("Hit stored (url = ");
            sb2.append(str);
            sb2.append(")");
            zzhl.zzd(sb2.toString());
            this.zzl.zza(false);
        } catch (SQLiteConstraintException unused) {
            String strValueOf = String.valueOf(str);
            zzhl.zzd(strValueOf.length() != 0 ? "Hit has already been sent: ".concat(strValueOf) : new String("Hit has already been sent: "));
        } catch (SQLiteException e10) {
            String strValueOf2 = String.valueOf(e10.getMessage());
            zzhl.zze(strValueOf2.length() != 0 ? "Error storing hit: ".concat(strValueOf2) : new String("Error storing hit: "));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0216 A[Catch: all -> 0x021b, TryCatch #15 {all -> 0x021b, blocks: (B:98:0x0206, B:100:0x0216, B:104:0x0223, B:103:0x021e), top: B:162:0x0206 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x021e A[Catch: all -> 0x021b, TryCatch #15 {all -> 0x021b, blocks: (B:98:0x0206, B:100:0x0216, B:104:0x0223, B:103:0x021e), top: B:162:0x0206 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a9 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:26:0x00b9, B:29:0x00c0, B:31:0x00cd, B:33:0x00f7, B:35:0x00fd, B:36:0x010c, B:38:0x0112, B:47:0x012b, B:50:0x0171, B:51:0x0173, B:48:0x0135, B:49:0x0155, B:66:0x0199, B:68:0x01a9, B:70:0x01b3, B:71:0x01c0, B:73:0x01c6, B:78:0x01da, B:69:0x01ae), top: B:147:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ae A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:26:0x00b9, B:29:0x00c0, B:31:0x00cd, B:33:0x00f7, B:35:0x00fd, B:36:0x010c, B:38:0x0112, B:47:0x012b, B:50:0x0171, B:51:0x0173, B:48:0x0135, B:49:0x0155, B:66:0x0199, B:68:0x01a9, B:70:0x01b3, B:71:0x01c0, B:73:0x01c6, B:78:0x01da, B:69:0x01ae), top: B:147:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c6 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:26:0x00b9, B:29:0x00c0, B:31:0x00cd, B:33:0x00f7, B:35:0x00fd, B:36:0x010c, B:38:0x0112, B:47:0x012b, B:50:0x0171, B:51:0x0173, B:48:0x0135, B:49:0x0155, B:66:0x0199, B:68:0x01a9, B:70:0x01b3, B:71:0x01c0, B:73:0x01c6, B:78:0x01da, B:69:0x01ae), top: B:147:0x0087 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e0  */
    /* JADX WARN: Type inference failed for: r0v76, types: [com.google.android.gms.internal.gtm.zzie] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v9, types: [android.database.Cursor] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // com.google.android.gms.internal.gtm.zzhd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzhp.zza():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzhd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzb(long r17, java.lang.String r19, @androidx.annotation.Nullable java.lang.String r20, @androidx.annotation.Nullable java.lang.String r21, @androidx.annotation.Nullable java.util.Map<java.lang.String, java.lang.String> r22, @androidx.annotation.Nullable java.lang.String r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzhp.zzb(long, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.lang.String):void");
    }

    final int zzc(String str) {
        SQLiteDatabase sQLiteDatabaseZzn = zzn("Error opening database for getNumRecords.");
        if (sQLiteDatabaseZzn == null) {
            return 0;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseZzn.rawQuery("SELECT COUNT(*) from gtm_hits", null);
                int i10 = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                cursorRawQuery.close();
                return i10;
            } catch (SQLiteException e10) {
                String strValueOf = String.valueOf(e10.getMessage());
                zzhl.zze(strValueOf.length() != 0 ? "Error getting numStoredRecords: ".concat(strValueOf) : new String("Error getting numStoredRecords: "));
                if (cursorRawQuery == null) {
                    return 0;
                }
                cursorRawQuery.close();
                return 0;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    final void zzm(String[] strArr) {
        int length;
        SQLiteDatabase sQLiteDatabaseZzn;
        if (strArr == null || (length = strArr.length) == 0 || (sQLiteDatabaseZzn = zzn("Error opening database for deleteHits.")) == null) {
            return;
        }
        try {
            sQLiteDatabaseZzn.delete("gtm_hits", String.format("HIT_ID in (%s)", TextUtils.join(",", Collections.nCopies(length, "?"))), strArr);
            this.zzl.zza(zzc("gtm_hits") == 0);
        } catch (SQLiteException e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            zzhl.zze(strValueOf.length() != 0 ? "Error deleting hits: ".concat(strValueOf) : new String("Error deleting hits: "));
        }
    }
}
