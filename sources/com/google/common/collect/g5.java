package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.q4;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes6.dex */
abstract class g5 {

    static class a extends Multisets.h implements SortedSet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e5 f27328a;

        a(e5 e5Var) {
            this.f27328a = e5Var;
        }

        @Override // java.util.SortedSet
        public Comparator<Object> comparator() {
            return c().comparator();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Multisets.h
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final e5 c() {
            return this.f27328a;
        }

        @Override // java.util.SortedSet
        public Object first() {
            return g5.d(c().firstEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<Object> headSet(Object obj) {
            return c().headMultiset(obj, BoundType.OPEN).elementSet();
        }

        @Override // com.google.common.collect.Multisets.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Object> iterator() {
            return Multisets.e(c().entrySet().iterator());
        }

        @Override // java.util.SortedSet
        public Object last() {
            return g5.d(c().lastEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<Object> subSet(Object obj, Object obj2) {
            return c().subMultiset(obj, BoundType.CLOSED, obj2, BoundType.OPEN).elementSet();
        }

        @Override // java.util.SortedSet
        public SortedSet<Object> tailSet(Object obj) {
            return c().tailMultiset(obj, BoundType.CLOSED).elementSet();
        }
    }

    static class b extends a implements NavigableSet {
        b(e5 e5Var) {
            super(e5Var);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return g5.c(c().tailMultiset(obj, BoundType.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Iterator<Object> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> descendingSet() {
            return new b(c().descendingMultiset());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return g5.c(c().headMultiset(obj, BoundType.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> headSet(Object obj, boolean z10) {
            return new b(c().headMultiset(obj, BoundType.e(z10)));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return g5.c(c().tailMultiset(obj, BoundType.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return g5.c(c().headMultiset(obj, BoundType.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return g5.c(c().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return g5.c(c().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> subSet(Object obj, boolean z10, Object obj2, boolean z11) {
            return new b(c().subMultiset(obj, BoundType.e(z10), obj2, BoundType.e(z11)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> tailSet(Object obj, boolean z10) {
            return new b(c().tailMultiset(obj, BoundType.e(z10)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object c(q4.a aVar) {
        if (aVar == null) {
            return null;
        }
        return aVar.getElement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object d(q4.a aVar) {
        if (aVar != null) {
            return aVar.getElement();
        }
        throw new NoSuchElementException();
    }
}
