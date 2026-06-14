package io.odeeo.internal.w0;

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

/* JADX INFO: loaded from: classes10.dex */
public final class z1 {

    public static final class a extends AbstractList<Character> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f76248a;

        public a(CharSequence charSequence) {
            this.f76248a = charSequence;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f76248a.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public Character get(int i10) {
            io.odeeo.internal.v0.u.checkElementIndex(i10, size());
            return Character.valueOf(this.f76248a.charAt(i10));
        }
    }

    public static class b<E> extends AbstractList<E> implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E f76249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final E[] f76250b;

        public b(E e10, E[] eArr) {
            this.f76249a = e10;
            this.f76250b = (E[]) ((Object[]) io.odeeo.internal.v0.u.checkNotNull(eArr));
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i10) {
            io.odeeo.internal.v0.u.checkElementIndex(i10, size());
            return i10 == 0 ? this.f76249a : this.f76250b[i10 - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return io.odeeo.internal.x0.a.saturatedAdd(this.f76250b.length, 1);
        }
    }

    public static class c<T> extends AbstractList<List<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<T> f76251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f76252b;

        public c(List<T> list, int i10) {
            this.f76251a = list;
            this.f76252b = i10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f76251a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return io.odeeo.internal.x0.a.divide(this.f76251a.size(), this.f76252b, RoundingMode.CEILING);
        }

