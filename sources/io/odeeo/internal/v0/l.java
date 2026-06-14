package io.odeeo.internal.v0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public final class l<F, T> extends i<F> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<F, ? extends T> f75476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i<T> f75477b;

    public l(k<F, ? extends T> kVar, i<T> iVar) {
        this.f75476a = (k) u.checkNotNull(kVar);
        this.f75477b = (i) u.checkNotNull(iVar);
    }

    @Override // io.odeeo.internal.v0.i
    public boolean a(F f10, F f11) {
        return this.f75477b.equivalent(this.f75476a.apply(f10), this.f75476a.apply(f11));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f75476a.equals(lVar.f75476a) && this.f75477b.equals(lVar.f75477b);
    }

    public int hashCode() {
        return p.hashCode(this.f75476a, this.f75477b);
    }

    public String toString() {
        return this.f75477b + ".onResultOf(" + this.f75476a + ")";
    }

    @Override // io.odeeo.internal.v0.i
    public int a(F f10) {
        return this.f75477b.hash(this.f75476a.apply(f10));
    }
}
