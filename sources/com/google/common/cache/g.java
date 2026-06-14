package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes6.dex */
public interface g extends c, com.google.common.base.d {
    @Override // com.google.common.base.d
    @Deprecated
    Object apply(Object obj);

    @Override // com.google.common.cache.c
    ConcurrentMap<Object, Object> asMap();

    @Override // com.google.common.cache.c
    /* synthetic */ void cleanUp();

    Object get(Object obj) throws ExecutionException;

    @Override // com.google.common.cache.c
    /* synthetic */ Object get(Object obj, Callable callable) throws ExecutionException;

    ImmutableMap<Object, Object> getAll(Iterable<Object> iterable) throws ExecutionException;

    @Override // com.google.common.cache.c
    /* synthetic */ ImmutableMap getAllPresent(Iterable iterable);

    @Override // com.google.common.cache.c
    /* synthetic */ Object getIfPresent(Object obj);

    Object getUnchecked(Object obj);

    @Override // com.google.common.cache.c
    /* synthetic */ void invalidate(Object obj);

    @Override // com.google.common.cache.c
    /* synthetic */ void invalidateAll();

    @Override // com.google.common.cache.c
    /* synthetic */ void invalidateAll(Iterable iterable);

    @Override // com.google.common.cache.c
    /* synthetic */ void put(Object obj, Object obj2);

    @Override // com.google.common.cache.c
    /* synthetic */ void putAll(Map map);

    void refresh(Object obj);

    @Override // com.google.common.cache.c
    /* synthetic */ long size();

    @Override // com.google.common.cache.c
    /* synthetic */ e stats();
}
