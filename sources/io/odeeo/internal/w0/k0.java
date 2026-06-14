package io.odeeo.internal.w0;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class k0<K, V> extends j0<K, V> implements n0<K, V> {

    public class a extends j0<K, V>.c implements Set<Map.Entry<K, V>> {
        public a() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return e3.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return e3.a(this);
        }
    }

    public k0(d3<K, V> d3Var, io.odeeo.internal.v0.v<? super K> vVar) {
        super(d3Var, vVar);
    }

    @Override // io.odeeo.internal.w0.j0, io.odeeo.internal.w0.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set<Map.Entry<K, V>> b() {
        return new a();
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2
    public Set<Map.Entry<K, V>> entries() {
        return (Set) super.entries();
    }

    @Override // io.odeeo.internal.w0.j0, io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public Set<V> get(K k10) {
        return (Set) super.get((Object) k10);
    }

    @Override // io.odeeo.internal.w0.j0, io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public Set<V> removeAll(Object obj) {
        return (Set) super.removeAll(obj);
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public Set<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        return (Set) super.replaceValues((Object) k10, (Iterable) iterable);
    }

    @Override // io.odeeo.internal.w0.j0, io.odeeo.internal.w0.l0
    public d3<K, V> unfiltered() {
        return (d3) this.f75939f;
    }
}
