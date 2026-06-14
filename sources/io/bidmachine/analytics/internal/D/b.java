package io.bidmachine.analytics.internal.D;

import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements io.bidmachine.analytics.internal.D.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteOpenHelper f55880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f55881b = g.lazy(new a());

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.B.a invoke() {
            return new io.bidmachine.analytics.internal.B.a(b.this.f55880a);
        }
    }

    public b(SQLiteOpenHelper sQLiteOpenHelper) {
        this.f55880a = sQLiteOpenHelper;
    }

    @Override // io.bidmachine.analytics.internal.D.a
    public Object b(List list) {
        io.bidmachine.analytics.internal.B.a aVarA = a();
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.C.b.a((io.bidmachine.analytics.internal.g.b) it.next()));
        }
        return aVarA.a(arrayList);
    }

    @Override // io.bidmachine.analytics.internal.D.a
    public Object c(List list) {
        io.bidmachine.analytics.internal.B.a aVarA = a();
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.C.b.a((io.bidmachine.analytics.internal.g.b) it.next()));
        }
        return aVarA.b(arrayList);
    }

    private final io.bidmachine.analytics.internal.B.a a() {
        return (io.bidmachine.analytics.internal.B.a) this.f55881b.getValue();
    }

    @Override // io.bidmachine.analytics.internal.D.a
    public Object a(io.bidmachine.analytics.internal.g.b bVar) {
        return a().a(io.bidmachine.analytics.internal.C.b.a(bVar));
    }

    @Override // io.bidmachine.analytics.internal.D.a
    public Object a(String str, String str2) {
        return a(a().a(str, str2));
    }

    @Override // io.bidmachine.analytics.internal.D.a
    public Object a(String str, String str2, int i10) {
        return a(a().a(str, str2, Integer.valueOf(i10)));
    }

    public final Object b() {
        return a().a();
    }

    @Override // io.bidmachine.analytics.internal.D.a
    public Object a(List list) {
        io.bidmachine.analytics.internal.B.a aVarA = a();
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.C.b.a((io.bidmachine.analytics.internal.g.b) it.next()));
        }
        return aVarA.c(arrayList);
    }

    @Override // io.bidmachine.analytics.internal.D.a
    public Object a(String str, List list) {
        return a().a(str, list);
    }

    private final Object a(Object obj) {
        try {
            Result.a aVar = Result.f77513a;
            ResultKt.throwOnFailure(obj);
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(io.bidmachine.analytics.internal.C.b.a((io.bidmachine.analytics.internal.C.a) it.next()));
            }
            return Result.m8231constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }
}
