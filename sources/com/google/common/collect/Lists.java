package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class Lists {

    private static class OnePlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;
        final E first;
        final E[] rest;

        /* JADX WARN: Multi-variable type inference failed */
        OnePlusArrayList(Object obj, Object[] objArr) {
            this.first = obj;
            this.rest = (E[]) ((Object[]) Preconditions.checkNotNull(objArr));
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i10) {
            Preconditions.checkElementIndex(i10, size());
            return i10 == 0 ? this.first : this.rest[i10 - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.saturatedAdd(this.rest.length, 1);
        }
    }

    private static final class StringAsImmutableList extends ImmutableList<Character> {
        private final String string;

        StringAsImmutableList(String str) {
            this.string = str;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Character) {
                return this.string.indexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Character) {
                return this.string.lastIndexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.string.length();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return super.writeReplace();
        }

        @Override // java.util.List
        public Character get(int i10) {
            Preconditions.checkElementIndex(i10, size());
            return Character.valueOf(this.string.charAt(i10));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<Character> subList(int i10, int i11) {
            Preconditions.checkPositionIndexes(i10, i11, size());
            return Lists.charactersOf(this.string.substring(i10, i11));
        }
    }

    private static class TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final List<F> fromList;
        final com.google.common.base.d function;

        class a extends x5 {
            a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.w5
            Object a(Object obj) {
                return TransformingRandomAccessList.this.function.apply(obj);
            }
        }

        TransformingRandomAccessList(List list, com.google.common.base.d dVar) {
            this.fromList = (List) Preconditions.checkNotNull(list);
            this.function = (com.google.common.base.d) Preconditions.checkNotNull(dVar);
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i10) {
            return (T) this.function.apply(this.fromList.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new a(this.fromList.listIterator(i10));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i10) {
            return (T) this.function.apply(this.fromList.remove(i10));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i10, int i11) {
            this.fromList.subList(i10, i11).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    private static class TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;
        final List<F> fromList;
        final com.google.common.base.d function;

        class a extends x5 {
            a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.w5
            Object a(Object obj) {
                return TransformingSequentialList.this.function.apply(obj);
            }
        }

        TransformingSequentialList(List list, com.google.common.base.d dVar) {
            this.fromList = (List) Preconditions.checkNotNull(list);
            this.function = (com.google.common.base.d) Preconditions.checkNotNull(dVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new a(this.fromList.listIterator(i10));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i10, int i11) {
            this.fromList.subList(i10, i11).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    private static class TwoPlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;
        final E first;
        final E[] rest;
        final E second;

        /* JADX WARN: Multi-variable type inference failed */
        TwoPlusArrayList(Object obj, Object obj2, Object[] objArr) {
            this.first = obj;
            this.second = obj2;
            this.rest = (E[]) ((Object[]) Preconditions.checkNotNull(objArr));
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i10) {
            if (i10 == 0) {
                return this.first;
            }
            if (i10 == 1) {
                return this.second;
            }
            Preconditions.checkElementIndex(i10, size());
            return this.rest[i10 - 2];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.saturatedAdd(this.rest.length, 2);
        }
    }

    private static final class a extends AbstractList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f26798a;

        a(CharSequence charSequence) {
            this.f26798a = charSequence;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26798a.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public Character get(int i10) {
            Preconditions.checkElementIndex(i10, size());
            return Character.valueOf(this.f26798a.charAt(i10));
        }
    }

    private static class b extends AbstractList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f26799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f26800b;

        b(List list, int i10) {
            this.f26799a = list;
            this.f26800b = i10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f26799a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.divide(this.f26799a.size(), this.f26800b, RoundingMode.CEILING);
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Object> get(int i10) {
            Preconditions.checkElementIndex(i10, size());
            int i11 = this.f26800b;
            int i12 = i10 * i11;
            return this.f26799a.subList(i12, Math.min(i11 + i12, this.f26799a.size()));
        }
    }

    private static class c extends b implements RandomAccess {
        c(List list, int i10) {
            super(list, i10);
        }
    }

    private static class d extends e implements RandomAccess {
        d(List list) {
            super(list);
        }
    }

    private static class e extends AbstractList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f26801a;

        class a implements ListIterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f26802a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ListIterator f26803b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f26804c;

            a(e eVar, ListIterator listIterator) {
                this.f26803b = listIterator;
                this.f26804c = eVar;
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                this.f26803b.add(obj);
                this.f26803b.previous();
                this.f26802a = false;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f26803b.hasPrevious();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f26803b.hasNext();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f26802a = true;
                return this.f26803b.previous();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f26804c.e(this.f26803b.nextIndex());
            }

            @Override // java.util.ListIterator
            public Object previous() {
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f26802a = true;
                return this.f26803b.next();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return nextIndex() - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                l2.e(this.f26802a);
                this.f26803b.remove();
                this.f26802a = false;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                Preconditions.checkState(this.f26802a);
                this.f26803b.set(obj);
            }
        }

        e(List list) {
            this.f26801a = (List) Preconditions.checkNotNull(list);
        }

        private int d(int i10) {
            int size = size();
            Preconditions.checkElementIndex(i10, size);
            return (size - 1) - i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int e(int i10) {
            int size = size();
            Preconditions.checkPositionIndex(i10, size);
            return size - i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, Object obj) {
            this.f26801a.add(e(i10), obj);
        }

        List c() {
            return this.f26801a;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f26801a.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            return this.f26801a.get(d(i10));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<Object> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<Object> listIterator(int i10) {
            return new a(this, this.f26801a.listIterator(e(i10)));
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i10) {
            return this.f26801a.remove(d(i10));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i10, int i11) {
            subList(i10, i11).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i10, Object obj) {
            return this.f26801a.set(d(i10), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26801a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Object> subList(int i10, int i11) {
            Preconditions.checkPositionIndexes(i10, i11, size());
            return Lists.reverse(this.f26801a.subList(e(i11), e(i10)));
        }
    }

    static List a(Iterable iterable) {
        return (List) iterable;
    }

    public static <E> List<E> asList(E e10, E[] eArr) {
        return new OnePlusArrayList(e10, eArr);
    }

    static int b(int i10) {
        l2.b(i10, "arraySize");
        return Ints.saturatedCast(((long) i10) + 5 + ((long) (i10 / 10)));
    }

    static boolean c(List list, Object obj) {
        if (obj == Preconditions.checkNotNull(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return Iterators.elementsEqual(list.iterator(), list2.iterator());
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!Objects.equal(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static <B> List<List<B>> cartesianProduct(List<? extends List<? extends B>> list) {
        return CartesianList.c(list);
    }

    public static ImmutableList<Character> charactersOf(String str) {
        return new StringAsImmutableList((String) Preconditions.checkNotNull(str));
    }

    static int d(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return e(list, obj);
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (Objects.equal(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    private static int e(List list, Object obj) {
        int size = list.size();
        int i10 = 0;
        if (obj == null) {
            while (i10 < size) {
                if (list.get(i10) == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        while (i10 < size) {
            if (obj.equals(list.get(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    static int f(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return g(list, obj);
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (Objects.equal(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    private static int g(List list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    public static <E> ArrayList<E> newArrayList() {
        return new ArrayList<>();
    }

    public static <E> ArrayList<E> newArrayListWithCapacity(int i10) {
        l2.b(i10, "initialArraySize");
        return new ArrayList<>(i10);
    }

    public static <E> ArrayList<E> newArrayListWithExpectedSize(int i10) {
        return new ArrayList<>(b(i10));
    }

    public static <E> CopyOnWriteArrayList<E> newCopyOnWriteArrayList() {
        return new CopyOnWriteArrayList<>();
    }

    public static <E> LinkedList<E> newLinkedList() {
        return new LinkedList<>();
    }

    public static <T> List<List<T>> partition(List<T> list, int i10) {
        Preconditions.checkNotNull(list);
        Preconditions.checkArgument(i10 > 0);
        return list instanceof RandomAccess ? new c(list, i10) : new b(list, i10);
    }

    public static <T> List<T> reverse(List<T> list) {
        return list instanceof ImmutableList ? ((ImmutableList) list).reverse() : list instanceof e ? ((e) list).c() : list instanceof RandomAccess ? new d(list) : new e(list);
    }

    public static <F, T> List<T> transform(List<F> list, com.google.common.base.d dVar) {
        return list instanceof RandomAccess ? new TransformingRandomAccessList(list, dVar) : new TransformingSequentialList(list, dVar);
    }

    public static <E> List<E> asList(E e10, E e11, E[] eArr) {
        return new TwoPlusArrayList(e10, e11, eArr);
    }

    @SafeVarargs
    public static <B> List<List<B>> cartesianProduct(List<? extends B>... listArr) {
        return cartesianProduct(Arrays.asList(listArr));
    }

    public static List<Character> charactersOf(CharSequence charSequence) {
        return new a((CharSequence) Preconditions.checkNotNull(charSequence));
    }

    @SafeVarargs
    public static <E> ArrayList<E> newArrayList(E... eArr) {
        Preconditions.checkNotNull(eArr);
        ArrayList<E> arrayList = new ArrayList<>(b(eArr.length));
        Collections.addAll(arrayList, eArr);
        return arrayList;
    }

    public static <E> CopyOnWriteArrayList<E> newCopyOnWriteArrayList(Iterable<? extends E> iterable) {
        return new CopyOnWriteArrayList<>(iterable instanceof Collection ? (Collection) iterable : newArrayList(iterable));
    }

    public static <E> LinkedList<E> newLinkedList(Iterable<? extends E> iterable) {
        LinkedList<E> linkedListNewLinkedList = newLinkedList();
        Iterables.addAll(linkedListNewLinkedList, iterable);
        return linkedListNewLinkedList;
    }

    public static <E> ArrayList<E> newArrayList(Iterable<? extends E> iterable) {
        Preconditions.checkNotNull(iterable);
        if (iterable instanceof Collection) {
            return new ArrayList<>((Collection) iterable);
        }
        return newArrayList(iterable.iterator());
    }

    public static <E> ArrayList<E> newArrayList(Iterator<? extends E> it) {
        ArrayList<E> arrayListNewArrayList = newArrayList();
        Iterators.addAll(arrayListNewArrayList, it);
        return arrayListNewArrayList;
    }
}
