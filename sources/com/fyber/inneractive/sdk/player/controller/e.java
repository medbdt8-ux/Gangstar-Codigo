package com.fyber.inneractive.sdk.player.controller;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f16427a;

    public e(f fVar) {
        this.f16427a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar = this.f16427a.f16432s;
        if (gVar != null) {
            gVar.a(gVar.a(), -9223372036854775807L);
            this.f16427a.f16432s.f17578d.f17628f.sendEmptyMessage(5);
            com.fyber.inneractive.sdk.player.exoplayer2.g gVar2 = this.f16427a.f16432s;
            gVar2.f17578d.d();
            gVar2.f17577c.removeCallbacksAndMessages(null);
            this.f16427a.f16432s = null;
        }
    }
}
