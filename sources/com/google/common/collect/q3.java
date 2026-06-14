package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q3 extends o3 implements SortedSet {
    protected q3() {
    }

    @Override // java.util.SortedSet
    public Comparator<Object> comparator() {
        return l().comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return l().first();
    }

    public SortedSet<Object> headSet(Object obj) {
        return l().headSet(obj);
    }

    protected abstract SortedSet l();

    @Override // java.util.SortedSet
    public Object last() {
        return l().last();
    }

    public SortedSet<Object> subSet(Object obj, Object obj2) {
        return l().subSet(obj, obj2);
    }

    public SortedSet<Object> tailSet(Object obj) {
        return l().tailSet(obj);
    }
}
