package com.fyber.inneractive.sdk.player.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.l f16637a = new com.fyber.inneractive.sdk.player.exoplayer2.upstream.l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16638b = ((long) DefaultLoadControl.DEFAULT_MIN_BUFFER_MS) * 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f16639c = ((long) 30000) * 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16640d = 2500000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16641e = 5000000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16643g;

    public final void a(boolean z10) {
        this.f16642f = 0;
        this.f16643g = false;
        if (z10) {
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.l lVar = this.f16637a;
            synchronized (lVar) {
                lVar.a(0);
            }
        }
    }
}
