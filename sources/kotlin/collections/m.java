package kotlin.collections;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class m extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f77665e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object[] f77666f = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f77667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f77668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f77669c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public m(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = f77666f;
        } else {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i10);
            }
            objArr = new Object[i10];
        }
        this.f77668b = objArr;
    }

    private final void a(int i10, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f77668b.length;
        while (i10 < length && it.hasNext()) {
            this.f77668b[i10] = it.next();
            i10++;
        }
        int i11 = this.f77667a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f77668b[i12] = it.next();
        }
        this.f77669c = size() + collection.size();
    }

    private final void c(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f77668b;
        n.copyInto(objArr2, objArr, 0, this.f77667a, objArr2.length);
        Object[] objArr3 = this.f77668b;
        int length = objArr3.length;
        int i11 = this.f77667a;
        n.copyInto(objArr3, objArr, length - i11, 0, i11);
        this.f77667a = 0;
        this.f77668b = objArr;
    }

    private final int d(int i10) {
        return i10 == 0 ? n.getLastIndex(this.f77668b) : i10 - 1;
    }

    private final void e(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f77668b;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f77666f) {
            this.f77668b = new Object[kotlin.ranges.m.coerceAtLeast(i10, 10)];
        } else {
            c(d.Companion.newCapacity$kotlin_stdlib(objArr.length, i10));
        }
    }

    private final int f(int i10) {
        if (i10 == n.getLastIndex(this.f77668b)) {
            return 0;
        }
        return i10 + 1;
    }

    private final int g(int i10) {
        return i10 < 0 ? i10 + this.f77668b.length : i10;
    }

    private final void h(int i10, int i11) {
        if (i10 < i11) {
            n.fill(this.f77668b, (Object) null, i10, i11);
            return;
        }
        Object[] objArr = this.f77668b;
        n.fill(objArr, (Object) null, i10, objArr.length);
        n.fill(this.f77668b, (Object) null, 0, i11);
    }

    private final int i(int i10) {
        Object[] objArr = this.f77668b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    private final void j() {
        ((AbstractList) this).modCount++;
    }

    private final void k(int i10, int i11) {
        int i12 = i(this.f77667a + (i10 - 1));
        int i13 = i(this.f77667a + (i11 - 1));
        while (i10 > 0) {
            int i14 = i12 + 1;
            int iMin = Math.min(i10, Math.min(i14, i13 + 1));
            Object[] objArr = this.f77668b;
            int i15 = i13 - iMin;
            int i16 = i12 - iMin;
            n.copyInto(objArr, objArr, i15 + 1, i16 + 1, i14);
            i12 = g(i16);
            i13 = g(i15);
            i10 -= iMin;
        }
    }

    private final void l(int i10, int i11) {
        int i12 = i(this.f77667a + i11);
        int i13 = i(this.f77667a + i10);
        int size = size();
        while (true) {
            size -= i11;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f77668b;
            i11 = Math.min(size, Math.min(objArr.length - i12, objArr.length - i13));
            Object[] objArr2 = this.f77668b;
            int i14 = i12 + i11;
            n.copyInto(objArr2, objArr2, i13, i12, i14);
            i12 = i(i14);
            i13 = i(i13 + i11);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        j();
        e(size() + elements.size());
        a(i(this.f77667a + size()), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        j();
        e(size() + 1);
        int iD = d(this.f77667a);
        this.f77667a = iD;
        this.f77668b[iD] = obj;
        this.f77669c = size() + 1;
    }

    public final void addLast(Object obj) {
        j();
        e(size() + 1);
        this.f77668b[i(this.f77667a + size())] = obj;
        this.f77669c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            j();
            h(this.f77667a, i(this.f77667a + size()));
        }
        this.f77667a = 0;
        this.f77669c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f77668b[this.f77667a];
    }

    @Nullable
    public final Object firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return this.f77668b[this.f77667a];
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        d.Companion.checkElementIndex$kotlin_stdlib(i10, size());
        return this.f77668b[i(this.f77667a + i10)];
    }

    @Override // kotlin.collections.h
    public int getSize() {
        return this.f77669c;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i10;
        int i11 = i(this.f77667a + size());
        int length = this.f77667a;
        if (length < i11) {
            while (length < i11) {
                if (Intrinsics.areEqual(obj, this.f77668b[length])) {
                    i10 = this.f77667a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < i11) {
            return -1;
        }
        int length2 = this.f77668b.length;
        while (true) {
            if (length >= length2) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (Intrinsics.areEqual(obj, this.f77668b[i12])) {
                        length = i12 + this.f77668b.length;
                        i10 = this.f77667a;
                    }
                }
                return -1;
            }
            if (Intrinsics.areEqual(obj, this.f77668b[length])) {
                i10 = this.f77667a;
                break;
            }
            length++;
        }
        return length - i10;
    }

    public final void internalStructure$kotlin_stdlib(@NotNull oc.p structure) {
        int i10;
        Intrinsics.checkNotNullParameter(structure, "structure");
        structure.invoke(Integer.valueOf((isEmpty() || (i10 = this.f77667a) < i(this.f77667a + size())) ? this.f77667a : i10 - this.f77668b.length), toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f77668b[i(this.f77667a + b0.getLastIndex(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int lastIndex;
        int i10;
        int i11 = i(this.f77667a + size());
        int i12 = this.f77667a;
        if (i12 < i11) {
            lastIndex = i11 - 1;
            if (i12 <= lastIndex) {
                while (!Intrinsics.areEqual(obj, this.f77668b[lastIndex])) {
                    if (lastIndex != i12) {
                        lastIndex--;
                    }
                }
                i10 = this.f77667a;
                return lastIndex - i10;
            }
            return -1;
        }
        if (i12 > i11) {
            int i13 = i11 - 1;
            while (true) {
                if (-1 >= i13) {
                    lastIndex = n.getLastIndex(this.f77668b);
                    int i14 = this.f77667a;
                    if (i14 <= lastIndex) {
                        while (!Intrinsics.areEqual(obj, this.f77668b[lastIndex])) {
                            if (lastIndex != i14) {
                                lastIndex--;
                            }
                        }
                        i10 = this.f77667a;
                    }
                } else {
                    if (Intrinsics.areEqual(obj, this.f77668b[i13])) {
                        lastIndex = i13 + this.f77668b.length;
                        i10 = this.f77667a;
                        break;
                    }
                    i13--;
                }
            }
        }
        return -1;
    }

    @Nullable
    public final Object lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return this.f77668b[i(this.f77667a + b0.getLastIndex(this))];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<?> elements) {
        int i10;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f77668b.length != 0) {
            int i11 = i(this.f77667a + size());
            int i12 = this.f77667a;
            if (i12 < i11) {
                i10 = i12;
                while (i12 < i11) {
                    Object obj = this.f77668b[i12];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f77668b[i10] = obj;
                        i10++;
                    }
                    i12++;
                }
                n.fill(this.f77668b, (Object) null, i10, i11);
            } else {
                int length = this.f77668b.length;
                boolean z11 = false;
                int i13 = i12;
                while (i12 < length) {
                    Object[] objArr = this.f77668b;
                    Object obj2 = objArr[i12];
                    objArr[i12] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f77668b[i13] = obj2;
                        i13++;
                    }
                    i12++;
                }
                i10 = i(i13);
                for (int i14 = 0; i14 < i11; i14++) {
                    Object[] objArr2 = this.f77668b;
                    Object obj3 = objArr2[i14];
                    objArr2[i14] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f77668b[i10] = obj3;
                        i10 = f(i10);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                j();
                this.f77669c = g(i10 - this.f77667a);
            }
        }
        return z10;
    }

    @Override // kotlin.collections.h
    public Object removeAt(int i10) {
        d.Companion.checkElementIndex$kotlin_stdlib(i10, size());
        if (i10 == b0.getLastIndex(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        j();
        int i11 = i(this.f77667a + i10);
        Object obj = this.f77668b[i11];
        if (i10 < (size() >> 1)) {
            int i12 = this.f77667a;
            if (i11 >= i12) {
                Object[] objArr = this.f77668b;
                n.copyInto(objArr, objArr, i12 + 1, i12, i11);
            } else {
                Object[] objArr2 = this.f77668b;
                n.copyInto(objArr2, objArr2, 1, 0, i11);
                Object[] objArr3 = this.f77668b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i13 = this.f77667a;
                n.copyInto(objArr3, objArr3, i13 + 1, i13, objArr3.length - 1);
            }
            Object[] objArr4 = this.f77668b;
            int i14 = this.f77667a;
            objArr4[i14] = null;
            this.f77667a = f(i14);
        } else {
            int i15 = i(this.f77667a + b0.getLastIndex(this));
            if (i11 <= i15) {
                Object[] objArr5 = this.f77668b;
                n.copyInto(objArr5, objArr5, i11, i11 + 1, i15 + 1);
            } else {
                Object[] objArr6 = this.f77668b;
                n.copyInto(objArr6, objArr6, i11, i11 + 1, objArr6.length);
                Object[] objArr7 = this.f77668b;
                objArr7[objArr7.length - 1] = objArr7[0];
                n.copyInto(objArr7, objArr7, 0, 1, i15 + 1);
            }
            this.f77668b[i15] = null;
        }
        this.f77669c = size() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        j();
        Object[] objArr = this.f77668b;
        int i10 = this.f77667a;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f77667a = f(i10);
        this.f77669c = size() - 1;
        return obj;
    }

    @Nullable
    public final Object removeFirstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        j();
        int i10 = i(this.f77667a + b0.getLastIndex(this));
        Object[] objArr = this.f77668b;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f77669c = size() - 1;
        return obj;
    }

    @Nullable
    public final Object removeLastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == size()) {
            clear();
            return;
        }
        if (i12 == 1) {
            removeAt(i10);
            return;
        }
        j();
        if (i10 < size() - i11) {
            k(i10, i11);
            int i13 = i(this.f77667a + i12);
            h(this.f77667a, i13);
            this.f77667a = i13;
        } else {
            l(i10, i11);
            int i14 = i(this.f77667a + size());
            h(g(i14 - i12), i14);
        }
        this.f77669c = size() - i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<?> elements) {
        int i10;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f77668b.length != 0) {
            int i11 = i(this.f77667a + size());
            int i12 = this.f77667a;
            if (i12 < i11) {
                i10 = i12;
                while (i12 < i11) {
                    Object obj = this.f77668b[i12];
                    if (elements.contains(obj)) {
                        this.f77668b[i10] = obj;
                        i10++;
                    } else {
                        z10 = true;
                    }
                    i12++;
                }
                n.fill(this.f77668b, (Object) null, i10, i11);
            } else {
                int length = this.f77668b.length;
                boolean z11 = false;
                int i13 = i12;
                while (i12 < length) {
                    Object[] objArr = this.f77668b;
                    Object obj2 = objArr[i12];
                    objArr[i12] = null;
                    if (elements.contains(obj2)) {
                        this.f77668b[i13] = obj2;
                        i13++;
                    } else {
                        z11 = true;
                    }
                    i12++;
                }
                i10 = i(i13);
                for (int i14 = 0; i14 < i11; i14++) {
                    Object[] objArr2 = this.f77668b;
                    Object obj3 = objArr2[i14];
                    objArr2[i14] = null;
                    if (elements.contains(obj3)) {
                        this.f77668b[i10] = obj3;
                        i10 = f(i10);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                j();
                this.f77669c = g(i10 - this.f77667a);
            }
        }
        return z10;
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        d.Companion.checkElementIndex$kotlin_stdlib(i10, size());
        int i11 = i(this.f77667a + i10);
        Object[] objArr = this.f77668b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    public final void testRemoveRange$kotlin_stdlib(int i10, int i11) {
        removeRange(i10, i11);
    }

    @NotNull
    public final <T> T[] testToArray$kotlin_stdlib(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) toArray(array);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (array.length < size()) {
            array = (T[]) ArraysKt__ArraysJVMKt.arrayOfNulls(array, size());
        }
        int i10 = i(this.f77667a + size());
        int i11 = this.f77667a;
        if (i11 < i10) {
            n.copyInto$default(this.f77668b, array, 0, i11, i10, 2, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f77668b;
            n.copyInto(objArr, array, 0, this.f77667a, objArr.length);
            Object[] objArr2 = this.f77668b;
            n.copyInto(objArr2, array, objArr2.length - this.f77667a, 0, i10);
        }
        return (T[]) b0.terminateCollectionToArray(size(), array);
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        d.Companion.checkPositionIndex$kotlin_stdlib(i10, size());
        if (i10 == size()) {
            addLast(obj);
            return;
        }
        if (i10 == 0) {
            addFirst(obj);
            return;
        }
        j();
        e(size() + 1);
        int i11 = i(this.f77667a + i10);
        if (i10 < ((size() + 1) >> 1)) {
            int iD = d(i11);
            int iD2 = d(this.f77667a);
            int i12 = this.f77667a;
            if (iD >= i12) {
                Object[] objArr = this.f77668b;
                objArr[iD2] = objArr[i12];
                n.copyInto(objArr, objArr, i12, i12 + 1, iD + 1);
            } else {
                Object[] objArr2 = this.f77668b;
                n.copyInto(objArr2, objArr2, i12 - 1, i12, objArr2.length);
                Object[] objArr3 = this.f77668b;
                objArr3[objArr3.length - 1] = objArr3[0];
                n.copyInto(objArr3, objArr3, 0, 1, iD + 1);
            }
            this.f77668b[iD] = obj;
            this.f77667a = iD2;
        } else {
            int i13 = i(this.f77667a + size());
            if (i11 < i13) {
                Object[] objArr4 = this.f77668b;
                n.copyInto(objArr4, objArr4, i11 + 1, i11, i13);
            } else {
                Object[] objArr5 = this.f77668b;
                n.copyInto(objArr5, objArr5, 1, 0, i13);
                Object[] objArr6 = this.f77668b;
                objArr6[0] = objArr6[objArr6.length - 1];
                n.copyInto(objArr6, objArr6, i11 + 1, i11, objArr6.length - 1);
            }
            this.f77668b[i11] = obj;
        }
        this.f77669c = size() + 1;
    }

    @NotNull
    public final Object[] testToArray$kotlin_stdlib() {
        return toArray();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, @NotNull Collection<Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        d.Companion.checkPositionIndex$kotlin_stdlib(i10, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(elements);
        }
        j();
        e(size() + elements.size());
        int i11 = i(this.f77667a + size());
        int i12 = i(this.f77667a + i10);
        int size = elements.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i13 = this.f77667a;
            int length = i13 - size;
            if (i12 < i13) {
                Object[] objArr = this.f77668b;
                n.copyInto(objArr, objArr, length, i13, objArr.length);
                if (size >= i12) {
                    Object[] objArr2 = this.f77668b;
                    n.copyInto(objArr2, objArr2, objArr2.length - size, 0, i12);
                } else {
                    Object[] objArr3 = this.f77668b;
                    n.copyInto(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f77668b;
                    n.copyInto(objArr4, objArr4, 0, size, i12);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f77668b;
                n.copyInto(objArr5, objArr5, length, i13, i12);
            } else {
                Object[] objArr6 = this.f77668b;
                length += objArr6.length;
                int i14 = i12 - i13;
                int length2 = objArr6.length - length;
                if (length2 >= i14) {
                    n.copyInto(objArr6, objArr6, length, i13, i12);
                } else {
                    n.copyInto(objArr6, objArr6, length, i13, i13 + length2);
                    Object[] objArr7 = this.f77668b;
                    n.copyInto(objArr7, objArr7, 0, this.f77667a + length2, i12);
                }
            }
            this.f77667a = length;
            a(g(i12 - size), elements);
        } else {
            int i15 = i12 + size;
            if (i12 < i11) {
                int i16 = size + i11;
                Object[] objArr8 = this.f77668b;
                if (i16 <= objArr8.length) {
                    n.copyInto(objArr8, objArr8, i15, i12, i11);
                } else if (i15 >= objArr8.length) {
                    n.copyInto(objArr8, objArr8, i15 - objArr8.length, i12, i11);
                } else {
                    int length3 = i11 - (i16 - objArr8.length);
                    n.copyInto(objArr8, objArr8, 0, length3, i11);
                    Object[] objArr9 = this.f77668b;
                    n.copyInto(objArr9, objArr9, i15, i12, length3);
                }
            } else {
                Object[] objArr10 = this.f77668b;
                n.copyInto(objArr10, objArr10, size, 0, i11);
                Object[] objArr11 = this.f77668b;
                if (i15 >= objArr11.length) {
                    n.copyInto(objArr11, objArr11, i15 - objArr11.length, i12, objArr11.length);
                } else {
                    n.copyInto(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f77668b;
                    n.copyInto(objArr12, objArr12, i15, i12, objArr12.length - size);
                }
            }
            a(i12, elements);
        }
        return true;
    }

    public m() {
        this.f77668b = f77666f;
    }

    public m(@NotNull Collection<Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] array = elements.toArray(new Object[0]);
        this.f77668b = array;
        this.f77669c = array.length;
        if (array.length == 0) {
            this.f77668b = f77666f;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
