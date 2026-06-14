package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f3 extends m3 implements Iterator {
    protected f3() {
    }

    protected abstract Iterator d();

    @Override // java.util.Iterator
    public boolean hasNext() {
        return d().hasNext();
    }

    public Object next() {
        return d().next();
    }

    public void remove() {
        d().remove();
    }
}
