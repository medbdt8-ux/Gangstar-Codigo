package io.odeeo.internal.w0;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class i0<K, V> extends j0<K, V> implements y1<K, V> {
    public i0(y1<K, V> y1Var, io.odeeo.internal.v0.v<? super K> vVar) {
        super(y1Var, vVar);
    }

    @Override // io.odeeo.internal.w0.j0, io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public List<V> get(K k10) {
        return (List) super.get((Object) k10);
    }

    @Override // io.odeeo.internal.w0.j0, io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public List<V> removeAll(Object obj) {
        return (List) super.removeAll(obj);
    }

    @Override // io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public List<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        return (List) super.replaceValues((Object) k10, (Iterable) iterable);
    }

    @Override // io.odeeo.internal.w0.j0, io.odeeo.internal.w0.l0
    public y1<K, V> unfiltered() {
        return (y1) super.unfiltered();
    }
}
