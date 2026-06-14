package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.review.internal.zzt;

/* JADX INFO: loaded from: classes5.dex */
abstract class d extends h3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final h3.f f25878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TaskCompletionSource f25879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f f25880c;

    d(f fVar, h3.f fVar2, TaskCompletionSource taskCompletionSource) {
        this.f25880c = fVar;
        this.f25878a = fVar2;
        this.f25879b = taskCompletionSource;
    }

    @Override // h3.d, h3.e
    public void zzb(Bundle bundle) throws RemoteException {
        zzt zztVar = this.f25880c.f25883a;
        if (zztVar != null) {
            zztVar.zzr(this.f25879b);
        }
        this.f25878a.zzd("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
