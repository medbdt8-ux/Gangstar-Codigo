package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l3 extends q3 implements NavigableSet {
    protected l3() {
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object obj) {
        return m().ceiling(obj);
    }

    @Override // java.util.NavigableSet
    public Iterator<Object> descendingIterator() {
        return m().descendingIterator();
    }

    public NavigableSet<Object> descendingSet() {
        return m().descendingSet();
    }

    @Override // java.util.NavigableSet
    public Object floor(Object obj) {
        return m().floor(obj);
    }

    public NavigableSet<Object> headSet(Object obj, boolean z10) {
        return m().headSet(obj, z10);
    }

    @Override // java.util.NavigableSet
    public Object higher(Object obj) {
        return m().higher(obj);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object obj) {
        return m().lower(obj);
    }

    protected abstract NavigableSet m();

    @Override // java.util.NavigableSet
    public Object pollFirst() {
        return m().pollFirst();
    }

    @Override // java.util.NavigableSet
    public Object pollLast() {
        return m().pollLast();
    }

    public NavigableSet<Object> subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        return m().subSet(obj, z10, obj2, z11);
    }

    public NavigableSet<Object> tailSet(Object obj, boolean z10) {
        return m().tailSet(obj, z10);
    }
}
