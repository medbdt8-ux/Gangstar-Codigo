package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.z2;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f25367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f25369c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f25370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private z2 f25371f = z2.f25654e;

    public u(b bVar) {
        this.f25367a = bVar;
    }

    @Override // com.google.android.exoplayer2.util.n
    public z2 getPlaybackParameters() {
        return this.f25371f;
    }

    @Override // com.google.android.exoplayer2.util.n
    public long getPositionUs() {
        long j10 = this.f25369c;
        if (!this.f25368b) {
            return j10;
        }
        long jElapsedRealtime = this.f25367a.elapsedRealtime() - this.f25370e;
        z2 z2Var = this.f25371f;
        return j10 + (z2Var.f25656a == 1.0f ? Util.msToUs(jElapsedRealtime) : z2Var.getMediaTimeUsForPlayoutTimeMs(jElapsedRealtime));
    }

    public void resetPosition(long j10) {
        this.f25369c = j10;
        if (this.f25368b) {
            this.f25370e = this.f25367a.elapsedRealtime();
        }
    }

    @Override // com.google.android.exoplayer2.util.n
    public void setPlaybackParameters(z2 z2Var) {
        if (this.f25368b) {
            resetPosition(getPositionUs());
        }
        this.f25371f = z2Var;
    }

    public void start() {
        if (this.f25368b) {
            return;
        }
        this.f25370e = this.f25367a.elapsedRealtime();
        this.f25368b = true;
    }

    public void stop() {
        if (this.f25368b) {
            resetPosition(getPositionUs());
            this.f25368b = false;
        }
    }
}
