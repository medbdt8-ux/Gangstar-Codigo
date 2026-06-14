package io.odeeo.internal.w0;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class z2<E> extends s1<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final z2<Comparable> f76267f = new z2<>(h1.of(), p2.natural());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient h1<E> f76268e;

    public z2(h1<E> h1Var, Comparator<? super E> comparator) {
        super(comparator);
        this.f76268e = h1Var;
    }

    @Override // io.odeeo.internal.w0.d1
    public Object[] a() {
        return this.f76268e.a();
    }

    @Override // io.odeeo.internal.w0.q1, io.odeeo.internal.w0.d1
    public h1<E> asList() {
        return this.f76268e;
    }

    @Override // io.odeeo.internal.w0.d1
    public int b() {
        return this.f76268e.b();
    }

    @Override // io.odeeo.internal.w0.d1
    public int c() {
        return this.f76268e.c();
    }

    @Override // io.odeeo.internal.w0.s1, java.util.NavigableSet
    public E ceiling(E e10) {
        int iD = d(e10, true);
        if (iD == size()) {
            return null;
        }
        return this.f76268e.get(iD);
    }

    @Override // io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return a(obj) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof h2) {
            collection = ((h2) collection).elementSet();
        }
        if (!h3.hasSameComparator(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        q3<E> it = iterator();
        Iterator<?> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        E next2 = it.next();
        while (true) {
            try {
                int iA = a(next2, next);
                if (iA < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iA == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iA > 0) {
                    break;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public int d(E e10, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f76268e, io.odeeo.internal.v0.u.checkNotNull(e10), comparator());
        return iBinarySearch >= 0 ? z10 ? iBinarySearch : iBinarySearch + 1 : ~iBinarySearch;
    }

    @Override // io.odeeo.internal.w0.q1, java.util.Collection, java.util.Set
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
        if (!h3.hasSameComparator(this.f76096c, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            q3<E> it2 = iterator();
            while (it2.hasNext()) {
                E next = it2.next();
                E next2 = it.next();
                if (next2 == null || a(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // io.odeeo.internal.w0.s1
    public s1<E> f() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f76096c);
        return isEmpty() ? s1.a(comparatorReverseOrder) : new z2(this.f76268e.reverse(), comparatorReverseOrder);
    }

    @Override // io.odeeo.internal.w0.s1, java.util.SortedSet
    public E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f76268e.get(0);
    }

    @Override // io.odeeo.internal.w0.s1, java.util.NavigableSet
    public E floor(E e10) {
        int iC = c((Object) e10, true) - 1;
        if (iC == -1) {
            return null;
        }
        return this.f76268e.get(iC);
    }

    public Comparator<Object> g() {
        return this.f76096c;
    }

    @Override // io.odeeo.internal.w0.s1, java.util.NavigableSet
    public E higher(E e10) {
        int iD = d(e10, false);
        if (iD == size()) {
            return null;
        }
        return this.f76268e.get(iD);
    }

    @Override // io.odeeo.internal.w0.d1
    public boolean isPartialView() {
        return this.f76268e.isPartialView();
    }

    @Override // io.odeeo.internal.w0.s1, java.util.SortedSet
    public E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f76268e.get(size() - 1);
    }

    @Override // io.odeeo.internal.w0.s1, java.util.NavigableSet
    public E lower(E e10) {
        int iC = c((Object) e10, false) - 1;
        if (iC == -1) {
            return null;
        }
        return this.f76268e.get(iC);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f76268e.size();
    }

    public final int a(Object obj) throws ClassCastException {
        return Collections.binarySearch(this.f76268e, obj, g());
    }

    @Override // io.odeeo.internal.w0.s1
    public s1<E> b(E e10, boolean z10) {
        return c(d(e10, z10), size());
    }

    public int c(E e10, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f76268e, io.odeeo.internal.v0.u.checkNotNull(e10), comparator());
        return iBinarySearch >= 0 ? z10 ? iBinarySearch + 1 : iBinarySearch : ~iBinarySearch;
    }

    @Override // io.odeeo.internal.w0.s1, java.util.NavigableSet
    public q3<E> descendingIterator() {
        return this.f76268e.reverse().iterator();
    }

    @Override // io.odeeo.internal.w0.s1, io.odeeo.internal.w0.q1, io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public q3<E> iterator() {
        return this.f76268e.iterator();
    }

    @Override // io.odeeo.internal.w0.d1
    public int a(Object[] objArr, int i10) {
        return this.f76268e.a(objArr, i10);
    }

    public z2<E> c(int i10, int i11) {
        if (i10 == 0 && i11 == size()) {
            return this;
        }
        if (i10 < i11) {
            return new z2<>(this.f76268e.subList(i10, i11), this.f76096c);
        }
        return s1.a(this.f76096c);
    }

    @Override // io.odeeo.internal.w0.s1
    public s1<E> a(E e10, boolean z10) {
        return c(0, c(e10, z10));
    }

    @Override // io.odeeo.internal.w0.s1
    public s1<E> a(E e10, boolean z10, E e11, boolean z11) {
        return b(e10, z10).a(e11, z11);
    }
}
