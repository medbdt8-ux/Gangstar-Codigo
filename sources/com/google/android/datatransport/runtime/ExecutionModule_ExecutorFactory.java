package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class ExecutionModule_ExecutorFactory implements b2.a {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ExecutionModule_ExecutorFactory f20736a = new ExecutionModule_ExecutorFactory();
    }

    public static ExecutionModule_ExecutorFactory create() {
        return a.f20736a;
    }

    public static Executor executor() {
        return (Executor) Preconditions.checkNotNullFromProvides(h.a());
    }

    @Override // b2.a, gc.a
    public Executor get() {
        return executor();
    }
}
