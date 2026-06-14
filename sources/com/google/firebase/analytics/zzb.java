package com.google.firebase.analytics;

import androidx.annotation.Nullable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
final class zzb implements Callable<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ FirebaseAnalytics f28525a;

    zzb(FirebaseAnalytics firebaseAnalytics) {
        this.f28525a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    @Nullable
    public final /* synthetic */ Long call() throws Exception {
        return this.f28525a.zzb.zzc();
    }
}
