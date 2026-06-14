package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
final class RegularImmutableSortedSet<E> extends ImmutableSortedSet<E> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final RegularImmutableSortedSet f27075g = new RegularImmutableSortedSet(ImmutableList.of(), Ordering.natural());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient ImmutableList f27076f;

    RegularImmutableSortedSet(ImmutableList immutableList, Comparator comparator) {
        super(comparator);
        this.f27076f = immutableList;
    }

    private int A(Object obj) {
        return Collections.binarySearch(this.f27076f, obj, B());
    }

    Comparator B() {
        return this.f26681c;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int a(Object[] objArr, int i10) {
        return this.f27076f.a(objArr, i10);
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        return this.f27076f;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E ceiling(E e10) {
        int iZ = z(e10, true);
        if (iZ == size()) {
            return null;
        }
        return this.f27076f.get(iZ);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return A(obj) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof q4) {
            collection = ((q4) collection).elementSet();
        }
        if (!SortedIterables.hasSameComparator(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        z5 it = iterator();
        Iterator<?> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = it.next();
        while (true) {
            try {
                int iV = v(next2, next);
                if (iV < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iV == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iV > 0) {
                    break;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object[] d() {
        return this.f27076f.d();
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!SortedIterables.hasSameComparator(this.f26681c, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            z5 it2 = iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                E next2 = it.next();
                if (next2 == null || v(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f27076f.get(0);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E floor(E e10) {
        int iY = y(e10, true) - 1;
        if (iY == -1) {
            return null;
        }
        return this.f27076f.get(iY);
    }

    @Override // com.google.common.collect.ImmutableCollection
    int g() {
        return this.f27076f.g();
    }

    @Override // com.google.common.collect.ImmutableCollection
    int h() {
        return this.f27076f.h();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E higher(E e10) {
        int iZ = z(e10, false);
        if (iZ == size()) {
            return null;
        }
        return this.f27076f.get(iZ);
    }

    int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            int iBinarySearch = Collections.binarySearch(this.f27076f, obj, B());
            if (iBinarySearch >= 0) {
                return iBinarySearch;
            }
            return -1;
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return this.f27076f.isPartialView();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    public E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f27076f.get(size() - 1);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public E lower(E e10) {
        int iY = y(e10, false) - 1;
        if (iY == -1) {
            return null;
        }
        return this.f27076f.get(iY);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet q() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f26681c);
        return isEmpty() ? ImmutableSortedSet.r(comparatorReverseOrder) : new RegularImmutableSortedSet(this.f27076f.reverse(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet s(Object obj, boolean z10) {
        return x(0, y(obj, z10));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f27076f.size();
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet t(Object obj, boolean z10, Object obj2, boolean z11) {
        return u(obj, z10).s(obj2, z11);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet u(Object obj, boolean z10) {
        return x(z(obj, z10), size());
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return super.writeReplace();
    }

    RegularImmutableSortedSet x(int i10, int i11) {
        return (i10 == 0 && i11 == size()) ? this : i10 < i11 ? new RegularImmutableSortedSet(this.f27076f.subList(i10, i11), this.f26681c) : ImmutableSortedSet.r(this.f26681c);
    }

    int y(Object obj, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f27076f, Preconditions.checkNotNull(obj), comparator());
        return iBinarySearch >= 0 ? z10 ? iBinarySearch + 1 : iBinarySearch : ~iBinarySearch;
    }

    int z(Object obj, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f27076f, Preconditions.checkNotNull(obj), comparator());
        return iBinarySearch >= 0 ? z10 ? iBinarySearch : iBinarySearch + 1 : ~iBinarySearch;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    public z5 descendingIterator() {
        return this.f27076f.reverse().iterator();
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.c5
    public z5 iterator() {
        return this.f27076f.iterator();
    }
}
