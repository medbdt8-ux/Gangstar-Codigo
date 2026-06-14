package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.Sets;
import com.google.common.collect.q4;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class Multisets {

    static class ImmutableEntry<E> extends f implements Serializable {
        private static final long serialVersionUID = 0;
        private final int count;
        private final E element;

        /* JADX WARN: Multi-variable type inference failed */
        ImmutableEntry(Object obj, int i10) {
            this.element = obj;
            this.count = i10;
            l2.b(i10, "count");
        }

        @Override // com.google.common.collect.Multisets.f, com.google.common.collect.q4.a
        public final int getCount() {
            return this.count;
        }

        @Override // com.google.common.collect.Multisets.f, com.google.common.collect.q4.a
        public final E getElement() {
            return this.element;
        }

        public ImmutableEntry<E> nextInBucket() {
            return null;
        }
    }

    static class UnmodifiableMultiset<E> extends k3 implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        transient Set f26988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        transient Set f26989b;
        final q4 delegate;

        UnmodifiableMultiset(q4 q4Var) {
            this.delegate = q4Var;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Queue
        public boolean add(E e10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.d3, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k3, com.google.common.collect.q4
        public Set<E> elementSet() {
            Set<E> set = this.f26988a;
            if (set != null) {
                return set;
            }
            Set<E> setK = k();
            this.f26988a = setK;
            return setK;
        }

        @Override // com.google.common.collect.k3, com.google.common.collect.q4
        public Set<q4.a> entrySet() {
            Set<q4.a> set = this.f26989b;
            if (set != null) {
                return set;
            }
            Set<q4.a> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.entrySet());
            this.f26989b = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return Iterators.unmodifiableIterator(this.delegate.iterator());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public q4 d() {
            return this.delegate;
        }

        Set k() {
            return Collections.unmodifiableSet(this.delegate.elementSet());
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k3, com.google.common.collect.q4
        public int setCount(E e10, int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k3, com.google.common.collect.q4
        public int add(E e10, int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k3, com.google.common.collect.q4
        public int remove(Object obj, int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k3, com.google.common.collect.q4
        public boolean setCount(E e10, int i10, int i11) {
            throw new UnsupportedOperationException();
        }
    }

    class a extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q4 f26990c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q4 f26991e;

        /* JADX INFO: renamed from: com.google.common.collect.Multisets$a$a, reason: collision with other inner class name */
        class C0348a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f26992c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Iterator f26993e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ a f26994f;

            C0348a(a aVar, Iterator it, Iterator it2) {
                this.f26992c = it;
                this.f26993e = it2;
                this.f26994f = aVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public q4.a computeNext() {
                if (this.f26992c.hasNext()) {
                    q4.a aVar = (q4.a) this.f26992c.next();
                    Object element = aVar.getElement();
                    return Multisets.immutableEntry(element, Math.max(aVar.getCount(), this.f26994f.f26991e.count(element)));
                }
                while (this.f26993e.hasNext()) {
                    q4.a aVar2 = (q4.a) this.f26993e.next();
                    Object element2 = aVar2.getElement();
                    if (!this.f26994f.f26990c.contains(element2)) {
                        return Multisets.immutableEntry(element2, aVar2.getCount());
                    }
                }
                return (q4.a) a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q4 q4Var, q4 q4Var2) {
            super(null);
            this.f26990c = q4Var;
            this.f26991e = q4Var2;
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
        public boolean contains(Object obj) {
            return this.f26990c.contains(obj) || this.f26991e.contains(obj);
        }

        @Override // com.google.common.collect.Multisets.l, com.google.common.collect.d, com.google.common.collect.q4
        public int count(Object obj) {
            return Math.max(this.f26990c.count(obj), this.f26991e.count(obj));
        }

        @Override // com.google.common.collect.d
        Set d() {
            return Sets.union(this.f26990c.elementSet(), this.f26991e.elementSet());
        }

        @Override // com.google.common.collect.d
        Iterator h() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.d
        Iterator i() {
            return new C0348a(this, this.f26990c.entrySet().iterator(), this.f26991e.entrySet().iterator());
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f26990c.isEmpty() && this.f26991e.isEmpty();
        }
    }

    class b extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q4 f26995c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q4 f26996e;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f26997c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f26998e;

            a(b bVar, Iterator it) {
                this.f26997c = it;
                this.f26998e = bVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public q4.a computeNext() {
                while (this.f26997c.hasNext()) {
                    q4.a aVar = (q4.a) this.f26997c.next();
                    Object element = aVar.getElement();
                    int iMin = Math.min(aVar.getCount(), this.f26998e.f26996e.count(element));
                    if (iMin > 0) {
                        return Multisets.immutableEntry(element, iMin);
                    }
                }
                return (q4.a) a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(q4 q4Var, q4 q4Var2) {
            super(null);
            this.f26995c = q4Var;
            this.f26996e = q4Var2;
        }

        @Override // com.google.common.collect.Multisets.l, com.google.common.collect.d, com.google.common.collect.q4
        public int count(Object obj) {
            int iCount = this.f26995c.count(obj);
            if (iCount == 0) {
                return 0;
            }
            return Math.min(iCount, this.f26996e.count(obj));
        }

        @Override // com.google.common.collect.d
        Set d() {
            return Sets.intersection(this.f26995c.elementSet(), this.f26996e.elementSet());
        }

        @Override // com.google.common.collect.d
        Iterator h() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.d
        Iterator i() {
            return new a(this, this.f26995c.entrySet().iterator());
        }
    }

    class c extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q4 f26999c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q4 f27000e;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27001c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Iterator f27002e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ c f27003f;

            a(c cVar, Iterator it, Iterator it2) {
                this.f27001c = it;
                this.f27002e = it2;
                this.f27003f = cVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public q4.a computeNext() {
                if (this.f27001c.hasNext()) {
                    q4.a aVar = (q4.a) this.f27001c.next();
                    Object element = aVar.getElement();
                    return Multisets.immutableEntry(element, aVar.getCount() + this.f27003f.f27000e.count(element));
                }
                while (this.f27002e.hasNext()) {
                    q4.a aVar2 = (q4.a) this.f27002e.next();
                    Object element2 = aVar2.getElement();
                    if (!this.f27003f.f26999c.contains(element2)) {
                        return Multisets.immutableEntry(element2, aVar2.getCount());
                    }
                }
                return (q4.a) a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(q4 q4Var, q4 q4Var2) {
            super(null);
            this.f26999c = q4Var;
            this.f27000e = q4Var2;
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
        public boolean contains(Object obj) {
            return this.f26999c.contains(obj) || this.f27000e.contains(obj);
        }

        @Override // com.google.common.collect.Multisets.l, com.google.common.collect.d, com.google.common.collect.q4
        public int count(Object obj) {
            return this.f26999c.count(obj) + this.f27000e.count(obj);
        }

        @Override // com.google.common.collect.d
        Set d() {
            return Sets.union(this.f26999c.elementSet(), this.f27000e.elementSet());
        }

        @Override // com.google.common.collect.d
        Iterator h() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.d
        Iterator i() {
            return new a(this, this.f26999c.entrySet().iterator(), this.f27000e.entrySet().iterator());
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f26999c.isEmpty() && this.f27000e.isEmpty();
        }

        @Override // com.google.common.collect.Multisets.l, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
        public int size() {
            return IntMath.saturatedAdd(this.f26999c.size(), this.f27000e.size());
        }
    }

    class d extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q4 f27004c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q4 f27005e;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27006c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f27007e;

            a(d dVar, Iterator it) {
                this.f27006c = it;
                this.f27007e = dVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                while (this.f27006c.hasNext()) {
                    q4.a aVar = (q4.a) this.f27006c.next();
                    Object element = aVar.getElement();
                    if (aVar.getCount() > this.f27007e.f27005e.count(element)) {
                        return element;
                    }
                }
                return a();
            }
        }

        class b extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27008c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f27009e;

            b(d dVar, Iterator it) {
                this.f27008c = it;
                this.f27009e = dVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public q4.a computeNext() {
                while (this.f27008c.hasNext()) {
                    q4.a aVar = (q4.a) this.f27008c.next();
                    Object element = aVar.getElement();
                    int count = aVar.getCount() - this.f27009e.f27005e.count(element);
                    if (count > 0) {
                        return Multisets.immutableEntry(element, count);
                    }
                }
                return (q4.a) a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(q4 q4Var, q4 q4Var2) {
            super(null);
            this.f27004c = q4Var;
            this.f27005e = q4Var2;
        }

        @Override // com.google.common.collect.Multisets.l, com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multisets.l, com.google.common.collect.d, com.google.common.collect.q4
        public int count(Object obj) {
            int iCount = this.f27004c.count(obj);
            if (iCount == 0) {
                return 0;
            }
            return Math.max(0, iCount - this.f27005e.count(obj));
        }

        @Override // com.google.common.collect.Multisets.l, com.google.common.collect.d
        int g() {
            return Iterators.size(i());
        }

        @Override // com.google.common.collect.d
        Iterator h() {
            return new a(this, this.f27004c.entrySet().iterator());
        }

        @Override // com.google.common.collect.d
        Iterator i() {
            return new b(this, this.f27004c.entrySet().iterator());
        }
    }

    class e extends w5 {
        e(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.w5
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Object a(q4.a aVar) {
            return aVar.getElement();
        }
    }

    static abstract class f implements q4.a {
        f() {
        }

        @Override // com.google.common.collect.q4.a
        public boolean equals(Object obj) {
            if (!(obj instanceof q4.a)) {
                return false;
            }
            q4.a aVar = (q4.a) obj;
            return getCount() == aVar.getCount() && Objects.equal(getElement(), aVar.getElement());
        }

        @Override // com.google.common.collect.q4.a
        public abstract /* synthetic */ int getCount();

        @Override // com.google.common.collect.q4.a
        public abstract /* synthetic */ Object getElement();

        @Override // com.google.common.collect.q4.a
        public int hashCode() {
            Object element = getElement();
            return (element == null ? 0 : element.hashCode()) ^ getCount();
        }

        @Override // com.google.common.collect.q4.a
        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    private static final class g implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Comparator f27010a = new g();

        private g() {
        }

        @Override // java.util.Comparator
        public int compare(q4.a aVar, q4.a aVar2) {
            return aVar2.getCount() - aVar.getCount();
        }
    }

    static abstract class h extends Sets.i {
        h() {
        }

        abstract q4 c();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return c().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return c().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return c().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public abstract Iterator<Object> iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return c().remove(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return c().entrySet().size();
        }
    }

    static abstract class i extends Sets.i {
        i() {
        }

        abstract q4 c();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof q4.a)) {
                return false;
            }
            q4.a aVar = (q4.a) obj;
            return aVar.getCount() > 0 && c().count(aVar.getElement()) == aVar.getCount();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof q4.a) {
                q4.a aVar = (q4.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return c().setCount(element, count, 0);
                }
            }
            return false;
        }
    }

    private static final class j extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final q4 f27011c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final com.google.common.base.i f27012e;

        class a implements com.google.common.base.i {
            a() {
            }

            @Override // com.google.common.base.i
            public boolean apply(q4.a aVar) {
                return j.this.f27012e.apply(aVar.getElement());
            }
        }

        j(q4 q4Var, com.google.common.base.i iVar) {
            super(null);
            this.f27011c = (q4) Preconditions.checkNotNull(q4Var);
            this.f27012e = (com.google.common.base.i) Preconditions.checkNotNull(iVar);
        }

        @Override // com.google.common.collect.d, com.google.common.collect.q4
        public int add(Object obj, int i10) {
            Preconditions.checkArgument(this.f27012e.apply(obj), "Element %s does not match predicate %s", obj, this.f27012e);
            return this.f27011c.add(obj, i10);
        }

        @Override // com.google.common.collect.Multisets.l, com.google.common.collect.d, com.google.common.collect.q4
        public int count(Object obj) {
            int iCount = this.f27011c.count(obj);
            if (iCount <= 0 || !this.f27012e.apply(obj)) {
                return 0;
            }
            return iCount;
        }

        @Override // com.google.common.collect.d
        Set createEntrySet() {
            return Sets.filter(this.f27011c.entrySet(), new a());
        }

        @Override // com.google.common.collect.d
        Set d() {
            return Sets.filter(this.f27011c.elementSet(), this.f27012e);
        }

        @Override // com.google.common.collect.d
        Iterator h() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.d
        Iterator i() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.d, com.google.common.collect.q4
        public int remove(Object obj, int i10) {
            l2.b(i10, "occurrences");
            if (i10 == 0) {
                return count(obj);
            }
            if (contains(obj)) {
                return this.f27011c.remove(obj, i10);
            }
            return 0;
        }

        @Override // com.google.common.collect.Multisets.l, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.q4
        public z5 iterator() {
            return Iterators.filter(this.f27011c.iterator(), this.f27012e);
        }
    }

    static final class k implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q4 f27014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator f27015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private q4.a f27016c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f27017e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f27018f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f27019g;

        k(q4 q4Var, Iterator it) {
            this.f27014a = q4Var;
            this.f27015b = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27017e > 0 || this.f27015b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.f27017e == 0) {
                q4.a aVar = (q4.a) this.f27015b.next();
                this.f27016c = aVar;
                int count = aVar.getCount();
                this.f27017e = count;
                this.f27018f = count;
            }
            this.f27017e--;
            this.f27019g = true;
            q4.a aVar2 = this.f27016c;
            java.util.Objects.requireNonNull(aVar2);
            return aVar2.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            l2.e(this.f27019g);
            if (this.f27018f == 1) {
                this.f27015b.remove();
            } else {
                q4 q4Var = this.f27014a;
                q4.a aVar = this.f27016c;
                java.util.Objects.requireNonNull(aVar);
                q4Var.remove(aVar.getElement());
            }
            this.f27018f--;
            this.f27019g = false;
        }
    }

    private static abstract class l extends com.google.common.collect.d {
        private l() {
        }

        @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            elementSet().clear();
        }

        @Override // com.google.common.collect.d, com.google.common.collect.q4
        public abstract /* synthetic */ int count(Object obj);

        @Override // com.google.common.collect.d
        int g() {
            return elementSet().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.q4
        public Iterator<Object> iterator() {
            return Multisets.h(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
        public int size() {
            return Multisets.i(this);
        }

        /* synthetic */ l(a aVar) {
            this();
        }
    }

    private static boolean a(q4 q4Var, AbstractMapBasedMultiset abstractMapBasedMultiset) {
        if (abstractMapBasedMultiset.isEmpty()) {
            return false;
        }
        abstractMapBasedMultiset.j(q4Var);
        return true;
    }

    private static boolean b(q4 q4Var, q4 q4Var2) {
        if (q4Var2 instanceof AbstractMapBasedMultiset) {
            return a(q4Var, (AbstractMapBasedMultiset) q4Var2);
        }
        if (q4Var2.isEmpty()) {
            return false;
        }
        for (q4.a aVar : q4Var2.entrySet()) {
            q4Var.add(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    static boolean c(q4 q4Var, Collection collection) {
        Preconditions.checkNotNull(q4Var);
        Preconditions.checkNotNull(collection);
        if (collection instanceof q4) {
            return b(q4Var, d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return Iterators.addAll(q4Var, collection.iterator());
    }

    public static boolean containsOccurrences(q4 q4Var, q4 q4Var2) {
        Preconditions.checkNotNull(q4Var);
        Preconditions.checkNotNull(q4Var2);
        for (q4.a aVar : q4Var2.entrySet()) {
            if (q4Var.count(aVar.getElement()) < aVar.getCount()) {
                return false;
            }
        }
        return true;
    }

    public static <E> ImmutableMultiset<E> copyHighestCountFirst(q4 q4Var) {
        q4.a[] aVarArr = (q4.a[]) q4Var.entrySet().toArray(new q4.a[0]);
        Arrays.sort(aVarArr, g.f27010a);
        return ImmutableMultiset.k(Arrays.asList(aVarArr));
    }

    static q4 d(Iterable iterable) {
        return (q4) iterable;
    }

    public static <E> q4 difference(q4 q4Var, q4 q4Var2) {
        Preconditions.checkNotNull(q4Var);
        Preconditions.checkNotNull(q4Var2);
        return new d(q4Var, q4Var2);
    }

    static Iterator e(Iterator it) {
        return new e(it);
    }

    static boolean f(q4 q4Var, Object obj) {
        if (obj == q4Var) {
            return true;
        }
        if (obj instanceof q4) {
            q4 q4Var2 = (q4) obj;
            if (q4Var.size() == q4Var2.size() && q4Var.entrySet().size() == q4Var2.entrySet().size()) {
                for (q4.a aVar : q4Var2.entrySet()) {
                    if (q4Var.count(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static <E> q4 filter(q4 q4Var, com.google.common.base.i iVar) {
        if (!(q4Var instanceof j)) {
            return new j(q4Var, iVar);
        }
        j jVar = (j) q4Var;
        return new j(jVar.f27011c, Predicates.and(jVar.f27012e, iVar));
    }

    static int g(Iterable iterable) {
        if (iterable instanceof q4) {
            return ((q4) iterable).elementSet().size();
        }
        return 11;
    }

    static Iterator h(q4 q4Var) {
        return new k(q4Var, q4Var.entrySet().iterator());
    }

    static int i(q4 q4Var) {
        Iterator<q4.a> it = q4Var.entrySet().iterator();
        long count = 0;
        while (it.hasNext()) {
            count += (long) it.next().getCount();
        }
        return Ints.saturatedCast(count);
    }

    public static <E> q4.a immutableEntry(E e10, int i10) {
        return new ImmutableEntry(e10, i10);
    }

    public static <E> q4 intersection(q4 q4Var, q4 q4Var2) {
        Preconditions.checkNotNull(q4Var);
        Preconditions.checkNotNull(q4Var2);
        return new b(q4Var, q4Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean j(q4 q4Var, Collection collection) {
        if (collection instanceof q4) {
            collection = ((q4) collection).elementSet();
        }
        return q4Var.elementSet().removeAll(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean k(q4 q4Var, Collection collection) {
        Preconditions.checkNotNull(collection);
        if (collection instanceof q4) {
            collection = ((q4) collection).elementSet();
        }
        return q4Var.elementSet().retainAll(collection);
    }

    private static boolean l(q4 q4Var, q4 q4Var2) {
        Preconditions.checkNotNull(q4Var);
        Preconditions.checkNotNull(q4Var2);
        Iterator<q4.a> it = q4Var.entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            q4.a next = it.next();
            int iCount = q4Var2.count(next.getElement());
            if (iCount == 0) {
                it.remove();
            } else if (iCount < next.getCount()) {
                q4Var.setCount(next.getElement(), iCount);
            }
            z10 = true;
        }
        return z10;
    }

    static int m(q4 q4Var, Object obj, int i10) {
        l2.b(i10, "count");
        int iCount = q4Var.count(obj);
        int i11 = i10 - iCount;
        if (i11 > 0) {
            q4Var.add(obj, i11);
        } else if (i11 < 0) {
            q4Var.remove(obj, -i11);
        }
        return iCount;
    }

    static boolean n(q4 q4Var, Object obj, int i10, int i11) {
        l2.b(i10, "oldCount");
        l2.b(i11, "newCount");
        if (q4Var.count(obj) != i10) {
            return false;
        }
        q4Var.setCount(obj, i11);
        return true;
    }

    public static boolean removeOccurrences(q4 q4Var, Iterable<?> iterable) {
        if (iterable instanceof q4) {
            return removeOccurrences(q4Var, (q4) iterable);
        }
        Preconditions.checkNotNull(q4Var);
        Preconditions.checkNotNull(iterable);
        Iterator<?> it = iterable.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= q4Var.remove(it.next());
        }
        return zRemove;
    }

    public static boolean retainOccurrences(q4 q4Var, q4 q4Var2) {
        return l(q4Var, q4Var2);
    }

    public static <E> q4 sum(q4 q4Var, q4 q4Var2) {
        Preconditions.checkNotNull(q4Var);
        Preconditions.checkNotNull(q4Var2);
        return new c(q4Var, q4Var2);
    }

    public static <T, E, M extends q4> Collector<T, ?, M> toMultiset(Function<? super T, E> function, ToIntFunction<? super T> toIntFunction, Supplier<M> supplier) {
        return j2.A0(function, toIntFunction, supplier);
    }

    public static <E> q4 union(q4 q4Var, q4 q4Var2) {
        Preconditions.checkNotNull(q4Var);
        Preconditions.checkNotNull(q4Var2);
        return new a(q4Var, q4Var2);
    }

    public static <E> q4 unmodifiableMultiset(q4 q4Var) {
        return ((q4Var instanceof UnmodifiableMultiset) || (q4Var instanceof ImmutableMultiset)) ? q4Var : new UnmodifiableMultiset((q4) Preconditions.checkNotNull(q4Var));
    }

    public static <E> e5 unmodifiableSortedMultiset(e5 e5Var) {
        return new UnmodifiableSortedMultiset((e5) Preconditions.checkNotNull(e5Var));
    }

    @Deprecated
    public static <E> q4 unmodifiableMultiset(ImmutableMultiset<E> immutableMultiset) {
        return (q4) Preconditions.checkNotNull(immutableMultiset);
    }

    public static boolean removeOccurrences(q4 q4Var, q4 q4Var2) {
        Preconditions.checkNotNull(q4Var);
        Preconditions.checkNotNull(q4Var2);
        Iterator<q4.a> it = q4Var.entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            q4.a next = it.next();
            int iCount = q4Var2.count(next.getElement());
            if (iCount >= next.getCount()) {
                it.remove();
            } else if (iCount > 0) {
                q4Var.remove(next.getElement(), iCount);
            }
            z10 = true;
        }
        return z10;
    }
}
