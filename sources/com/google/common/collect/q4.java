package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface q4 extends Collection {

    public interface a {
        boolean equals(Object obj);

        int getCount();

        Object getElement();

        int hashCode();

        String toString();
    }

    int add(Object obj, int i10);

    @Override // java.util.Collection, com.google.common.collect.q4
    boolean add(Object obj);

    @Override // java.util.Collection, com.google.common.collect.q4
    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> collection);

    int count(Object obj);

    Set<Object> elementSet();

    Set<a> entrySet();

    @Override // com.google.common.collect.q4
    boolean equals(Object obj);

    @Override // com.google.common.collect.q4
    int hashCode();

    @Override // java.util.Collection, java.lang.Iterable, com.google.common.collect.q4
    Iterator<Object> iterator();

    int remove(Object obj, int i10);

    @Override // java.util.Collection, com.google.common.collect.q4
    boolean remove(Object obj);

    @Override // java.util.Collection, com.google.common.collect.q4
    boolean removeAll(Collection<?> collection);

    @Override // java.util.Collection, com.google.common.collect.q4
    boolean retainAll(Collection<?> collection);

    int setCount(Object obj, int i10);

    boolean setCount(Object obj, int i10, int i11);

    @Override // java.util.Collection, com.google.common.collect.q4
    int size();

    String toString();
}
