package io.odeeo.internal.w0;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes10.dex */
public interface l3<K, V> extends d3<K, V> {
    @Override // io.odeeo.internal.w0.d3, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    Map<K, Collection<V>> asMap();

    @Override // io.odeeo.internal.w0.d3, io.odeeo.internal.w0.e2
    /* synthetic */ Set entries();

    @Override // io.odeeo.internal.w0.d3, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    /* synthetic */ Set get(Object obj);

    @Override // io.odeeo.internal.w0.d3, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    SortedSet<V> get(K k10);

    @Override // io.odeeo.internal.w0.d3, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    /* synthetic */ Set removeAll(Object obj);

    @Override // io.odeeo.internal.w0.d3, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    SortedSet<V> removeAll(Object obj);

    @Override // io.odeeo.internal.w0.d3, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    /* synthetic */ Set replaceValues(Object obj, Iterable iterable);

    @Override // io.odeeo.internal.w0.d3, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    SortedSet<V> replaceValues(K k10, Iterable<? extends V> iterable);

    Comparator<? super V> valueComparator();
}
