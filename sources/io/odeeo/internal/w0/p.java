package io.odeeo.internal.w0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public final class p<F, T> extends p2<F> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.v0.k<F, ? extends T> f76063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p2<T> f76064b;

    public p(io.odeeo.internal.v0.k<F, ? extends T> kVar, p2<T> p2Var) {
        this.f76063a = (io.odeeo.internal.v0.k) io.odeeo.internal.v0.u.checkNotNull(kVar);
        this.f76064b = (p2) io.odeeo.internal.v0.u.checkNotNull(p2Var);
    }

    @Override // io.odeeo.internal.w0.p2, java.util.Comparator
    public int compare(F f10, F f11) {
        return this.f76064b.compare(this.f76063a.apply(f10), this.f76063a.apply(f11));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f76063a.equals(pVar.f76063a) && this.f76064b.equals(pVar.f76064b);
    }

    public int hashCode() {
        return io.odeeo.internal.v0.p.hashCode(this.f76063a, this.f76064b);
    }

    public String toString() {
        return this.f76064b + ".onResultOf(" + this.f76063a + ")";
    }
}
