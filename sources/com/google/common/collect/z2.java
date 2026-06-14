package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
interface z2 extends m4 {
    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ Map asMap();

    @Override // com.google.common.collect.m4
    /* synthetic */ void clear();

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean containsEntry(Object obj, Object obj2);

    @Override // com.google.common.collect.m4
    /* synthetic */ boolean containsKey(Object obj);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean containsValue(Object obj);

    @Override // com.google.common.collect.m4
    /* synthetic */ Collection entries();

    com.google.common.base.i entryPredicate();

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ Collection get(Object obj);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ boolean isEmpty();

    @Override // com.google.common.collect.m4, com.google.common.collect.b5, com.google.common.collect.h5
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
    /* synthetic */ Collection removeAll(Object obj);

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    /* synthetic */ Collection replaceValues(Object obj, Iterable iterable);

    @Override // com.google.common.collect.m4
    /* synthetic */ int size();

    m4 unfiltered();

    @Override // com.google.common.collect.m4
    /* synthetic */ Collection values();
}
