package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface e4 extends m4 {
    Map<Object, Collection<Object>> asMap();

    @Override // com.google.common.collect.m4
    /* synthetic */ void clear();

    /* synthetic */ boolean containsEntry(Object obj, Object obj2);

    @Override // com.google.common.collect.m4
    /* synthetic */ boolean containsKey(Object obj);

    /* synthetic */ boolean containsValue(Object obj);

    @Override // com.google.common.collect.m4
    /* synthetic */ Collection entries();

    boolean equals(Object obj);

    @Override // 
    List<Object> get(Object obj);

    /* synthetic */ boolean isEmpty();

    @Override // com.google.common.collect.m4, com.google.common.collect.b5, com.google.common.collect.h5
    /* synthetic */ Set keySet();

    /* synthetic */ q4 keys();

    /* synthetic */ boolean put(Object obj, Object obj2);

    /* synthetic */ boolean putAll(m4 m4Var);

    /* synthetic */ boolean putAll(Object obj, Iterable iterable);

    /* synthetic */ boolean remove(Object obj, Object obj2);

    @Override // 
    List<Object> removeAll(Object obj);

    /* bridge */ /* synthetic */ default Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    List<Object> replaceValues(Object obj, Iterable<Object> iterable);

    @Override // com.google.common.collect.m4
    /* synthetic */ int size();

    @Override // com.google.common.collect.m4
    /* synthetic */ Collection values();
}
