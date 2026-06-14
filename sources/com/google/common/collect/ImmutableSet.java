package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient ImmutableList f26659b;

    private static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        SerializedForm(Object[] objArr) {
            this.elements = objArr;
        }

        Object readResolve() {
            return ImmutableSet.copyOf(this.elements);
        }
    }

    public static class a extends ImmutableCollection.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object[] f26660d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f26661e;

        public a() {
            super(4);
        }

        private void d(Object obj) {
            Objects.requireNonNull(this.f26660d);
            int length = this.f26660d.length - 1;
            int iHashCode = obj.hashCode();
            int iC = s3.c(iHashCode);
            while (true) {
                int i10 = iC & length;
                Object[] objArr = this.f26660d;
                Object obj2 = objArr[i10];
                if (obj2 == null) {
                    objArr[i10] = obj;
                    this.f26661e += iHashCode;
                    super.add(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iC = i10 + 1;
                }
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.a, com.google.common.collect.ImmutableCollection.b
        public /* bridge */ /* synthetic */ ImmutableCollection.b addAll(Iterable iterable) {
            return addAll((Iterable<Object>) iterable);
        }

        a e(a aVar) {
            if (this.f26660d != null) {
                for (int i10 = 0; i10 < aVar.f26586b; i10++) {
                    Object obj = aVar.f26585a[i10];
                    Objects.requireNonNull(obj);
                    add(obj);
                }
            } else {
                b(aVar.f26585a, aVar.f26586b);
            }
            return this;
        }

        a(int i10, boolean z10) {
            super(i10);
            if (z10) {
                this.f26660d = new Object[ImmutableSet.k(i10)];
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        public /* bridge */ /* synthetic */ ImmutableCollection.b addAll(Iterator it) {
            return addAll((Iterator<Object>) it);
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        public ImmutableSet<Object> build() {
            ImmutableSet<Object> immutableSetL;
            int i10 = this.f26586b;
            if (i10 == 0) {
                return ImmutableSet.of();
            }
            if (i10 == 1) {
                Object obj = this.f26585a[0];
                Objects.requireNonNull(obj);
                return ImmutableSet.of(obj);
            }
            if (this.f26660d == null || ImmutableSet.k(i10) != this.f26660d.length) {
                immutableSetL = ImmutableSet.l(this.f26586b, this.f26585a);
                this.f26586b = immutableSetL.size();
            } else {
                Object[] objArrCopyOf = ImmutableSet.o(this.f26586b, this.f26585a.length) ? Arrays.copyOf(this.f26585a, this.f26586b) : this.f26585a;
                immutableSetL = new RegularImmutableSet<>(objArrCopyOf, this.f26661e, this.f26660d, r5.length - 1, this.f26586b);
            }
            this.f26587c = true;
            this.f26660d = null;
            return immutableSetL;
        }

        @Override // com.google.common.collect.ImmutableCollection.a, com.google.common.collect.ImmutableCollection.b
        public a addAll(Iterable<Object> iterable) {
            Preconditions.checkNotNull(iterable);
            if (this.f26660d != null) {
                Iterator<Object> it = iterable.iterator();
                while (it.hasNext()) {
                    add(it.next());
                }
            } else {
                super.addAll(iterable);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.a, com.google.common.collect.ImmutableCollection.b
        public a add(Object obj) {
            Preconditions.checkNotNull(obj);
            if (this.f26660d != null && ImmutableSet.k(this.f26586b) <= this.f26660d.length) {
                d(obj);
                return this;
            }
            this.f26660d = null;
            super.add(obj);
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        public a addAll(Iterator<Object> it) {
            Preconditions.checkNotNull(it);
            while (it.hasNext()) {
                add(it.next());
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.a, com.google.common.collect.ImmutableCollection.b
        public a add(Object... objArr) {
            if (this.f26660d != null) {
                for (Object obj : objArr) {
                    add(obj);
                }
            } else {
                super.add(objArr);
            }
            return this;
        }
    }

    ImmutableSet() {
    }

    public static <E> a builder() {
        return new a();
    }

    public static <E> a builderWithExpectedSize(int i10) {
        l2.b(i10, "expectedSize");
        return new a(i10, true);
    }

    public static <E> ImmutableSet<E> copyOf(Collection<? extends E> collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet<E> immutableSet = (ImmutableSet) collection;
            if (!immutableSet.isPartialView()) {
                return immutableSet;
            }
        }
        Object[] array = collection.toArray();
        return l(array.length, array);
    }

    static int k(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            Preconditions.checkArgument(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImmutableSet l(int i10, Object... objArr) {
        if (i10 == 0) {
            return of();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return of(obj);
        }
        int iK = k(i10);
        Object[] objArr2 = new Object[iK];
        int i11 = iK - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object objA = ObjectArrays.a(objArr[i14], i14);
            int iHashCode = objA.hashCode();
            int iC = s3.c(iHashCode);
            while (true) {
                int i15 = iC & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = objA;
                    objArr2[i15] = objA;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iC++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new SingletonImmutableSet(obj3);
        }
        if (k(i13) < iK / 2) {
            return l(i13, objArr);
        }
        if (o(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new RegularImmutableSet(objArr, i12, objArr2, i11, i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean o(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    public static <E> ImmutableSet<E> of() {
        return RegularImmutableSet.f27063j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> Collector<E, ?, ImmutableSet<E>> toImmutableSet() {
        return j2.u0();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.f26659b;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListM = m();
        this.f26659b = immutableListM;
        return immutableListM;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ImmutableSet) && n() && ((ImmutableSet) obj).n() && hashCode() != obj.hashCode()) {
            return false;
        }
        return Sets.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.b(this);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.c5
    public abstract z5 iterator();

    ImmutableList m() {
        return ImmutableList.i(toArray());
    }

    boolean n() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(toArray());
    }

    public static <E> ImmutableSet<E> of(E e10) {
        return new SingletonImmutableSet(e10);
    }

    public static <E> ImmutableSet<E> of(E e10, E e11) {
        return l(2, e10, e11);
    }

    public static <E> ImmutableSet<E> of(E e10, E e11, E e12) {
        return l(3, e10, e11, e12);
    }

    public static <E> ImmutableSet<E> of(E e10, E e11, E e12, E e13) {
        return l(4, e10, e11, e12, e13);
    }

    public static <E> ImmutableSet<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    public static <E> ImmutableSet<E> of(E e10, E e11, E e12, E e13, E e14) {
        return l(5, e10, e11, e12, e13, e14);
    }

    @SafeVarargs
    public static <E> ImmutableSet<E> of(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        Preconditions.checkArgument(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return l(length, objArr);
    }

    public static <E> ImmutableSet<E> copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return of((Object) next);
        }
        return (ImmutableSet<E>) new a().add((Object) next).addAll((Iterator<Object>) it).build();
    }

    public static <E> ImmutableSet<E> copyOf(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return of();
        }
        if (length != 1) {
            return l(eArr.length, (Object[]) eArr.clone());
        }
        return of((Object) eArr[0]);
    }
}
