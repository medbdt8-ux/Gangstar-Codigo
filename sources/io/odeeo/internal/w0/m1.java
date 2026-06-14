package io.odeeo.internal.w0;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class m1<K, V> extends d1<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j1<K, V> f75974b;

    public class a extends q3<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q3<Map.Entry<K, V>> f75975a;

        public a() {
            this.f75975a = m1.this.f75974b.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f75975a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return this.f75975a.next().getValue();
        }
    }

    public class b extends h1<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h1 f75977c;

        public b(h1 h1Var) {
            this.f75977c = h1Var;
        }

        @Override // java.util.List
        public V get(int i10) {
            return (V) ((Map.Entry) this.f75977c.get(i10)).getValue();
        }

        @Override // io.odeeo.internal.w0.d1
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f75977c.size();
        }
    }

    public static class c<V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j1<?, V> f75979a;

        public c(j1<?, V> j1Var) {
            this.f75979a = j1Var;
        }

        public Object readResolve() {
            return this.f75979a.values();
        }
    }

    public m1(j1<K, V> j1Var) {
        this.f75974b = j1Var;
    }

    @Override // io.odeeo.internal.w0.d1
    public h1<V> asList() {
        return new b(this.f75974b.entrySet().asList());
    }

    @Override // io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return obj != null && w1.contains(iterator(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f75974b.size();
    }

    @Override // io.odeeo.internal.w0.d1
    public Object writeReplace() {
        return new c(this.f75974b);
    }

    @Override // io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public q3<V> iterator() {
        return new a();
    }
}
