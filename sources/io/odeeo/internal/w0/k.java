package io.odeeo.internal.w0;

import io.odeeo.internal.w0.d;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes10.dex */
public abstract class k<K, V> extends j<K, V> implements l3<K, V> {
    private static final long serialVersionUID = 430848587173315748L;

    public k(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // io.odeeo.internal.w0.j, io.odeeo.internal.w0.d
    public Collection<V> a(K k10, Collection<V> collection) {
        return collection instanceof NavigableSet ? new d.m(k10, (NavigableSet) collection, null) : new d.o(k10, (SortedSet) collection, null);
    }

    @Override // io.odeeo.internal.w0.j, io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public Map<K, Collection<V>> asMap() {
        return super.asMap();
    }

    @Override // io.odeeo.internal.w0.j, io.odeeo.internal.w0.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public <E> SortedSet<E> c(Collection<E> collection) {
        return collection instanceof NavigableSet ? e3.unmodifiableNavigableSet((NavigableSet) collection) : Collections.unmodifiableSortedSet((SortedSet) collection);
    }

    @Override // io.odeeo.internal.w0.j
    /* JADX INFO: renamed from: o */
    public abstract SortedSet<V> i();

    @Override // io.odeeo.internal.w0.j
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public SortedSet<V> l() {
        return (SortedSet<V>) c(i());
    }

    public abstract /* synthetic */ Comparator valueComparator();

    @Override // io.odeeo.internal.w0.d, io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2
    public Collection<V> values() {
        return super.values();
    }

    @Override // io.odeeo.internal.w0.j, io.odeeo.internal.w0.d, io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public SortedSet<V> get(K k10) {
        return (SortedSet) super.get((Object) k10);
    }

    @Override // io.odeeo.internal.w0.j, io.odeeo.internal.w0.d, io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public SortedSet<V> removeAll(Object obj) {
        return (SortedSet) super.removeAll(obj);
    }

    @Override // io.odeeo.internal.w0.j, io.odeeo.internal.w0.d, io.odeeo.internal.w0.g, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    public SortedSet<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        return (SortedSet) super.replaceValues((Object) k10, (Iterable) iterable);
    }
}
