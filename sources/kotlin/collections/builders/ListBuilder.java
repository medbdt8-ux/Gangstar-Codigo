package kotlin.collections.builders;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.b0;
import kotlin.collections.d;
import kotlin.collections.h;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pc.e;
import pc.f;

/* JADX INFO: loaded from: classes10.dex */
public final class ListBuilder<E> extends h implements List<E>, RandomAccess, Serializable, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f77618a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ListBuilder f77619b;

    @NotNull
    private E[] backing;
    private boolean isReadOnly;
    private int length;

    public static final class BuilderSubList<E> extends h implements List<E>, RandomAccess, Serializable, e {

        @NotNull
        private E[] backing;
        private int length;
        private final int offset;

        @Nullable
        private final BuilderSubList<E> parent;

        @NotNull
        private final ListBuilder<E> root;

        private static final class a implements ListIterator, f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final BuilderSubList f77620a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f77621b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f77622c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f77623e;

            public a(@NotNull BuilderSubList<Object> list, int i10) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.f77620a = list;
                this.f77621b = i10;
                this.f77622c = -1;
                this.f77623e = ((AbstractList) list).modCount;
            }

            private final void a() {
                if (((AbstractList) this.f77620a.root).modCount != this.f77623e) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                a();
                BuilderSubList builderSubList = this.f77620a;
                int i10 = this.f77621b;
                this.f77621b = i10 + 1;
                builderSubList.add(i10, obj);
                this.f77622c = -1;
                this.f77623e = ((AbstractList) this.f77620a).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f77621b < this.f77620a.length;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f77621b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                a();
                if (this.f77621b >= this.f77620a.length) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f77621b;
                this.f77621b = i10 + 1;
                this.f77622c = i10;
                return this.f77620a.backing[this.f77620a.offset + this.f77622c];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f77621b;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                a();
                int i10 = this.f77621b;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f77621b = i11;
                this.f77622c = i11;
                return this.f77620a.backing[this.f77620a.offset + this.f77622c];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f77621b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                a();
                int i10 = this.f77622c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f77620a.removeAt(i10);
                this.f77621b = this.f77622c;
                this.f77622c = -1;
                this.f77623e = ((AbstractList) this.f77620a).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                a();
                int i10 = this.f77622c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f77620a.set(i10, obj);
            }
        }

        public BuilderSubList(@NotNull E[] backing, int i10, int i11, @Nullable BuilderSubList<E> builderSubList, @NotNull ListBuilder<E> root) {
            Intrinsics.checkNotNullParameter(backing, "backing");
            Intrinsics.checkNotNullParameter(root, "root");
            this.backing = backing;
            this.offset = i10;
            this.length = i11;
            this.parent = builderSubList;
            this.root = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        private final void a(int i10, Collection collection, int i11) {
            j();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.a(i10, collection, i11);
            } else {
                this.root.a(i10, collection, i11);
            }
            this.backing = (E[]) ((ListBuilder) this.root).backing;
            this.length += i11;
        }

        private final void b(int i10, Object obj) {
            j();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.b(i10, obj);
            } else {
                this.root.b(i10, obj);
            }
            this.backing = (E[]) ((ListBuilder) this.root).backing;
            this.length++;
        }

        private final void d() {
            if (((AbstractList) this.root).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void g() {
            if (i()) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean h(List list) {
            return ListBuilderKt.a(this.backing, this.offset, this.length, list);
        }

        private final boolean i() {
            return ((ListBuilder) this.root).isReadOnly;
        }

        private final void j() {
            ((AbstractList) this).modCount++;
        }

        private final Object k(int i10) {
            j();
            BuilderSubList<E> builderSubList = this.parent;
            this.length--;
            return builderSubList != null ? builderSubList.k(i10) : this.root.j(i10);
        }

        private final void l(int i10, int i11) {
            if (i11 > 0) {
                j();
            }
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.l(i10, i11);
            } else {
                this.root.k(i10, i11);
            }
            this.length -= i11;
        }

        private final int m(int i10, int i11, Collection collection, boolean z10) {
            BuilderSubList<E> builderSubList = this.parent;
            int iM = builderSubList != null ? builderSubList.m(i10, i11, collection, z10) : this.root.l(i10, i11, collection, z10);
            if (iM > 0) {
                j();
            }
            this.length -= iM;
            return iM;
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() throws NotSerializableException {
            if (i()) {
                return new SerializedCollection(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(E e10) {
            g();
            d();
            b(this.offset + this.length, e10);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(@NotNull Collection<? extends E> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            g();
            d();
            int size = elements.size();
            a(this.offset + this.length, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            g();
            d();
            l(this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@Nullable Object obj) {
            d();
            return obj == this || ((obj instanceof List) && h((List) obj));
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i10) {
            d();
            d.Companion.checkElementIndex$kotlin_stdlib(i10, this.length);
            return this.backing[this.offset + i10];
        }

        @Override // kotlin.collections.h
        public int getSize() {
            d();
            return this.length;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            d();
            return ListBuilderKt.b(this.backing, this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            d();
            for (int i10 = 0; i10 < this.length; i10++) {
                if (Intrinsics.areEqual(this.backing[this.offset + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            d();
            return this.length == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        @NotNull
        public Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            d();
            for (int i10 = this.length - 1; i10 >= 0; i10--) {
                if (Intrinsics.areEqual(this.backing[this.offset + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        @NotNull
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            g();
            d();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                removeAt(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(@NotNull Collection<?> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            g();
            d();
            return m(this.offset, this.length, elements, false) > 0;
        }

        @Override // kotlin.collections.h
        public E removeAt(int i10) {
            g();
            d();
            d.Companion.checkElementIndex$kotlin_stdlib(i10, this.length);
            return (E) k(this.offset + i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(@NotNull Collection<?> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            g();
            d();
            return m(this.offset, this.length, elements, true) > 0;
        }

        @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
        public E set(int i10, E e10) {
            g();
            d();
            d.Companion.checkElementIndex$kotlin_stdlib(i10, this.length);
            E[] eArr = this.backing;
            int i11 = this.offset;
            E e11 = eArr[i11 + i10];
            eArr[i11 + i10] = e10;
            return e11;
        }

        @Override // java.util.AbstractList, java.util.List
        @NotNull
        public List<E> subList(int i10, int i11) {
            d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, this.length);
            return new BuilderSubList(this.backing, this.offset + i10, i11 - i10, this, this.root);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        @NotNull
        public <T> T[] toArray(@NotNull T[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            d();
            int length = array.length;
            int i10 = this.length;
            if (length >= i10) {
                E[] eArr = this.backing;
                int i11 = this.offset;
                n.copyInto(eArr, array, 0, i11, i10 + i11);
                return (T[]) b0.terminateCollectionToArray(this.length, array);
            }
            E[] eArr2 = this.backing;
            int i12 = this.offset;
            T[] tArr = (T[]) Arrays.copyOfRange(eArr2, i12, i10 + i12, array.getClass());
            Intrinsics.checkNotNullExpressionValue(tArr, "copyOfRange(...)");
            return tArr;
        }

        @Override // java.util.AbstractCollection
        @NotNull
        public String toString() {
            d();
            return ListBuilderKt.c(this.backing, this.offset, this.length, this);
        }

        @Override // java.util.AbstractList, java.util.List
        @NotNull
        public ListIterator<E> listIterator(int i10) {
            d();
            d.Companion.checkPositionIndex$kotlin_stdlib(i10, this.length);
            return new a(this, i10);
        }

        @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
        public void add(int i10, E e10) {
            g();
            d();
            d.Companion.checkPositionIndex$kotlin_stdlib(i10, this.length);
            b(this.offset + i10, e10);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i10, @NotNull Collection<? extends E> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            g();
            d();
            d.Companion.checkPositionIndex$kotlin_stdlib(i10, this.length);
            int size = elements.size();
            a(this.offset + i10, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        @NotNull
        public Object[] toArray() {
            d();
            E[] eArr = this.backing;
            int i10 = this.offset;
            return n.copyOfRange(eArr, i10, this.length + i10);
        }
    }

    private static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    private static final class b implements ListIterator, f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListBuilder f77624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f77625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f77626c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f77627e;

        public b(@NotNull ListBuilder<Object> list, int i10) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.f77624a = list;
            this.f77625b = i10;
            this.f77626c = -1;
            this.f77627e = ((AbstractList) list).modCount;
        }

        private final void a() {
            if (((AbstractList) this.f77624a).modCount != this.f77627e) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            a();
            ListBuilder listBuilder = this.f77624a;
            int i10 = this.f77625b;
            this.f77625b = i10 + 1;
            listBuilder.add(i10, obj);
            this.f77626c = -1;
            this.f77627e = ((AbstractList) this.f77624a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f77625b < this.f77624a.length;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f77625b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            a();
            if (this.f77625b >= this.f77624a.length) {
                throw new NoSuchElementException();
            }
            int i10 = this.f77625b;
            this.f77625b = i10 + 1;
            this.f77626c = i10;
            return this.f77624a.backing[this.f77626c];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f77625b;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            a();
            int i10 = this.f77625b;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f77625b = i11;
            this.f77626c = i11;
            return this.f77624a.backing[this.f77626c];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f77625b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            a();
            int i10 = this.f77626c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f77624a.removeAt(i10);
            this.f77625b = this.f77626c;
            this.f77626c = -1;
            this.f77627e = ((AbstractList) this.f77624a).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            a();
            int i10 = this.f77626c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f77624a.set(i10, obj);
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        f77619b = listBuilder;
    }

    public ListBuilder() {
        this(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i10, Collection collection, int i11) {
        i();
        h(i10, i11);
        Iterator<E> it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.backing[i10 + i12] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i10, Object obj) {
        i();
        h(i10, 1);
        ((E[]) this.backing)[i10] = obj;
    }

    private final void d() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean e(List list) {
        return ListBuilderKt.a(this.backing, 0, this.length, list);
    }

    private final void f(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.backing;
        if (i10 > eArr.length) {
            this.backing = (E[]) ListBuilderKt.copyOfUninitializedElements(this.backing, d.Companion.newCapacity$kotlin_stdlib(eArr.length, i10));
        }
    }

    private final void g(int i10) {
        f(this.length + i10);
    }

    private final void h(int i10, int i11) {
        g(i11);
        E[] eArr = this.backing;
        n.copyInto(eArr, eArr, i10 + i11, i10, this.length);
        this.length += i11;
    }

    private final void i() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j(int i10) {
        i();
        E[] eArr = this.backing;
        E e10 = eArr[i10];
        n.copyInto(eArr, eArr, i10, i10 + 1, this.length);
        ListBuilderKt.resetAt(this.backing, this.length - 1);
        this.length--;
        return e10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(int i10, int i11) {
        if (i11 > 0) {
            i();
        }
        E[] eArr = this.backing;
        n.copyInto(eArr, eArr, i10, i10 + i11, this.length);
        E[] eArr2 = this.backing;
        int i12 = this.length;
        ListBuilderKt.resetRange(eArr2, i12 - i11, i12);
        this.length -= i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int l(int i10, int i11, Collection collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.backing[i14]) == z10) {
                E[] eArr = this.backing;
                i12++;
                eArr[i13 + i10] = eArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        E[] eArr2 = this.backing;
        n.copyInto(eArr2, eArr2, i10 + i13, i11 + i10, this.length);
        E[] eArr3 = this.backing;
        int i16 = this.length;
        ListBuilderKt.resetRange(eArr3, i16 - i15, i16);
        if (i15 > 0) {
            i();
        }
        this.length -= i15;
        return i15;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        d();
        b(this.length, e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        d();
        int size = elements.size();
        a(this.length, elements, size);
        return size > 0;
    }

    @NotNull
    public final List<E> build() {
        d();
        this.isReadOnly = true;
        return this.length > 0 ? this : f77619b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        d();
        k(0, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@Nullable Object obj) {
        return obj == this || ((obj instanceof List) && e((List) obj));
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        d.Companion.checkElementIndex$kotlin_stdlib(i10, this.length);
        return this.backing[i10];
    }

    @Override // kotlin.collections.h
    public int getSize() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return ListBuilderKt.b(this.backing, 0, this.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.length; i10++) {
            if (Intrinsics.areEqual(this.backing[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i10 = this.length - 1; i10 >= 0; i10--) {
            if (Intrinsics.areEqual(this.backing[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        d();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        d();
        return l(0, this.length, elements, false) > 0;
    }

    @Override // kotlin.collections.h
    public E removeAt(int i10) {
        d();
        d.Companion.checkElementIndex$kotlin_stdlib(i10, this.length);
        return (E) j(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        d();
        return l(0, this.length, elements, true) > 0;
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        d();
        d.Companion.checkElementIndex$kotlin_stdlib(i10, this.length);
        E[] eArr = this.backing;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        return e11;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public List<E> subList(int i10, int i11) {
        d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, this.length);
        return new BuilderSubList(this.backing, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i10 = this.length;
        if (length >= i10) {
            n.copyInto(this.backing, array, 0, 0, i10);
            return (T[]) b0.terminateCollectionToArray(this.length, array);
        }
        T[] tArr = (T[]) Arrays.copyOfRange(this.backing, 0, i10, array.getClass());
        Intrinsics.checkNotNullExpressionValue(tArr, "copyOfRange(...)");
        return tArr;
    }

    @Override // java.util.AbstractCollection
    @NotNull
    public String toString() {
        return ListBuilderKt.c(this.backing, 0, this.length, this);
    }

    public ListBuilder(int i10) {
        this.backing = (E[]) ListBuilderKt.arrayOfUninitializedElements(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator(int i10) {
        d.Companion.checkPositionIndex$kotlin_stdlib(i10, this.length);
        return new b(this, i10);
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        d();
        d.Companion.checkPositionIndex$kotlin_stdlib(i10, this.length);
        b(i10, e10);
    }

    public /* synthetic */ ListBuilder(int i10, int i11, l lVar) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, @NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        d();
        d.Companion.checkPositionIndex$kotlin_stdlib(i10, this.length);
        int size = elements.size();
        a(i10, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        return n.copyOfRange(this.backing, 0, this.length);
    }
}
