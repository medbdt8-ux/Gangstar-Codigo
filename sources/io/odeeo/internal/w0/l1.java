package io.odeeo.internal.w0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public final class l1<K, V> extends u1<K> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j1<K, V> f75970c;

    public static class a<K> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j1<K, ?> f75971a;

        public a(j1<K, ?> j1Var) {
            this.f75971a = j1Var;
        }

        public Object readResolve() {
            return this.f75971a.keySet();
        }
    }

    public l1(j1<K, V> j1Var) {
        this.f75970c = j1Var;
    }

    @Override // io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f75970c.containsKey(obj);
    }

    @Override // io.odeeo.internal.w0.u1
    public K get(int i10) {
        return this.f75970c.entrySet().asList().get(i10).getKey();
    }

    @Override // io.odeeo.internal.w0.d1
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f75970c.size();
    }

    @Override // io.odeeo.internal.w0.q1, io.odeeo.internal.w0.d1
    public Object writeReplace() {
        return new a(this.f75970c);
    }

    @Override // io.odeeo.internal.w0.u1, io.odeeo.internal.w0.q1, io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public q3<K> iterator() {
        return this.f75970c.f();
    }
}
