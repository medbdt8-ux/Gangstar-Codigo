package com.google.common.collect;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class Iterables {

    class a extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26691b;

        a(Iterable iterable) {
            this.f26691b = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.cycle(this.f26691b);
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return this.f26691b.toString() + " (cycled)";
        }
    }

    class b extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26693c;

        b(Iterable iterable, int i10) {
            this.f26692b = iterable;
            this.f26693c = i10;
        }

        @Override // java.lang.Iterable
        public Iterator<List<T>> iterator() {
            return Iterators.partition(this.f26692b.iterator(), this.f26693c);
        }
    }

    class c extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26695c;

        c(Iterable iterable, int i10) {
            this.f26694b = iterable;
            this.f26695c = i10;
        }

        @Override // java.lang.Iterable
        public Iterator<List<T>> iterator() {
            return Iterators.paddedPartition(this.f26694b.iterator(), this.f26695c);
        }
    }

    class d extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.i f26697c;

        d(Iterable iterable, com.google.common.base.i iVar) {
            this.f26696b = iterable;
            this.f26697c = iVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.filter(this.f26696b.iterator(), this.f26697c);
        }
    }

    class e extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.d f26699c;

        e(Iterable iterable, com.google.common.base.d dVar) {
            this.f26698b = iterable;
            this.f26699c = dVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.transform(this.f26698b.iterator(), this.f26699c);
        }
    }

    class f extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26701c;

        class a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f26702a = true;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Iterator f26703b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ f f26704c;

            a(f fVar, Iterator it) {
                this.f26703b = it;
                this.f26704c = fVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f26703b.hasNext();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
            @Override // java.util.Iterator
            public T next() {
                ?? next = this.f26703b.next();
                this.f26702a = false;
                return next;
            }

            @Override // java.util.Iterator
            public void remove() {
                l2.e(!this.f26702a);
                this.f26703b.remove();
            }
        }

        f(Iterable iterable, int i10) {
            this.f26700b = iterable;
            this.f26701c = i10;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable iterable = this.f26700b;
            if (iterable instanceof List) {
                List list = (List) iterable;
                return list.subList(Math.min(list.size(), this.f26701c), list.size()).iterator();
            }
            Iterator it = iterable.iterator();
            Iterators.advance(it, this.f26701c);
            return new a(this, it);
        }
    }

    class g extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26706c;

        g(Iterable iterable, int i10) {
            this.f26705b = iterable;
            this.f26706c = i10;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.limit(this.f26705b.iterator(), this.f26706c);
        }
    }

    class h extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26707b;

        h(Iterable iterable) {
            this.f26707b = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable iterable = this.f26707b;
            return iterable instanceof Queue ? new r2((Queue) iterable) : Iterators.consumingIterator(iterable.iterator());
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return "Iterables.consumingIterable(...)";
        }
    }

    class i extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Comparator f26709c;

        i(Iterable iterable, Comparator comparator) {
            this.f26708b = iterable;
            this.f26709c = comparator;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.mergeSorted(Iterables.transform(this.f26708b, new c3()), this.f26709c);
        }
    }

    private static final class j extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterable f26710b;

        /* synthetic */ j(Iterable iterable, a aVar) {
            this(iterable);
        }

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return Iterators.unmodifiableIterator(this.f26710b.iterator());
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return this.f26710b.toString();
        }

        private j(Iterable iterable) {
            this.f26710b = iterable;
        }
    }

    private static Collection a(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : Lists.newArrayList(iterable.iterator());
    }

    public static <T> boolean addAll(Collection<T> collection, Iterable<? extends T> iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : Iterators.addAll(collection, ((Iterable) Preconditions.checkNotNull(iterable)).iterator());
    }

    public static <T> boolean all(Iterable<T> iterable, com.google.common.base.i iVar) {
        return Iterators.all(iterable.iterator(), iVar);
    }

    public static <T> boolean any(Iterable<T> iterable, com.google.common.base.i iVar) {
        return Iterators.any(iterable.iterator(), iVar);
    }

    private static Object b(List list) {
        return list.get(list.size() - 1);
    }

    static Object c(Iterable iterable, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iVar);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (iVar.apply(next)) {
                it.remove();
                return next;
            }
        }
        return null;
    }

    public static <T> Iterable<T> concat(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return FluentIterable.concat(iterable, iterable2);
    }

    public static <T> Iterable<T> consumingIterable(Iterable<T> iterable) {
        Preconditions.checkNotNull(iterable);
        return new h(iterable);
    }

    public static boolean contains(Iterable<? extends Object> iterable, Object obj) {
        return iterable instanceof Collection ? Collections2.f((Collection) iterable, obj) : Iterators.contains(iterable.iterator(), obj);
    }

    public static <T> Iterable<T> cycle(Iterable<T> iterable) {
        Preconditions.checkNotNull(iterable);
        return new a(iterable);
    }

    private static boolean d(List list, com.google.common.base.i iVar) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < list.size()) {
            Object obj = list.get(i10);
            if (!iVar.apply(obj)) {
                if (i10 > i11) {
                    try {
                        list.set(i11, obj);
                    } catch (IllegalArgumentException unused) {
                        e(list, iVar, i11, i10);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        e(list, iVar, i11, i10);
                        return true;
                    }
                }
                i11++;
            }
            i10++;
        }
        list.subList(i11, list.size()).clear();
        return i10 != i11;
    }

    private static void e(List list, com.google.common.base.i iVar, int i10, int i11) {
        for (int size = list.size() - 1; size > i11; size--) {
            if (iVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            list.remove(i12);
        }
    }

    public static boolean elementsEqual(Iterable<?> iterable, Iterable<?> iterable2) {
        if ((iterable instanceof Collection) && (iterable2 instanceof Collection) && ((Collection) iterable).size() != ((Collection) iterable2).size()) {
            return false;
        }
        return Iterators.elementsEqual(iterable.iterator(), iterable2.iterator());
    }

    static Object[] f(Iterable iterable) {
        return a(iterable).toArray();
    }

    public static <T> Iterable<T> filter(Iterable<T> iterable, com.google.common.base.i iVar) {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkNotNull(iVar);
        return new d(iterable, iVar);
    }

    public static <T> T find(Iterable<T> iterable, com.google.common.base.i iVar) {
        return (T) Iterators.find(iterable.iterator(), iVar);
    }

    public static int frequency(Iterable<?> iterable, Object obj) {
        return iterable instanceof q4 ? ((q4) iterable).count(obj) : iterable instanceof Set ? ((Set) iterable).contains(obj) ? 1 : 0 : Iterators.frequency(iterable.iterator(), obj);
    }

    static Object[] g(Iterable iterable, Object[] objArr) {
        return a(iterable).toArray(objArr);
    }

    public static <T> T get(Iterable<T> iterable, int i10) {
        Preconditions.checkNotNull(iterable);
        return iterable instanceof List ? (T) ((List) iterable).get(i10) : (T) Iterators.get(iterable.iterator(), i10);
    }

    public static <T> T getFirst(Iterable<? extends T> iterable, T t10) {
        return (T) Iterators.getNext(iterable.iterator(), t10);
    }

    public static <T> T getLast(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) Iterators.getLast(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) b(list);
    }

    public static <T> T getOnlyElement(Iterable<T> iterable) {
        return (T) Iterators.getOnlyElement(iterable.iterator());
    }

    public static <T> int indexOf(Iterable<T> iterable, com.google.common.base.i iVar) {
        return Iterators.indexOf(iterable.iterator(), iVar);
    }

    public static boolean isEmpty(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    public static <T> Iterable<T> limit(Iterable<T> iterable, int i10) {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkArgument(i10 >= 0, "limit is negative");
        return new g(iterable, i10);
    }

    public static <T> Iterable<T> mergeSorted(Iterable<? extends Iterable<? extends T>> iterable, Comparator<? super T> comparator) {
        Preconditions.checkNotNull(iterable, "iterables");
        Preconditions.checkNotNull(comparator, "comparator");
        return new j(new i(iterable, comparator), null);
    }

    public static <T> Iterable<List<T>> paddedPartition(Iterable<T> iterable, int i10) {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkArgument(i10 > 0);
        return new c(iterable, i10);
    }

    public static <T> Iterable<List<T>> partition(Iterable<T> iterable, int i10) {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkArgument(i10 > 0);
        return new b(iterable, i10);
    }

    public static boolean removeAll(Iterable<?> iterable, Collection<?> collection) {
        return iterable instanceof Collection ? ((Collection) iterable).removeAll((Collection) Preconditions.checkNotNull(collection)) : Iterators.removeAll(iterable.iterator(), collection);
    }

    public static <T> boolean removeIf(Iterable<T> iterable, com.google.common.base.i iVar) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? d((List) iterable, (com.google.common.base.i) Preconditions.checkNotNull(iVar)) : Iterators.removeIf(iterable.iterator(), iVar);
    }

    public static boolean retainAll(Iterable<?> iterable, Collection<?> collection) {
        return iterable instanceof Collection ? ((Collection) iterable).retainAll((Collection) Preconditions.checkNotNull(collection)) : Iterators.retainAll(iterable.iterator(), collection);
    }

    public static int size(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).size() : Iterators.size(iterable.iterator());
    }

    public static <T> Iterable<T> skip(Iterable<T> iterable, int i10) {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkArgument(i10 >= 0, "number to skip cannot be negative");
        return new f(iterable, i10);
    }

    public static <T> T[] toArray(Iterable<? extends T> iterable, Class<T> cls) {
        return (T[]) g(iterable, ObjectArrays.newArray(cls, 0));
    }

    public static String toString(Iterable<?> iterable) {
        return Iterators.toString(iterable.iterator());
    }

    public static <F, T> Iterable<T> transform(Iterable<F> iterable, com.google.common.base.d dVar) {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkNotNull(dVar);
        return new e(iterable, dVar);
    }

    public static <T> Optional<T> tryFind(Iterable<T> iterable, com.google.common.base.i iVar) {
        return Iterators.tryFind(iterable.iterator(), iVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Iterable<T> unmodifiableIterable(Iterable<? extends T> iterable) {
        Preconditions.checkNotNull(iterable);
        return ((iterable instanceof j) || (iterable instanceof ImmutableCollection)) ? iterable : new j(iterable, null);
    }

    public static <T> Iterable<T> concat(Iterable<? extends T> iterable, Iterable<? extends T> iterable2, Iterable<? extends T> iterable3) {
        return FluentIterable.concat(iterable, iterable2, iterable3);
    }

    public static <T> T find(Iterable<? extends T> iterable, com.google.common.base.i iVar, T t10) {
        return (T) Iterators.find(iterable.iterator(), iVar, t10);
    }

    public static <T> T getOnlyElement(Iterable<? extends T> iterable, T t10) {
        return (T) Iterators.getOnlyElement(iterable.iterator(), t10);
    }

    public static <T> Iterable<T> concat(Iterable<? extends T> iterable, Iterable<? extends T> iterable2, Iterable<? extends T> iterable3, Iterable<? extends T> iterable4) {
        return FluentIterable.concat(iterable, iterable2, iterable3, iterable4);
    }

    @SafeVarargs
    public static <T> Iterable<T> cycle(T... tArr) {
        return cycle(Lists.newArrayList(tArr));
    }

    @SafeVarargs
    public static <T> Iterable<T> concat(Iterable<? extends T>... iterableArr) {
        return FluentIterable.concat(iterableArr);
    }

    public static <T> Iterable<T> filter(Iterable<?> iterable, Class<T> cls) {
        Preconditions.checkNotNull(iterable);
        Preconditions.checkNotNull(cls);
        return filter(iterable, Predicates.instanceOf(cls));
    }

    @Deprecated
    public static <E> Iterable<E> unmodifiableIterable(ImmutableCollection<E> immutableCollection) {
        return (Iterable) Preconditions.checkNotNull(immutableCollection);
    }

    public static <T> Iterable<T> concat(Iterable<? extends Iterable<? extends T>> iterable) {
        return FluentIterable.concat(iterable);
    }

    public static <T> T get(Iterable<? extends T> iterable, int i10, T t10) {
        Preconditions.checkNotNull(iterable);
        Iterators.a(i10);
        if (iterable instanceof List) {
            List listA = Lists.a(iterable);
            return i10 < listA.size() ? (T) listA.get(i10) : t10;
        }
        Iterator<? extends T> it = iterable.iterator();
        Iterators.advance(it, i10);
        return (T) Iterators.getNext(it, t10);
    }

    public static <T> T getLast(Iterable<? extends T> iterable, T t10) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t10;
            }
            if (iterable instanceof List) {
                return (T) b(Lists.a(iterable));
            }
        }
        return (T) Iterators.getLast(iterable.iterator(), t10);
    }
}
