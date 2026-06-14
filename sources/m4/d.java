package m4;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdHeadersFactory;
import com.applovin.shadow.okhttp3.HttpUrl;
import com.facebook.internal.AnalyticsEvents;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.helpshift.util.Utils;
import com.ironsource.N6;
import j$.util.DesugarTimeZone;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import r4.e;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f79906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r4.c f79907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f79908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f79909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final StringBuilder f79910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f79911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f79912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f79913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f79914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f79915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f79916k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f79917l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f79918m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f79919n;

    public d(Context context, r4.c cVar) {
        HashMap map = new HashMap();
        this.f79911f = map;
        this.f79912g = "Success";
        this.f79913h = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED;
        this.f79914i = "DeviceId : ";
        this.f79915j = "SDK Language : ";
        this.f79916k = "Push Token : ";
        this.f79917l = "User Data : ";
        this.f79918m = "Legacy Analytics Id : ";
        this.f79919n = 0;
        this.f79908c = context;
        this.f79906a = context.getSharedPreferences("__hs_migration_prefs", 0);
        this.f79907b = cVar;
        this.f79909d = new c(new e(context, "__hs_migration_prefs", 0));
        this.f79910e = new StringBuilder("Migration Result: ");
        map.put("DeviceId : ", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED);
        map.put("SDK Language : ", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED);
        map.put("Push Token : ", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED);
        map.put("Legacy Analytics Id : ", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED);
        map.put("User Data : ", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED);
    }

    private void a(int i10) {
        try {
            String str = "Native SDK version: " + this.f79908c.getSharedPreferences("HSJsonData", 0).getString("libraryVersion", "unknown") + " to SDK X version: 10.5.0";
            if (i10 == -1) {
                this.f79909d.e("Helpshift_Migrator", str);
                this.f79909d.e("Helpshift_Migrator", " Migration failed!");
            } else {
                this.f79909d.d("Helpshift_Migrator", str);
                this.f79909d.d("Helpshift_Migrator", "Migration success!");
            }
        } catch (Exception e10) {
            this.f79909d.e("Helpshift_Migrator", "Error fetching SDK info for logging", e10);
        }
    }

    private boolean b(String str) {
        return new File(this.f79908c.getDatabasePath(str).getAbsolutePath()).exists();
    }

    private void c(String str, boolean z10) {
        String str2 = z10 ? " : Success" : " : Failed";
        if (z10) {
            this.f79909d.d("Helpshift_Migrator", str + str2);
            return;
        }
        this.f79909d.e("Helpshift_Migrator", str + str2);
    }

    private boolean d(n4.a aVar) throws Throwable {
        if (Utils.isNotEmpty(this.f79907b.getHsDeviceId())) {
            return true;
        }
        Object objJ = j(aVar, "key_support_device_id");
        if (objJ == null) {
            return false;
        }
        this.f79907b.setHsDeviceId((String) objJ);
        return true;
    }

    private boolean e(n4.a aVar) throws Throwable {
        boolean zD = d(aVar);
        c("DeviceId migration", zD);
        n("DeviceId : ", zD);
        g(aVar);
        c("Push token migration", true);
        n("Push Token : ", true);
        h(aVar);
        c("SDK language migration", true);
        n("SDK Language : ", true);
        return zD;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean f(n4.b r6) {
        /*
            r5 = this;
            java.lang.String r0 = "__hs_db_helpshift_users"
            boolean r0 = r5.b(r0)
            if (r0 != 0) goto La
            r6 = 0
            return r6
        La:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r6 = r6.getReadableDatabase()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.lang.String r2 = "SELECT * FROM legacy_analytics_event_id_table"
            android.database.Cursor r1 = r6.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
        L1a:
            boolean r6 = r1.moveToNext()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            if (r6 == 0) goto L3c
            java.lang.String r6 = "identifier"
            int r6 = r1.getColumnIndexOrThrow(r6)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.lang.String r6 = r1.getString(r6)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.lang.String r2 = "analytics_event_id"
            int r2 = r1.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r0.put(r6, r2)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            goto L1a
        L38:
            r6 = move-exception
            goto L5f
        L3a:
            r6 = move-exception
            goto L40
        L3c:
            r1.close()
            goto L4c
        L40:
            m4.c r2 = r5.f79909d     // Catch: java.lang.Throwable -> L38
            java.lang.String r3 = "Helpshift_Migrator"
            java.lang.String r4 = "Error reading legacy analytics event id."
            r2.e(r3, r4, r6)     // Catch: java.lang.Throwable -> L38
            if (r1 == 0) goto L4c
            goto L3c
        L4c:
            int r6 = r0.length()
            if (r6 <= 0) goto L5d
            r4.c r6 = r5.f79907b
            java.lang.String r1 = "legacy_event_ids"
            java.lang.String r0 = r0.toString()
            r6.putString(r1, r0)
        L5d:
            r6 = 1
            return r6
        L5f:
            if (r1 == 0) goto L64
            r1.close()
        L64:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.d.f(n4.b):boolean");
    }

    private void g(n4.a aVar) throws Throwable {
        if (Utils.isNotEmpty(this.f79907b.getCurrentPushToken())) {
            return;
        }
        Object objJ = j(aVar, "key_push_token");
        this.f79907b.setCurrentPushToken(objJ instanceof String ? (String) objJ : "");
    }

    private void h(n4.a aVar) throws Throwable {
        if (Utils.isNotEmpty(this.f79907b.getLanguage())) {
            return;
        }
        Object objJ = j(aVar, "sdkLanguage");
        this.f79907b.setLanguage(objJ instanceof String ? (String) objJ : "");
    }

    private boolean i(n4.b bVar) {
        if (!b("__hs_db_helpshift_users")) {
            return false;
        }
        ArrayList<Map> arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = bVar.getReadableDatabase().rawQuery("SELECT * FROM user_table", null);
                while (cursorRawQuery.moveToNext()) {
                    HashMap map = new HashMap();
                    map.put("anon", String.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("anonymous"))));
                    map.put("userId", cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("identifier")));
                    map.put("userName", cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("name")));
                    map.put("userEmail", cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("email")));
                    map.put("userAuthToken", cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("auth_token")));
                    map.put("isActive", String.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow(AppMeasurementSdk.ConditionalUserProperty.ACTIVE))));
                    arrayList.add(map);
                }
                cursorRawQuery.close();
                for (Map map2 : arrayList) {
                    try {
                        boolean zEquals = "1".equals(map2.remove("anon"));
                        boolean zEquals2 = "1".equals(map2.remove("isActive"));
                        if (zEquals) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("userId", map2.get("userId"));
                            this.f79907b.storeAnonymousUserIdMap(jSONObject.toString());
                        } else if (zEquals2) {
                            this.f79907b.setActiveUser(new JSONObject(map2).toString());
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("user_type", 0);
                            this.f79907b.putString("active_user_data", jSONObject2.toString());
                        }
                    } catch (Exception e10) {
                        this.f79909d.e("Helpshift_Migrator", "Error setting user data in SDK X migration", e10);
                        return false;
                    }
                }
                return true;
            } catch (Exception e11) {
                this.f79909d.e("Helpshift_Migrator", "Error getting user data from native SDK", e11);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.database.sqlite.SQLiteOpenHelper, n4.a] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object j(n4.a r10, java.lang.String r11) throws java.lang.Throwable {
        /*
            r9 = this;
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.getReadableDatabase()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r4 = "key=?"
            java.lang.String[] r5 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r2 = "key_value_store"
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            boolean r1 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L28
            if (r1 == 0) goto L2a
            r1 = 1
            byte[] r1 = r10.getBlob(r1)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L28
            java.lang.Object r0 = r9.m(r1)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L28
            goto L2a
        L25:
            r11 = move-exception
            r0 = r10
            goto L4e
        L28:
            r1 = move-exception
            goto L32
        L2a:
            r10.close()
            goto L4d
        L2e:
            r11 = move-exception
            goto L4e
        L30:
            r1 = move-exception
            r10 = r0
        L32:
            m4.c r2 = r9.f79909d     // Catch: java.lang.Throwable -> L25
            java.lang.String r3 = "Helpshift_Migrator"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L25
            r4.<init>()     // Catch: java.lang.Throwable -> L25
            java.lang.String r5 = "Failed to read the native db or DB does not exist. Key : "
            r4.append(r5)     // Catch: java.lang.Throwable -> L25
            r4.append(r11)     // Catch: java.lang.Throwable -> L25
            java.lang.String r11 = r4.toString()     // Catch: java.lang.Throwable -> L25
            r2.e(r3, r11, r1)     // Catch: java.lang.Throwable -> L25
            if (r10 == 0) goto L4d
            goto L2a
        L4d:
            return r0
        L4e:
            if (r0 == 0) goto L53
            r0.close()
        L53:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.d.j(n4.a, java.lang.String):java.lang.Object");
    }

    private boolean k() {
        return b("__hs__db_support_key_values") && this.f79906a.getInt("migration_state", 0) == 0;
    }

    private void l(int i10) {
        if (i10 != -1) {
            return;
        }
        StringBuilder sb2 = this.f79910e;
        sb2.append(" Attempts: ");
        sb2.append(this.f79919n);
        sb2.append(" , ");
        StringBuilder sb3 = this.f79910e;
        sb3.append("DeviceId : ");
        sb3.append((String) this.f79911f.get("DeviceId : "));
        sb3.append(" , ");
        StringBuilder sb4 = this.f79910e;
        sb4.append("User Data : ");
        sb4.append((String) this.f79911f.get("User Data : "));
        sb4.append(" , ");
        StringBuilder sb5 = this.f79910e;
        sb5.append("Push Token : ");
        sb5.append((String) this.f79911f.get("Push Token : "));
        sb5.append(" , ");
        StringBuilder sb6 = this.f79910e;
        sb6.append("SDK Language : ");
        sb6.append((String) this.f79911f.get("SDK Language : "));
        sb6.append(" , ");
        StringBuilder sb7 = this.f79910e;
        sb7.append("Legacy Analytics Id : ");
        sb7.append((String) this.f79911f.get("Legacy Analytics Id : "));
        try {
            JSONObject jSONObject = new JSONObject();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            jSONObject.put(N6.f35446w0, simpleDateFormat.format(new Date()));
            jSONObject.put(CmcdHeadersFactory.STREAM_TYPE_LIVE, "ERROR");
            jSONObject.put("msg", this.f79910e.toString());
            jSONObject.put("src", "sdkx.android.10.5.0");
            this.f79906a.edit().putString("failure_logs", jSONObject.toString()).commit();
        } catch (Exception unused) {
            Log.e("Helpshift_Migrator", "Error storing failure log.");
        }
    }

    private Object m(byte[] bArr) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                Object object = objectInputStream.readObject();
                objectInputStream.close();
                byteArrayInputStream.close();
                return object;
            } finally {
            }
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void n(String str, boolean z10) {
        if (z10) {
            this.f79911f.put(str, "Success");
        }
    }

    public String getMigrationErrorLogs() {
        int i10;
        if (!this.f79906a.getBoolean("mig_log_synced_with_webchat", false) && (i10 = this.f79906a.getInt("migration_state", 0)) != 1 && i10 != 0) {
            try {
                String string = this.f79906a.getString("error_logs", "");
                if (Utils.isEmpty(string)) {
                    string = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
                }
                JSONArray jSONArray = new JSONArray(string);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("migration_state", "FAILED");
                jSONObject.put("did", this.f79907b.getHsDeviceId());
                jSONObject.put("logs", jSONArray);
                return jSONObject.toString();
            } catch (Exception unused) {
                Log.e("Helpshift_Migrator", "Error getting error logs for migration");
            }
        }
        return "";
    }

    public synchronized void migrate() {
        int i10;
        try {
            if (!k()) {
                this.f79909d.d("Helpshift_Migrator", "Migration not required, skipping");
                return;
            }
            try {
                n4.a aVar = new n4.a(this.f79908c);
                try {
                    n4.b bVar = new n4.b(this.f79908c);
                    int i11 = 0;
                    boolean zE = false;
                    boolean zI = false;
                    boolean zF = false;
                    while (true) {
                        i10 = 1;
                        if (i11 >= 3) {
                            break;
                        }
                        try {
                            this.f79919n++;
                            zE = e(aVar);
                            zI = i(bVar);
                            c("User data migration", zI);
                            n("User Data : ", zI);
                            zF = f(bVar);
                            c("Legacy analytics event ID data migration", zF);
                            n("Legacy Analytics Id : ", zF);
                            if (zE && zI && zF) {
                                break;
                            }
                            c cVar = this.f79909d;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Native SDK to SDK X migration failed! Attempt : ");
                            i11++;
                            sb2.append(i11);
                            cVar.e("Helpshift_Migrator", sb2.toString());
                        } finally {
                        }
                    }
                    if (!zE || !zI || !zF) {
                        i10 = -1;
                    }
                    a(i10);
                    l(i10);
                    this.f79906a.edit().putInt("migration_state", i10).commit();
                    bVar.close();
                    aVar.close();
                } catch (Throwable th) {
                    try {
                        aVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e10) {
                this.f79909d.e("Helpshift_Migrator", "Migration failed with exception", e10);
            }
            return;
        } catch (Exception unused) {
            this.f79909d.d("Helpshift_Migrator", "Error checking shouldMigrate. Skipping");
        }
    }

    public void setErrorLogsSyncedWithWebchat(boolean z10) {
        this.f79906a.edit().putBoolean("mig_log_synced_with_webchat", z10).commit();
    }
}
