package io.odeeo.internal.w0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a<E> extends r3<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f75565b;

    public a(int i10) {
        this(i10, 0);
    }

    public abstract E get(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f75565b < this.f75564a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f75565b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f75565b;
        this.f75565b = i10 + 1;
        return get(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f75565b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f75565b - 1;
        this.f75565b = i10;
        return get(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f75565b - 1;
    }

    public a(int i10, int i11) {
        io.odeeo.internal.v0.u.checkPositionIndex(i11, i10);
        this.f75564a = i10;
        this.f75565b = i11;
    }
}
