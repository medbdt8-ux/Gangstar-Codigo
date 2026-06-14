package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
final class zzc extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f25916a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzc(b bVar, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f25916a = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f25916a.trySetResult(null);
    }
}
