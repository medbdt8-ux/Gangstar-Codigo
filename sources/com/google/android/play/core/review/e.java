package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
final class e extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final String f25881e;

    e(f fVar, TaskCompletionSource taskCompletionSource, String str) {
        super(fVar, new h3.f("OnRequestInstallCallback"), taskCompletionSource);
        this.f25881e = str;
    }

    @Override // com.google.android.play.core.review.d, h3.d, h3.e
    public final void zzb(Bundle bundle) throws RemoteException {
        super.zzb(bundle);
        this.f25879b.trySetResult(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
