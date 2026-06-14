package com.fyber.inneractive.sdk.player.exoplayer2.util;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f18087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f18088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.s f18089d = com.fyber.inneractive.sdk.player.exoplayer2.s.f17747d;

    public final void a(long j10) {
        this.f18087b = j10;
        if (this.f18086a) {
            this.f18088c = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.util.h
    public final long b() {
        long j10 = this.f18087b;
        if (!this.f18086a) {
            return j10;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f18088c;
        com.fyber.inneractive.sdk.player.exoplayer2.s sVar = this.f18089d;
        if (sVar.f17748a != 1.0f) {
            return j10 + (jElapsedRealtime * ((long) sVar.f17750c));
        }
        int i10 = com.fyber.inneractive.sdk.player.exoplayer2.b.f16635a;
        return j10 + (jElapsedRealtime != -9223372036854775807L ? 1000 * jElapsedRealtime : -9223372036854775807L);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.util.h
    public final com.fyber.inneractive.sdk.player.exoplayer2.s a(com.fyber.inneractive.sdk.player.exoplayer2.s sVar) {
        if (this.f18086a) {
            a(b());
        }
        this.f18089d = sVar;
        return sVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.util.h
    public final com.fyber.inneractive.sdk.player.exoplayer2.s a() {
        return this.f18089d;
    }
}
