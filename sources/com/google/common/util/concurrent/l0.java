package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes5.dex */
public interface l0 extends ScheduledFuture, k0 {
    @Override // com.google.common.util.concurrent.k0
    /* synthetic */ void addListener(Runnable runnable, Executor executor);
}
