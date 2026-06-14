package io.odeeo.internal.w0;

import io.odeeo.internal.w0.h1;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d1<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f75693a = new Object[0];

    public static abstract class a<E> extends b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object[] f75694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f75695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f75696c;

        public a(int i10) {
            r.a(i10, "initialCapacity");
            this.f75694a = new Object[i10];
            this.f75695b = 0;
        }

        public final void a(int i10) {
            Object[] objArr = this.f75694a;
            if (objArr.length < i10) {
                this.f75694a = Arrays.copyOf(objArr, b.a(objArr.length, i10));
                this.f75696c = false;
            } else if (this.f75696c) {
                this.f75694a = (Object[]) objArr.clone();
                this.f75696c = false;
            }
        }

        @Override // io.odeeo.internal.w0.d1.b
        public b<E> addAll(Iterable<? extends E> iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                a(this.f75695b + collection.size());
                if (collection instanceof d1) {
                    this.f75695b = ((d1) collection).a(this.f75694a, this.f75695b);
                    return this;
                }
            }
            super.addAll(iterable);
            return this;
        }

        @Override // io.odeeo.internal.w0.d1.b
        public a<E> add(E e10) {
            io.odeeo.internal.v0.u.checkNotNull(e10);
            a(this.f75695b + 1);
            Object[] objArr = this.f75694a;
            int i10 = this.f75695b;
            this.f75695b = i10 + 1;
            objArr[i10] = e10;
            return this;
        }

        @Override // io.odeeo.internal.w0.d1.b
        public b<E> add(E... eArr) {
            m2.a(eArr);
            a(this.f75695b + eArr.length);
            System.arraycopy(eArr, 0, this.f75694a, this.f75695b, eArr.length);
            this.f75695b += eArr.length;
            return this;
        }
    }

    public Object[] a() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    public h1<E> asList() {
        return isEmpty() ? h1.of() : h1.a(toArray());
    }

    public int b() {
        throw new UnsupportedOperationException();
    }

    public int c() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    public abstract boolean isPartialView();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract q3<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f75693a);
    }

    Object writeReplace() {
        return new h1.d(toArray());
    }

    public static abstract class b<E> {
        public static int a(int i10, int i11) {
            if (i11 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public abstract b<E> add(E e10);

        public b<E> add(E... eArr) {
            for (E e10 : eArr) {
                add(e10);
            }
            return this;
        }

        public b<E> addAll(Iterable<? extends E> iterable) {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return this;
        }

        public abstract d1<E> build();

        public b<E> addAll(Iterator<? extends E> it) {
            while (it.hasNext()) {
                add(it.next());
            }
            return this;
        }
    }

    public int a(Object[] objArr, int i10) {
        q3<E> it = iterator();
        while (it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        io.odeeo.internal.v0.u.checkNotNull(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrA = a();
            if (objArrA != null) {
                return (T[]) r2.a(objArrA, c(), b(), tArr);
            }
            tArr = (T[]) m2.newArray(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        a(tArr, 0);
        return tArr;
    }
}
