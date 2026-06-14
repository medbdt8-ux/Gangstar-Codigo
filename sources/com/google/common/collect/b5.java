package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface b5 extends m4 {
    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    Map<Object, Collection<Object>> asMap();

    @Override // com.google.common.collect.m4
    /* synthetic */ void clear();

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean containsEntry(Object obj, Object obj2);

    @Override // com.google.common.collect.m4
    /* synthetic */ boolean containsKey(Object obj);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean containsValue(Object obj);

    @Override // com.google.common.collect.m4
    Set<Map.Entry<Object, Object>> entries();

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    boolean equals(Object obj);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    Set<Object> get(Object obj);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean isEmpty();

    /* synthetic */ Set keySet();

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ q4 keys();

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean put(Object obj, Object obj2);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean putAll(m4 m4Var);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean putAll(Object obj, Iterable iterable);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean remove(Object obj, Object obj2);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    Set<Object> removeAll(Object obj);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* bridge */ /* synthetic */ default Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    Set<Object> replaceValues(Object obj, Iterable<Object> iterable);

    @Override // com.google.common.collect.m4
    /* synthetic */ int size();

    @Override // com.google.common.collect.m4
    /* synthetic */ Collection values();
}
