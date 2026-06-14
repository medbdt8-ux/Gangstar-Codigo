package com.fyber.inneractive.sdk.player.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioTrack f16537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f16542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f16543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f16544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f16545i;

    public void a(AudioTrack audioTrack, boolean z10) {
        this.f16537a = audioTrack;
        this.f16538b = z10;
        this.f16543g = -9223372036854775807L;
        this.f16540d = 0L;
        this.f16541e = 0L;
        this.f16542f = 0L;
        if (audioTrack != null) {
            this.f16539c = audioTrack.getSampleRate();
        }
    }

    public long b() {
        throw new UnsupportedOperationException();
    }

    public long c() {
        throw new UnsupportedOperationException();
    }

    public final void d() {
        if (this.f16543g != -9223372036854775807L) {
            return;
        }
        this.f16537a.pause();
    }

    public boolean e() {
        return false;
    }

    public final void a(long j10) {
        this.f16544h = a();
        this.f16543g = SystemClock.elapsedRealtime() * 1000;
        this.f16545i = j10;
        this.f16537a.stop();
    }

    public final long a() {
        if (this.f16543g != -9223372036854775807L) {
            return Math.min(this.f16545i, this.f16544h + ((((SystemClock.elapsedRealtime() * 1000) - this.f16543g) * ((long) this.f16539c)) / 1000000));
        }
        int playState = this.f16537a.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) this.f16537a.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f16538b) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f16542f = this.f16540d;
            }
            playbackHeadPosition += this.f16542f;
        }
        if (this.f16540d > playbackHeadPosition) {
            this.f16541e++;
        }
        this.f16540d = playbackHeadPosition;
        return playbackHeadPosition + (this.f16541e << 32);
    }
}
