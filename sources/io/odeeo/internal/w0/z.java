package io.odeeo.internal.w0;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
public final class z<T> extends p2<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator<? super T>[] f76247a;

    public z(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.f76247a = new Comparator[]{comparator, comparator2};
    }

    @Override // io.odeeo.internal.w0.p2, java.util.Comparator
    public int compare(T t10, T t11) {
        int i10 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.f76247a;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i10].compare(t10, t11);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z) {
            return Arrays.equals(this.f76247a, ((z) obj).f76247a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f76247a);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f76247a) + ")";
    }

    public z(Iterable<? extends Comparator<? super T>> iterable) {
        this.f76247a = (Comparator[]) v1.a(iterable, new Comparator[0]);
    }
}
