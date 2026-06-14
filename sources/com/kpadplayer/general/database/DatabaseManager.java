package com.kpadplayer.general.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes7.dex */
public class DatabaseManager extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "KP_SDK_DATATBASE_1";
    private static final int DATABASE_VERSION = 1;
    private static final String TAG = "DatabaseManager";
    private static DatabaseManager mDatabaseManager;
    private ConfigurationTable mConfigurationTable;
    private SQLiteDatabase mDatabase;
    private IsEventTable mIsEventTable;
    private int mOpenCounter;
    protected final Object mSyncObject;

    public DatabaseManager(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 1);
        this.mSyncObject = new Object();
        initDatabase();
    }

    public static DatabaseManager getInstance(Context context) {
        if (mDatabaseManager == null) {
            mDatabaseManager = new DatabaseManager(context);
        }
        return mDatabaseManager;
    }

    private void initDatabase() {
        this.mIsEventTable = new IsEventTable(this, this.mSyncObject);
        this.mConfigurationTable = new ConfigurationTable(this, this.mSyncObject);
    }

    public ConfigurationTable getConfigTable() {
        return this.mConfigurationTable;
    }

    public IsEventTable getIsEventTable() {
        return this.mIsEventTable;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0004, B:7:0x000b, B:24:0x005e, B:12:0x0015, B:13:0x0030, B:15:0x0034, B:16:0x0037, B:18:0x003b, B:20:0x003f, B:23:0x0044), top: B:29:0x0002, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized android.database.sqlite.SQLiteDatabase handleDatabase(boolean r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            r0 = 1
            if (r4 == 0) goto L30
            int r4 = r3.mOpenCounter     // Catch: java.lang.Throwable -> L12
            int r4 = r4 + r0
            r3.mOpenCounter = r4     // Catch: java.lang.Throwable -> L12
            if (r4 != r0) goto L5e
            android.database.sqlite.SQLiteDatabase r4 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
            r3.mDatabase = r4     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L14
            goto L5e
        L12:
            r4 = move-exception
            goto L62
        L14:
            r4 = move-exception
            java.lang.String r0 = com.kpadplayer.general.database.DatabaseManager.TAG     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r1.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = "Error when trying to open database: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L12
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L12
            r1.append(r4)     // Catch: java.lang.Throwable -> L12
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L12
            com.kpadplayer.general.utils.KPLogger.e(r0, r4)     // Catch: java.lang.Throwable -> L12
            goto L5e
        L30:
            int r4 = r3.mOpenCounter     // Catch: java.lang.Throwable -> L12
            if (r4 <= 0) goto L37
            int r4 = r4 - r0
            r3.mOpenCounter = r4     // Catch: java.lang.Throwable -> L12
        L37:
            int r4 = r3.mOpenCounter     // Catch: java.lang.Throwable -> L12
            if (r4 != 0) goto L5e
            android.database.sqlite.SQLiteDatabase r4 = r3.mDatabase     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L43
            if (r4 == 0) goto L5e
            r4.close()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L43
            goto L5e
        L43:
            r4 = move-exception
            java.lang.String r0 = com.kpadplayer.general.database.DatabaseManager.TAG     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r1.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = "Error when trying to close database: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L12
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L12
            r1.append(r4)     // Catch: java.lang.Throwable -> L12
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L12
            com.kpadplayer.general.utils.KPLogger.e(r0, r4)     // Catch: java.lang.Throwable -> L12
        L5e:
            android.database.sqlite.SQLiteDatabase r4 = r3.mDatabase     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)
            return r4
        L62:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kpadplayer.general.database.DatabaseManager.handleDatabase(boolean):android.database.sqlite.SQLiteDatabase");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        IsEventTable.onCreate(sQLiteDatabase);
        ConfigurationTable.onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        IsEventTable.onUpgrade(sQLiteDatabase, i10, i11);
        ConfigurationTable.onUpgrade(sQLiteDatabase, i10, i11);
    }
}
