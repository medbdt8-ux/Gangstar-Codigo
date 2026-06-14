package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;

/* JADX INFO: loaded from: classes5.dex */
public final class SettableFuture<V> extends AbstractFuture.i {
    private SettableFuture() {
    }

    public static <V> SettableFuture<V> create() {
        return new SettableFuture<>();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean set(V v10) {
        return super.set(v10);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean setException(Throwable th) {
        return super.setException(th);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean setFuture(k0 k0Var) {
        return super.setFuture(k0Var);
    }
}
