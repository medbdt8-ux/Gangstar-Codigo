package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes6.dex */
public interface h5 extends b5 {
    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    Map<Object, Collection<Object>> asMap();

    @Override // com.google.common.collect.b5, com.google.common.collect.m4
    /* synthetic */ void clear();

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean containsEntry(Object obj, Object obj2);

    @Override // com.google.common.collect.b5, com.google.common.collect.m4
    /* synthetic */ boolean containsKey(Object obj);

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean containsValue(Object obj);

    @Override // com.google.common.collect.b5, com.google.common.collect.m4
    /* bridge */ /* synthetic */ default Collection entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.b5, com.google.common.collect.m4
    /* synthetic */ Set entries();

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    SortedSet<Object> get(Object obj);

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean isEmpty();

    /* synthetic */ Set keySet();

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ q4 keys();

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean put(Object obj, Object obj2);

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean putAll(m4 m4Var);

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean putAll(Object obj, Iterable iterable);

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean remove(Object obj, Object obj2);

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    SortedSet<Object> removeAll(Object obj);

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    /* bridge */ /* synthetic */ default Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    SortedSet<Object> replaceValues(Object obj, Iterable<Object> iterable);

    @Override // com.google.common.collect.b5, com.google.common.collect.m4
    /* synthetic */ int size();

    Comparator<Object> valueComparator();

    @Override // com.google.common.collect.b5, com.google.common.collect.m4
    /* synthetic */ Collection values();

    @Override // com.google.common.collect.b5, com.google.common.collect.m4, com.google.common.collect.e4
    /* bridge */ /* synthetic */ default Set replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }
}
