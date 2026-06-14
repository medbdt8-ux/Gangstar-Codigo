package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g extends z5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f27325a;

    protected g(Object obj) {
        this.f27325a = obj;
    }

    protected abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27325a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f27325a;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f27325a = a(obj);
        return obj;
    }
}
