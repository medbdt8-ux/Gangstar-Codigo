package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public interface zzgus extends ExecutorService {
    @Override // java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgus
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    k0 submit(Runnable runnable);

    @Override // java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgus
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    k0 submit(Runnable runnable, Object obj);

    @Override // java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgus
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    k0 submit(Callable callable);
}
