package io.odeeo.internal.w0;

import io.odeeo.internal.w0.h2;
import io.odeeo.internal.w0.o1;
import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class x2<E> extends o1<E> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x2<Object> f76230g = new x2<>(n2.create());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient n2<E> f76231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f76232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient q1<E> f76233f;

    public final class b extends u1<E> {
        public b() {
        }

        @Override // io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return x2.this.contains(obj);
        }

        @Override // io.odeeo.internal.w0.u1
        public E get(int i10) {
            return x2.this.f76231d.c(i10);
        }

        @Override // io.odeeo.internal.w0.d1
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return x2.this.f76231d.c();
        }
    }

    public static class c implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object[] f76235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f76236b;

        public c(h2<?> h2Var) {
            int size = h2Var.entrySet().size();
            this.f76235a = new Object[size];
            this.f76236b = new int[size];
            int i10 = 0;
            for (h2.a<?> aVar : h2Var.entrySet()) {
                this.f76235a[i10] = aVar.getElement();
                this.f76236b[i10] = aVar.getCount();
                i10++;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Object readResolve() {
            o1.b bVar = new o1.b(this.f76235a.length);
            int i10 = 0;
            while (true) {
                Object[] objArr = this.f76235a;
                if (i10 >= objArr.length) {
                    return bVar.build();
                }
                bVar.addCopies(objArr[i10], this.f76236b[i10]);
                i10++;
            }
        }
    }

    public x2(n2<E> n2Var) {
        this.f76231d = n2Var;
        long jD = 0;
        for (int i10 = 0; i10 < n2Var.c(); i10++) {
            jD += (long) n2Var.d(i10);
        }
        this.f76232e = io.odeeo.internal.y0.d.saturatedCast(jD);
    }

    @Override // io.odeeo.internal.w0.o1
    public h2.a<E> a(int i10) {
        return this.f76231d.b(i10);
    }

    @Override // io.odeeo.internal.w0.o1, io.odeeo.internal.w0.h2
    public int count(Object obj) {
        return this.f76231d.get(obj);
    }

    @Override // io.odeeo.internal.w0.d1
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, io.odeeo.internal.w0.h2
    public int size() {
        return this.f76232e;
    }

    @Override // io.odeeo.internal.w0.o1, io.odeeo.internal.w0.d1
    public Object writeReplace() {
        return new c(this);
    }

    @Override // io.odeeo.internal.w0.o1, io.odeeo.internal.w0.h2
    public q1<E> elementSet() {
        q1<E> q1Var = this.f76233f;
        if (q1Var != null) {
            return q1Var;
        }
        b bVar = new b();
        this.f76233f = bVar;
        return bVar;
    }
}
