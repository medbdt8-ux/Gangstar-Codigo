package com.singular.sdk.internal;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.provider.BaseColumns;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class SQLitePersistentQueue implements Queue {
    private static final SingularLog logger = SingularLog.getLogger(SQLitePersistentQueue.class.getSimpleName());
    private SQLiteManager sqlite;

    private static class SQLiteHelper extends SQLiteOpenHelper implements BaseColumns {
        private static final String COLUMN_NAME_VALUE = "value";
        private static final String COMMA_SEP = ",";
        private static final String DATABASE_NAME = "singular-1.db";
        private static final int DATABASE_VERSION = 1;
        private static final String SQL_CREATE_ENTRIES = "CREATE TABLE events (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,value TEXT )";
        private static final String SQL_DELETE_ENTRIES = "DROP TABLE IF EXISTS events";
        private static final String TABLE_NAME = "events";
        private static final String TEXT_TYPE = " TEXT";

        public SQLiteHelper(Context context) {
            super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(SQL_CREATE_ENTRIES);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        }
    }

    public SQLitePersistentQueue(Context context) {
        this.sqlite = new SQLiteManager(new SQLiteHelper(context.getApplicationContext()));
    }

    @Override // com.singular.sdk.internal.Queue
    public synchronized void add(String str) throws IOException {
        if (this.sqlite.insert(str) == -1) {
            throw new IOException("Failed to add element = " + str);
        }
    }

    @Override // com.singular.sdk.internal.Queue
    public synchronized String peek() throws IOException {
        return this.sqlite.getHead();
    }

    @Override // com.singular.sdk.internal.Queue
    public synchronized void remove() throws IOException {
        this.sqlite.removeHead();
    }

    private static class SQLiteManager {
        private final SQLiteHelper helper;

        SQLiteManager(SQLiteHelper sQLiteHelper) {
            this.helper = sQLiteHelper;
        }

        private long getCount(SQLiteDatabase sQLiteDatabase) throws IOException {
            Cursor cursorRawQuery = null;
            try {
                try {
                    cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(_id) FROM events", null);
                    cursorRawQuery.moveToFirst();
                    long j10 = cursorRawQuery.getLong(0);
                    SQLitePersistentQueue.logger.debug("getCount() = %d", Long.valueOf(j10));
                    cursorRawQuery.close();
                    return j10;
                } catch (SQLException e10) {
                    throw new IOException(e10);
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }

        private long getMinId(SQLiteDatabase sQLiteDatabase) throws IOException {
            Cursor cursorRawQuery = null;
            try {
                try {
                    cursorRawQuery = sQLiteDatabase.rawQuery("SELECT MIN(_id) FROM events", null);
                    cursorRawQuery.moveToFirst();
                    long j10 = cursorRawQuery.getLong(0);
                    SQLitePersistentQueue.logger.debug("getMinId() id = %d", Long.valueOf(j10));
                    cursorRawQuery.close();
                    return j10;
                } catch (SQLException e10) {
                    throw new IOException(e10);
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        java.lang.String getHead() throws java.lang.Throwable {
            /*
                r13 = this;
                r0 = 0
                com.singular.sdk.internal.SQLitePersistentQueue$SQLiteHelper r1 = r13.helper     // Catch: java.lang.Throwable -> L5a android.database.SQLException -> L5f
                android.database.sqlite.SQLiteDatabase r1 = r1.getReadableDatabase()     // Catch: java.lang.Throwable -> L5a android.database.SQLException -> L5f
                long r10 = r13.getMinId(r1)     // Catch: java.lang.Throwable -> L50 android.database.SQLException -> L55
                java.lang.String r2 = "value"
                java.lang.String[] r4 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L50 android.database.SQLException -> L55
                java.lang.String r5 = "_id = ?"
                java.lang.String r2 = java.lang.String.valueOf(r10)     // Catch: java.lang.Throwable -> L50 android.database.SQLException -> L55
                java.lang.String[] r6 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L50 android.database.SQLException -> L55
                java.lang.String r3 = "events"
                r8 = 0
                r9 = 0
                r7 = 0
                r2 = r1
                android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L50 android.database.SQLException -> L55
                r2.moveToFirst()     // Catch: java.lang.Throwable -> L4c android.database.SQLException -> L4e
                int r3 = r2.getCount()     // Catch: java.lang.Throwable -> L4c android.database.SQLException -> L4e
                if (r3 != 0) goto L2f
                goto L34
            L2f:
                r0 = 0
                java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L4c android.database.SQLException -> L4e
            L34:
                com.singular.sdk.internal.SingularLog r3 = com.singular.sdk.internal.SQLitePersistentQueue.access$000()     // Catch: java.lang.Throwable -> L4c android.database.SQLException -> L4e
                java.lang.String r4 = "getHead() _id = %d, value = %s"
                java.lang.Long r5 = java.lang.Long.valueOf(r10)     // Catch: java.lang.Throwable -> L4c android.database.SQLException -> L4e
                java.lang.Object[] r5 = new java.lang.Object[]{r5, r0}     // Catch: java.lang.Throwable -> L4c android.database.SQLException -> L4e
                r3.debug(r4, r5)     // Catch: java.lang.Throwable -> L4c android.database.SQLException -> L4e
                r2.close()
                r1.close()
                return r0
            L4c:
                r0 = move-exception
                goto L69
            L4e:
                r0 = move-exception
                goto L63
            L50:
                r2 = move-exception
                r12 = r2
                r2 = r0
                r0 = r12
                goto L69
            L55:
                r2 = move-exception
                r12 = r2
                r2 = r0
                r0 = r12
                goto L63
            L5a:
                r1 = move-exception
                r2 = r0
                r0 = r1
                r1 = r2
                goto L69
            L5f:
                r1 = move-exception
                r2 = r0
                r0 = r1
                r1 = r2
            L63:
                java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L4c
                r3.<init>(r0)     // Catch: java.lang.Throwable -> L4c
                throw r3     // Catch: java.lang.Throwable -> L4c
            L69:
                if (r2 == 0) goto L6e
                r2.close()
            L6e:
                if (r1 == 0) goto L73
                r1.close()
            L73:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.singular.sdk.internal.SQLitePersistentQueue.SQLiteManager.getHead():java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        long insert(java.lang.String r9) throws java.lang.Throwable {
            /*
                r8 = this;
                android.content.ContentValues r0 = new android.content.ContentValues
                r0.<init>()
                java.lang.String r1 = "value"
                r0.put(r1, r9)
                r9 = 0
                com.singular.sdk.internal.SQLitePersistentQueue$SQLiteHelper r1 = r8.helper     // Catch: java.lang.Throwable -> L5c android.database.SQLException -> L60
                android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: java.lang.Throwable -> L5c android.database.SQLException -> L60
                java.lang.String r2 = "events"
                long r2 = r1.insert(r2, r9, r0)     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                com.singular.sdk.internal.SingularLog r9 = com.singular.sdk.internal.SQLitePersistentQueue.access$000()     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                r0.<init>()     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                java.lang.String r4 = "insert() row = "
                r0.append(r4)     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                r0.append(r2)     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                r9.debug(r0)     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                long r4 = r8.getCount(r1)     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                r6 = 10000(0x2710, double:4.9407E-320)
                int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r9 <= 0) goto L58
                com.singular.sdk.internal.SingularLog r9 = com.singular.sdk.internal.SQLitePersistentQueue.access$000()     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                java.lang.String r0 = "Pruning Queue; current size = %d; max size = %d"
                java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                r5 = 10000(0x2710, float:1.4013E-41)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                r9.debug(r0, r4)     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                r8.removeHead(r1)     // Catch: java.lang.Throwable -> L54 android.database.SQLException -> L56
                goto L58
            L54:
                r9 = move-exception
                goto L69
            L56:
                r9 = move-exception
                goto L63
            L58:
                r1.close()
                return r2
            L5c:
                r0 = move-exception
                r1 = r9
                r9 = r0
                goto L69
            L60:
                r0 = move-exception
                r1 = r9
                r9 = r0
            L63:
                java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L54
                r0.<init>(r9)     // Catch: java.lang.Throwable -> L54
                throw r0     // Catch: java.lang.Throwable -> L54
            L69:
                if (r1 == 0) goto L6e
                r1.close()
            L6e:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.singular.sdk.internal.SQLitePersistentQueue.SQLiteManager.insert(java.lang.String):long");
        }

        String removeHead() throws IOException {
            SQLiteDatabase writableDatabase = null;
            try {
                writableDatabase = this.helper.getWritableDatabase();
                return removeHead(writableDatabase);
            } finally {
                if (writableDatabase != null) {
                    writableDatabase.close();
                }
            }
        }

        private String removeHead(SQLiteDatabase sQLiteDatabase) throws Throwable {
            long minId;
            String[] strArr;
            Cursor cursorQuery;
            Cursor cursor = null;
            try {
                try {
                    minId = getMinId(sQLiteDatabase);
                    strArr = new String[]{String.valueOf(minId)};
                    cursorQuery = sQLiteDatabase.query("events", new String[]{"value"}, "_id = ?", strArr, null, null, null);
                } catch (SQLException e10) {
                    e = e10;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                cursorQuery.moveToFirst();
                if (cursorQuery.getCount() == 0) {
                    cursorQuery.close();
                    return null;
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                sQLiteDatabase.delete("events", "_id = ?", strArr);
                SQLitePersistentQueue.logger.debug("removeHead() _id = %d", Long.valueOf(minId));
                cursorQuery.close();
                return string;
            } catch (SQLException e11) {
                e = e11;
                cursor = cursorQuery;
                throw new IOException(e);
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }
    }
}
