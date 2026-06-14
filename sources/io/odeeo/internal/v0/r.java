package io.odeeo.internal.v0;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public final class r<T> extends i<Iterable<T>> implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<? super T> f75499a;

    public r(i<? super T> iVar) {
        this.f75499a = (i) u.checkNotNull(iVar);
    }

    public boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f75499a.equals(((r) obj).f75499a);
        }
        return false;
    }

    public int hashCode() {
        return this.f75499a.hashCode() ^ 1185147655;
    }

    public String toString() {
        return this.f75499a + ".pairwise()";
    }

    @Override // io.odeeo.internal.v0.i
    public boolean a(Iterable<T> iterable, Iterable<T> iterable2) {
        Iterator<T> it = iterable.iterator();
        Iterator<T> it2 = iterable2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            if (!this.f75499a.equivalent(it.next(), it2.next())) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    @Override // io.odeeo.internal.v0.i
    public int a(Iterable<T> iterable) {
        Iterator<T> it = iterable.iterator();
        int iHash = 78721;
        while (it.hasNext()) {
            iHash = (iHash * 24943) + this.f75499a.hash(it.next());
        }
        return iHash;
    }
}
