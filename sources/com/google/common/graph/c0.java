package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.z5;
import java.util.AbstractSet;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class c0 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f27519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f27520b;

    c0(Map map, Object obj) {
        this.f27519a = (Map) Preconditions.checkNotNull(map);
        this.f27520b = Preconditions.checkNotNull(obj);
    }

    private Object c() {
        return this.f27519a.get(this.f27520b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object objC = c();
        return objC != null && objC.equals(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return c() == null ? 0 : 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public z5 iterator() {
        Object objC = c();
        return objC == null ? ImmutableSet.of().iterator() : Iterators.singletonIterator(objC);
    }
}
