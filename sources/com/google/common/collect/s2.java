package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.g5;
import com.google.common.collect.q4;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class s2 extends k3 implements e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Comparator f27375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient NavigableSet f27376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Set f27377c;

    class a extends Multisets.i {
        a() {
        }

        @Override // com.google.common.collect.Multisets.i
        q4 c() {
            return s2.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<q4.a> iterator() {
            return s2.this.l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return s2.this.m().entrySet().size();
        }
    }

    s2() {
    }

    @Override // com.google.common.collect.e5, com.google.common.collect.c5
    public Comparator<Object> comparator() {
        Comparator<Object> comparator = this.f27375a;
        if (comparator != null) {
            return comparator;
        }
        Ordering orderingReverse = Ordering.from(m().comparator()).reverse();
        this.f27375a = orderingReverse;
        return orderingReverse;
    }

    @Override // com.google.common.collect.e5
    public e5 descendingMultiset() {
        return m();
    }

    @Override // com.google.common.collect.k3, com.google.common.collect.q4
    public Set<q4.a> entrySet() {
        Set<q4.a> set = this.f27377c;
        if (set != null) {
            return set;
        }
        Set<q4.a> setK = k();
        this.f27377c = setK;
        return setK;
    }

    @Override // com.google.common.collect.e5
    public q4.a firstEntry() {
        return m().lastEntry();
    }

    @Override // com.google.common.collect.e5
    public e5 headMultiset(Object obj, BoundType boundType) {
        return m().tailMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.d3, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Object> iterator() {
        return Multisets.h(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m3
    /* JADX INFO: renamed from: j */
    public q4 d() {
        return m();
    }

    Set k() {
        return new a();
    }

    abstract Iterator l();

    @Override // com.google.common.collect.e5
    public q4.a lastEntry() {
        return m().firstEntry();
    }

    abstract e5 m();

    @Override // com.google.common.collect.e5
    public q4.a pollFirstEntry() {
        return m().pollLastEntry();
    }

    @Override // com.google.common.collect.e5
    public q4.a pollLastEntry() {
        return m().pollFirstEntry();
    }

    @Override // com.google.common.collect.e5
    public e5 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return m().subMultiset(obj2, boundType2, obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.e5
    public e5 tailMultiset(Object obj, BoundType boundType) {
        return m().headMultiset(obj, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return h();
    }

    @Override // com.google.common.collect.m3
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) i(tArr);
    }

    @Override // com.google.common.collect.k3, com.google.common.collect.q4
    public NavigableSet<Object> elementSet() {
        NavigableSet<Object> navigableSet = this.f27376b;
        if (navigableSet != null) {
            return navigableSet;
        }
        g5.b bVar = new g5.b(this);
        this.f27376b = bVar;
        return bVar;
    }
}
