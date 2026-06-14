package io.bidmachine.analytics.internal.B;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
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
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0793a f55857b = new C0793a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteOpenHelper f55858a;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.B.a$a, reason: collision with other inner class name */
    public static final class C0793a {
        public /* synthetic */ C0793a(l lVar) {
            this();
        }

        private C0793a() {
        }
    }

    static final class b extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SQLiteDatabase f55859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContentValues f55860b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
            super(1);
            this.f55859a = sQLiteDatabase;
            this.f55860b = contentValues;
        }

        public final void a(List list) {
            SQLiteDatabase sQLiteDatabase = this.f55859a;
            ContentValues contentValues = this.f55860b;
            String[] strArrA = null;
            String strA = list != null ? AbstractC4010a.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((io.bidmachine.analytics.internal.C.a) it.next()).c());
                }
                strArrA = AbstractC4010a.a(arrayList);
            }
            sQLiteDatabase.update("monitor_record", contentValues, strA, strArrA);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return m.f77947a;
        }
    }

    static final class c extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SQLiteDatabase f55861a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(SQLiteDatabase sQLiteDatabase) {
            super(1);
            this.f55861a = sQLiteDatabase;
        }

        public final void a(List list) {
            SQLiteDatabase sQLiteDatabase = this.f55861a;
            String[] strArrA = null;
            String strA = list != null ? AbstractC4010a.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((io.bidmachine.analytics.internal.C.a) it.next()).c());
                }
                strArrA = AbstractC4010a.a(arrayList);
            }
            sQLiteDatabase.delete("monitor_record", strA, strArrA);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return m.f77947a;
        }
    }

    public a(SQLiteOpenHelper sQLiteOpenHelper) {
        this.f55858a = sQLiteOpenHelper;
    }

    public final Object a(io.bidmachine.analytics.internal.C.a aVar) {
        Object objM8231constructorimpl;
        synchronized (this.f55858a) {
            try {
                Result.a aVar2 = Result.f77513a;
                SQLiteDatabase writableDatabase = this.f55858a.getWritableDatabase();
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", aVar.c());
                    contentValues.put("name", aVar.d());
                    contentValues.put("timestamp", Long.valueOf(aVar.f()));
                    contentValues.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, aVar.e());
                    contentValues.put("data", e.b(aVar.a(), aVar.c()));
                    contentValues.put("error", e.b(aVar.b(), aVar.c()));
                    writableDatabase.insert("monitor_record", null, contentValues);
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(writableDatabase, null);
                    objM8231constructorimpl = Result.m8231constructorimpl(mVar);
                } finally {
                }
            } catch (Throwable th) {
                Result.a aVar3 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
        return objM8231constructorimpl;
    }

    public final Object b(List list) {
        return a(false, list);
    }

    public final Object c(List list) {
        return a(true, list);
    }

    public final Object a(String str, String str2) {
        return a(str, str2, (Integer) null);
    }

    public final Object a(String str, String str2, Integer num) {
        return a("name = ? AND session_id = ? AND is_reserved = 0", new String[]{str, str2}, num != null ? num.toString() : null);
    }

    /* JADX WARN: Finally extract failed */
    private final Object a(String str, String[] strArr, String str2) {
        SQLiteDatabase readableDatabase;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f55858a) {
            try {
                Result.a aVar = Result.f77513a;
                readableDatabase = this.f55858a.getReadableDatabase();
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            try {
                Cursor cursorQuery = readableDatabase.query("monitor_record", new String[]{"id", "name", "timestamp", SDKAnalyticsEvents.PARAMETER_SESSION_ID, "data", "error"}, str, strArr, null, null, "timestamp DESC", str2);
                while (cursorQuery.moveToNext()) {
                    try {
                        try {
                            Result.a aVar3 = Result.f77513a;
                            String string = cursorQuery.getString(0);
                            String string2 = cursorQuery.getString(1);
                            long j10 = cursorQuery.getLong(2);
                            Result.m8231constructorimpl(Boolean.valueOf(arrayList.add(new io.bidmachine.analytics.internal.C.a(string, string2, cursorQuery.getString(3), j10, e.a(cursorQuery.getBlob(4), string), e.a(cursorQuery.getBlob(5), string)))));
                        } catch (Throwable th2) {
                            Result.a aVar4 = Result.f77513a;
                            Result.m8231constructorimpl(ResultKt.createFailure(th2));
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(cursorQuery, th3);
                            throw th4;
                        }
                    }
                }
                m mVar = m.f77947a;
                CloseableKt.closeFinally(cursorQuery, null);
                CloseableKt.closeFinally(readableDatabase, null);
                Result.m8231constructorimpl(mVar);
            } finally {
            }
        }
        return Result.m8231constructorimpl(arrayList);
    }

    public final Object a() {
        return a(false, (List) null);
    }

    private final Object a(boolean z10, List list) {
        Object objM8231constructorimpl;
        synchronized (this.f55858a) {
            try {
                Result.a aVar = Result.f77513a;
                SQLiteDatabase writableDatabase = this.f55858a.getWritableDatabase();
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("is_reserved", Boolean.valueOf(z10));
                    AbstractC4010a.a(list, writableDatabase, 0, new b(writableDatabase, contentValues), 2, null);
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
        synchronized (this.f55858a) {
            try {
                Result.a aVar = Result.f77513a;
                SQLiteDatabase writableDatabase = this.f55858a.getWritableDatabase();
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
        synchronized (this.f55858a) {
            try {
                Result.a aVar = Result.f77513a;
                SQLiteDatabase writableDatabase = this.f55858a.getWritableDatabase();
                try {
                    writableDatabase.delete("monitor_record", "session_id != ? OR " + AbstractC4010a.a(list, "name NOT IN"), AbstractC4010a.a(b0.plus((Collection) b0.listOf(str), (Iterable) list)));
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
}
