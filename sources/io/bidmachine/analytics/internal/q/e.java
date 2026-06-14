package io.bidmachine.analytics.internal.q;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import io.bidmachine.analytics.internal.r.a;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.text.j;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f56235c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SimpleDateFormat f56236d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f56237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56238b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public final e a(String str) {
            SQLiteDatabase sQLiteDatabaseCreate = SQLiteDatabase.create(null);
            sQLiteDatabaseCreate.execSQL("PRAGMA foreign_keys=ON");
            sQLiteDatabaseCreate.execSQL("CREATE TABLE prec (\n  id INTEGER PRIMARY KEY AUTOINCREMENT,\n  pt TEXT NOT NULL CHECK (pt IN ('C','NC','ARS','NRS')),\n  pd TEXT NOT NULL CHECK (julianday(pd) IS NOT NULL),\n  ac INTEGER NOT NULL CHECK (ac IN (0,1))\n)");
            return new e(sQLiteDatabaseCreate, str, null);
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.EnumC0814a.values().length];
            try {
                iArr[a.EnumC0814a.INAPP_CONSUMABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.EnumC0814a.INAPP_NON_CONSUMABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.EnumC0814a.SUBS_AUTO_RENEWABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.EnumC0814a.SUBS_NON_AUTO_RENEWABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        f56236d = simpleDateFormat;
    }

    public /* synthetic */ e(SQLiteDatabase sQLiteDatabase, String str, l lVar) {
        this(sQLiteDatabase, str);
    }

    private final Object b(String str) {
        try {
            Result.a aVar = Result.f77513a;
            Object objA = a(str);
            if (Result.m8236isFailureimpl(objA)) {
                Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objA);
                if (thM8234exceptionOrNullimpl == null) {
                    thM8234exceptionOrNullimpl = new Exception("Error while execute " + str);
                }
                return Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
            }
            if (Result.m8236isFailureimpl(objA)) {
                objA = null;
            }
            Integer num = (Integer) objA;
            if (num == null) {
                return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("Empty result for " + str)));
            }
            int iIntValue = num.intValue();
            boolean z10 = true;
            if (iIntValue != 1) {
                z10 = false;
            }
            return Result.m8231constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object a() {
        try {
            Result.a aVar = Result.f77513a;
            return Result.m8231constructorimpl(Integer.valueOf(this.f56237a.delete("prec", null, null)));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object c() {
        try {
            Result.a aVar = Result.f77513a;
            return b(this.f56238b);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    private e(SQLiteDatabase sQLiteDatabase, String str) {
        this.f56237a = sQLiteDatabase;
        this.f56238b = str;
    }

    public final Object a(Iterable iterable) {
        try {
            Result.a aVar = Result.f77513a;
            this.f56237a.beginTransaction();
            SQLiteStatement sQLiteStatementCompileStatement = this.f56237a.compileStatement("INSERT INTO prec (pt, pd, ac) VALUES (?, ?, ?)");
            try {
                try {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        io.bidmachine.analytics.internal.r.a aVar2 = (io.bidmachine.analytics.internal.r.a) it.next();
                        sQLiteStatementCompileStatement.clearBindings();
                        sQLiteStatementCompileStatement.bindString(1, a(aVar2.b()));
                        sQLiteStatementCompileStatement.bindString(2, f56236d.format(aVar2.a()));
                        sQLiteStatementCompileStatement.bindLong(3, aVar2.c() ? 1L : 0L);
                        sQLiteStatementCompileStatement.executeInsert();
                    }
                    this.f56237a.setTransactionSuccessful();
                    this.f56237a.endTransaction();
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(sQLiteStatementCompileStatement, null);
                    return Result.m8231constructorimpl(mVar);
                } catch (Throwable th) {
                    this.f56237a.endTransaction();
                    throw th;
                }
            } finally {
            }
        } catch (Throwable th2) {
            Result.a aVar3 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final Object b() {
        try {
            Result.a aVar = Result.f77513a;
            this.f56237a.close();
            return Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final Object a(String str) {
        try {
            Result.a aVar = Result.f77513a;
            Cursor cursorRawQuery = this.f56237a.rawQuery(str, new String[0]);
            try {
                a(cursorRawQuery);
                int i10 = cursorRawQuery.getInt(0);
                if (i10 != 0 && i10 != 1) {
                    throw new IllegalArgumentException(("Column 'p' must be 0 or 1, but was " + i10).toString());
                }
                Object objM8231constructorimpl = Result.m8231constructorimpl(Integer.valueOf(i10));
                CloseableKt.closeFinally(cursorRawQuery, null);
                return objM8231constructorimpl;
            } finally {
            }
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void a(Cursor cursor) {
        if (cursor.getColumnCount() == 1) {
            if (j.equals(cursor.getColumnName(0), "p", false)) {
                if (cursor.moveToFirst()) {
                    if (!cursor.isLast()) {
                        throw new IllegalArgumentException("Query must return exactly one row, but returned more");
                    }
                    return;
                }
                throw new IllegalArgumentException("Query returned no rows");
            }
            throw new IllegalArgumentException(("Single column must be named 'p', got '" + cursor.getColumnName(0) + '\'').toString());
        }
        throw new IllegalArgumentException(("Query must return exactly one column, got " + cursor.getColumnCount()).toString());
    }

    private final String a(a.EnumC0814a enumC0814a) {
        int i10 = b.$EnumSwitchMapping$0[enumC0814a.ordinal()];
        if (i10 == 1) {
            return "C";
        }
        if (i10 == 2) {
            return "NC";
        }
        if (i10 == 3) {
            return "ARS";
        }
        if (i10 == 4) {
            return "NRS";
        }
        throw new NoWhenBranchMatchedException();
    }
}
