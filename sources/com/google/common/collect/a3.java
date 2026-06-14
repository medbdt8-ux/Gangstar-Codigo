package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class a3 extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z2 f27302a;

    a3(z2 z2Var) {
        this.f27302a = (z2) Preconditions.checkNotNull(z2Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f27302a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f27302a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<Object> iterator() {
        return Maps.R(this.f27302a.entries().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        com.google.common.base.i iVarEntryPredicate = this.f27302a.entryPredicate();
        Iterator<Map.Entry<Object, Object>> it = this.f27302a.unfiltered().entries().iterator();
        while (it.hasNext()) {
            Map.Entry<Object, Object> next = it.next();
            if (iVarEntryPredicate.apply(next) && Objects.equal(next.getValue(), obj)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return Iterables.removeIf(this.f27302a.unfiltered().entries(), Predicates.and(this.f27302a.entryPredicate(), Maps.T(Predicates.in(collection))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return Iterables.removeIf(this.f27302a.unfiltered().entries(), Predicates.and(this.f27302a.entryPredicate(), Maps.T(Predicates.not(Predicates.in(collection)))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f27302a.size();
    }
}
