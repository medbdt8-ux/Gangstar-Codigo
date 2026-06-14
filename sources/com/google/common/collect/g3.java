package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g3 extends d3 implements List {
    protected g3() {
    }

    @Override // java.util.List
    public void add(int i10, Object obj) {
        j().add(i10, obj);
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection<Object> collection) {
        return j().addAll(i10, collection);
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return obj == this || j().equals(obj);
    }

    @Override // java.util.List
    public Object get(int i10) {
        return j().get(i10);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return j().hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return j().indexOf(obj);
    }

    protected abstract List j();

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return j().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator() {
        return j().listIterator();
    }

    @Override // java.util.List
    public Object remove(int i10) {
        return j().remove(i10);
    }

    @Override // java.util.List
    public Object set(int i10, Object obj) {
        return j().set(i10, obj);
    }

    @Override // java.util.List
    public List<Object> subList(int i10, int i11) {
        return j().subList(i10, i11);
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator(int i10) {
        return j().listIterator(i10);
    }
}
