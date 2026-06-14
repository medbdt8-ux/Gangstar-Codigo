package io.odeeo.internal.w0;

import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public abstract class y0<E> extends p0<E> implements Set<E> {
    @Override // io.odeeo.internal.w0.p0, io.odeeo.internal.w0.x0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public abstract Set<E> delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }
}
