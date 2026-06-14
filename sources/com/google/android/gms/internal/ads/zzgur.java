package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes6.dex */
public interface zzgur extends ScheduledFuture, k0 {
    @Override // com.google.common.util.concurrent.k0
    /* synthetic */ void addListener(Runnable runnable, Executor executor);
}
