package com.fyber.inneractive.sdk.player.exoplayer2.source;

import com.fyber.inneractive.sdk.player.controller.b0;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f17777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f17778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f17779c;

    public e(f fVar, int i10, com.fyber.inneractive.sdk.player.exoplayer2.o oVar, int i11, Object obj, long j10) {
        this.f17779c = fVar;
        this.f17777a = obj;
        this.f17778b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f17779c.f17781b;
        com.fyber.inneractive.sdk.player.exoplayer2.b.a(this.f17778b);
        IAlog.a("%s AdaptiveMediaSourceEventListener onDownstreamFormatChanged called.", b0Var.a());
    }
}
