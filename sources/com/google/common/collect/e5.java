package com.google.common.collect;

import com.google.common.collect.q4;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface e5 extends f5, c5 {
    @Override // com.google.common.collect.f5, com.google.common.collect.q4
    /* synthetic */ int add(Object obj, int i10);

    @Override // com.google.common.collect.f5, com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean add(Object obj);

    Comparator<Object> comparator();

    @Override // com.google.common.collect.f5, com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean contains(Object obj);

    @Override // com.google.common.collect.f5, com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean containsAll(Collection collection);

    @Override // com.google.common.collect.f5, com.google.common.collect.q4
    /* synthetic */ int count(Object obj);

    e5 descendingMultiset();

    @Override // com.google.common.collect.f5, com.google.common.collect.q4
    NavigableSet<Object> elementSet();

    @Override // com.google.common.collect.f5, com.google.common.collect.q4
    Set<q4.a> entrySet();

    q4.a firstEntry();

    e5 headMultiset(Object obj, BoundType boundType);

    @Override // com.google.common.collect.f5, com.google.common.collect.q4, java.util.Collection, java.lang.Iterable
    Iterator<Object> iterator();

    q4.a lastEntry();

    q4.a pollFirstEntry();

    q4.a pollLastEntry();

    @Override // com.google.common.collect.f5, com.google.common.collect.q4
    /* synthetic */ int remove(Object obj, int i10);

    @Override // com.google.common.collect.f5, com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean remove(Object obj);

    @Override // com.google.common.collect.f5, com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean removeAll(Collection collection);

    @Override // com.google.common.collect.f5, com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean retainAll(Collection collection);

    @Override // com.google.common.collect.f5, com.google.common.collect.q4
    /* synthetic */ int setCount(Object obj, int i10);

    @Override // com.google.common.collect.f5, com.google.common.collect.q4
    /* synthetic */ boolean setCount(Object obj, int i10, int i11);

    @Override // com.google.common.collect.f5, com.google.common.collect.q4, java.util.Collection
    /* synthetic */ int size();

    e5 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2);

    e5 tailMultiset(Object obj, BoundType boundType);
}
