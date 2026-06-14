package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzgte extends AbstractExecutorService implements zzgus {
    @Override // java.util.concurrent.AbstractExecutorService
    protected final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return zzgvh.zze(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgus
    public final /* synthetic */ Future submit(Runnable runnable) {
        return (k0) super.submit(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzgus
    /* JADX INFO: renamed from: zza */
    public final k0 submit(Runnable runnable) {
        return (k0) super.submit(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzgus
    /* JADX INFO: renamed from: zzb */
    public final k0 submit(Runnable runnable, Object obj) {
        return (k0) super.submit(runnable, obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgus
    /* JADX INFO: renamed from: zzc */
    public final k0 submit(Callable callable) {
        return (k0) super.submit(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected final RunnableFuture newTaskFor(Callable callable) {
        return new zzgvh(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgus
    public final /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return (k0) super.submit(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgus
    public final /* synthetic */ Future submit(Callable callable) {
        return (k0) super.submit(callable);
    }
}
