package com.kpadplayer.general.database;

import com.kpadplayer.general.utils.ConstantDef;
import com.kpadplayer.general.utils.KPLogger;

/* JADX INFO: loaded from: classes7.dex */
public class BaseTable {
    private final String TAG = BaseTable.class.getSimpleName();
    protected DatabaseManager mDBmanager;
    protected final Object mSyncObject;

    /* JADX INFO: renamed from: com.kpadplayer.general.database.BaseTable$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$kpadplayer$general$database$BaseTable$DBactionType;

        static {
            int[] iArr = new int[DBactionType.values().length];
            $SwitchMap$com$kpadplayer$general$database$BaseTable$DBactionType = iArr;
            try {
                iArr[DBactionType.INSERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$database$BaseTable$DBactionType[DBactionType.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$database$BaseTable$DBactionType[DBactionType.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kpadplayer$general$database$BaseTable$DBactionType[DBactionType.LOAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum DBactionType {
        INSERT,
        UPDATE,
        DELETE,
        LOAD
    }

    public BaseTable(DatabaseManager databaseManager, Object obj) {
        this.mDBmanager = databaseManager;
        this.mSyncObject = obj;
    }

    public static void printDBLog(DBactionType dBactionType, String str, String str2, int i10) {
        String str3;
        if (ConstantDef.DGM) {
            int i11 = AnonymousClass1.$SwitchMap$com$kpadplayer$general$database$BaseTable$DBactionType[dBactionType.ordinal()];
            if (i11 == 1) {
                str3 = "KD (" + str + ")  : Inserted [" + i10 + "] items into " + str2 + "DB Table";
            } else if (i11 == 2) {
                str3 = "KD (" + str + ") :  Updated [" + i10 + "] items at " + str2 + "DB Table";
            } else if (i11 == 3) {
                str3 = "KD (" + str + ") :  Deleted [" + i10 + "] items from " + str2 + "DB Table";
            } else if (i11 != 4) {
                str3 = "";
            } else {
                str3 = "KD (" + str + ") :  Loaded [" + i10 + "] items from " + str2 + "DB Table";
            }
            KPLogger.i("DataBase Print Log", str3);
        }
    }

    public void clearTable(String str) {
        if (this.mDBmanager != null) {
            synchronized (this.mSyncObject) {
                int iDelete = this.mDBmanager.handleDatabase(true).delete(str, null, null);
                if (iDelete == -1) {
                    iDelete = 0;
                }
                printDBLog(DBactionType.DELETE, "clearTable", str, iDelete);
                this.mDBmanager.handleDatabase(false);
            }
        }
    }
}
