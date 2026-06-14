package com.fyber.inneractive.sdk.player.exoplayer2.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AudioTimestamp f16546j = new AudioTimestamp();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f16547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f16548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f16549m;

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.k
    public final void a(AudioTrack audioTrack, boolean z10) {
        super.a(audioTrack, z10);
        this.f16547k = 0L;
        this.f16548l = 0L;
        this.f16549m = 0L;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.k
    public final long b() {
        return this.f16549m;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.k
    public final long c() {
        return this.f16546j.nanoTime;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.audio.k
    public final boolean e() {
        boolean timestamp = this.f16537a.getTimestamp(this.f16546j);
        if (timestamp) {
            long j10 = this.f16546j.framePosition;
            if (this.f16548l > j10) {
                this.f16547k++;
            }
            this.f16548l = j10;
            this.f16549m = j10 + (this.f16547k << 32);
        }
        return timestamp;
    }
}
