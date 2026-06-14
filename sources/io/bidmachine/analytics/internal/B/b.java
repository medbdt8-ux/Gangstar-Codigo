package io.bidmachine.analytics.internal.B;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import io.bidmachine.analytics.internal.a.AbstractC4010a;
import io.bidmachine.analytics.internal.a.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.m;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f55862b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteOpenHelper f55863a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.B.b$b, reason: collision with other inner class name */
    static final class C0794b extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SQLiteDatabase f55864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContentValues f55865b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0794b(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
            super(1);
            this.f55864a = sQLiteDatabase;
            this.f55865b = contentValues;
        }

        public final void a(List list) {
            SQLiteDatabase sQLiteDatabase = this.f55864a;
            ContentValues contentValues = this.f55865b;
            String[] strArrA = null;
            String strA = list != null ? AbstractC4010a.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((io.bidmachine.analytics.internal.C.c) it.next()).c());
                }
                strArrA = AbstractC4010a.a(arrayList);
            }
            sQLiteDatabase.update("reader_record", contentValues, strA, strArrA);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return m.f77947a;
        }
    }

    static final class c extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SQLiteDatabase f55866a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(SQLiteDatabase sQLiteDatabase) {
            super(1);
            this.f55866a = sQLiteDatabase;
        }

        public final void a(List list) {
            SQLiteDatabase sQLiteDatabase = this.f55866a;
            String[] strArrA = null;
            String strA = list != null ? AbstractC4010a.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((io.bidmachine.analytics.internal.C.c) it.next()).c());
                }
                strArrA = AbstractC4010a.a(arrayList);
            }
            sQLiteDatabase.delete("reader_record", strA, strArrA);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return m.f77947a;
        }
    }

    public b(SQLiteOpenHelper sQLiteOpenHelper) {
        this.f55863a = sQLiteOpenHelper;
    }

    public final Object a(io.bidmachine.analytics.internal.C.c cVar) {
        Object objM8231constructorimpl;
        synchronized (this.f55863a) {
            try {
                Result.a aVar = Result.f77513a;
                SQLiteDatabase writableDatabase = this.f55863a.getWritableDatabase();
                try {
                    writableDatabase.insert("reader_record", null, b(cVar));
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(writableDatabase, null);
                    objM8231constructorimpl = Result.m8231constructorimpl(mVar);
                } finally {
                }
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
        return objM8231constructorimpl;
    }

    public final Object b() {
        return a(false, (List) null);
    }

    public final Object c(io.bidmachine.analytics.internal.C.c cVar) {
        Object objM8231constructorimpl;
        synchronized (this.f55863a) {
            try {
                Result.a aVar = Result.f77513a;
                SQLiteDatabase writableDatabase = this.f55863a.getWritableDatabase();
                try {
                    writableDatabase.update("reader_record", b(cVar), "id = ?", new String[]{cVar.c()});
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(writableDatabase, null);
                    objM8231constructorimpl = Result.m8231constructorimpl(mVar);
                } finally {
                }
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
        return objM8231constructorimpl;
    }

    public final Object d(List list) {
        return a(false, list);
    }

    public final Object e(List list) {
        return a(true, list);
    }

    public final Object b(List list) {
        Object objM8231constructorimpl;
        synchronized (this.f55863a) {
            try {
                Result.a aVar = Result.f77513a;
                SQLiteDatabase writableDatabase = this.f55863a.getWritableDatabase();
                try {
                    writableDatabase.delete("reader_record", AbstractC4010a.a(list, "name NOT IN"), AbstractC4010a.a(list));
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(writableDatabase, null);
                    objM8231constructorimpl = Result.m8231constructorimpl(mVar);
                } finally {
                }
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
        return objM8231constructorimpl;
    }

    public final Object a(String str, String str2) {
        Object objA = a(this, "name = ? AND rule = ? AND " + a(), new String[]{str, e.c(str2)}, null, 4, null);
        if (Result.m8236isFailureimpl(objA)) {
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objA);
            if (thM8234exceptionOrNullimpl == null) {
                thM8234exceptionOrNullimpl = new Exception();
            }
            return Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
        }
        if (Result.m8236isFailureimpl(objA)) {
            objA = null;
        }
        List list = (List) objA;
        return Result.m8231constructorimpl(list != null ? (io.bidmachine.analytics.internal.C.c) b0.firstOrNull(list) : null);
    }

    public final Object c(List list) {
        Object objM8231constructorimpl;
        synchronized (this.f55863a) {
            try {
                Result.a aVar = Result.f77513a;
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(e.c((String) it.next()));
                }
                SQLiteDatabase writableDatabase = this.f55863a.getWritableDatabase();
                try {
                    writableDatabase.delete("reader_record", AbstractC4010a.a(arrayList, "rule NOT IN"), AbstractC4010a.a(arrayList));
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(writableDatabase, null);
                    objM8231constructorimpl = Result.m8231constructorimpl(mVar);
                } finally {
                }
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
        return objM8231constructorimpl;
    }

    private final ContentValues b(io.bidmachine.analytics.internal.C.c cVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", cVar.c());
        contentValues.put("name", cVar.d());
        contentValues.put("timestamp", Long.valueOf(cVar.f()));
        contentValues.put("data_hash", cVar.a());
        contentValues.put("rule", e.c(cVar.e()));
        contentValues.put("error", e.b(cVar.b(), cVar.c()));
        contentValues.put("is_dirty", Boolean.valueOf(cVar.g()));
        return contentValues;
    }

    public final Object a(String str) {
        return a(this, "name = ? AND is_reserved = 0 AND is_dirty = 1", new String[]{str}, null, 4, null);
    }

    static /* synthetic */ Object a(b bVar, String str, String[] strArr, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            strArr = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return bVar.a(str, strArr, str2);
    }

    /* JADX WARN: Finally extract failed */
    private final Object a(String str, String[] strArr, String str2) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f55863a) {
            try {
                Result.a aVar = Result.f77513a;
                SQLiteDatabase readableDatabase = this.f55863a.getReadableDatabase();
                try {
                    Cursor cursorQuery = readableDatabase.query("reader_record", new String[]{"id", "name", "timestamp", "data_hash", "rule", "error", "is_dirty"}, str, strArr, null, null, "timestamp DESC", str2);
                    while (cursorQuery.moveToNext()) {
                        try {
                            try {
                                Result.a aVar2 = Result.f77513a;
                                String string = cursorQuery.getString(0);
                                Result.m8231constructorimpl(Boolean.valueOf(arrayList.add(new io.bidmachine.analytics.internal.C.c(string, cursorQuery.getString(1), cursorQuery.getLong(2), cursorQuery.getString(3), e.a(cursorQuery.getString(4)), e.a(cursorQuery.getBlob(5), string), cursorQuery.getInt(6) == 1))));
                            } catch (Throwable th) {
                                Result.a aVar3 = Result.f77513a;
                                Result.m8231constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(cursorQuery, th2);
                                throw th3;
                            }
                        }
                    }
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(cursorQuery, null);
                    CloseableKt.closeFinally(readableDatabase, null);
                    Result.m8231constructorimpl(mVar);
                } finally {
                }
            } catch (Throwable th4) {
                Result.a aVar4 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th4));
            }
        }
        return Result.m8231constructorimpl(arrayList);
    }

    private final Object a(boolean z10, List list) {
        Object objM8231constructorimpl;
        synchronized (this.f55863a) {
            try {
                Result.a aVar = Result.f77513a;
                SQLiteDatabase writableDatabase = this.f55863a.getWritableDatabase();
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("is_reserved", Boolean.valueOf(z10));
                    AbstractC4010a.a(list, writableDatabase, 0, new C0794b(writableDatabase, contentValues), 2, null);
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(writableDatabase, null);
                    objM8231constructorimpl = Result.m8231constructorimpl(mVar);
                } finally {
                }
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
        return objM8231constructorimpl;
    }

    public final Object a(List list) {
        Object objM8231constructorimpl;
        synchronized (this.f55863a) {
            try {
                Result.a aVar = Result.f77513a;
                SQLiteDatabase writableDatabase = this.f55863a.getWritableDatabase();
                try {
                    AbstractC4010a.a(list, writableDatabase, 0, new c(writableDatabase), 2, null);
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(writableDatabase, null);
                    objM8231constructorimpl = Result.m8231constructorimpl(mVar);
                } finally {
                }
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
        return objM8231constructorimpl;
    }

    public final Object a(String str, List list) {
        Object objM8231constructorimpl;
        synchronized (this.f55863a) {
            try {
                Result.a aVar = Result.f77513a;
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(e.c((String) it.next()));
                }
                SQLiteDatabase writableDatabase = this.f55863a.getWritableDatabase();
                try {
                    writableDatabase.delete("reader_record", "name = ? AND " + a() + " AND " + AbstractC4010a.a(arrayList, "rule IN"), AbstractC4010a.a(b0.plus((Collection) b0.listOf(str), (Iterable) arrayList)));
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(writableDatabase, null);
                    objM8231constructorimpl = Result.m8231constructorimpl(mVar);
                } finally {
                }
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
        return objM8231constructorimpl;
    }

    private final String a() {
        return "(LENGTH(error) = 0 OR error IS NULL)";
    }
}
