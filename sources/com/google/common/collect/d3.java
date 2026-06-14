package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d3 extends m3 implements Collection {
    protected d3() {
    }

    public boolean add(Object obj) {
        return d().add(obj);
    }

    public boolean addAll(Collection<Object> collection) {
        return d().addAll(collection);
    }

    public void clear() {
        d().clear();
    }

    public boolean contains(Object obj) {
        return d().contains(obj);
    }

    public boolean containsAll(Collection<?> collection) {
        return d().containsAll(collection);
    }

    protected abstract Collection d();

    protected boolean e(Collection collection) {
        return Iterators.addAll(this, collection.iterator());
    }

    protected boolean f(Collection collection) {
        return Collections2.b(this, collection);
    }

    protected boolean g(Collection collection) {
        return Iterators.retainAll(iterator(), collection);
    }

    protected Object[] h() {
        return toArray(new Object[size()]);
    }

    protected Object[] i(Object[] objArr) {
        return ObjectArrays.f(this, objArr);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return d().isEmpty();
    }

    public Iterator<Object> iterator() {
        return d().iterator();
    }

    public boolean remove(Object obj) {
        return d().remove(obj);
    }

    public boolean removeAll(Collection<?> collection) {
        return d().removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        return d().retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return d().size();
    }

    protected String standardToString() {
        return Collections2.h(this);
    }

    public Object[] toArray() {
        return d().toArray();
    }

    public <T> T[] toArray(T[] tArr) {
        return (T[]) d().toArray(tArr);
    }
}
