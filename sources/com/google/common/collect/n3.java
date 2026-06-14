package com.google.common.collect;

import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n3 extends d3 implements Queue {
    protected n3() {
    }

    @Override // java.util.Queue
    public Object element() {
        return j().element();
    }

    protected abstract Queue j();

    public boolean offer(Object obj) {
        return j().offer(obj);
    }

    @Override // java.util.Queue
    public Object peek() {
        return j().peek();
    }

    @Override // java.util.Queue
    public Object poll() {
        return j().poll();
    }

    @Override // java.util.Queue
    public Object remove() {
        return j().remove();
    }
}
