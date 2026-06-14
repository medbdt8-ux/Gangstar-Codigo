package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j3 extends m3 implements m4 {
    protected j3() {
    }

    public Map<Object, Collection<Object>> asMap() {
        return delegate().asMap();
    }

    public void clear() {
        delegate().clear();
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean containsEntry(Object obj, Object obj2) {
        return delegate().containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.m4
    public boolean containsKey(Object obj) {
        return delegate().containsKey(obj);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.m3
    protected abstract m4 delegate();

    public Collection<Map.Entry<Object, Object>> entries() {
        return delegate().entries();
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    public Collection<Object> get(Object obj) {
        return delegate().get(obj);
    }

    @Override // com.google.common.collect.m4
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.e4
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Set<Object> keySet() {
        return delegate().keySet();
    }

    public q4 keys() {
        return delegate().keys();
    }

    public boolean put(Object obj, Object obj2) {
        return delegate().put(obj, obj2);
    }

    public boolean putAll(Object obj, Iterable<Object> iterable) {
        return delegate().putAll(obj, iterable);
    }

    public boolean remove(Object obj, Object obj2) {
        return delegate().remove(obj, obj2);
    }

    public Collection<Object> removeAll(Object obj) {
        return delegate().removeAll(obj);
    }

    public Collection<Object> replaceValues(Object obj, Iterable<Object> iterable) {
        return delegate().replaceValues(obj, iterable);
    }

    @Override // com.google.common.collect.m4
    public int size() {
        return delegate().size();
    }

    public Collection<Object> values() {
        return delegate().values();
    }

    public boolean putAll(m4 m4Var) {
        return delegate().putAll(m4Var);
    }
}
