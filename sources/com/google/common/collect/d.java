package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.q4;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class d extends AbstractCollection implements q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f27315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f27316b;

    class a extends Multisets.h {
        a() {
        }

        @Override // com.google.common.collect.Multisets.h
        q4 c() {
            return d.this;
        }

        @Override // com.google.common.collect.Multisets.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Object> iterator() {
            return d.this.h();
        }
    }

    class b extends Multisets.i {
        b() {
        }

        @Override // com.google.common.collect.Multisets.i
        q4 c() {
            return d.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<q4.a> iterator() {
            return d.this.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return d.this.g();
        }
    }

    d() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public final boolean add(Object obj) {
        add(obj, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<Object> collection) {
        return Multisets.c(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract void clear();

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    public abstract /* synthetic */ int count(Object obj);

    Set createEntrySet() {
        return new b();
    }

    Set d() {
        return new a();
    }

    public Set<Object> elementSet() {
        Set<Object> set = this.f27315a;
        if (set != null) {
            return set;
        }
        Set<Object> setD = d();
        this.f27315a = setD;
        return setD;
    }

    public Set<q4.a> entrySet() {
        Set<q4.a> set = this.f27316b;
        if (set != null) {
            return set;
        }
        Set<q4.a> setCreateEntrySet = createEntrySet();
        this.f27316b = setCreateEntrySet;
        return setCreateEntrySet;
    }

    @Override // java.util.Collection, com.google.common.collect.q4
    public final boolean equals(Object obj) {
        return Multisets.f(this, obj);
    }

    abstract int g();

    abstract Iterator h();

    @Override // java.util.Collection, com.google.common.collect.q4
    public final int hashCode() {
        return entrySet().hashCode();
    }

    abstract Iterator i();

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public final boolean remove(Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public final boolean removeAll(Collection<?> collection) {
        return Multisets.j(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public final boolean retainAll(Collection<?> collection) {
        return Multisets.k(this, collection);
    }

    public int setCount(Object obj, int i10) {
        return Multisets.m(this, obj, i10);
    }

    @Override // java.util.AbstractCollection, com.google.common.collect.q4
    public final String toString() {
        return entrySet().toString();
    }

    public int add(Object obj, int i10) {
        throw new UnsupportedOperationException();
    }

    public int remove(Object obj, int i10) {
        throw new UnsupportedOperationException();
    }

    public boolean setCount(Object obj, int i10, int i11) {
        return Multisets.n(this, obj, i10, i11);
    }
}
