package com.google.common.collect;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterators;
import com.google.common.primitives.Ints;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public final class Iterators {

    private enum EmptyModifiableIterator implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            l2.e(false);
        }
    }

    class a implements Enumeration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f26713a;

        a(Iterator it) {
            this.f26713a = it;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f26713a.hasNext();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // java.util.Enumeration
        public T nextElement() {
            return this.f26713a.next();
        }
    }

    class b extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f26714a;

        b(Iterator it) {
            this.f26714a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26714a.hasNext();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            return this.f26714a.next();
        }
    }

    class c implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator f26715a = Iterators.g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26716b;

        c(Iterable iterable) {
            this.f26716b = iterable;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26715a.hasNext() || this.f26716b.iterator().hasNext();
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            if (!this.f26715a.hasNext()) {
                Iterator it = this.f26716b.iterator();
                this.f26715a = it;
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
            }
            return this.f26715a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f26715a.remove();
        }
    }

    class d extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26717a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterator[] f26718b;

        d(Iterator[] itArr) {
            this.f26718b = itArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26717a < this.f26718b.length;
        }

        @Override // java.util.Iterator
        public Iterator<?> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator<?> it = this.f26718b[this.f26717a];
            Objects.requireNonNull(it);
            Iterator<?> it2 = it;
            Iterator[] itArr = this.f26718b;
            int i10 = this.f26717a;
            itArr[i10] = null;
            this.f26717a = i10 + 1;
            return it2;
        }
    }

    class e extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f26719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f26720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f26721c;

        e(Iterator it, int i10, boolean z10) {
            this.f26719a = it;
            this.f26720b = i10;
            this.f26721c = z10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26719a.hasNext();
        }

        @Override // java.util.Iterator
        public List<Object> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object[] objArr = new Object[this.f26720b];
            int i10 = 0;
            while (i10 < this.f26720b && this.f26719a.hasNext()) {
                objArr[i10] = this.f26719a.next();
                i10++;
            }
            for (int i11 = i10; i11 < this.f26720b; i11++) {
                objArr[i11] = null;
            }
            List<Object> listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(objArr));
            return (this.f26721c || i10 == this.f26720b) ? listUnmodifiableList : listUnmodifiableList.subList(0, i10);
        }
    }

    class f extends AbstractIterator {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f26722c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.i f26723e;

        f(Iterator it, com.google.common.base.i iVar) {
            this.f26722c = it;
            this.f26723e = iVar;
        }

        @Override // com.google.common.collect.AbstractIterator
        protected Object computeNext() {
            while (this.f26722c.hasNext()) {
                Object next = this.f26722c.next();
                if (this.f26723e.apply(next)) {
                    return next;
                }
            }
            return a();
        }
    }

    class g extends w5 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.d f26724b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Iterator it, com.google.common.base.d dVar) {
            super(it);
            this.f26724b = dVar;
        }

        @Override // com.google.common.collect.w5
        Object a(Object obj) {
            return this.f26724b.apply(obj);
        }
    }

    class h implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f26726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f26727c;

        h(int i10, Iterator it) {
            this.f26726b = i10;
            this.f26727c = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26725a < this.f26726b && this.f26727c.hasNext();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f26725a++;
            return this.f26727c.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f26727c.remove();
        }
    }

    class i extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f26728a;

        i(Iterator it) {
            this.f26728a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26728a.hasNext();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            ?? next = this.f26728a.next();
            this.f26728a.remove();
            return next;
        }

        public String toString() {
            return "Iterators.consumingIterator(...)";
        }
    }

    class j extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Enumeration f26729a;

        j(Enumeration enumeration) {
            this.f26729a = enumeration;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26729a.hasMoreElements();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            return this.f26729a.nextElement();
        }
    }

    private static final class k extends com.google.common.collect.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final a6 f26730e = new k(new Object[0], 0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object[] f26731c;

        k(Object[] objArr, int i10) {
            super(objArr.length, i10);
            this.f26731c = objArr;
        }

        @Override // com.google.common.collect.a
        protected Object get(int i10) {
            return this.f26731c[i10];
        }
    }

    private static class l implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator f26732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator f26733b = Iterators.e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator f26734c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Deque f26735e;

        l(Iterator it) {
            this.f26734c = (Iterator) Preconditions.checkNotNull(it);
        }

        private Iterator a() {
            while (true) {
                Iterator it = this.f26734c;
                if (it != null && it.hasNext()) {
                    return this.f26734c;
                }
                Deque deque = this.f26735e;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.f26734c = (Iterator) this.f26735e.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) Preconditions.checkNotNull(this.f26733b)).hasNext()) {
                Iterator itA = a();
                this.f26734c = itA;
                if (itA == null) {
                    return false;
                }
                Iterator it = (Iterator) itA.next();
                this.f26733b = it;
                if (it instanceof l) {
                    l lVar = (l) it;
                    this.f26733b = lVar.f26733b;
                    if (this.f26735e == null) {
                        this.f26735e = new ArrayDeque();
                    }
                    this.f26735e.addFirst(this.f26734c);
                    if (lVar.f26735e != null) {
                        while (!lVar.f26735e.isEmpty()) {
                            this.f26735e.addFirst((Iterator) lVar.f26735e.removeLast());
                        }
                    }
                    this.f26734c = lVar.f26734c;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator it = this.f26733b;
            this.f26732a = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator it = this.f26732a;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.f26732a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class m extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Queue f26736a;

        public m(Iterable<? extends Iterator<Object>> iterable, final Comparator<Object> comparator) {
            this.f26736a = new PriorityQueue(2, new Comparator() { // from class: com.google.common.collect.d4
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Iterators.m.b(comparator, (u4) obj, (u4) obj2);
                }
            });
            for (Iterator<Object> it : iterable) {
                if (it.hasNext()) {
                    this.f26736a.add(Iterators.peekingIterator(it));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int b(Comparator comparator, u4 u4Var, u4 u4Var2) {
            return comparator.compare(u4Var.peek(), u4Var2.peek());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f26736a.isEmpty();
        }

        @Override // java.util.Iterator
        public Object next() {
            u4 u4Var = (u4) this.f26736a.remove();
            Object next = u4Var.next();
            if (u4Var.hasNext()) {
                this.f26736a.add(u4Var);
            }
            return next;
        }
    }

    private static class n implements u4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f26737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f26738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f26739c;

        public n(Iterator<Object> it) {
            this.f26737a = (Iterator) Preconditions.checkNotNull(it);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26738b || this.f26737a.hasNext();
        }

        @Override // com.google.common.collect.u4, java.util.Iterator
        public Object next() {
            if (!this.f26738b) {
                return this.f26737a.next();
            }
            Object objA = r4.a(this.f26739c);
            this.f26738b = false;
            this.f26739c = null;
            return objA;
        }

        @Override // com.google.common.collect.u4
        public Object peek() {
            if (!this.f26738b) {
                this.f26739c = this.f26737a.next();
                this.f26738b = true;
            }
            return r4.a(this.f26739c);
        }

        @Override // com.google.common.collect.u4, java.util.Iterator
        public void remove() {
            Preconditions.checkState(!this.f26738b, "Can't remove after you've peeked at next");
            this.f26737a.remove();
        }
    }

    private static final class o extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f26740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f26741b;

        o(Object obj) {
            this.f26740a = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f26741b;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f26741b) {
                throw new NoSuchElementException();
            }
            this.f26741b = true;
            return this.f26740a;
        }
    }

    static void a(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IndexOutOfBoundsException("position (" + i10 + ") must not be negative");
    }

    public static <T> boolean addAll(Collection<T> collection, Iterator<? extends T> it) {
        Preconditions.checkNotNull(collection);
        Preconditions.checkNotNull(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static int advance(Iterator<?> it, int i10) {
        Preconditions.checkNotNull(it);
        int i11 = 0;
        Preconditions.checkArgument(i10 >= 0, "numberToAdvance must be nonnegative");
        while (i11 < i10 && it.hasNext()) {
            it.next();
            i11++;
        }
        return i11;
    }

    public static <T> boolean all(Iterator<T> it, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar);
        while (it.hasNext()) {
            if (!iVar.apply(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean any(Iterator<T> it, com.google.common.base.i iVar) {
        return indexOf(it, iVar) != -1;
    }

    public static <T> Enumeration<T> asEnumeration(Iterator<T> it) {
        Preconditions.checkNotNull(it);
        return new a(it);
    }

    static void b(Iterator it) {
        Preconditions.checkNotNull(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    static Iterator c(Iterator... itArr) {
        for (Iterator it : (Iterator[]) Preconditions.checkNotNull(itArr)) {
            Preconditions.checkNotNull(it);
        }
        return concat(d(itArr));
    }

    public static <T> Iterator<T> concat(Iterator<? extends T> it, Iterator<? extends T> it2) {
        Preconditions.checkNotNull(it);
        Preconditions.checkNotNull(it2);
        return concat(d(it, it2));
    }

    public static <T> Iterator<T> consumingIterator(Iterator<T> it) {
        Preconditions.checkNotNull(it);
        return new i(it);
    }

    public static boolean contains(Iterator<?> it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> Iterator<T> cycle(Iterable<T> iterable) {
        Preconditions.checkNotNull(iterable);
        return new c(iterable);
    }

    private static Iterator d(Iterator... itArr) {
        return new d(itArr);
    }

    static z5 e() {
        return f();
    }

    public static boolean elementsEqual(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !com.google.common.base.Objects.equal(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    static a6 f() {
        return k.f26730e;
    }

    public static <T> z5 filter(Iterator<T> it, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(it);
        Preconditions.checkNotNull(iVar);
        return new f(it, iVar);
    }

    public static <T> T find(Iterator<T> it, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(it);
        Preconditions.checkNotNull(iVar);
        while (it.hasNext()) {
            T next = it.next();
            if (iVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @SafeVarargs
    public static <T> z5 forArray(T... tArr) {
        return h(tArr, 0);
    }

    public static <T> z5 forEnumeration(Enumeration<T> enumeration) {
        Preconditions.checkNotNull(enumeration);
        return new j(enumeration);
    }

    public static int frequency(Iterator<?> it, Object obj) {
        int i10 = 0;
        while (contains(it, obj)) {
            i10++;
        }
        return i10;
    }

    static Iterator g() {
        return EmptyModifiableIterator.INSTANCE;
    }

    public static <T> T get(Iterator<T> it, int i10) {
        a(i10);
        int iAdvance = advance(it, i10);
        if (it.hasNext()) {
            return it.next();
        }
        throw new IndexOutOfBoundsException("position (" + i10 + ") must be less than the number of elements that remained (" + iAdvance + ")");
    }

    public static <T> T getLast(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static <T> T getNext(Iterator<? extends T> it, T t10) {
        return it.hasNext() ? it.next() : t10;
    }

    public static <T> T getOnlyElement(Iterator<T> it) {
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("expected one element but was: <");
        sb2.append(next);
        for (int i10 = 0; i10 < 4 && it.hasNext(); i10++) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        if (it.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append('>');
        throw new IllegalArgumentException(sb2.toString());
    }

    static a6 h(Object[] objArr, int i10) {
        if (objArr.length != 0) {
            return new k(objArr, i10);
        }
        Preconditions.checkPositionIndex(i10, objArr.length);
        return f();
    }

    private static z5 i(Iterator it, int i10, boolean z10) {
        Preconditions.checkNotNull(it);
        Preconditions.checkArgument(i10 > 0);
        return new e(it, i10, z10);
    }

    public static <T> int indexOf(Iterator<T> it, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar, "predicate");
        int i10 = 0;
        while (it.hasNext()) {
            if (iVar.apply(it.next())) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    static Object j(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    public static <T> Iterator<T> limit(Iterator<T> it, int i10) {
        Preconditions.checkNotNull(it);
        Preconditions.checkArgument(i10 >= 0, "limit is negative");
        return new h(i10, it);
    }

    public static <T> z5 mergeSorted(Iterable<? extends Iterator<? extends T>> iterable, Comparator<? super T> comparator) {
        Preconditions.checkNotNull(iterable, "iterators");
        Preconditions.checkNotNull(comparator, "comparator");
        return new m(iterable, comparator);
    }

    public static <T> z5 paddedPartition(Iterator<T> it, int i10) {
        return i(it, i10, true);
    }

    public static <T> z5 partition(Iterator<T> it, int i10) {
        return i(it, i10, false);
    }

    public static <T> u4 peekingIterator(Iterator<? extends T> it) {
        return it instanceof n ? (n) it : new n(it);
    }

    public static boolean removeAll(Iterator<?> it, Collection<?> collection) {
        Preconditions.checkNotNull(collection);
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> boolean removeIf(Iterator<T> it, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar);
        boolean z10 = false;
        while (it.hasNext()) {
            if (iVar.apply(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean retainAll(Iterator<?> it, Collection<?> collection) {
        Preconditions.checkNotNull(collection);
        boolean z10 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static <T> z5 singletonIterator(T t10) {
        return new o(t10);
    }

    public static int size(Iterator<?> it) {
        long j10 = 0;
        while (it.hasNext()) {
            it.next();
            j10++;
        }
        return Ints.saturatedCast(j10);
    }

    public static <T> T[] toArray(Iterator<? extends T> it, Class<T> cls) {
        return (T[]) Iterables.toArray(Lists.newArrayList(it), cls);
    }

    public static String toString(Iterator<?> it) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        boolean z10 = true;
        while (it.hasNext()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(it.next());
            z10 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }

    public static <F, T> Iterator<T> transform(Iterator<F> it, com.google.common.base.d dVar) {
        Preconditions.checkNotNull(dVar);
        return new g(it, dVar);
    }

    public static <T> Optional<T> tryFind(Iterator<T> it, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(it);
        Preconditions.checkNotNull(iVar);
        while (it.hasNext()) {
            T next = it.next();
            if (iVar.apply(next)) {
                return Optional.of(next);
            }
        }
        return Optional.absent();
    }

    public static <T> z5 unmodifiableIterator(Iterator<? extends T> it) {
        Preconditions.checkNotNull(it);
        return it instanceof z5 ? (z5) it : new b(it);
    }

    @SafeVarargs
    public static <T> Iterator<T> cycle(T... tArr) {
        return cycle(Lists.newArrayList(tArr));
    }

    public static <T> T getLast(Iterator<? extends T> it, T t10) {
        return it.hasNext() ? (T) getLast(it) : t10;
    }

    public static <T> Iterator<T> concat(Iterator<? extends T> it, Iterator<? extends T> it2, Iterator<? extends T> it3) {
        Preconditions.checkNotNull(it);
        Preconditions.checkNotNull(it2);
        Preconditions.checkNotNull(it3);
        return concat(d(it, it2, it3));
    }

    public static <T> z5 filter(Iterator<?> it, Class<T> cls) {
        return filter(it, Predicates.instanceOf(cls));
    }

    @Deprecated
    public static <T> u4 peekingIterator(u4 u4Var) {
        return (u4) Preconditions.checkNotNull(u4Var);
    }

    @Deprecated
    public static <T> z5 unmodifiableIterator(z5 z5Var) {
        return (z5) Preconditions.checkNotNull(z5Var);
    }

    public static <T> T get(Iterator<? extends T> it, int i10, T t10) {
        a(i10);
        advance(it, i10);
        return (T) getNext(it, t10);
    }

    public static <T> T find(Iterator<? extends T> it, com.google.common.base.i iVar, T t10) {
        Preconditions.checkNotNull(it);
        Preconditions.checkNotNull(iVar);
        while (it.hasNext()) {
            T next = it.next();
            if (iVar.apply(next)) {
                return next;
            }
        }
        return t10;
    }

    public static <T> Iterator<T> concat(Iterator<? extends T> it, Iterator<? extends T> it2, Iterator<? extends T> it3, Iterator<? extends T> it4) {
        Preconditions.checkNotNull(it);
        Preconditions.checkNotNull(it2);
        Preconditions.checkNotNull(it3);
        Preconditions.checkNotNull(it4);
        return concat(d(it, it2, it3, it4));
    }

    public static <T> T getOnlyElement(Iterator<? extends T> it, T t10) {
        return it.hasNext() ? (T) getOnlyElement(it) : t10;
    }

    @SafeVarargs
    public static <T> Iterator<T> concat(Iterator<? extends T>... itArr) {
        return c((Iterator[]) Arrays.copyOf(itArr, itArr.length));
    }

    public static <T> Iterator<T> concat(Iterator<? extends Iterator<? extends T>> it) {
        return new l(it);
    }
}