        @Override // java.util.AbstractList, java.util.List
        public List<T> get(int i10) {
            io.odeeo.internal.v0.u.checkElementIndex(i10, size());
            int i11 = this.f76252b;
            int i12 = i10 * i11;
            return this.f76251a.subList(i12, Math.min(i11 + i12, this.f76251a.size()));
        }
    }

    public static class d<T> extends c<T> implements RandomAccess {
        public d(List<T> list, int i10) {
            super(list, i10);
        }
    }

    public static class e<T> extends f<T> implements RandomAccess {
        public e(List<T> list) {
            super(list);
        }
    }

    public static class f<T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<T> f76253a;

        public class a implements ListIterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f76254a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ListIterator f76255b;

            public a(ListIterator listIterator) {
                this.f76255b = listIterator;
            }

            @Override // java.util.ListIterator
            public void add(T t10) {
                this.f76255b.add(t10);
                this.f76255b.previous();
                this.f76254a = false;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f76255b.hasPrevious();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f76255b.hasNext();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f76254a = true;
                return (T) this.f76255b.previous();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return f.this.b(this.f76255b.nextIndex());
            }

            @Override // java.util.ListIterator
            public T previous() {
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f76254a = true;
                return (T) this.f76255b.next();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return nextIndex() - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                r.a(this.f76254a);
                this.f76255b.remove();
                this.f76254a = false;
            }

            @Override // java.util.ListIterator
            public void set(T t10) {
                io.odeeo.internal.v0.u.checkState(this.f76254a);
                this.f76255b.set(t10);
            }
        }

        public f(List<T> list) {
            this.f76253a = (List) io.odeeo.internal.v0.u.checkNotNull(list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int b(int i10) {
            int size = size();
            io.odeeo.internal.v0.u.checkPositionIndex(i10, size);
            return size - i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, T t10) {
            this.f76253a.add(b(i10), t10);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f76253a.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i10) {
            return this.f76253a.get(a(i10));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new a(this.f76253a.listIterator(b(i10)));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i10) {
            return this.f76253a.remove(a(i10));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i10, int i11) {
            subList(i10, i11).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T set(int i10, T t10) {
            return this.f76253a.set(a(i10), t10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f76253a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<T> subList(int i10, int i11) {
            io.odeeo.internal.v0.u.checkPositionIndexes(i10, i11, size());
            return z1.reverse(this.f76253a.subList(b(i11), b(i10)));
        }

        public List<T> a() {
            return this.f76253a;
        }

        private int a(int i10) {
            int size = size();
            io.odeeo.internal.v0.u.checkElementIndex(i10, size);
            return (size - 1) - i10;
        }
    }

    public static final class g extends h1<Character> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f76257c;

        public g(String str) {
            this.f76257c = str;
        }

        @Override // io.odeeo.internal.w0.h1, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Character) {
                return this.f76257c.indexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // io.odeeo.internal.w0.d1
        public boolean isPartialView() {
            return false;
        }

        @Override // io.odeeo.internal.w0.h1, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Character) {
                return this.f76257c.lastIndexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f76257c.length();
        }

        @Override // java.util.List
        public Character get(int i10) {
            io.odeeo.internal.v0.u.checkElementIndex(i10, size());
            return Character.valueOf(this.f76257c.charAt(i10));
        }

        @Override // io.odeeo.internal.w0.h1, java.util.List
        public h1<Character> subList(int i10, int i11) {
            io.odeeo.internal.v0.u.checkPositionIndexes(i10, i11, size());
            return z1.charactersOf(this.f76257c.substring(i10, i11));
        }
    }

    public static class h<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<F> f76258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.v0.k<? super F, ? extends T> f76259b;

        public class a extends p3<F, T> {
            public a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // io.odeeo.internal.w0.o3
            public T a(F f10) {
                return h.this.f76259b.apply(f10);
            }
        }

        public h(List<F> list, io.odeeo.internal.v0.k<? super F, ? extends T> kVar) {
            this.f76258a = (List) io.odeeo.internal.v0.u.checkNotNull(list);
            this.f76259b = (io.odeeo.internal.v0.k) io.odeeo.internal.v0.u.checkNotNull(kVar);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f76258a.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i10) {
            return this.f76259b.apply(this.f76258a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f76258a.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new a(this.f76258a.listIterator(i10));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i10) {
            return this.f76259b.apply(this.f76258a.remove(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f76258a.size();
        }
    }

    public static class i<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<F> f76261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.v0.k<? super F, ? extends T> f76262b;

        public class a extends p3<F, T> {
            public a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // io.odeeo.internal.w0.o3
            public T a(F f10) {
                return i.this.f76262b.apply(f10);
            }
        }

        public i(List<F> list, io.odeeo.internal.v0.k<? super F, ? extends T> kVar) {
            this.f76261a = (List) io.odeeo.internal.v0.u.checkNotNull(list);
            this.f76262b = (io.odeeo.internal.v0.k) io.odeeo.internal.v0.u.checkNotNull(kVar);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f76261a.clear();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new a(this.f76261a.listIterator(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f76261a.size();
        }
    }

    public static class j<E> extends AbstractList<E> implements Serializable, RandomAccess {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E f76264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final E f76265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final E[] f76266c;

        public j(E e10, E e11, E[] eArr) {
            this.f76264a = e10;
            this.f76265b = e11;
            this.f76266c = (E[]) ((Object[]) io.odeeo.internal.v0.u.checkNotNull(eArr));
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i10) {
            if (i10 == 0) {
                return this.f76264a;
            }
            if (i10 == 1) {
                return this.f76265b;
            }
            io.odeeo.internal.v0.u.checkElementIndex(i10, size());
            return this.f76266c[i10 - 2];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return io.odeeo.internal.x0.a.saturatedAdd(this.f76266c.length, 2);
        }
    }

    public static int a(int i10) {
        r.a(i10, "arraySize");
        return io.odeeo.internal.y0.d.saturatedCast(((long) i10) + 5 + ((long) (i10 / 10)));
    }

    public static <E> List<E> asList(E e10, E[] eArr) {
        return new b(e10, eArr);
    }

    public static int b(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return c(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (io.odeeo.internal.v0.p.equal(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    public static int c(List<?> list, Object obj) {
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

    public static <B> List<List<B>> cartesianProduct(List<? extends List<? extends B>> list) {
        return q.a(list);
    }

    public static h1<Character> charactersOf(String str) {
        return new g((String) io.odeeo.internal.v0.u.checkNotNull(str));
    }

    public static int d(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return e(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (io.odeeo.internal.v0.p.equal(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public static int e(List<?> list, Object obj) {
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
        r.a(i10, "initialArraySize");
        return new ArrayList<>(i10);
    }

    public static <E> ArrayList<E> newArrayListWithExpectedSize(int i10) {
        return new ArrayList<>(a(i10));
    }

    public static <E> CopyOnWriteArrayList<E> newCopyOnWriteArrayList() {
        return new CopyOnWriteArrayList<>();
    }

    public static <E> LinkedList<E> newLinkedList() {
        return new LinkedList<>();
    }

    public static <T> List<List<T>> partition(List<T> list, int i10) {
        io.odeeo.internal.v0.u.checkNotNull(list);
        io.odeeo.internal.v0.u.checkArgument(i10 > 0);
        return list instanceof RandomAccess ? new d(list, i10) : new c(list, i10);
    }

    public static <T> List<T> reverse(List<T> list) {
        return list instanceof h1 ? ((h1) list).reverse() : list instanceof f ? ((f) list).a() : list instanceof RandomAccess ? new e(list) : new f(list);
    }

    public static <F, T> List<T> transform(List<F> list, io.odeeo.internal.v0.k<? super F, ? extends T> kVar) {
        return list instanceof RandomAccess ? new h(list, kVar) : new i(list, kVar);
    }

    public static <E> List<E> asList(E e10, E e11, E[] eArr) {
        return new j(e10, e11, eArr);
    }

    @SafeVarargs
    public static <B> List<List<B>> cartesianProduct(List<? extends B>... listArr) {
        return cartesianProduct(Arrays.asList(listArr));
    }

    public static List<Character> charactersOf(CharSequence charSequence) {
        return new a((CharSequence) io.odeeo.internal.v0.u.checkNotNull(charSequence));
    }

    @SafeVarargs
    public static <E> ArrayList<E> newArrayList(E... eArr) {
        io.odeeo.internal.v0.u.checkNotNull(eArr);
        ArrayList<E> arrayList = new ArrayList<>(a(eArr.length));
        Collections.addAll(arrayList, eArr);
        return arrayList;
    }

    public static <E> CopyOnWriteArrayList<E> newCopyOnWriteArrayList(Iterable<? extends E> iterable) {
        return new CopyOnWriteArrayList<>(iterable instanceof Collection ? s.a(iterable) : newArrayList(iterable));
    }

    public static <E> LinkedList<E> newLinkedList(Iterable<? extends E> iterable) {
        LinkedList<E> linkedListNewLinkedList = newLinkedList();
        v1.addAll(linkedListNewLinkedList, iterable);
        return linkedListNewLinkedList;
    }

    public static boolean a(List<?> list, Object obj) {
        if (obj == io.odeeo.internal.v0.u.checkNotNull(list)) {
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
            return w1.elementsEqual(list.iterator(), list2.iterator());
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!io.odeeo.internal.v0.p.equal(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static <E> ArrayList<E> newArrayList(Iterable<? extends E> iterable) {
        io.odeeo.internal.v0.u.checkNotNull(iterable);
        if (iterable instanceof Collection) {
            return new ArrayList<>(s.a(iterable));
        }
        return newArrayList(iterable.iterator());
    }

    public static <E> ArrayList<E> newArrayList(Iterator<? extends E> it) {
        ArrayList<E> arrayListNewArrayList = newArrayList();
        w1.addAll(arrayListNewArrayList, it);
        return arrayListNewArrayList;
    }

    public static <T> List<T> a(Iterable<T> iterable) {
        return (List) iterable;
    }
}
