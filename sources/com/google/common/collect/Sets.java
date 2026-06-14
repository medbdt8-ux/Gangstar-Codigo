package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.math.IntMath;
import com.tapjoy.TJAdUnitConstants;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class Sets {

    private static final class CartesianSet extends d3 implements Set {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final transient ImmutableList f27078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final transient CartesianList f27079b;

        private CartesianSet(ImmutableList immutableList, CartesianList cartesianList) {
            this.f27078a = immutableList;
            this.f27079b = cartesianList;
        }

        static Set j(List list) {
            ImmutableList.a aVar = new ImmutableList.a(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf((Collection) it.next());
                if (immutableSetCopyOf.isEmpty()) {
                    return ImmutableSet.of();
                }
                aVar.add((Object) immutableSetCopyOf);
            }
            final ImmutableList<Object> immutableListBuild = aVar.build();
            return new CartesianSet(immutableListBuild, new CartesianList(new ImmutableList<List<Object>>() { // from class: com.google.common.collect.Sets.CartesianSet.1
                @Override // com.google.common.collect.ImmutableCollection
                boolean isPartialView() {
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return immutableListBuild.size();
                }

                @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
                Object writeReplace() {
                    return super.writeReplace();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.List
                public List<Object> get(int i10) {
                    return ((ImmutableSet) immutableListBuild.get(i10)).asList();
                }
            }));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (list.size() != this.f27078a.size()) {
                return false;
            }
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (!((ImmutableSet) this.f27078a.get(i10)).contains(it.next())) {
                    return false;
                }
                i10++;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        public Collection d() {
            return this.f27079b;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            if (obj instanceof CartesianSet) {
                return this.f27078a.equals(((CartesianSet) obj).f27078a);
            }
            if (!(obj instanceof Set)) {
                return false;
            }
            Set set = (Set) obj;
            return size() == set.size() && containsAll(set);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int i10 = 1;
            int size = size() - 1;
            for (int i11 = 0; i11 < this.f27078a.size(); i11++) {
                size = ~(~(size * 31));
            }
            z5 it = this.f27078a.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                i10 = ~(~((i10 * 31) + ((size() / set.size()) * set.hashCode())));
            }
            return ~(~(i10 + size));
        }
    }

    static final class UnmodifiableNavigableSet<E> extends q3 implements NavigableSet<E>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient UnmodifiableNavigableSet f27080a;
        private final NavigableSet<E> delegate;
        private final SortedSet<E> unmodifiableDelegate;

        UnmodifiableNavigableSet(NavigableSet navigableSet) {
            this.delegate = (NavigableSet) Preconditions.checkNotNull(navigableSet);
            this.unmodifiableDelegate = Collections.unmodifiableSortedSet(navigableSet);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e10) {
            return this.delegate.ceiling(e10);
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return Iterators.unmodifiableIterator(this.delegate.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            UnmodifiableNavigableSet unmodifiableNavigableSet = this.f27080a;
            if (unmodifiableNavigableSet != null) {
                return unmodifiableNavigableSet;
            }
            UnmodifiableNavigableSet unmodifiableNavigableSet2 = new UnmodifiableNavigableSet(this.delegate.descendingSet());
            this.f27080a = unmodifiableNavigableSet2;
            unmodifiableNavigableSet2.f27080a = this;
            return unmodifiableNavigableSet2;
        }

        @Override // java.util.NavigableSet
        public E floor(E e10) {
            return this.delegate.floor(e10);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E e10, boolean z10) {
            return Sets.unmodifiableNavigableSet(this.delegate.headSet(e10, z10));
        }

        @Override // java.util.NavigableSet
        public E higher(E e10) {
            return this.delegate.higher(e10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.o3
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public SortedSet d() {
            return this.unmodifiableDelegate;
        }

        @Override // java.util.NavigableSet
        public E lower(E e10) {
            return this.delegate.lower(e10);
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E e10, boolean z10, E e11, boolean z11) {
            return Sets.unmodifiableNavigableSet(this.delegate.subSet(e10, z10, e11, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E e10, boolean z10) {
            return Sets.unmodifiableNavigableSet(this.delegate.tailSet(e10, z10));
        }
    }

    class a extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f27081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f27082b;

        /* JADX INFO: renamed from: com.google.common.collect.Sets$a$a, reason: collision with other inner class name */
        class C0349a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator f27083c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final Iterator f27084e;

            C0349a() {
                this.f27083c = a.this.f27081a.iterator();
                this.f27084e = a.this.f27082b.iterator();
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                if (this.f27083c.hasNext()) {
                    return this.f27083c.next();
                }
                while (this.f27084e.hasNext()) {
                    Object next = this.f27084e.next();
                    if (!a.this.f27081a.contains(next)) {
                        return next;
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Set set, Set set2) {
            super(null);
            this.f27081a = set;
            this.f27082b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f27081a.contains(obj) || this.f27082b.contains(obj);
        }

        @Override // com.google.common.collect.Sets.k
        public <S extends Set<E>> S copyInto(S s10) {
            s10.addAll(this.f27081a);
            s10.addAll(this.f27082b);
            return s10;
        }

        @Override // com.google.common.collect.Sets.k
        public ImmutableSet<E> immutableCopy() {
            return new ImmutableSet.a().addAll((Iterable<Object>) this.f27081a).addAll((Iterable<Object>) this.f27082b).build();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f27081a.isEmpty() && this.f27082b.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f27081a.size();
            Iterator it = this.f27082b.iterator();
            while (it.hasNext()) {
                if (!this.f27081a.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }

        @Override // com.google.common.collect.Sets.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return new C0349a();
        }
    }

    class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f27086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f27087b;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator f27088c;

            a() {
                this.f27088c = b.this.f27086a.iterator();
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                while (this.f27088c.hasNext()) {
                    Object next = this.f27088c.next();
                    if (b.this.f27087b.contains(next)) {
                        return next;
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set set, Set set2) {
            super(null);
            this.f27086a = set;
            this.f27087b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f27086a.contains(obj) && this.f27087b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.f27086a.containsAll(collection) && this.f27087b.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f27087b, this.f27086a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it = this.f27086a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (this.f27087b.contains(it.next())) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // com.google.common.collect.Sets.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return new a();
        }
    }

    class c extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f27090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f27091b;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator f27092c;

            a() {
                this.f27092c = c.this.f27090a.iterator();
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                while (this.f27092c.hasNext()) {
                    Object next = this.f27092c.next();
                    if (!c.this.f27091b.contains(next)) {
                        return next;
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Set set, Set set2) {
            super(null);
            this.f27090a = set;
            this.f27091b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f27090a.contains(obj) && !this.f27091b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f27091b.containsAll(this.f27090a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it = this.f27090a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (!this.f27091b.contains(it.next())) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // com.google.common.collect.Sets.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return new a();
        }
    }

    class d extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f27094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f27095b;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27096c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Iterator f27097e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ d f27098f;

            a(d dVar, Iterator it, Iterator it2) {
                this.f27096c = it;
                this.f27097e = it2;
                this.f27098f = dVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [E, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v6, types: [E, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v8, types: [E, java.lang.Object] */
            @Override // com.google.common.collect.AbstractIterator
            public E computeNext() {
                while (this.f27096c.hasNext()) {
                    ?? next = this.f27096c.next();
                    if (!this.f27098f.f27095b.contains(next)) {
                        return next;
                    }
                }
                while (this.f27097e.hasNext()) {
                    ?? next2 = this.f27097e.next();
                    if (!this.f27098f.f27094a.contains(next2)) {
                        return next2;
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Set set, Set set2) {
            super(null);
            this.f27094a = set;
            this.f27095b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f27095b.contains(obj) ^ this.f27094a.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f27094a.equals(this.f27095b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it = this.f27094a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (!this.f27095b.contains(it.next())) {
                    i10++;
                }
            }
            Iterator it2 = this.f27095b.iterator();
            while (it2.hasNext()) {
                if (!this.f27094a.contains(it2.next())) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // com.google.common.collect.Sets.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return new a(this, this.f27094a.iterator(), this.f27095b.iterator());
        }
    }

    class e extends AbstractSet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f27099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImmutableMap f27100b;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final BitSet f27101c;

            /* JADX INFO: renamed from: com.google.common.collect.Sets$e$a$a, reason: collision with other inner class name */
            class C0350a extends AbstractSet {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ BitSet f27103a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f27104b;

                /* JADX INFO: renamed from: com.google.common.collect.Sets$e$a$a$a, reason: collision with other inner class name */
                class C0351a extends AbstractIterator {

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f27105c = -1;

                    C0351a() {
                    }

                    @Override // com.google.common.collect.AbstractIterator
                    protected Object computeNext() {
                        int iNextSetBit = C0350a.this.f27103a.nextSetBit(this.f27105c + 1);
                        this.f27105c = iNextSetBit;
                        return iNextSetBit == -1 ? a() : e.this.f27100b.keySet().asList().get(this.f27105c);
                    }
                }

                C0350a(a aVar, BitSet bitSet) {
                    this.f27103a = bitSet;
                    this.f27104b = aVar;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean contains(Object obj) {
                    Integer num = (Integer) e.this.f27100b.get(obj);
                    return num != null && this.f27103a.get(num.intValue());
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<E> iterator() {
                    return new C0351a();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return e.this.f27099a;
                }
            }

            a() {
                this.f27101c = new BitSet(e.this.f27100b.size());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Set computeNext() {
                if (this.f27101c.isEmpty()) {
                    this.f27101c.set(0, e.this.f27099a);
                } else {
                    int iNextSetBit = this.f27101c.nextSetBit(0);
                    int iNextClearBit = this.f27101c.nextClearBit(iNextSetBit);
                    if (iNextClearBit == e.this.f27100b.size()) {
                        return (Set) a();
                    }
                    int i10 = (iNextClearBit - iNextSetBit) - 1;
                    this.f27101c.set(0, i10);
                    this.f27101c.clear(i10, iNextClearBit);
                    this.f27101c.set(iNextClearBit);
                }
                return new C0350a(this, (BitSet) this.f27101c.clone());
            }
        }

        e(int i10, ImmutableMap immutableMap) {
            this.f27099a = i10;
            this.f27100b = immutableMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Set)) {
                return false;
            }
            Set set = (Set) obj;
            return set.size() == this.f27099a && this.f27100b.keySet().containsAll(set);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Set<E>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IntMath.binomial(this.f27100b.size(), this.f27099a);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "Sets.combinations(" + this.f27100b.keySet() + ", " + this.f27099a + ")";
        }
    }

    private static class f extends h implements NavigableSet {
        f(NavigableSet navigableSet, com.google.common.base.i iVar) {
            super(navigableSet, iVar);
        }

        NavigableSet c() {
            return (NavigableSet) this.f26448a;
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return Iterables.find(c().tailSet(obj, true), this.f26449b, null);
        }

        @Override // java.util.NavigableSet
        public Iterator<Object> descendingIterator() {
            return Iterators.filter(c().descendingIterator(), this.f26449b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> descendingSet() {
            return Sets.filter(c().descendingSet(), this.f26449b);
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return Iterators.find(c().headSet(obj, true).descendingIterator(), this.f26449b, null);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> headSet(Object obj, boolean z10) {
            return Sets.filter(c().headSet(obj, z10), this.f26449b);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return Iterables.find(c().tailSet(obj, false), this.f26449b, null);
        }

        @Override // com.google.common.collect.Sets.h, java.util.SortedSet
        public Object last() {
            return Iterators.find(c().descendingIterator(), this.f26449b);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return Iterators.find(c().headSet(obj, false).descendingIterator(), this.f26449b, null);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Iterables.c(c(), this.f26449b);
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Iterables.c(c().descendingSet(), this.f26449b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> subSet(Object obj, boolean z10, Object obj2, boolean z11) {
            return Sets.filter(c().subSet(obj, z10, obj2, z11), this.f26449b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> tailSet(Object obj, boolean z10) {
            return Sets.filter(c().tailSet(obj, z10), this.f26449b);
        }
    }

    private static class g extends Collections2.a implements Set {
        g(Set set, com.google.common.base.i iVar) {
            super(set, iVar);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.b(this);
        }
    }

    private static class h extends g implements SortedSet {
        h(SortedSet sortedSet, com.google.common.base.i iVar) {
            super(sortedSet, iVar);
        }

        @Override // java.util.SortedSet
        public Comparator<Object> comparator() {
            return ((SortedSet) this.f26448a).comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return Iterators.find(this.f26448a.iterator(), this.f26449b);
        }

        @Override // java.util.SortedSet
        public SortedSet<Object> headSet(Object obj) {
            return new h(((SortedSet) this.f26448a).headSet(obj), this.f26449b);
        }

        public Object last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f26448a;
            while (true) {
                Object objLast = sortedSetHeadSet.last();
                if (this.f26449b.apply(objLast)) {
                    return objLast;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet<Object> subSet(Object obj, Object obj2) {
            return new h(((SortedSet) this.f26448a).subSet(obj, obj2), this.f26449b);
        }

        @Override // java.util.SortedSet
        public SortedSet<Object> tailSet(Object obj) {
            return new h(((SortedSet) this.f26448a).tailSet(obj), this.f26449b);
        }
    }

    static abstract class i extends AbstractSet {
        i() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return Sets.d(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) Preconditions.checkNotNull(collection));
        }
    }

    private static final class j extends AbstractSet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ImmutableMap f27107a;

        class a extends com.google.common.collect.a {
            a(int i10) {
                super(i10);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Set get(int i10) {
                return new l(j.this.f27107a, i10);
            }
        }

        j(Set set) {
            Preconditions.checkArgument(set.size() <= 30, "Too many elements to create power set: %s > 30", set.size());
            this.f27107a = Maps.u(set);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Set)) {
                return false;
            }
            return this.f27107a.keySet().containsAll((Set) obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return obj instanceof j ? this.f27107a.keySet().equals(((j) obj).f27107a.keySet()) : super.equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.f27107a.keySet().hashCode() << (this.f27107a.size() - 1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Set<Object>> iterator() {
            return new a(size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return 1 << this.f27107a.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "powerSet(" + this.f27107a + ")";
        }
    }

    public static abstract class k extends AbstractSet {
        /* synthetic */ k(a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<Object> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        public <S extends Set<Object>> S copyInto(S s10) {
            s10.addAll(this);
            return s10;
        }

        public ImmutableSet<Object> immutableCopy() {
            return ImmutableSet.copyOf((Collection) this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public abstract z5 iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        private k() {
        }
    }

    private static final class l extends AbstractSet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableMap f27109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f27110b;

        class a extends z5 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ImmutableList f27111a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f27112b;

            a() {
                this.f27111a = l.this.f27109a.keySet().asList();
                this.f27112b = l.this.f27110b;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f27112b != 0;
            }

            @Override // java.util.Iterator
            public Object next() {
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(this.f27112b);
                if (iNumberOfTrailingZeros == 32) {
                    throw new NoSuchElementException();
                }
                this.f27112b &= ~(1 << iNumberOfTrailingZeros);
                return this.f27111a.get(iNumberOfTrailingZeros);
            }
        }

        l(ImmutableMap immutableMap, int i10) {
            this.f27109a = immutableMap;
            this.f27110b = i10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Integer num = (Integer) this.f27109a.get(obj);
            if (num != null) {
                if (((1 << num.intValue()) & this.f27110b) != 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Object> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Integer.bitCount(this.f27110b);
        }
    }

    static boolean a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    static int b(Set set) {
        Iterator it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i10 = ~(~(i10 + (next != null ? next.hashCode() : 0)));
        }
        return i10;
    }

    private static EnumSet c(Collection collection, Class cls) {
        EnumSet enumSetAllOf = EnumSet.allOf(cls);
        enumSetAllOf.removeAll(collection);
        return enumSetAllOf;
    }

    public static <B> Set<List<B>> cartesianProduct(List<? extends Set<? extends B>> list) {
        return CartesianSet.j(list);
    }

    public static <E> Set<Set<E>> combinations(Set<E> set, int i10) {
        ImmutableMap immutableMapU = Maps.u(set);
        l2.b(i10, TJAdUnitConstants.String.SIZE);
        Preconditions.checkArgument(i10 <= immutableMapU.size(), "size (%s) must be <= set.size() (%s)", i10, immutableMapU.size());
        return i10 == 0 ? ImmutableSet.of(ImmutableSet.of()) : i10 == immutableMapU.size() ? ImmutableSet.of(immutableMapU.keySet()) : new e(i10, immutableMapU);
    }

    public static <E extends Enum<E>> EnumSet<E> complementOf(Collection<E> collection) {
        if (collection instanceof EnumSet) {
            return EnumSet.complementOf((EnumSet) collection);
        }
        Preconditions.checkArgument(!collection.isEmpty(), "collection is empty; use the other version of this method");
        return c(collection, collection.iterator().next().getDeclaringClass());
    }

    static boolean d(Set set, Collection collection) {
        Preconditions.checkNotNull(collection);
        if (collection instanceof q4) {
            collection = ((q4) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? e(set, collection.iterator()) : Iterators.removeAll(set.iterator(), collection);
    }

    public static <E> k difference(Set<E> set, Set<?> set2) {
        Preconditions.checkNotNull(set, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new c(set, set2);
    }

    static boolean e(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    public static <E> Set<E> filter(Set<E> set, com.google.common.base.i iVar) {
        if (set instanceof SortedSet) {
            return filter((SortedSet) set, iVar);
        }
        if (!(set instanceof g)) {
            return new g((Set) Preconditions.checkNotNull(set), (com.google.common.base.i) Preconditions.checkNotNull(iVar));
        }
        g gVar = (g) set;
        return new g((Set) gVar.f26448a, Predicates.and(gVar.f26449b, iVar));
    }

    public static <E extends Enum<E>> ImmutableSet<E> immutableEnumSet(E e10, E... eArr) {
        return ImmutableEnumSet.p(EnumSet.of((Enum) e10, (Enum[]) eArr));
    }

    public static <E> k intersection(Set<E> set, Set<?> set2) {
        Preconditions.checkNotNull(set, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new b(set, set2);
    }

    public static <E> Set<E> newConcurrentHashSet() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static <E> CopyOnWriteArraySet<E> newCopyOnWriteArraySet() {
        return new CopyOnWriteArraySet<>();
    }

    public static <E extends Enum<E>> EnumSet<E> newEnumSet(Iterable<E> iterable, Class<E> cls) {
        EnumSet<E> enumSetNoneOf = EnumSet.noneOf(cls);
        Iterables.addAll(enumSetNoneOf, iterable);
        return enumSetNoneOf;
    }

    public static <E> HashSet<E> newHashSet() {
        return new HashSet<>();
    }

    public static <E> HashSet<E> newHashSetWithExpectedSize(int i10) {
        return new HashSet<>(Maps.k(i10));
    }

    public static <E> Set<E> newIdentityHashSet() {
        return Collections.newSetFromMap(Maps.newIdentityHashMap());
    }

    public static <E> LinkedHashSet<E> newLinkedHashSet() {
        return new LinkedHashSet<>();
    }

    public static <E> LinkedHashSet<E> newLinkedHashSetWithExpectedSize(int i10) {
        return new LinkedHashSet<>(Maps.k(i10));
    }

    @Deprecated
    public static <E> Set<E> newSetFromMap(Map<E, Boolean> map) {
        return Collections.newSetFromMap(map);
    }

    public static <E extends Comparable> TreeSet<E> newTreeSet() {
        return new TreeSet<>();
    }

    public static <E> Set<Set<E>> powerSet(Set<E> set) {
        return new j(set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K extends Comparable<? super K>> NavigableSet<K> subSet(NavigableSet<K> navigableSet, Range<K> range) {
        if (navigableSet.comparator() != null && navigableSet.comparator() != Ordering.natural() && range.hasLowerBound() && range.hasUpperBound()) {
            Preconditions.checkArgument(navigableSet.comparator().compare(range.lowerEndpoint(), range.upperEndpoint()) <= 0, "set is using a custom comparator which is inconsistent with the natural ordering.");
        }
        if (range.hasLowerBound() && range.hasUpperBound()) {
            Comparable comparableLowerEndpoint = range.lowerEndpoint();
            BoundType boundTypeLowerBoundType = range.lowerBoundType();
            BoundType boundType = BoundType.CLOSED;
            return navigableSet.subSet(comparableLowerEndpoint, boundTypeLowerBoundType == boundType, range.upperEndpoint(), range.upperBoundType() == boundType);
        }
        if (range.hasLowerBound()) {
            return navigableSet.tailSet(range.lowerEndpoint(), range.lowerBoundType() == BoundType.CLOSED);
        }
        if (range.hasUpperBound()) {
            return navigableSet.headSet(range.upperEndpoint(), range.upperBoundType() == BoundType.CLOSED);
        }
        return (NavigableSet) Preconditions.checkNotNull(navigableSet);
    }

    public static <E> k symmetricDifference(Set<? extends E> set, Set<? extends E> set2) {
        Preconditions.checkNotNull(set, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new d(set, set2);
    }

    public static <E> NavigableSet<E> synchronizedNavigableSet(NavigableSet<E> navigableSet) {
        return Synchronized.q(navigableSet);
    }

    public static <E extends Enum<E>> Collector<E, ?, ImmutableSet<E>> toImmutableEnumSet() {
        return j2.l0();
    }

    public static <E> k union(Set<? extends E> set, Set<? extends E> set2) {
        Preconditions.checkNotNull(set, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new a(set, set2);
    }

    public static <E> NavigableSet<E> unmodifiableNavigableSet(NavigableSet<E> navigableSet) {
        return ((navigableSet instanceof ImmutableCollection) || (navigableSet instanceof UnmodifiableNavigableSet)) ? navigableSet : new UnmodifiableNavigableSet(navigableSet);
    }

    @SafeVarargs
    public static <B> Set<List<B>> cartesianProduct(Set<? extends B>... setArr) {
        return cartesianProduct(Arrays.asList(setArr));
    }

    public static <E extends Enum<E>> ImmutableSet<E> immutableEnumSet(Iterable<E> iterable) {
        if (iterable instanceof ImmutableEnumSet) {
            return (ImmutableEnumSet) iterable;
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return collection.isEmpty() ? ImmutableSet.of() : ImmutableEnumSet.p(EnumSet.copyOf(collection));
        }
        Iterator<E> it = iterable.iterator();
        if (!it.hasNext()) {
            return ImmutableSet.of();
        }
        EnumSet enumSetOf = EnumSet.of((Enum) it.next());
        Iterators.addAll(enumSetOf, it);
        return ImmutableEnumSet.p(enumSetOf);
    }

    public static <E> Set<E> newConcurrentHashSet(Iterable<? extends E> iterable) {
        Set<E> setNewConcurrentHashSet = newConcurrentHashSet();
        Iterables.addAll(setNewConcurrentHashSet, iterable);
        return setNewConcurrentHashSet;
    }

    public static <E> CopyOnWriteArraySet<E> newCopyOnWriteArraySet(Iterable<? extends E> iterable) {
        return new CopyOnWriteArraySet<>(iterable instanceof Collection ? (Collection) iterable : Lists.newArrayList(iterable));
    }

    public static <E> HashSet<E> newHashSet(E... eArr) {
        HashSet<E> hashSetNewHashSetWithExpectedSize = newHashSetWithExpectedSize(eArr.length);
        Collections.addAll(hashSetNewHashSetWithExpectedSize, eArr);
        return hashSetNewHashSetWithExpectedSize;
    }

    public static <E> LinkedHashSet<E> newLinkedHashSet(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return new LinkedHashSet<>((Collection) iterable);
        }
        LinkedHashSet<E> linkedHashSetNewLinkedHashSet = newLinkedHashSet();
        Iterables.addAll(linkedHashSetNewLinkedHashSet, iterable);
        return linkedHashSetNewLinkedHashSet;
    }

    public static <E extends Comparable> TreeSet<E> newTreeSet(Iterable<? extends E> iterable) {
        TreeSet<E> treeSetNewTreeSet = newTreeSet();
        Iterables.addAll(treeSetNewTreeSet, iterable);
        return treeSetNewTreeSet;
    }

    public static <E> HashSet<E> newHashSet(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return new HashSet<>((Collection) iterable);
        }
        return newHashSet(iterable.iterator());
    }

    public static <E> TreeSet<E> newTreeSet(Comparator<? super E> comparator) {
        return new TreeSet<>((Comparator) Preconditions.checkNotNull(comparator));
    }

    public static <E extends Enum<E>> EnumSet<E> complementOf(Collection<E> collection, Class<E> cls) {
        Preconditions.checkNotNull(collection);
        if (collection instanceof EnumSet) {
            return EnumSet.complementOf((EnumSet) collection);
        }
        return c(collection, cls);
    }

    public static <E> HashSet<E> newHashSet(Iterator<? extends E> it) {
        HashSet<E> hashSetNewHashSet = newHashSet();
        Iterators.addAll(hashSetNewHashSet, it);
        return hashSetNewHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> SortedSet<E> filter(SortedSet<E> sortedSet, com.google.common.base.i iVar) {
        if (sortedSet instanceof g) {
            g gVar = (g) sortedSet;
            return new h((SortedSet) gVar.f26448a, Predicates.and(gVar.f26449b, iVar));
        }
        return new h((SortedSet) Preconditions.checkNotNull(sortedSet), (com.google.common.base.i) Preconditions.checkNotNull(iVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> NavigableSet<E> filter(NavigableSet<E> navigableSet, com.google.common.base.i iVar) {
        if (navigableSet instanceof g) {
            g gVar = (g) navigableSet;
            return new f((NavigableSet) gVar.f26448a, Predicates.and(gVar.f26449b, iVar));
        }
        return new f((NavigableSet) Preconditions.checkNotNull(navigableSet), (com.google.common.base.i) Preconditions.checkNotNull(iVar));
    }
}
