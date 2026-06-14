package com.ironsource;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.provider.BaseColumns;
import android.util.Log;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class D4 extends SQLiteOpenHelper implements E7 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static D4 f34553f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f34554g = " TEXT";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f34555h = " INTEGER";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f34556i = ",";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E4 f34557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f34561e;

    static abstract class a implements BaseColumns {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f34562a = "events";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f34563b = 4;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f34564c = "eventid";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f34565d = "timestamp";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f34566e = "type";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f34567f = "data";

        a() {
        }
    }

    public D4(Context context, String str, int i10) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i10);
        this.f34557a = new E4();
        this.f34558b = 4;
        this.f34559c = 400;
        this.f34560d = "DROP TABLE IF EXISTS events";
        this.f34561e = "CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )";
    }

    public static synchronized D4 a(Context context, String str, int i10) {
        try {
            if (f34553f == null) {
                f34553f = new D4(context, str, i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f34553f;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034 A[Catch: all -> 0x0018, DONT_GENERATE, PHI: r1
      0x0034: PHI (r1v3 android.database.sqlite.SQLiteDatabase) = (r1v2 android.database.sqlite.SQLiteDatabase), (r1v4 android.database.sqlite.SQLiteDatabase) binds: [B:19:0x0032, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:20:0x0034, B:18:0x002e, B:25:0x003c, B:27:0x0042, B:28:0x0045, B:16:0x001e), top: B:31:0x0001, inners: #1 }] */
    @Override // com.ironsource.E7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void b(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "type = ?"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L18
            r1 = 1
            android.database.sqlite.SQLiteDatabase r1 = r3.a(r1)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = "events"
            r1.delete(r2, r0, r4)     // Catch: java.lang.Throwable -> L1a
            boolean r4 = r1.isOpen()     // Catch: java.lang.Throwable -> L18
            if (r4 == 0) goto L37
            goto L34
        L18:
            r4 = move-exception
            goto L46
        L1a:
            r4 = move-exception
            goto L1e
        L1c:
            r4 = move-exception
            r1 = 0
        L1e:
            com.ironsource.o4 r0 = com.ironsource.C3633o4.d()     // Catch: java.lang.Throwable -> L39
            r0.a(r4)     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = "IronSource"
            java.lang.String r2 = "Exception while clearing events: "
            android.util.Log.e(r0, r2, r4)     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L37
            boolean r4 = r1.isOpen()     // Catch: java.lang.Throwable -> L18
            if (r4 == 0) goto L37
        L34:
            r1.close()     // Catch: java.lang.Throwable -> L18
        L37:
            monitor-exit(r3)
            return
        L39:
            r4 = move-exception
            if (r1 == 0) goto L45
            boolean r0 = r1.isOpen()     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L45
            r1.close()     // Catch: java.lang.Throwable -> L18
        L45:
            throw r4     // Catch: java.lang.Throwable -> L18
        L46:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L18
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.D4.b(java.lang.String):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS events");
        onCreate(sQLiteDatabase);
    }

    @Override // com.ironsource.E7
    public synchronized void a(List<C3820z5> list, String str) {
        SQLiteDatabase sQLiteDatabaseA;
        if (list != null) {
            if (!list.isEmpty()) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    sQLiteDatabaseA = a(true);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    Iterator<C3820z5> it = list.iterator();
                    while (it.hasNext()) {
                        ContentValues contentValuesA = a(it.next(), str);
                        if (sQLiteDatabaseA != null && contentValuesA != null) {
                            sQLiteDatabaseA.insert("events", null, contentValuesA);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteDatabase = sQLiteDatabaseA;
                    try {
                        C3633o4.d().a(th);
                        Log.e("IronSource", "Exception while saving events: ", th);
                        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                            sQLiteDatabaseA = sQLiteDatabase;
                        }
                    } catch (Throwable th3) {
                        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                            sQLiteDatabase.close();
                        }
                        throw th3;
                    }
                }
                if (sQLiteDatabaseA != null && sQLiteDatabaseA.isOpen()) {
                    sQLiteDatabaseA.close();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009b A[Catch: all -> 0x006f, DONT_GENERATE, PHI: r1
      0x009b: PHI (r1v3 android.database.sqlite.SQLiteDatabase) = (r1v2 android.database.sqlite.SQLiteDatabase), (r1v4 android.database.sqlite.SQLiteDatabase) binds: [B:41:0x0099, B:30:0x0075] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x006f, blocks: (B:3:0x0001, B:24:0x0065, B:26:0x006b, B:29:0x0071, B:42:0x009b, B:36:0x008a, B:38:0x0090, B:40:0x0095, B:47:0x00a3, B:49:0x00a9, B:51:0x00ae, B:53:0x00b4, B:54:0x00b7, B:34:0x007a), top: B:63:0x0001, inners: #0 }] */
    @Override // com.ironsource.E7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.ArrayList<com.ironsource.C3820z5> a(java.lang.String r12) {
        /*
            r11 = this;
            monitor-enter(r11)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6f
            r0.<init>()     // Catch: java.lang.Throwable -> L6f
            r1 = 0
            r2 = 0
            android.database.sqlite.SQLiteDatabase r1 = r11.a(r1)     // Catch: java.lang.Throwable -> L78
            java.lang.String r6 = "type = ?"
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L60
            java.lang.String r10 = "timestamp ASC"
            java.lang.String r4 = "events"
            r8 = 0
            r9 = 0
            r5 = 0
            r3 = r1
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L60
            int r12 = r2.getCount()     // Catch: java.lang.Throwable -> L60
            if (r12 <= 0) goto L65
            r2.moveToFirst()     // Catch: java.lang.Throwable -> L60
        L27:
            boolean r12 = r2.isAfterLast()     // Catch: java.lang.Throwable -> L60
            if (r12 != 0) goto L62
            java.lang.String r12 = "eventid"
            int r12 = r2.getColumnIndex(r12)     // Catch: java.lang.Throwable -> L60
            if (r12 >= 0) goto L36
            goto L27
        L36:
            int r12 = r2.getInt(r12)     // Catch: java.lang.Throwable -> L60
            java.lang.String r3 = "timestamp"
            int r3 = r2.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L60
            if (r3 >= 0) goto L43
            goto L27
        L43:
            long r3 = r2.getLong(r3)     // Catch: java.lang.Throwable -> L60
            java.lang.String r5 = "data"
            int r5 = r2.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L60
            if (r5 >= 0) goto L50
            goto L27
        L50:
            java.lang.String r5 = r2.getString(r5)     // Catch: java.lang.Throwable -> L60
            com.ironsource.z5 r6 = new com.ironsource.z5     // Catch: java.lang.Throwable -> L60
            r6.<init>(r12, r3, r5)     // Catch: java.lang.Throwable -> L60
            r0.add(r6)     // Catch: java.lang.Throwable -> L60
            r2.moveToNext()     // Catch: java.lang.Throwable -> L60
            goto L27
        L60:
            r12 = move-exception
            goto L7a
        L62:
            r2.close()     // Catch: java.lang.Throwable -> L60
        L65:
            boolean r12 = r2.isClosed()     // Catch: java.lang.Throwable -> L6f
            if (r12 != 0) goto L71
            r2.close()     // Catch: java.lang.Throwable -> L6f
            goto L71
        L6f:
            r12 = move-exception
            goto Lb8
        L71:
            boolean r12 = r1.isOpen()     // Catch: java.lang.Throwable -> L6f
            if (r12 == 0) goto L9e
            goto L9b
        L78:
            r12 = move-exception
            r1 = r2
        L7a:
            com.ironsource.o4 r3 = com.ironsource.C3633o4.d()     // Catch: java.lang.Throwable -> La0
            r3.a(r12)     // Catch: java.lang.Throwable -> La0
            java.lang.String r3 = "IronSource"
            java.lang.String r4 = "Exception while loading events: "
            android.util.Log.e(r3, r4, r12)     // Catch: java.lang.Throwable -> La0
            if (r2 == 0) goto L93
            boolean r12 = r2.isClosed()     // Catch: java.lang.Throwable -> L6f
            if (r12 != 0) goto L93
            r2.close()     // Catch: java.lang.Throwable -> L6f
        L93:
            if (r1 == 0) goto L9e
            boolean r12 = r1.isOpen()     // Catch: java.lang.Throwable -> L6f
            if (r12 == 0) goto L9e
        L9b:
            r1.close()     // Catch: java.lang.Throwable -> L6f
        L9e:
            monitor-exit(r11)
            return r0
        La0:
            r12 = move-exception
            if (r2 == 0) goto Lac
            boolean r0 = r2.isClosed()     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto Lac
            r2.close()     // Catch: java.lang.Throwable -> L6f
        Lac:
            if (r1 == 0) goto Lb7
            boolean r0 = r1.isOpen()     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto Lb7
            r1.close()     // Catch: java.lang.Throwable -> L6f
        Lb7:
            throw r12     // Catch: java.lang.Throwable -> L6f
        Lb8:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L6f
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.D4.a(java.lang.String):java.util.ArrayList");
    }

    private ContentValues a(C3820z5 c3820z5, String str) {
        if (c3820z5 == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues(4);
        contentValues.put("eventid", Integer.valueOf(c3820z5.c()));
        contentValues.put("timestamp", Long.valueOf(c3820z5.d()));
        contentValues.put("type", str);
        contentValues.put("data", c3820z5.a());
        return contentValues;
    }

    private synchronized SQLiteDatabase a(boolean z10) throws Throwable {
        int i10 = 0;
        while (true) {
            try {
                if (z10) {
                    return this.f34557a.a(true, this);
                }
                return this.f34557a.a(false, this);
            } finally {
            }
        }
    }
}
