package io.odeeo.internal.w0;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public final class b3<T> extends p2<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p2<? super T> f75585a;

    public b3(p2<? super T> p2Var) {
        this.f75585a = (p2) io.odeeo.internal.v0.u.checkNotNull(p2Var);
    }

    @Override // io.odeeo.internal.w0.p2, java.util.Comparator
    public int compare(T t10, T t11) {
        return this.f75585a.compare(t11, t10);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b3) {
            return this.f75585a.equals(((b3) obj).f75585a);
        }
        return false;
    }

    public int hashCode() {
        return -this.f75585a.hashCode();
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends T> E max(E e10, E e11) {
        return (E) this.f75585a.min(e10, e11);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends T> E min(E e10, E e11) {
        return (E) this.f75585a.max(e10, e11);
    }

    @Override // io.odeeo.internal.w0.p2
    public <S extends T> p2<S> reverse() {
        return this.f75585a;
    }

    public String toString() {
        return this.f75585a + ".reverse()";
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends T> E max(E e10, E e11, E e12, E... eArr) {
        return (E) this.f75585a.min(e10, e11, e12, eArr);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends T> E min(E e10, E e11, E e12, E... eArr) {
        return (E) this.f75585a.max(e10, e11, e12, eArr);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends T> E max(Iterator<E> it) {
        return (E) this.f75585a.min(it);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends T> E min(Iterator<E> it) {
        return (E) this.f75585a.max(it);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends T> E max(Iterable<E> iterable) {
        return (E) this.f75585a.min(iterable);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends T> E min(Iterable<E> iterable) {
        return (E) this.f75585a.max(iterable);
    }
}
