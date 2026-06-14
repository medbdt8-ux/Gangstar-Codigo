package io.bidmachine.analytics.internal.D;

import android.database.sqlite.SQLiteOpenHelper;
import io.bidmachine.analytics.internal.g.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Lambda;
import kotlin.m;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteOpenHelper f55883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f55884b = g.lazy(new a());

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.B.b invoke() {
            return new io.bidmachine.analytics.internal.B.b(d.this.f55883a);
        }
    }

    public d(SQLiteOpenHelper sQLiteOpenHelper) {
        this.f55883a = sQLiteOpenHelper;
    }

    @Override // io.bidmachine.analytics.internal.D.c
    public Object b(io.bidmachine.analytics.internal.g.c cVar) {
        return a().c(io.bidmachine.analytics.internal.C.d.a(cVar));
    }

    @Override // io.bidmachine.analytics.internal.D.c
    public Object c(List list) {
        io.bidmachine.analytics.internal.B.b bVarA = a();
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.C.d.a((io.bidmachine.analytics.internal.g.c) it.next()));
        }
        return bVarA.d(arrayList);
    }

    private final io.bidmachine.analytics.internal.B.b a() {
        return (io.bidmachine.analytics.internal.B.b) this.f55884b.getValue();
    }

    @Override // io.bidmachine.analytics.internal.D.c
    public Object b(List list) {
        io.bidmachine.analytics.internal.B.b bVarA = a();
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.C.d.a((io.bidmachine.analytics.internal.g.c) it.next()));
        }
        return bVarA.a(arrayList);
    }

    @Override // io.bidmachine.analytics.internal.D.c
    public Object a(io.bidmachine.analytics.internal.g.c cVar) {
        return a().a(io.bidmachine.analytics.internal.C.d.a(cVar));
    }

    @Override // io.bidmachine.analytics.internal.D.c
    public Object a(String str, c.a aVar) {
        Object objA = a().a(str, io.bidmachine.analytics.internal.C.d.a(aVar).toString());
        try {
            Result.a aVar2 = Result.f77513a;
            ResultKt.throwOnFailure(objA);
            io.bidmachine.analytics.internal.C.c cVar = (io.bidmachine.analytics.internal.C.c) objA;
            return Result.m8231constructorimpl(cVar != null ? io.bidmachine.analytics.internal.C.d.a(cVar) : null);
        } catch (Throwable th) {
            Result.a aVar3 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // io.bidmachine.analytics.internal.D.c
    public Object a(String str) {
        return a(a().a(str));
    }

    @Override // io.bidmachine.analytics.internal.D.c
    public Object a(List list) {
        io.bidmachine.analytics.internal.B.b bVarA = a();
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.C.d.a((io.bidmachine.analytics.internal.g.c) it.next()));
        }
        return bVarA.e(arrayList);
    }

    public final Object b() {
        return a().b();
    }

    @Override // io.bidmachine.analytics.internal.D.c
    public Object a(String str, List list) {
        io.bidmachine.analytics.internal.B.b bVarA = a();
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.C.d.a((c.a) it.next()).toString());
        }
        return bVarA.a(str, arrayList);
    }

    @Override // io.bidmachine.analytics.internal.D.c
    public Object a(List list, List list2) {
        a().b(list);
        io.bidmachine.analytics.internal.B.b bVarA = a();
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.C.d.a((c.a) it.next()).toString());
        }
        bVarA.c(arrayList);
        Result.a aVar = Result.f77513a;
        return Result.m8231constructorimpl(m.f77947a);
    }

    private final Object a(Object obj) {
        try {
            Result.a aVar = Result.f77513a;
            ResultKt.throwOnFailure(obj);
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(io.bidmachine.analytics.internal.C.d.a((io.bidmachine.analytics.internal.C.c) it.next()));
            }
            return Result.m8231constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }
}
