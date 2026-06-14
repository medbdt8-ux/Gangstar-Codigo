package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface i5 {

    public interface a {
        boolean equals(Object obj);

        Object getColumnKey();

        Object getRowKey();

        Object getValue();

        int hashCode();
    }

    Set<a> cellSet();

    void clear();

    Map<Object, Object> column(Object obj);

    Set<Object> columnKeySet();

    Map<Object, Map<Object, Object>> columnMap();

    boolean contains(Object obj, Object obj2);

    boolean containsColumn(Object obj);

    boolean containsRow(Object obj);

    boolean containsValue(Object obj);

    boolean equals(Object obj);

    Object get(Object obj, Object obj2);

    int hashCode();

    boolean isEmpty();

    Object put(Object obj, Object obj2, Object obj3);

    void putAll(i5 i5Var);

    Object remove(Object obj, Object obj2);

    Map<Object, Object> row(Object obj);

    Set<Object> rowKeySet();

    Map<Object, Map<Object, Object>> rowMap();

    int size();

    Collection<Object> values();
}
