package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c implements Iterator, pc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f77644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f77645b;

    private final boolean d() {
        this.f77644a = 3;
        a();
        return this.f77644a == 1;
    }

    protected abstract void a();

    protected final void b() {
        this.f77644a = 2;
    }

    protected final void c(Object obj) {
        this.f77645b = obj;
        this.f77644a = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10 = this.f77644a;
        if (i10 == 0) {
            return d();
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f77644a;
        if (i10 == 1) {
            this.f77644a = 0;
            return this.f77645b;
        }
        if (i10 == 2 || !d()) {
            throw new NoSuchElementException();
        }
        this.f77644a = 0;
        return this.f77645b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
