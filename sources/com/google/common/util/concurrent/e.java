package com.google.common.util.concurrent;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f28383a;

    e(Future future) {
        this.f28383a = future;
    }

    @Override // com.google.common.util.concurrent.d
    public void cancel(boolean z10) {
        this.f28383a.cancel(z10);
    }

    @Override // com.google.common.util.concurrent.d
    public boolean isCancelled() {
        return this.f28383a.isCancelled();
    }
}
