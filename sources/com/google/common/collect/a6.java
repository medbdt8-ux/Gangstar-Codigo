package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a6 extends z5 implements ListIterator {
    protected a6() {
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
