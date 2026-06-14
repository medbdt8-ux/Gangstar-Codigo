package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
final class zzcjf implements ThreadFactory {
    private final AtomicInteger zza = new AtomicInteger(1);
    private final int zzb;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int andIncrement = this.zza.getAndIncrement();
        StringBuilder sb2 = new StringBuilder(String.valueOf(andIncrement).length() + 26);
        sb2.append("AdWorker(WebViewStartup) #");
        sb2.append(andIncrement);
        return new zzcje(this, runnable, sb2.toString(), runnable);
    }

    final /* synthetic */ int zza() {
        return this.zzb;
    }
}
