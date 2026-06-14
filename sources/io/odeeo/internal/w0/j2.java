package io.odeeo.internal.w0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public final class j2 extends p2<Comparable> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j2 f75963c = new j2();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient p2<Comparable> f75964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient p2<Comparable> f75965b;

    private Object readResolve() {
        return f75963c;
    }

    @Override // io.odeeo.internal.w0.p2
    public <S extends Comparable> p2<S> nullsFirst() {
        p2<S> p2Var = (p2<S>) this.f75964a;
        if (p2Var != null) {
            return p2Var;
        }
        p2<S> p2VarNullsFirst = super.nullsFirst();
        this.f75964a = p2VarNullsFirst;
        return p2VarNullsFirst;
    }

    @Override // io.odeeo.internal.w0.p2
    public <S extends Comparable> p2<S> nullsLast() {
        p2<S> p2Var = (p2<S>) this.f75965b;
        if (p2Var != null) {
            return p2Var;
        }
        p2<S> p2VarNullsLast = super.nullsLast();
        this.f75965b = p2VarNullsLast;
        return p2VarNullsLast;
    }

    @Override // io.odeeo.internal.w0.p2
    public <S extends Comparable> p2<S> reverse() {
        return a3.f75567a;
    }

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // io.odeeo.internal.w0.p2, java.util.Comparator
    public int compare(Comparable comparable, Comparable comparable2) {
        io.odeeo.internal.v0.u.checkNotNull(comparable);
        io.odeeo.internal.v0.u.checkNotNull(comparable2);
        return comparable.compareTo(comparable2);
    }
}
