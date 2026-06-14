package io.odeeo.internal.w0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public final class k2<T> extends p2<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p2<? super T> f75968a;

    public k2(p2<? super T> p2Var) {
        this.f75968a = p2Var;
    }

    @Override // io.odeeo.internal.w0.p2, java.util.Comparator
    public int compare(T t10, T t11) {
        if (t10 == t11) {
            return 0;
        }
        if (t10 == null) {
            return -1;
        }
        if (t11 == null) {
            return 1;
        }
        return this.f75968a.compare(t10, t11);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k2) {
            return this.f75968a.equals(((k2) obj).f75968a);
        }
        return false;
    }

    public int hashCode() {
        return this.f75968a.hashCode() ^ 957692532;
    }

    @Override // io.odeeo.internal.w0.p2
    public <S extends T> p2<S> nullsFirst() {
        return this;
    }

    @Override // io.odeeo.internal.w0.p2
    public <S extends T> p2<S> nullsLast() {
        return this.f75968a.nullsLast();
    }

    @Override // io.odeeo.internal.w0.p2
    public <S extends T> p2<S> reverse() {
        return this.f75968a.reverse().nullsLast();
    }

    public String toString() {
        return this.f75968a + ".nullsFirst()";
    }
}
