package io.odeeo.internal.w0;

import io.odeeo.internal.w0.h2;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e<E> extends h<E> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient n2<E> f75762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient long f75763d;

    public class a extends e<E>.c<E> {
        public a() {
            super();
        }

        @Override // io.odeeo.internal.w0.e.c
        public E a(int i10) {
            return e.this.f75762c.c(i10);
        }
    }

    public class b extends e<E>.c<h2.a<E>> {
        public b() {
            super();
        }

        @Override // io.odeeo.internal.w0.e.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h2.a<E> a(int i10) {
            return e.this.f75762c.b(i10);
        }
    }

    public abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f75766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f75767b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f75768c;

        public c() {
            this.f75766a = e.this.f75762c.a();
            this.f75768c = e.this.f75762c.f76026d;
        }

        public abstract T a(int i10);

        public final void a() {
            if (e.this.f75762c.f76026d != this.f75768c) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f75766a >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tA = a(this.f75766a);
            int i10 = this.f75766a;
            this.f75767b = i10;
            this.f75766a = e.this.f75762c.h(i10);
            return tA;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            r.a(this.f75767b != -1);
            e eVar = e.this;
            eVar.f75763d -= (long) eVar.f75762c.i(this.f75767b);
            this.f75766a = e.this.f75762c.a(this.f75766a, this.f75767b);
            this.f75767b = -1;
            this.f75768c = e.this.f75762c.f76026d;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iA = c3.a(objectInputStream);
        a(3);
        c3.a(this, objectInputStream, iA);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        c3.a(this, objectOutputStream);
    }

    public abstract void a(int i10);

    public void a(h2<? super E> h2Var) {
        io.odeeo.internal.v0.u.checkNotNull(h2Var);
        int iA = this.f75762c.a();
        while (iA >= 0) {
            h2Var.add(this.f75762c.c(iA), this.f75762c.d(iA));
            iA = this.f75762c.h(iA);
        }
    }

    @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
    public final int add(E e10, int i10) {
        if (i10 == 0) {
            return count(e10);
        }
        io.odeeo.internal.v0.u.checkArgument(i10 > 0, "occurrences cannot be negative: %s", i10);
        int iA = this.f75762c.a(e10);
        if (iA == -1) {
            this.f75762c.put(e10, i10);
            this.f75763d += (long) i10;
            return 0;
        }
        int iD = this.f75762c.d(iA);
        long j10 = i10;
        long j11 = ((long) iD) + j10;
        io.odeeo.internal.v0.u.checkArgument(j11 <= 2147483647L, "too many occurrences: %s", j11);
        this.f75762c.b(iA, (int) j11);
        this.f75763d += j10;
        return iD;
    }

    @Override // io.odeeo.internal.w0.h
    public final int c() {
        return this.f75762c.c();
    }

    @Override // io.odeeo.internal.w0.h, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f75762c.clear();
        this.f75763d = 0L;
    }

    @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
    public final int count(Object obj) {
        return this.f75762c.get(obj);
    }

    @Override // io.odeeo.internal.w0.h
    public final Iterator<E> d() {
        return new a();
    }

    @Override // io.odeeo.internal.w0.h
    public final Iterator<h2.a<E>> e() {
        return new b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, io.odeeo.internal.w0.h2
    public final Iterator<E> iterator() {
        return i2.a((h2) this);
    }

    @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
    public final int remove(Object obj, int i10) {
        if (i10 == 0) {
            return count(obj);
        }
        io.odeeo.internal.v0.u.checkArgument(i10 > 0, "occurrences cannot be negative: %s", i10);
        int iA = this.f75762c.a(obj);
        if (iA == -1) {
            return 0;
        }
        int iD = this.f75762c.d(iA);
        if (iD > i10) {
            this.f75762c.b(iA, iD - i10);
        } else {
            this.f75762c.i(iA);
            i10 = iD;
        }
        this.f75763d -= (long) i10;
        return iD;
    }

    @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
    public final int setCount(E e10, int i10) {
        r.a(i10, "count");
        int iRemove = i10 == 0 ? this.f75762c.remove(e10) : this.f75762c.put(e10, i10);
        this.f75763d += (long) (i10 - iRemove);
        return iRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, io.odeeo.internal.w0.h2
    public final int size() {
        return io.odeeo.internal.y0.d.saturatedCast(this.f75763d);
    }

    @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
    public final boolean setCount(E e10, int i10, int i11) {
        r.a(i10, "oldCount");
        r.a(i11, "newCount");
        int iA = this.f75762c.a(e10);
        if (iA == -1) {
            if (i10 != 0) {
                return false;
            }
            if (i11 > 0) {
                this.f75762c.put(e10, i11);
                this.f75763d += (long) i11;
            }
            return true;
        }
        if (this.f75762c.d(iA) != i10) {
            return false;
        }
        if (i11 == 0) {
            this.f75762c.i(iA);
            this.f75763d -= (long) i10;
        } else {
            this.f75762c.b(iA, i11);
            this.f75763d += (long) (i11 - i10);
        }
        return true;
    }
}
