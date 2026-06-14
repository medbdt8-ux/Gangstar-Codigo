package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes6.dex */
public interface z4 extends i5 {
    @Override // com.google.common.collect.i5
    /* synthetic */ Set cellSet();

    @Override // com.google.common.collect.i5
    /* synthetic */ void clear();

    @Override // com.google.common.collect.i5
    /* synthetic */ Map column(Object obj);

    @Override // com.google.common.collect.i5
    /* synthetic */ Set columnKeySet();

    @Override // com.google.common.collect.i5
    /* synthetic */ Map columnMap();

    @Override // com.google.common.collect.i5
    /* synthetic */ boolean contains(Object obj, Object obj2);

    @Override // com.google.common.collect.i5
    /* synthetic */ boolean containsColumn(Object obj);

    @Override // com.google.common.collect.i5
    /* synthetic */ boolean containsRow(Object obj);

    @Override // com.google.common.collect.i5
    /* synthetic */ boolean containsValue(Object obj);

    @Override // com.google.common.collect.i5
    /* synthetic */ Object get(Object obj, Object obj2);

    @Override // com.google.common.collect.i5
    /* synthetic */ boolean isEmpty();

    @Override // com.google.common.collect.i5
    /* synthetic */ Object put(Object obj, Object obj2, Object obj3);

    @Override // com.google.common.collect.i5
    /* synthetic */ void putAll(i5 i5Var);

    @Override // com.google.common.collect.i5
    /* synthetic */ Object remove(Object obj, Object obj2);

    @Override // com.google.common.collect.i5
    /* synthetic */ Map row(Object obj);

    @Override // com.google.common.collect.i5
    SortedSet<Object> rowKeySet();

    @Override // com.google.common.collect.i5
    SortedMap<Object, Map<Object, Object>> rowMap();

    @Override // com.google.common.collect.i5
    /* synthetic */ int size();

    @Override // com.google.common.collect.i5
    /* synthetic */ Collection values();
}
