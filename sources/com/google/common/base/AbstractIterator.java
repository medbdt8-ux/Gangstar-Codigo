package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractIterator implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private State f25973a = State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f25974b;

    private enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractIterator() {
    }

    private boolean c() {
        this.f25973a = State.FAILED;
        this.f25974b = a();
        if (this.f25973a == State.DONE) {
            return false;
        }
        this.f25973a = State.READY;
        return true;
    }

    protected abstract Object a();

    protected final Object b() {
        this.f25973a = State.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Preconditions.checkState(this.f25973a != State.FAILED);
        int iOrdinal = this.f25973a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return c();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f25973a = State.NOT_READY;
        Object objA = f.a(this.f25974b);
        this.f25974b = null;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
