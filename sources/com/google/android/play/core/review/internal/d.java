package com.google.android.play.core.review.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
final class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f25888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzt f25889c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(zzt zztVar, TaskCompletionSource taskCompletionSource, b bVar) {
        super(taskCompletionSource);
        this.f25889c = zztVar;
        this.f25888b = bVar;
    }

    @Override // com.google.android.play.core.review.internal.b
    public final void zza() {
        zzt.j(this.f25889c, this.f25888b);
    }
}
