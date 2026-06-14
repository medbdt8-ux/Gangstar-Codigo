package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
abstract class a extends a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27301b;

    protected a(int i10) {
        this(i10, 0);
    }

    protected abstract Object get(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f27301b < this.f27300a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f27301b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f27301b;
        this.f27301b = i10 + 1;
        return get(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f27301b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f27301b - 1;
        this.f27301b = i10;
        return get(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f27301b - 1;
    }

    protected a(int i10, int i11) {
        Preconditions.checkPositionIndex(i11, i10);
        this.f27300a = i10;
        this.f27301b = i11;
    }
}
