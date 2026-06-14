package com.google.common.collect;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p3 extends h3 implements SortedMap {
    protected p3() {
    }

    static int e(Comparator comparator, Object obj, Object obj2) {
        return comparator == null ? ((Comparable) obj).compareTo(obj2) : comparator.compare(obj, obj2);
    }

    @Override // java.util.SortedMap
    public Comparator<Object> comparator() {
        return d().comparator();
    }

    protected abstract SortedMap d();

    @Override // java.util.SortedMap
    public Object firstKey() {
        return d().firstKey();
    }

    public SortedMap<Object, Object> headMap(Object obj) {
        return d().headMap(obj);
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        return d().lastKey();
    }

    @Override // com.google.common.collect.h3
    protected boolean standardContainsKey(Object obj) {
        try {
            return e(comparator(), tailMap(obj).firstKey(), obj) == 0;
        } catch (ClassCastException | NullPointerException | NoSuchElementException unused) {
            return false;
        }
    }

    public SortedMap<Object, Object> subMap(Object obj, Object obj2) {
        return d().subMap(obj, obj2);
    }

    public SortedMap<Object, Object> tailMap(Object obj) {
        return d().tailMap(obj);
    }
}
