package io.odeeo.internal.w0;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
public final class x<T> extends p2<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator<T> f76228a;

    public x(Comparator<T> comparator) {
        this.f76228a = (Comparator) io.odeeo.internal.v0.u.checkNotNull(comparator);
    }

    @Override // io.odeeo.internal.w0.p2, java.util.Comparator
    public int compare(T t10, T t11) {
        return this.f76228a.compare(t10, t11);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            return this.f76228a.equals(((x) obj).f76228a);
        }
        return false;
    }

    public int hashCode() {
        return this.f76228a.hashCode();
    }

    public String toString() {
        return this.f76228a.toString();
    }
}
