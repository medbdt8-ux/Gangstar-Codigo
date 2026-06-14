package io.odeeo.internal.w0;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class l extends p2<Object> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f75969a = new l();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f75969a;
    }

    @Override // io.odeeo.internal.w0.p2, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return 0;
    }

    @Override // io.odeeo.internal.w0.p2
    public <E> h1<E> immutableSortedCopy(Iterable<E> iterable) {
        return h1.copyOf(iterable);
    }

    @Override // io.odeeo.internal.w0.p2
    public <S> p2<S> reverse() {
        return this;
    }

    @Override // io.odeeo.internal.w0.p2
    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        return z1.newArrayList(iterable);
    }

    public String toString() {
        return "Ordering.allEqual()";
    }
}
