package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
abstract class q0 {
    static boolean a(Throwable th, Class cls) {
        return cls.isInstance(th);
    }

    static void b(Throwable th) {
        Preconditions.checkNotNull(th);
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
