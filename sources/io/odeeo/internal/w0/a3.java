package io.odeeo.internal.w0;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public final class a3 extends p2<Comparable> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a3 f75567a = new a3();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f75567a;
    }

    @Override // io.odeeo.internal.w0.p2
    public <S extends Comparable> p2<S> reverse() {
        return p2.natural();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // io.odeeo.internal.w0.p2, java.util.Comparator
    public int compare(Comparable comparable, Comparable comparable2) {
        io.odeeo.internal.v0.u.checkNotNull(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends Comparable> E max(E e10, E e11) {
        return (E) j2.f75963c.min(e10, e11);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends Comparable> E min(E e10, E e11) {
        return (E) j2.f75963c.max(e10, e11);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends Comparable> E max(E e10, E e11, E e12, E... eArr) {
        return (E) j2.f75963c.min(e10, e11, e12, eArr);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends Comparable> E min(E e10, E e11, E e12, E... eArr) {
        return (E) j2.f75963c.max(e10, e11, e12, eArr);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends Comparable> E max(Iterator<E> it) {
        return (E) j2.f75963c.min(it);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends Comparable> E min(Iterator<E> it) {
        return (E) j2.f75963c.max(it);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends Comparable> E max(Iterable<E> iterable) {
        return (E) j2.f75963c.min(iterable);
    }

    @Override // io.odeeo.internal.w0.p2
    public <E extends Comparable> E min(Iterable<E> iterable) {
        return (E) j2.f75963c.max(iterable);
    }
}
