package io.odeeo.internal.w0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class m0<K, V> extends AbstractCollection<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0<K, V> f75973a;

    public m0(l0<K, V> l0Var) {
        this.f75973a = (l0) io.odeeo.internal.v0.u.checkNotNull(l0Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f75973a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f75973a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<V> iterator() {
        return d2.c(this.f75973a.entries().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        io.odeeo.internal.v0.v<? super Map.Entry<K, V>> vVarEntryPredicate = this.f75973a.entryPredicate();
        Iterator<Map.Entry<K, V>> it = this.f75973a.unfiltered().entries().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (vVarEntryPredicate.apply(next) && io.odeeo.internal.v0.p.equal(next.getValue(), obj)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return v1.removeIf(this.f75973a.unfiltered().entries(), io.odeeo.internal.v0.w.and(this.f75973a.entryPredicate(), d2.b(io.odeeo.internal.v0.w.in(collection))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return v1.removeIf(this.f75973a.unfiltered().entries(), io.odeeo.internal.v0.w.and(this.f75973a.entryPredicate(), d2.b(io.odeeo.internal.v0.w.not(io.odeeo.internal.v0.w.in(collection)))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f75973a.size();
    }
}
