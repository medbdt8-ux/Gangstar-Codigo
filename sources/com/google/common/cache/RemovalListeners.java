package com.google.common.cache;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class RemovalListeners {
    public static <K, V> l asynchronous(final l lVar, final Executor executor) {
        Preconditions.checkNotNull(lVar);
        Preconditions.checkNotNull(executor);
        return new l() { // from class: com.google.common.cache.m
            @Override // com.google.common.cache.l
            public final void onRemoval(RemovalNotification removalNotification) {
                RemovalListeners.d(executor, lVar, removalNotification);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Executor executor, final l lVar, final RemovalNotification removalNotification) {
        executor.execute(new Runnable() { // from class: com.google.common.cache.n
            @Override // java.lang.Runnable
            public final void run() {
                lVar.onRemoval(removalNotification);
            }
        });
    }
}
