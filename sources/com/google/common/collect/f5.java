package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes6.dex */
interface f5 extends q4 {
    @Override // com.google.common.collect.q4
    /* synthetic */ int add(Object obj, int i10);

    @Override // com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean add(Object obj);

    @Override // com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean contains(Object obj);

    @Override // com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean containsAll(Collection collection);

    @Override // com.google.common.collect.q4
    /* synthetic */ int count(Object obj);

    @Override // com.google.common.collect.q4
    SortedSet<Object> elementSet();

    @Override // com.google.common.collect.q4
    /* synthetic */ Set entrySet();

    @Override // com.google.common.collect.q4, java.util.Collection, java.lang.Iterable
    /* synthetic */ Iterator iterator();

    @Override // com.google.common.collect.q4
    /* synthetic */ int remove(Object obj, int i10);

    @Override // com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean remove(Object obj);

    @Override // com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean removeAll(Collection collection);

    @Override // com.google.common.collect.q4, java.util.Collection
    /* synthetic */ boolean retainAll(Collection collection);

    @Override // com.google.common.collect.q4
    /* synthetic */ int setCount(Object obj, int i10);

    @Override // com.google.common.collect.q4
    /* synthetic */ boolean setCount(Object obj, int i10, int i11);

    @Override // com.google.common.collect.q4, java.util.Collection
    /* synthetic */ int size();
}
