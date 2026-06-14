package io.odeeo.internal.w0;

import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class o3<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator<? extends F> f76062a;

    public o3(Iterator<? extends F> it) {
        this.f76062a = (Iterator) io.odeeo.internal.v0.u.checkNotNull(it);
    }

    public abstract T a(F f10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f76062a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.f76062a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f76062a.remove();
    }
}
