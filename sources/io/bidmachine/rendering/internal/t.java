package io.bidmachine.rendering.internal;

import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: classes9.dex */
public interface t extends io.bidmachine.util.n {
    @Override // io.bidmachine.util.n
    /* synthetic */ void onRun() throws Throwable;

    @Override // io.bidmachine.util.n
    default void onThrows(Throwable th) {
        n.b(th);
    }

    @Override // io.bidmachine.util.n, java.lang.Runnable
    @CallSuper
    /* bridge */ /* synthetic */ default void run() {
        super.run();
    }
}
