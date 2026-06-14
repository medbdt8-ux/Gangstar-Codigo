package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
final class c extends com.google.android.play.core.review.internal.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f25876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f f25877c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c(f fVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f25877c = fVar;
        this.f25876b = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, h3.c] */
    @Override // com.google.android.play.core.review.internal.b
    protected final void zza() {
        try {
            ?? Zze = this.f25877c.f25883a.zze();
            String str = this.f25877c.f25884b;
            Bundle bundleZza = zzj.zza();
            f fVar = this.f25877c;
            Zze.zzc(str, bundleZza, new e(fVar, this.f25876b, fVar.f25884b));
        } catch (RemoteException e10) {
            f.f25882c.zzc(e10, "error requesting in-app review for %s", this.f25877c.f25884b);
            this.f25876b.trySetException(new RuntimeException(e10));
        }
    }
}
