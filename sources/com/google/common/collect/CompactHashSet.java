package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f26485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int[] f26486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object[] f26487c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f26488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f26489f;

    class a implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26492c = -1;

        a() {
            this.f26490a = CompactHashSet.this.f26488e;
            this.f26491b = CompactHashSet.this.l();
        }

        private void a() {
            if (CompactHashSet.this.f26488e != this.f26490a) {
                throw new ConcurrentModificationException();
            }
        }

        void b() {
            this.f26490a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26491b >= 0;
        }

        @Override // java.util.Iterator
        public E next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f26491b;
            this.f26492c = i10;
            E e10 = (E) CompactHashSet.this.j(i10);
            this.f26491b = CompactHashSet.this.m(this.f26491b);
            return e10;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            l2.e(this.f26492c >= 0);
            b();
            CompactHashSet compactHashSet = CompactHashSet.this;
            compactHashSet.remove(compactHashSet.j(this.f26492c));
            this.f26491b = CompactHashSet.this.c(this.f26491b, this.f26492c);
            this.f26492c = -1;
        }
    }

    CompactHashSet() {
        p(3);
    }

    private void A(int i10, int i11) {
        u()[i10] = i11;
    }

    private void B(int i10) {
        this.f26488e = m2.d(this.f26488e, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int i10) {
        return new CompactHashSet<>(i10);
    }

    private Set h(int i10) {
        return new LinkedHashSet(i10, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object j(int i10) {
        return t()[i10];
    }

    private int k(int i10) {
        return u()[i10];
    }

    private int n() {
        return (1 << (this.f26488e & 31)) - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException("Invalid size: " + i10);
        }
        p(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            add(objectInputStream.readObject());
        }
    }

    private Object[] t() {
        Object[] objArr = this.f26487c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private int[] u() {
        int[] iArr = this.f26486b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private Object v() {
        Object obj = this.f26485a;
        Objects.requireNonNull(obj);
        return obj;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    private void x(int i10) {
        int iMin;
        int length = u().length;
        if (i10 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        w(iMin);
    }

    private int y(int i10, int i11, int i12, int i13) {
        Object objA = m2.a(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            m2.i(objA, i12 & i14, i13 + 1);
        }
        Object objV = v();
        int[] iArrU = u();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iH = m2.h(objV, i15);
            while (iH != 0) {
                int i16 = iH - 1;
                int i17 = iArrU[i16];
                int iB = m2.b(i17, i10) | i15;
                int i18 = iB & i14;
                int iH2 = m2.h(objA, i18);
                m2.i(objA, i18, iH);
                iArrU[i16] = m2.d(iB, iH2, i14);
                iH = m2.c(i17, i10);
            }
        }
        this.f26485a = objA;
        B(i14);
        return i14;
    }

    private void z(int i10, Object obj) {
        t()[i10] = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e10) {
        if (s()) {
            d();
        }
        Set setI = i();
        if (setI != null) {
            return setI.add(e10);
        }
        int[] iArrU = u();
        Object[] objArrT = t();
        int i10 = this.f26489f;
        int i11 = i10 + 1;
        int iD = s3.d(e10);
        int iN = n();
        int i12 = iD & iN;
        int iH = m2.h(v(), i12);
        if (iH != 0) {
            int iB = m2.b(iD, iN);
            int i13 = 0;
            while (true) {
                int i14 = iH - 1;
                int i15 = iArrU[i14];
                if (m2.b(i15, iN) == iB && com.google.common.base.Objects.equal(e10, objArrT[i14])) {
                    return false;
                }
                int iC = m2.c(i15, iN);
                i13++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i13 >= 9) {
                        return g().add(e10);
                    }
                    if (i11 > iN) {
                        iN = y(iN, m2.e(iN), iD, i10);
                    } else {
                        iArrU[i14] = m2.d(i15, i11, iN);
                    }
                }
            }
        } else if (i11 > iN) {
            iN = y(iN, m2.e(iN), iD, i10);
        } else {
            m2.i(v(), i12, i11);
        }
        x(i11);
        q(i10, e10, iD, iN);
        this.f26489f = i11;
        o();
        return true;
    }

    int c(int i10, int i11) {
        return i10 - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (s()) {
            return;
        }
        o();
        Set setI = i();
        if (setI != null) {
            this.f26488e = Ints.constrainToRange(size(), 3, 1073741823);
            setI.clear();
            this.f26485a = null;
            this.f26489f = 0;
            return;
        }
        Arrays.fill(t(), 0, this.f26489f, (Object) null);
        m2.g(v());
        Arrays.fill(u(), 0, this.f26489f, 0);
        this.f26489f = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (s()) {
            return false;
        }
        Set setI = i();
        if (setI != null) {
            return setI.contains(obj);
        }
        int iD = s3.d(obj);
        int iN = n();
        int iH = m2.h(v(), iD & iN);
        if (iH == 0) {
            return false;
        }
        int iB = m2.b(iD, iN);
        do {
            int i10 = iH - 1;
            int iK = k(i10);
            if (m2.b(iK, iN) == iB && com.google.common.base.Objects.equal(obj, j(i10))) {
                return true;
            }
            iH = m2.c(iK, iN);
        } while (iH != 0);
        return false;
    }

    int d() {
        Preconditions.checkState(s(), "Arrays already allocated");
        int i10 = this.f26488e;
        int iJ = m2.j(i10);
        this.f26485a = m2.a(iJ);
        B(iJ - 1);
        this.f26486b = new int[i10];
        this.f26487c = new Object[i10];
        return i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    Set g() {
        Set setH = h(n() + 1);
        int iL = l();
        while (iL >= 0) {
            setH.add(j(iL));
            iL = m(iL);
        }
        this.f26485a = setH;
        this.f26486b = null;
        this.f26487c = null;
        o();
        return setH;
    }

    Set i() {
        Object obj = this.f26485a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set setI = i();
        return setI != null ? setI.iterator() : new a();
    }

    int l() {
        return isEmpty() ? -1 : 0;
    }

    int m(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f26489f) {
            return i11;
        }
        return -1;
    }

    void o() {
        this.f26488e += 32;
    }

    void p(int i10) {
        Preconditions.checkArgument(i10 >= 0, "Expected size must be >= 0");
        this.f26488e = Ints.constrainToRange(i10, 1, 1073741823);
    }

    void q(int i10, Object obj, int i11, int i12) {
        A(i10, m2.d(i11, 0, i12));
        z(i10, obj);
    }

    void r(int i10, int i11) {
        Object objV = v();
        int[] iArrU = u();
        Object[] objArrT = t();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrT[i10] = null;
            iArrU[i10] = 0;
            return;
        }
        Object obj = objArrT[i12];
        objArrT[i10] = obj;
        objArrT[i12] = null;
        iArrU[i10] = iArrU[i12];
        iArrU[i12] = 0;
        int iD = s3.d(obj) & i11;
        int iH = m2.h(objV, iD);
        if (iH == size) {
            m2.i(objV, iD, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iH - 1;
            int i14 = iArrU[i13];
            int iC = m2.c(i14, i11);
            if (iC == size) {
                iArrU[i13] = m2.d(i14, i10 + 1, i11);
                return;
            }
            iH = iC;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (s()) {
            return false;
        }
        Set setI = i();
        if (setI != null) {
            return setI.remove(obj);
        }
        int iN = n();
        int iF = m2.f(obj, null, iN, v(), u(), t(), null);
        if (iF == -1) {
            return false;
        }
        r(iF, iN);
        this.f26489f--;
        o();
        return true;
    }

    boolean s() {
        return this.f26485a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set setI = i();
        return setI != null ? setI.size() : this.f26489f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (s()) {
            return new Object[0];
        }
        Set setI = i();
        return setI != null ? setI.toArray() : Arrays.copyOf(t(), this.f26489f);
    }

    public void trimToSize() {
        if (s()) {
            return;
        }
        Set setI = i();
        if (setI != null) {
            Set setH = h(size());
            setH.addAll(setI);
            this.f26485a = setH;
            return;
        }
        int i10 = this.f26489f;
        if (i10 < u().length) {
            w(i10);
        }
        int iJ = m2.j(i10);
        int iN = n();
        if (iJ < iN) {
            y(iN, iJ, 0, 0);
        }
    }

    void w(int i10) {
        this.f26486b = Arrays.copyOf(u(), i10);
        this.f26487c = Arrays.copyOf(t(), i10);
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(collection.size());
        compactHashSetCreateWithExpectedSize.addAll(collection);
        return compactHashSetCreateWithExpectedSize;
    }

    CompactHashSet(int i10) {
        p(i10);
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... eArr) {
        CompactHashSet<E> compactHashSetCreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(compactHashSetCreateWithExpectedSize, eArr);
        return compactHashSetCreateWithExpectedSize;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (s()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set setI = i();
        if (setI != null) {
            return (T[]) setI.toArray(tArr);
        }
        return (T[]) ObjectArrays.g(t(), 0, this.f26489f, tArr);
    }
}
