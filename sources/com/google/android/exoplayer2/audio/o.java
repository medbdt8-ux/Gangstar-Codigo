package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
final class o {
    private long A;
    private long B;
    private long C;
    private boolean D;
    private long E;
    private long F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f21575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f21576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AudioTrack f21577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private n f21580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f21581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f21582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f21583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f21584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f21585k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f21586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f21587m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Method f21588n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f21589o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f21590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f21591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f21592r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f21593s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f21594t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f21595u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f21596v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f21597w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f21598x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f21599y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f21600z;

    public interface a {
        void onInvalidLatency(long j10);

        void onPositionAdvancing(long j10);

        void onPositionFramesMismatch(long j10, long j11, long j12, long j13);

        void onSystemTimeUsMismatch(long j10, long j11, long j12, long j13);

        void onUnderrun(int i10, long j10);
    }

    public o(a aVar) {
        this.f21575a = (a) Assertions.checkNotNull(aVar);
        if (Util.f25287a >= 18) {
            try {
                this.f21588n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f21576b = new long[10];
    }

    private boolean a() {
        return this.f21582h && ((AudioTrack) Assertions.checkNotNull(this.f21577c)).getPlayState() == 2 && c() == 0;
    }

    private long b(long j10) {
        return (j10 * 1000000) / ((long) this.f21581g);
    }

    private long c() {
        AudioTrack audioTrack = (AudioTrack) Assertions.checkNotNull(this.f21577c);
        if (this.f21598x != -9223372036854775807L) {
            return Math.min(this.A, this.f21600z + ((((SystemClock.elapsedRealtime() * 1000) - this.f21598x) * ((long) this.f21581g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f21582h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f21595u = this.f21593s;
            }
            playbackHeadPosition += this.f21595u;
        }
        if (Util.f25287a <= 29) {
            if (playbackHeadPosition == 0 && this.f21593s > 0 && playState == 3) {
                if (this.f21599y == -9223372036854775807L) {
                    this.f21599y = SystemClock.elapsedRealtime();
                }
                return this.f21593s;
            }
            this.f21599y = -9223372036854775807L;
        }
        if (this.f21593s > playbackHeadPosition) {
            this.f21594t++;
        }
        this.f21593s = playbackHeadPosition;
        return playbackHeadPosition + (this.f21594t << 32);
    }

    private long d() {
        return b(c());
    }

    private void e(long j10, long j11) {
        n nVar = (n) Assertions.checkNotNull(this.f21580f);
        if (nVar.maybePollTimestamp(j10)) {
            long timestampSystemTimeUs = nVar.getTimestampSystemTimeUs();
            long timestampPositionFrames = nVar.getTimestampPositionFrames();
            if (Math.abs(timestampSystemTimeUs - j10) > 5000000) {
                this.f21575a.onSystemTimeUsMismatch(timestampPositionFrames, timestampSystemTimeUs, j10, j11);
                nVar.rejectTimestamp();
            } else if (Math.abs(b(timestampPositionFrames) - j11) <= 5000000) {
                nVar.acceptTimestamp();
            } else {
                this.f21575a.onPositionFramesMismatch(timestampPositionFrames, timestampSystemTimeUs, j10, j11);
                nVar.rejectTimestamp();
            }
        }
    }

    private void f() {
        long jD = d();
        if (jD == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.f21587m >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            long[] jArr = this.f21576b;
            int i10 = this.f21596v;
            jArr[i10] = jD - jNanoTime;
            this.f21596v = (i10 + 1) % 10;
            int i11 = this.f21597w;
            if (i11 < 10) {
                this.f21597w = i11 + 1;
            }
            this.f21587m = jNanoTime;
            this.f21586l = 0L;
            int i12 = 0;
            while (true) {
                int i13 = this.f21597w;
                if (i12 >= i13) {
                    break;
                }
                this.f21586l += this.f21576b[i12] / ((long) i13);
                i12++;
            }
        }
        if (this.f21582h) {
            return;
        }
        e(jNanoTime, jD);
        g(jNanoTime);
    }

    private void g(long j10) {
        Method method;
        if (!this.f21591q || (method = this.f21588n) == null || j10 - this.f21592r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) Util.castNonNull((Integer) method.invoke(Assertions.checkNotNull(this.f21577c), null))).intValue()) * 1000) - this.f21583i;
            this.f21589o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f21589o = jMax;
            if (jMax > 5000000) {
                this.f21575a.onInvalidLatency(jMax);
                this.f21589o = 0L;
            }
        } catch (Exception unused) {
            this.f21588n = null;
        }
        this.f21592r = j10;
    }

    private static boolean h(int i10) {
        return Util.f25287a < 23 && (i10 == 5 || i10 == 6);
    }

    private void i() {
        this.f21586l = 0L;
        this.f21597w = 0;
        this.f21596v = 0;
        this.f21587m = 0L;
        this.C = 0L;
        this.F = 0L;
        this.f21585k = false;
    }

    public int getAvailableBufferSize(long j10) {
        return this.f21579e - ((int) (j10 - (c() * ((long) this.f21578d))));
    }

    public long getCurrentPositionUs(boolean z10) {
        long jD;
        if (((AudioTrack) Assertions.checkNotNull(this.f21577c)).getPlayState() == 3) {
            f();
        }
        long jNanoTime = System.nanoTime() / 1000;
        n nVar = (n) Assertions.checkNotNull(this.f21580f);
        boolean zHasAdvancingTimestamp = nVar.hasAdvancingTimestamp();
        if (zHasAdvancingTimestamp) {
            jD = b(nVar.getTimestampPositionFrames()) + Util.getMediaDurationForPlayoutDuration(jNanoTime - nVar.getTimestampSystemTimeUs(), this.f21584j);
        } else {
            jD = this.f21597w == 0 ? d() : this.f21586l + jNanoTime;
            if (!z10) {
                jD = Math.max(0L, jD - this.f21589o);
            }
        }
        if (this.D != zHasAdvancingTimestamp) {
            this.F = this.C;
            this.E = this.B;
        }
        long j10 = jNanoTime - this.F;
        if (j10 < 1000000) {
            long mediaDurationForPlayoutDuration = this.E + Util.getMediaDurationForPlayoutDuration(j10, this.f21584j);
            long j11 = (j10 * 1000) / 1000000;
            jD = ((jD * j11) + ((1000 - j11) * mediaDurationForPlayoutDuration)) / 1000;
        }
        if (!this.f21585k) {
            long j12 = this.B;
            if (jD > j12) {
                this.f21585k = true;
                this.f21575a.onPositionAdvancing(System.currentTimeMillis() - Util.usToMs(Util.getPlayoutDurationForMediaDuration(Util.usToMs(jD - j12), this.f21584j)));
            }
        }
        this.C = jNanoTime;
        this.B = jD;
        this.D = zHasAdvancingTimestamp;
        return jD;
    }

    public void handleEndOfStream(long j10) {
        this.f21600z = c();
        this.f21598x = SystemClock.elapsedRealtime() * 1000;
        this.A = j10;
    }

    public boolean hasPendingData(long j10) {
        return j10 > c() || a();
    }

    public boolean isPlaying() {
        return ((AudioTrack) Assertions.checkNotNull(this.f21577c)).getPlayState() == 3;
    }

    public boolean isStalled(long j10) {
        return this.f21599y != -9223372036854775807L && j10 > 0 && SystemClock.elapsedRealtime() - this.f21599y >= 200;
    }

    public boolean mayHandleBuffer(long j10) {
        int playState = ((AudioTrack) Assertions.checkNotNull(this.f21577c)).getPlayState();
        if (this.f21582h) {
            if (playState == 2) {
                this.f21590p = false;
                return false;
            }
            if (playState == 1 && c() == 0) {
                return false;
            }
        }
        boolean z10 = this.f21590p;
        boolean zHasPendingData = hasPendingData(j10);
        this.f21590p = zHasPendingData;
        if (z10 && !zHasPendingData && playState != 1) {
            this.f21575a.onUnderrun(this.f21579e, Util.usToMs(this.f21583i));
        }
        return true;
    }

    public boolean pause() {
        i();
        if (this.f21598x != -9223372036854775807L) {
            return false;
        }
        ((n) Assertions.checkNotNull(this.f21580f)).reset();
        return true;
    }

    public void reset() {
        i();
        this.f21577c = null;
        this.f21580f = null;
    }

    public void setAudioTrack(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        this.f21577c = audioTrack;
        this.f21578d = i11;
        this.f21579e = i12;
        this.f21580f = new n(audioTrack);
        this.f21581g = audioTrack.getSampleRate();
        this.f21582h = z10 && h(i10);
        boolean zIsEncodingLinearPcm = Util.isEncodingLinearPcm(i10);
        this.f21591q = zIsEncodingLinearPcm;
        this.f21583i = zIsEncodingLinearPcm ? b(i12 / i11) : -9223372036854775807L;
        this.f21593s = 0L;
        this.f21594t = 0L;
        this.f21595u = 0L;
        this.f21590p = false;
        this.f21598x = -9223372036854775807L;
        this.f21599y = -9223372036854775807L;
        this.f21592r = 0L;
        this.f21589o = 0L;
        this.f21584j = 1.0f;
    }

    public void setAudioTrackPlaybackSpeed(float f10) {
        this.f21584j = f10;
        n nVar = this.f21580f;
        if (nVar != null) {
            nVar.reset();
        }
    }

    public void start() {
        ((n) Assertions.checkNotNull(this.f21580f)).reset();
    }
}
