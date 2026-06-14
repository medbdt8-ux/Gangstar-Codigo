package com.google.common.collect;

import com.google.common.collect.i5;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r3 extends m3 implements i5 {
    protected r3() {
    }

    public Set<i5.a> cellSet() {
        return d().cellSet();
    }

    public void clear() {
        d().clear();
    }

    public Map<Object, Object> column(Object obj) {
        return d().column(obj);
    }

    public Set<Object> columnKeySet() {
        return d().columnKeySet();
    }

    public Map<Object, Map<Object, Object>> columnMap() {
        return d().columnMap();
    }

    @Override // com.google.common.collect.i5
    public boolean contains(Object obj, Object obj2) {
        return d().contains(obj, obj2);
    }

    @Override // com.google.common.collect.i5
    public boolean containsColumn(Object obj) {
        return d().containsColumn(obj);
    }

    @Override // com.google.common.collect.i5
    public boolean containsRow(Object obj) {
        return d().containsRow(obj);
    }

    @Override // com.google.common.collect.i5
    public boolean containsValue(Object obj) {
        return d().containsValue(obj);
    }

    protected abstract i5 d();

    @Override // com.google.common.collect.i5
    public boolean equals(Object obj) {
        return obj == this || d().equals(obj);
    }

    @Override // com.google.common.collect.i5
    public Object get(Object obj, Object obj2) {
        return d().get(obj, obj2);
    }

    @Override // com.google.common.collect.i5
    public int hashCode() {
        return d().hashCode();
    }

    @Override // com.google.common.collect.i5
    public boolean isEmpty() {
        return d().isEmpty();
    }

    public Object put(Object obj, Object obj2, Object obj3) {
        return d().put(obj, obj2, obj3);
    }

    public void putAll(i5 i5Var) {
        d().putAll(i5Var);
    }

    public Object remove(Object obj, Object obj2) {
        return d().remove(obj, obj2);
    }

    public Map<Object, Object> row(Object obj) {
        return d().row(obj);
    }

    public Set<Object> rowKeySet() {
        return d().rowKeySet();
    }

    public Map<Object, Map<Object, Object>> rowMap() {
        return d().rowMap();
    }

    @Override // com.google.common.collect.i5
    public int size() {
        return d().size();
    }

    public Collection<Object> values() {
        return d().values();
    }
}
