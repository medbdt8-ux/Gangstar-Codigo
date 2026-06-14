package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractIterator extends z5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private State f26370a = State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f26371b;

    private enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractIterator() {
    }

    private boolean b() {
        this.f26370a = State.FAILED;
        this.f26371b = computeNext();
        if (this.f26370a == State.DONE) {
            return false;
        }
        this.f26370a = State.READY;
        return true;
    }

    protected final Object a() {
        this.f26370a = State.DONE;
        return null;
    }

    protected abstract Object computeNext();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Preconditions.checkState(this.f26370a != State.FAILED);
        int iOrdinal = this.f26370a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return b();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f26370a = State.NOT_READY;
        Object objA = r4.a(this.f26371b);
        this.f26371b = null;
        return objA;
    }

    public final Object peek() {
        if (hasNext()) {
            return r4.a(this.f26371b);
        }
        throw new NoSuchElementException();
    }
}
