package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.q4;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractMapBasedMultiset<E> extends d implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient s4 f26415c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    transient long f26416e;

    class a extends c {
        a() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        Object b(int i10) {
            return AbstractMapBasedMultiset.this.f26415c.g(i10);
        }
    }

    class b extends c {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q4.a b(int i10) {
            return AbstractMapBasedMultiset.this.f26415c.e(i10);
        }
    }

    abstract class c implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26420b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26421c;

        c() {
            this.f26419a = AbstractMapBasedMultiset.this.f26415c.d();
            this.f26421c = AbstractMapBasedMultiset.this.f26415c.f27382d;
        }

        private void a() {
            if (AbstractMapBasedMultiset.this.f26415c.f27382d != this.f26421c) {
                throw new ConcurrentModificationException();
            }
        }

        abstract Object b(int i10);

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f26419a >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objB = b(this.f26419a);
            int i10 = this.f26419a;
            this.f26420b = i10;
            this.f26419a = AbstractMapBasedMultiset.this.f26415c.q(i10);
            return objB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            l2.e(this.f26420b != -1);
            AbstractMapBasedMultiset abstractMapBasedMultiset = AbstractMapBasedMultiset.this;
            abstractMapBasedMultiset.f26416e -= (long) abstractMapBasedMultiset.f26415c.t(this.f26420b);
            this.f26419a = AbstractMapBasedMultiset.this.f26415c.r(this.f26419a, this.f26420b);
            this.f26420b = -1;
            this.f26421c = AbstractMapBasedMultiset.this.f26415c.f27382d;
        }
    }

    AbstractMapBasedMultiset(int i10) {
        this.f26415c = k(i10);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iH = a5.h(objectInputStream);
        this.f26415c = k(3);
        a5.g(this, objectInputStream, iH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        a5.k(this, objectOutputStream);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public final int add(E e10, int i10) {
        if (i10 == 0) {
            return count(e10);
        }
        Preconditions.checkArgument(i10 > 0, "occurrences cannot be negative: %s", i10);
        int iK = this.f26415c.k(e10);
        if (iK == -1) {
            this.f26415c.put(e10, i10);
            this.f26416e += (long) i10;
            return 0;
        }
        int i11 = this.f26415c.i(iK);
        long j10 = i10;
        long j11 = ((long) i11) + j10;
        Preconditions.checkArgument(j11 <= 2147483647L, "too many occurrences: %s", j11);
        this.f26415c.x(iK, (int) j11);
        this.f26416e += j10;
        return i11;
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f26415c.clear();
        this.f26416e = 0L;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public final int count(Object obj) {
        return this.f26415c.get(obj);
    }

    @Override // com.google.common.collect.d
    final int g() {
        return this.f26415c.y();
    }

    @Override // com.google.common.collect.d
    final Iterator h() {
        return new a();
    }

    @Override // com.google.common.collect.d
    final Iterator i() {
        return new b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.q4
    public final Iterator<E> iterator() {
        return Multisets.h(this);
    }

    void j(q4 q4Var) {
        Preconditions.checkNotNull(q4Var);
        int iD = this.f26415c.d();
        while (iD >= 0) {
            q4Var.add(this.f26415c.g(iD), this.f26415c.i(iD));
            iD = this.f26415c.q(iD);
        }
    }

    abstract s4 k(int i10);

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public final int remove(Object obj, int i10) {
        if (i10 == 0) {
            return count(obj);
        }
        Preconditions.checkArgument(i10 > 0, "occurrences cannot be negative: %s", i10);
        int iK = this.f26415c.k(obj);
        if (iK == -1) {
            return 0;
        }
        int i11 = this.f26415c.i(iK);
        if (i11 > i10) {
            this.f26415c.x(iK, i11 - i10);
        } else {
            this.f26415c.t(iK);
            i10 = i11;
        }
        this.f26416e -= (long) i10;
        return i11;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public final int setCount(E e10, int i10) {
        l2.b(i10, "count");
        s4 s4Var = this.f26415c;
        int iRemove = i10 == 0 ? s4Var.remove(e10) : s4Var.put(e10, i10);
        this.f26416e += (long) (i10 - iRemove);
        return iRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public final int size() {
        return Ints.saturatedCast(this.f26416e);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public final boolean setCount(E e10, int i10, int i11) {
        l2.b(i10, "oldCount");
        l2.b(i11, "newCount");
        int iK = this.f26415c.k(e10);
        if (iK == -1) {
            if (i10 != 0) {
                return false;
            }
            if (i11 > 0) {
                this.f26415c.put(e10, i11);
                this.f26416e += (long) i11;
            }
            return true;
        }
        if (this.f26415c.i(iK) != i10) {
            return false;
        }
        if (i11 == 0) {
            this.f26415c.t(iK);
            this.f26416e -= (long) i10;
        } else {
            this.f26415c.x(iK, i11);
            this.f26416e += (long) (i11 - i10);
        }
        return true;
    }
}
