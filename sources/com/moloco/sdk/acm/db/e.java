package com.moloco.sdk.acm.db;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.moloco.sdk.acm.db.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.m;
import oc.l;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements com.moloco.sdk.acm.db.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f47728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EntityInsertionAdapter f47729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.acm.db.a f47730c = new com.moloco.sdk.acm.db.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EntityInsertionAdapter f47731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedSQLiteStatement f47732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedSQLiteStatement f47733f;

    public class a extends EntityInsertionAdapter {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR REPLACE INTO `events` (`id`,`name`,`timestamp`,`eventType`,`data`,`tags`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        public void bind(SupportSQLiteStatement supportSQLiteStatement, com.moloco.sdk.acm.db.b bVar) {
            supportSQLiteStatement.bindLong(1, bVar.i());
            if (bVar.j() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, bVar.j());
            }
            supportSQLiteStatement.bindLong(3, bVar.l());
            String strA = e.this.f47730c.a(bVar.h());
            if (strA == null) {
                supportSQLiteStatement.bindNull(4);
            } else {
                supportSQLiteStatement.bindString(4, strA);
            }
            if (bVar.g() == null) {
                supportSQLiteStatement.bindNull(5);
            } else {
                supportSQLiteStatement.bindLong(5, bVar.g().longValue());
            }
            String strA2 = e.this.f47730c.a(bVar.k());
            if (strA2 == null) {
                supportSQLiteStatement.bindNull(6);
            } else {
                supportSQLiteStatement.bindString(6, strA2);
            }
        }
    }

    public class b extends EntityInsertionAdapter {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "INSERT OR ABORT INTO `events` (`id`,`name`,`timestamp`,`eventType`,`data`,`tags`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        public void bind(SupportSQLiteStatement supportSQLiteStatement, com.moloco.sdk.acm.db.b bVar) {
            supportSQLiteStatement.bindLong(1, bVar.i());
            if (bVar.j() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, bVar.j());
            }
            supportSQLiteStatement.bindLong(3, bVar.l());
            String strA = e.this.f47730c.a(bVar.h());
            if (strA == null) {
                supportSQLiteStatement.bindNull(4);
            } else {
                supportSQLiteStatement.bindString(4, strA);
            }
            if (bVar.g() == null) {
                supportSQLiteStatement.bindNull(5);
            } else {
                supportSQLiteStatement.bindLong(5, bVar.g().longValue());
            }
            String strA2 = e.this.f47730c.a(bVar.k());
            if (strA2 == null) {
                supportSQLiteStatement.bindNull(6);
            } else {
                supportSQLiteStatement.bindString(6, strA2);
            }
        }
    }

    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM events";
        }
    }

    public class d extends SharedSQLiteStatement {
        public d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public String createQuery() {
            return "DELETE FROM sqlite_sequence WHERE name='events'";
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.acm.db.e$e, reason: collision with other inner class name */
    public class CallableC0589e implements Callable {
        public CallableC0589e() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m call() throws Exception {
            SupportSQLiteStatement supportSQLiteStatementAcquire = e.this.f47732e.acquire();
            e.this.f47728a.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                e.this.f47728a.setTransactionSuccessful();
                return m.f77947a;
            } finally {
                e.this.f47728a.endTransaction();
                e.this.f47732e.release(supportSQLiteStatementAcquire);
            }
        }
    }

    public class f implements Callable {
        public f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m call() throws Exception {
            SupportSQLiteStatement supportSQLiteStatementAcquire = e.this.f47733f.acquire();
            e.this.f47728a.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                e.this.f47728a.setTransactionSuccessful();
                return m.f77947a;
            } finally {
                e.this.f47728a.endTransaction();
                e.this.f47733f.release(supportSQLiteStatementAcquire);
            }
        }
    }

    public class g implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f47740a;

        public g(List list) {
            this.f47740a = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m call() throws Exception {
            StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
            sbNewStringBuilder.append("DELETE FROM events WHERE id IN (");
            StringUtil.appendPlaceholders(sbNewStringBuilder, this.f47740a.size());
            sbNewStringBuilder.append(")");
            SupportSQLiteStatement supportSQLiteStatementCompileStatement = e.this.f47728a.compileStatement(sbNewStringBuilder.toString());
            Iterator it = this.f47740a.iterator();
            int i10 = 1;
            while (it.hasNext()) {
                supportSQLiteStatementCompileStatement.bindLong(i10, ((Long) it.next()).longValue());
                i10++;
            }
            e.this.f47728a.beginTransaction();
            try {
                supportSQLiteStatementCompileStatement.executeUpdateDelete();
                e.this.f47728a.setTransactionSuccessful();
                return m.f77947a;
            } finally {
                e.this.f47728a.endTransaction();
            }
        }
    }

    public e(RoomDatabase roomDatabase) {
        this.f47728a = roomDatabase;
        this.f47729b = new a(roomDatabase);
        this.f47731d = new b(roomDatabase);
        this.f47732e = new c(roomDatabase);
        this.f47733f = new d(roomDatabase);
    }

    public final /* synthetic */ Object e(jc.c cVar) {
        return d.a.a(this, cVar);
    }

    public final /* synthetic */ Object f(jc.c cVar) {
        return d.a.b(this, cVar);
    }

    @Override // com.moloco.sdk.acm.db.d
    public long a(com.moloco.sdk.acm.db.b bVar) {
        this.f47728a.assertNotSuspendingTransaction();
        this.f47728a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f47729b.insertAndReturnId(bVar);
            this.f47728a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f47728a.endTransaction();
        }
    }

    @Override // com.moloco.sdk.acm.db.d
    public List<Long> b(List<com.moloco.sdk.acm.db.b> list) {
        this.f47728a.assertNotSuspendingTransaction();
        this.f47728a.beginTransaction();
        try {
            List<Long> listInsertAndReturnIdsList = this.f47731d.insertAndReturnIdsList(list);
            this.f47728a.setTransactionSuccessful();
            return listInsertAndReturnIdsList;
        } finally {
            this.f47728a.endTransaction();
        }
    }

    @Override // com.moloco.sdk.acm.db.d
    public Object c(jc.c<? super m> cVar) {
        return RoomDatabaseKt.withTransaction(this.f47728a, new l() { // from class: com.moloco.sdk.acm.db.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return this.f47743a.f((jc.c) obj);
            }
        }, cVar);
    }

    @Override // com.moloco.sdk.acm.db.d
    public Object d(jc.c<? super m> cVar) {
        return CoroutinesRoom.execute(this.f47728a, true, new f(), cVar);
    }

    public static List<Class<?>> c() {
        return Collections.emptyList();
    }

    @Override // com.moloco.sdk.acm.db.d
    public List<Long> a(List<com.moloco.sdk.acm.db.b> list) {
        this.f47728a.assertNotSuspendingTransaction();
        this.f47728a.beginTransaction();
        try {
            List<Long> listInsertAndReturnIdsList = this.f47729b.insertAndReturnIdsList(list);
            this.f47728a.setTransactionSuccessful();
            return listInsertAndReturnIdsList;
        } finally {
            this.f47728a.endTransaction();
        }
    }

    @Override // com.moloco.sdk.acm.db.d
    public Object b(jc.c<? super m> cVar) {
        return CoroutinesRoom.execute(this.f47728a, true, new CallableC0589e(), cVar);
    }

    @Override // com.moloco.sdk.acm.db.d
    public List<com.moloco.sdk.acm.db.b> b() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM events LIMIT 900", 0);
        this.f47728a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f47728a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "eventType");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tags");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new com.moloco.sdk.acm.db.b(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3), this.f47730c.a(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4)), cursorQuery.isNull(columnIndexOrThrow5) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow5)), this.f47730c.b(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6))));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.moloco.sdk.acm.db.d
    public Object a(jc.c<? super List<com.moloco.sdk.acm.db.b>> cVar) {
        return RoomDatabaseKt.withTransaction(this.f47728a, new l() { // from class: com.moloco.sdk.acm.db.f
            @Override // oc.l
            public final Object invoke(Object obj) {
                return this.f47742a.e((jc.c) obj);
            }
        }, cVar);
    }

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
    @Override // com.moloco.sdk.acm.db.d
    public com.moloco.sdk.acm.db.b a(long j10) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM events WHERE id = ?", 1);
        roomSQLiteQueryAcquire.bindLong(1, j10);
        this.f47728a.assertNotSuspendingTransaction();
        com.moloco.sdk.acm.db.b bVar = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f47728a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "eventType");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tags");
            if (cursorQuery.moveToFirst()) {
                long j11 = cursorQuery.getLong(columnIndexOrThrow);
                String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                long j12 = cursorQuery.getLong(columnIndexOrThrow3);
                com.moloco.sdk.acm.db.c cVarA = this.f47730c.a(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                Long lValueOf = cursorQuery.isNull(columnIndexOrThrow5) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow5));
                if (!cursorQuery.isNull(columnIndexOrThrow6)) {
                    string = cursorQuery.getString(columnIndexOrThrow6);
                }
                bVar = new com.moloco.sdk.acm.db.b(j11, string2, j12, cVarA, lValueOf, this.f47730c.b(string));
            }
            return bVar;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.moloco.sdk.acm.db.d
    public List<com.moloco.sdk.acm.db.b> a() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM events", 0);
        this.f47728a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f47728a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "eventType");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "tags");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new com.moloco.sdk.acm.db.b(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3), this.f47730c.a(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4)), cursorQuery.isNull(columnIndexOrThrow5) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow5)), this.f47730c.b(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6))));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.moloco.sdk.acm.db.d
    public Object a(List<Long> list, jc.c<? super m> cVar) {
        return CoroutinesRoom.execute(this.f47728a, true, new g(list), cVar);
    }
}
