package com.google.android.play.core.review;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.review.internal.zzt;
import com.google.android.play.core.review.internal.zzw;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h3.f f25882c = new h3.f("ReviewService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    zzt f25883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25884b;

    public f(Context context) {
        this.f25884b = context.getPackageName();
        if (zzw.zza(context)) {
            this.f25883a = new zzt(context, f25882c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), g3.b.f54839a, null, null);
        }
    }

    public final Task zza() {
        h3.f fVar = f25882c;
        fVar.zzd("requestInAppReview (%s)", this.f25884b);
        if (this.f25883a == null) {
            fVar.zzb("Play Store app is either not installed or not the official version", new Object[0]);
            return Tasks.forException(new ReviewException(-1));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f25883a.zzp(new c(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
