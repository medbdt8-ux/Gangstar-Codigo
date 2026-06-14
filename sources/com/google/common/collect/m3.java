package com.google.common.collect;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m3 {
    protected m3() {
    }

    protected abstract Object delegate();

    public String toString() {
        return delegate().toString();
    }
}
