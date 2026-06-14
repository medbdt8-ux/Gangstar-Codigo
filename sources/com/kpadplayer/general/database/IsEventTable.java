package com.kpadplayer.general.database;

import android.database.sqlite.SQLiteDatabase;
import com.kpadplayer.general.database.BaseTable;
import com.kpadplayer.general.structure.IsEventRecord;
import com.kpadplayer.general.utils.KPLogger;

/* JADX INFO: loaded from: classes7.dex */
public class IsEventTable extends BaseTable {
    private static final String COLUMN_APP_ID = "COLUMN_APP_ID";
    private static final String COLUMN_PARAMS = "COLUMN_PARAMS";
    private static final String TABLE_NAME = "InstallEventTable";
    private final String TAG;

    public IsEventTable(DatabaseManager databaseManager, Object obj) {
        super(databaseManager, obj);
        this.TAG = IsEventTable.class.getName();
    }

    public static synchronized void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE InstallEventTable(COLUMN_APP_ID TEXT PRIMARY KEY,COLUMN_PARAMS TEXT)");
        }
    }

    public static synchronized void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    public synchronized void deleteRecord(String str) {
        int iDelete;
        DatabaseManager databaseManager;
        if (this.mDBmanager != null) {
            synchronized (this.mSyncObject) {
                if (str == null) {
                    clearTable(TABLE_NAME);
                } else {
                    SQLiteDatabase sQLiteDatabaseHandleDatabase = null;
                    try {
                        try {
                            sQLiteDatabaseHandleDatabase = this.mDBmanager.handleDatabase(true);
                            sQLiteDatabaseHandleDatabase.beginTransaction();
                            iDelete = sQLiteDatabaseHandleDatabase.delete(TABLE_NAME, "COLUMN_APP_ID=?", new String[]{str});
                            if (iDelete == -1) {
                                iDelete = 0;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            iDelete = 0;
                        }
                        try {
                            sQLiteDatabaseHandleDatabase.yieldIfContendedSafely();
                            sQLiteDatabaseHandleDatabase.setTransactionSuccessful();
                            sQLiteDatabaseHandleDatabase.endTransaction();
                            databaseManager = this.mDBmanager;
                        } catch (Exception e11) {
                            e = e11;
                            KPLogger.e(this.TAG, "Error when trying to delete sdk record: " + e.getMessage());
                            if (sQLiteDatabaseHandleDatabase != null) {
                                sQLiteDatabaseHandleDatabase.endTransaction();
                            }
                            databaseManager = this.mDBmanager;
                        }
                        databaseManager.handleDatabase(false);
                        BaseTable.printDBLog(BaseTable.DBactionType.DELETE, "Delete Install App SDK record", TABLE_NAME, iDelete);
                    } catch (Throwable th) {
                        if (sQLiteDatabaseHandleDatabase != null) {
                            sQLiteDatabaseHandleDatabase.endTransaction();
                        }
                        this.mDBmanager.handleDatabase(false);
                        throw th;
                    }
                }
            }
        }
    }

    public synchronized void insertRecord(IsEventRecord isEventRecord) {
    }
}
