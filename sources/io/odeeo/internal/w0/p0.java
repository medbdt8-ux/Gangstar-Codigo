package io.odeeo.internal.w0;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class p0<E> extends x0 implements Collection<E> {
    @Override // io.odeeo.internal.w0.x0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract Collection<E> delegate();

    public <T> T[] a(T[] tArr) {
        return (T[]) m2.a((Collection<?>) this, (Object[]) tArr);
    }

    public boolean add(E e10) {
        return delegate().add(e10);
    }

    public boolean addAll(Collection<? extends E> collection) {
        return delegate().addAll(collection);
    }

    public Object[] b() {
        return toArray(new Object[size()]);
    }

    public void clear() {
        delegate().clear();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return delegate().contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return delegate().containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Iterator<E> iterator() {
        return delegate().iterator();
    }

    public boolean remove(Object obj) {
        return delegate().remove(obj);
    }

    public boolean removeAll(Collection<?> collection) {
        return delegate().removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        return delegate().retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return delegate().size();
    }

    public Object[] toArray() {
        return delegate().toArray();
    }

    public <T> T[] toArray(T[] tArr) {
        return (T[]) delegate().toArray(tArr);
    }
}
