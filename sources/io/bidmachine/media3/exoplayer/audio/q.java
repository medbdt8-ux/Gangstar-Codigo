package io.bidmachine.media3.exoplayer.audio;

import android.media.AudioTrack;
import androidx.work.WorkRequest;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes9.dex */
final class q {
    private long A;
    private long B;
    private long C;
    private long D;
    private boolean E;
    private long F;
    private long G;
    private boolean H;
    private long I;
    private io.bidmachine.media3.common.util.f J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f58897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f58898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AudioTrack f58899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f58901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p f58902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f58903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f58904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f58905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f58906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f58907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f58908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f58909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Method f58910n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f58911o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f58912p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f58913q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f58914r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f58915s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f58916t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f58917u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f58918v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f58919w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f58920x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f58921y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f58922z;

    public interface a {
        void onInvalidLatency(long j10);

        void onPositionAdvancing(long j10);

        void onPositionFramesMismatch(long j10, long j11, long j12, long j13);

        void onSystemTimeUsMismatch(long j10, long j11, long j12, long j13);

        void onUnderrun(int i10, long j10);
    }

    public q(a aVar) {
        this.f58897a = (a) Assertions.checkNotNull(aVar);
        try {
            this.f58910n = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f58898b = new long[10];
        this.J = io.bidmachine.media3.common.util.f.f58065a;
    }

    private boolean a() {
        return this.f58904h && ((AudioTrack) Assertions.checkNotNull(this.f58899c)).getPlayState() == 2 && b() == 0;
    }

    private long b() {
        if (this.f58921y != -9223372036854775807L) {
            return Math.min(this.B, d());
        }
        long jElapsedRealtime = this.J.elapsedRealtime();
        if (jElapsedRealtime - this.f58915s >= 5) {
            j(jElapsedRealtime);
            this.f58915s = jElapsedRealtime;
        }
        return this.f58916t + this.I + (this.f58917u << 32);
    }

    private long c() {
        return Util.sampleCountToDurationUs(b(), this.f58903g);
    }

    private long d() {
        if (((AudioTrack) Assertions.checkNotNull(this.f58899c)).getPlayState() == 2) {
            return this.A;
        }
        return this.A + Util.durationUsToSampleCount(Util.getMediaDurationForPlayoutDuration(Util.msToUs(this.J.elapsedRealtime()) - this.f58921y, this.f58906j), this.f58903g);
    }

    private void e(long j10) {
        p pVar = (p) Assertions.checkNotNull(this.f58902f);
        if (pVar.maybePollTimestamp(j10)) {
            long timestampSystemTimeUs = pVar.getTimestampSystemTimeUs();
            long timestampPositionFrames = pVar.getTimestampPositionFrames();
            long jC = c();
            if (Math.abs(timestampSystemTimeUs - j10) > 5000000) {
                this.f58897a.onSystemTimeUsMismatch(timestampPositionFrames, timestampSystemTimeUs, j10, jC);
                pVar.rejectTimestamp();
            } else if (Math.abs(Util.sampleCountToDurationUs(timestampPositionFrames, this.f58903g) - jC) <= 5000000) {
                pVar.acceptTimestamp();
            } else {
                this.f58897a.onPositionFramesMismatch(timestampPositionFrames, timestampSystemTimeUs, j10, jC);
                pVar.rejectTimestamp();
            }
        }
    }

    private void f() {
        long jNanoTime = this.J.nanoTime() / 1000;
        if (jNanoTime - this.f58909m >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            long jC = c();
            if (jC != 0) {
                this.f58898b[this.f58919w] = Util.getPlayoutDurationForMediaDuration(jC, this.f58906j) - jNanoTime;
                this.f58919w = (this.f58919w + 1) % 10;
                int i10 = this.f58920x;
                if (i10 < 10) {
                    this.f58920x = i10 + 1;
                }
                this.f58909m = jNanoTime;
                this.f58908l = 0L;
                int i11 = 0;
                while (true) {
                    int i12 = this.f58920x;
                    if (i11 >= i12) {
                        break;
                    }
                    this.f58908l += this.f58898b[i11] / ((long) i12);
                    i11++;
                }
            } else {
                return;
            }
        }
        if (this.f58904h) {
            return;
        }
        e(jNanoTime);
        g(jNanoTime);
    }

    private void g(long j10) {
        Method method;
        if (!this.f58913q || (method = this.f58910n) == null || j10 - this.f58914r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) Util.castNonNull((Integer) method.invoke(Assertions.checkNotNull(this.f58899c), null))).intValue()) * 1000) - this.f58905i;
            this.f58911o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f58911o = jMax;
            if (jMax > 5000000) {
                this.f58897a.onInvalidLatency(jMax);
                this.f58911o = 0L;
            }
        } catch (Exception unused) {
            this.f58910n = null;
        }
        this.f58914r = j10;
    }

    private static boolean h(int i10) {
        return Util.f58026a < 23 && (i10 == 5 || i10 == 6);
    }

    private void i() {
        this.f58908l = 0L;
        this.f58920x = 0;
        this.f58919w = 0;
        this.f58909m = 0L;
        this.D = 0L;
        this.G = 0L;
        this.f58907k = false;
    }

    private void j(long j10) {
        AudioTrack audioTrack = (AudioTrack) Assertions.checkNotNull(this.f58899c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f58904h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f58918v = this.f58916t;
            }
            playbackHeadPosition += this.f58918v;
        }
        if (Util.f58026a <= 29) {
            if (playbackHeadPosition == 0 && this.f58916t > 0 && playState == 3) {
                if (this.f58922z == -9223372036854775807L) {
                    this.f58922z = j10;
                    return;
                }
                return;
            }
            this.f58922z = -9223372036854775807L;
        }
        long j11 = this.f58916t;
        if (j11 > playbackHeadPosition) {
            if (this.H) {
                this.I += j11;
                this.H = false;
            } else {
                this.f58917u++;
            }
        }
        this.f58916t = playbackHeadPosition;
    }

    public void expectRawPlaybackHeadReset() {
        this.H = true;
        p pVar = this.f58902f;
        if (pVar != null) {
            pVar.expectTimestampFramePositionReset();
        }
    }

    public int getAvailableBufferSize(long j10) {
        return this.f58901e - ((int) (j10 - (b() * ((long) this.f58900d))));
    }

    public long getCurrentPositionUs() {
        long jMin;
        AudioTrack audioTrack = (AudioTrack) Assertions.checkNotNull(this.f58899c);
        if (audioTrack.getPlayState() == 3) {
            f();
        }
        long jNanoTime = this.J.nanoTime() / 1000;
        p pVar = (p) Assertions.checkNotNull(this.f58902f);
        boolean zHasAdvancingTimestamp = pVar.hasAdvancingTimestamp();
        if (zHasAdvancingTimestamp) {
            jMin = Util.sampleCountToDurationUs(pVar.getTimestampPositionFrames(), this.f58903g) + Util.getMediaDurationForPlayoutDuration(jNanoTime - pVar.getTimestampSystemTimeUs(), this.f58906j);
        } else {
            long jMax = Math.max(0L, (this.f58920x == 0 ? this.f58921y != -9223372036854775807L ? Util.sampleCountToDurationUs(d(), this.f58903g) : c() : Util.getMediaDurationForPlayoutDuration(this.f58908l + jNanoTime, this.f58906j)) - this.f58911o);
            jMin = this.f58921y != -9223372036854775807L ? Math.min(Util.sampleCountToDurationUs(this.B, this.f58903g), jMax) : jMax;
        }
        if (this.E != zHasAdvancingTimestamp) {
            this.G = this.D;
            this.F = this.C;
        }
        long j10 = jNanoTime - this.G;
        if (j10 < 1000000) {
            long mediaDurationForPlayoutDuration = this.F + Util.getMediaDurationForPlayoutDuration(j10, this.f58906j);
            long j11 = (j10 * 1000) / 1000000;
            jMin = ((jMin * j11) + ((1000 - j11) * mediaDurationForPlayoutDuration)) / 1000;
        }
        if (!this.f58907k && jMin > this.C && audioTrack.getPlayState() == 3) {
            this.f58907k = true;
            this.f58897a.onPositionAdvancing(this.J.currentTimeMillis() - Util.usToMs(Util.getPlayoutDurationForMediaDuration(Util.usToMs(jMin - this.C), this.f58906j)));
        }
        this.D = jNanoTime;
        this.C = jMin;
        this.E = zHasAdvancingTimestamp;
        return jMin;
    }

    public void handleEndOfStream(long j10) {
        this.A = b();
        this.f58921y = Util.msToUs(this.J.elapsedRealtime());
        this.B = j10;
    }

    public boolean hasPendingData(long j10) {
        return j10 > Util.durationUsToSampleCount(getCurrentPositionUs(), this.f58903g) || a();
    }

    public boolean isPlaying() {
        return ((AudioTrack) Assertions.checkNotNull(this.f58899c)).getPlayState() == 3;
    }

    public boolean isStalled(long j10) {
        return this.f58922z != -9223372036854775807L && j10 > 0 && this.J.elapsedRealtime() - this.f58922z >= 200;
    }

    public boolean mayHandleBuffer(long j10) {
        int playState = ((AudioTrack) Assertions.checkNotNull(this.f58899c)).getPlayState();
        if (this.f58904h) {
            if (playState == 2) {
                this.f58912p = false;
                return false;
            }
            if (playState == 1 && b() == 0) {
                return false;
            }
        }
        boolean z10 = this.f58912p;
        boolean zHasPendingData = hasPendingData(j10);
        this.f58912p = zHasPendingData;
        if (z10 && !zHasPendingData && playState != 1) {
            this.f58897a.onUnderrun(this.f58901e, Util.usToMs(this.f58905i));
        }
        return true;
    }

    public boolean pause() {
        i();
        if (this.f58921y == -9223372036854775807L) {
            ((p) Assertions.checkNotNull(this.f58902f)).reset();
            return true;
        }
        this.A = b();
        return false;
    }

    public void reset() {
        i();
        this.f58899c = null;
        this.f58902f = null;
    }

    public void setAudioTrack(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        this.f58899c = audioTrack;
        this.f58900d = i11;
        this.f58901e = i12;
        this.f58902f = new p(audioTrack);
        this.f58903g = audioTrack.getSampleRate();
        this.f58904h = z10 && h(i10);
        boolean zIsEncodingLinearPcm = Util.isEncodingLinearPcm(i10);
        this.f58913q = zIsEncodingLinearPcm;
        this.f58905i = zIsEncodingLinearPcm ? Util.sampleCountToDurationUs(i12 / i11, this.f58903g) : -9223372036854775807L;
        this.f58916t = 0L;
        this.f58917u = 0L;
        this.H = false;
        this.I = 0L;
        this.f58918v = 0L;
        this.f58912p = false;
        this.f58921y = -9223372036854775807L;
        this.f58922z = -9223372036854775807L;
        this.f58914r = 0L;
        this.f58911o = 0L;
        this.f58906j = 1.0f;
    }

    public void setAudioTrackPlaybackSpeed(float f10) {
        this.f58906j = f10;
        p pVar = this.f58902f;
        if (pVar != null) {
            pVar.reset();
        }
        i();
    }

    public void setClock(io.bidmachine.media3.common.util.f fVar) {
        this.J = fVar;
    }

    public void start() {
        if (this.f58921y != -9223372036854775807L) {
            this.f58921y = Util.msToUs(this.J.elapsedRealtime());
        }
        ((p) Assertions.checkNotNull(this.f58902f)).reset();
    }
}
