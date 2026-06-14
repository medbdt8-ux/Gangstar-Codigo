package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class Callables {
    public static <T> k asAsyncCallable(final Callable<T> callable, final m0 m0Var) {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(m0Var);
        return new k() { // from class: com.google.common.util.concurrent.m
            @Override // com.google.common.util.concurrent.k
            public final k0 call() {
                return m0Var.submit(callable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object d(Object obj) {
        return obj;
    }

    public static <T> Callable<T> returning(final T t10) {
        return new Callable() { // from class: com.google.common.util.concurrent.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Callables.d(t10);
            }
        };
    }
}
