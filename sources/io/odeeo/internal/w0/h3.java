package io.odeeo.internal.w0;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes10.dex */
public final class h3 {
    public static <E> Comparator<? super E> comparator(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        return comparator == null ? p2.natural() : comparator;
    }

    public static boolean hasSameComparator(Comparator<?> comparator, Iterable<?> iterable) {
        Comparator comparator2;
        io.odeeo.internal.v0.u.checkNotNull(comparator);
        io.odeeo.internal.v0.u.checkNotNull(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = comparator((SortedSet) iterable);
        } else {
            if (!(iterable instanceof g3)) {
                return false;
            }
            comparator2 = ((g3) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
