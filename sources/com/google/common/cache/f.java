package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.m3;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f extends m3 implements c {
    protected f() {
    }

    @Override // com.google.common.cache.c
    public ConcurrentMap<Object, Object> asMap() {
        return d().asMap();
    }

    @Override // com.google.common.cache.c
    public void cleanUp() {
        d().cleanUp();
    }

    protected abstract c d();

    @Override // com.google.common.cache.c
    public Object get(Object obj, Callable<Object> callable) throws ExecutionException {
        return d().get(obj, callable);
    }

    @Override // com.google.common.cache.c
    public ImmutableMap<Object, Object> getAllPresent(Iterable<? extends Object> iterable) {
        return d().getAllPresent(iterable);
    }

    @Override // com.google.common.cache.c
    public Object getIfPresent(Object obj) {
        return d().getIfPresent(obj);
    }

    @Override // com.google.common.cache.c
    public void invalidate(Object obj) {
        d().invalidate(obj);
    }

    @Override // com.google.common.cache.c
    public void invalidateAll(Iterable<? extends Object> iterable) {
        d().invalidateAll(iterable);
    }

    @Override // com.google.common.cache.c
    public void put(Object obj, Object obj2) {
        d().put(obj, obj2);
    }

    @Override // com.google.common.cache.c
    public void putAll(Map<Object, Object> map) {
        d().putAll(map);
    }

    @Override // com.google.common.cache.c
    public long size() {
        return d().size();
    }

    @Override // com.google.common.cache.c
    public e stats() {
        return d().stats();
    }

    @Override // com.google.common.cache.c
    public void invalidateAll() {
        d().invalidateAll();
    }
}
