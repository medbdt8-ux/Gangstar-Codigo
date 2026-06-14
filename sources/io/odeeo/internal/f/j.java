package io.odeeo.internal.f;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import io.odeeo.internal.s0.g0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public final class j {
    public long A;
    public long B;
    public long C;
    public boolean D;
    public long E;
    public long F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f71709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f71710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public AudioTrack f71711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f71712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f71713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public i f71714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f71715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f71716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f71717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f71718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f71719k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f71720l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f71721m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public Method f71722n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f71723o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f71724p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f71725q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f71726r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f71727s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f71728t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f71729u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f71730v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f71731w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f71732x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f71733y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f71734z;

    public interface a {
        void onInvalidLatency(long j10);

        void onPositionAdvancing(long j10);

        void onPositionFramesMismatch(long j10, long j11, long j12, long j13);

        void onSystemTimeUsMismatch(long j10, long j11, long j12, long j13);

        void onUnderrun(int i10, long j10);
    }

    public j(a aVar) {
        this.f71709a = (a) io.odeeo.internal.s0.a.checkNotNull(aVar);
        if (g0.f74881a >= 18) {
            try {
                this.f71722n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f71710b = new long[10];
    }

    public final void a(long j10, long j11) {
        i iVar = (i) io.odeeo.internal.s0.a.checkNotNull(this.f71714f);
        if (iVar.maybePollTimestamp(j10)) {
            long timestampSystemTimeUs = iVar.getTimestampSystemTimeUs();
            long timestampPositionFrames = iVar.getTimestampPositionFrames();
            if (Math.abs(timestampSystemTimeUs - j10) > 5000000) {
                this.f71709a.onSystemTimeUsMismatch(timestampPositionFrames, timestampSystemTimeUs, j10, j11);
                iVar.rejectTimestamp();
            } else if (Math.abs(a(timestampPositionFrames) - j11) <= 5000000) {
                iVar.acceptTimestamp();
            } else {
                this.f71709a.onPositionFramesMismatch(timestampPositionFrames, timestampSystemTimeUs, j10, j11);
                iVar.rejectTimestamp();
            }
        }
    }

    public final void b(long j10) {
        Method method;
        if (!this.f71725q || (method = this.f71722n) == null || j10 - this.f71726r < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) g0.castNonNull((Integer) method.invoke(io.odeeo.internal.s0.a.checkNotNull(this.f71711c), null))).intValue()) * 1000) - this.f71717i;
            this.f71723o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f71723o = jMax;
            if (jMax > 5000000) {
                this.f71709a.onInvalidLatency(jMax);
                this.f71723o = 0L;
            }
        } catch (Exception unused) {
            this.f71722n = null;
        }
        this.f71726r = j10;
    }

    public final long c() {
        return a(b());
    }

    public final void d() {
        long jC = c();
        if (jC == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.f71721m >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            long[] jArr = this.f71710b;
            int i10 = this.f71730v;
            jArr[i10] = jC - jNanoTime;
            this.f71730v = (i10 + 1) % 10;
            int i11 = this.f71731w;
            if (i11 < 10) {
                this.f71731w = i11 + 1;
            }
            this.f71721m = jNanoTime;
            this.f71720l = 0L;
            int i12 = 0;
            while (true) {
                int i13 = this.f71731w;
                if (i12 >= i13) {
                    break;
                }
                this.f71720l += this.f71710b[i12] / ((long) i13);
                i12++;
            }
        }
        if (this.f71716h) {
            return;
        }
        a(jNanoTime, jC);
        b(jNanoTime);
    }

    public final void e() {
        this.f71720l = 0L;
        this.f71731w = 0;
        this.f71730v = 0;
        this.f71721m = 0L;
        this.C = 0L;
        this.F = 0L;
        this.f71719k = false;
    }

    public int getAvailableBufferSize(long j10) {
        return this.f71713e - ((int) (j10 - (b() * ((long) this.f71712d))));
    }

    public long getCurrentPositionUs(boolean z10) {
        long jC;
        if (((AudioTrack) io.odeeo.internal.s0.a.checkNotNull(this.f71711c)).getPlayState() == 3) {
            d();
        }
        long jNanoTime = System.nanoTime() / 1000;
        i iVar = (i) io.odeeo.internal.s0.a.checkNotNull(this.f71714f);
        boolean zHasAdvancingTimestamp = iVar.hasAdvancingTimestamp();
        if (zHasAdvancingTimestamp) {
            jC = a(iVar.getTimestampPositionFrames()) + g0.getMediaDurationForPlayoutDuration(jNanoTime - iVar.getTimestampSystemTimeUs(), this.f71718j);
        } else {
            jC = this.f71731w == 0 ? c() : this.f71720l + jNanoTime;
            if (!z10) {
                jC = Math.max(0L, jC - this.f71723o);
            }
        }
        if (this.D != zHasAdvancingTimestamp) {
            this.F = this.C;
            this.E = this.B;
        }
        long j10 = jNanoTime - this.F;
        if (j10 < 1000000) {
            long mediaDurationForPlayoutDuration = this.E + g0.getMediaDurationForPlayoutDuration(j10, this.f71718j);
            long j11 = (j10 * 1000) / 1000000;
            jC = ((jC * j11) + ((1000 - j11) * mediaDurationForPlayoutDuration)) / 1000;
        }
        if (!this.f71719k) {
            long j12 = this.B;
            if (jC > j12) {
                this.f71719k = true;
                this.f71709a.onPositionAdvancing(System.currentTimeMillis() - g0.usToMs(g0.getPlayoutDurationForMediaDuration(g0.usToMs(jC - j12), this.f71718j)));
            }
        }
        this.C = jNanoTime;
        this.B = jC;
        this.D = zHasAdvancingTimestamp;
        return jC;
    }

    public long getPendingBufferDurationMs(long j10) {
        return g0.usToMs(a(j10 - b()));
    }

    public void handleEndOfStream(long j10) {
        this.f71734z = b();
        this.f71732x = SystemClock.elapsedRealtime() * 1000;
        this.A = j10;
    }

    public boolean hasPendingData(long j10) {
        return j10 > b() || a();
    }

    public boolean isPlaying() {
        return ((AudioTrack) io.odeeo.internal.s0.a.checkNotNull(this.f71711c)).getPlayState() == 3;
    }

    public boolean isStalled(long j10) {
        return this.f71733y != -9223372036854775807L && j10 > 0 && SystemClock.elapsedRealtime() - this.f71733y >= 200;
    }

    public boolean mayHandleBuffer(long j10) {
        int playState = ((AudioTrack) io.odeeo.internal.s0.a.checkNotNull(this.f71711c)).getPlayState();
        if (this.f71716h) {
            if (playState == 2) {
                this.f71724p = false;
                return false;
            }
            if (playState == 1 && b() == 0) {
                return false;
            }
        }
        boolean z10 = this.f71724p;
        boolean zHasPendingData = hasPendingData(j10);
        this.f71724p = zHasPendingData;
        if (z10 && !zHasPendingData && playState != 1) {
            this.f71709a.onUnderrun(this.f71713e, g0.usToMs(this.f71717i));
        }
        return true;
    }

    public boolean pause() {
        e();
        if (this.f71732x != -9223372036854775807L) {
            return false;
        }
        ((i) io.odeeo.internal.s0.a.checkNotNull(this.f71714f)).reset();
        return true;
    }

    public void reset() {
        e();
        this.f71711c = null;
        this.f71714f = null;
    }

    public void setAudioTrack(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        this.f71711c = audioTrack;
        this.f71712d = i11;
        this.f71713e = i12;
        this.f71714f = new i(audioTrack);
        this.f71715g = audioTrack.getSampleRate();
        this.f71716h = z10 && a(i10);
        boolean zIsEncodingLinearPcm = g0.isEncodingLinearPcm(i10);
        this.f71725q = zIsEncodingLinearPcm;
        this.f71717i = zIsEncodingLinearPcm ? a(i12 / i11) : -9223372036854775807L;
        this.f71727s = 0L;
        this.f71728t = 0L;
        this.f71729u = 0L;
        this.f71724p = false;
        this.f71732x = -9223372036854775807L;
        this.f71733y = -9223372036854775807L;
        this.f71726r = 0L;
        this.f71723o = 0L;
        this.f71718j = 1.0f;
    }

    public void setAudioTrackPlaybackSpeed(float f10) {
        this.f71718j = f10;
        i iVar = this.f71714f;
        if (iVar != null) {
            iVar.reset();
        }
    }

    public void start() {
        ((i) io.odeeo.internal.s0.a.checkNotNull(this.f71714f)).reset();
    }

    public final long b() {
        AudioTrack audioTrack = (AudioTrack) io.odeeo.internal.s0.a.checkNotNull(this.f71711c);
        if (this.f71732x != -9223372036854775807L) {
            return Math.min(this.A, this.f71734z + ((((SystemClock.elapsedRealtime() * 1000) - this.f71732x) * ((long) this.f71715g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f71716h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f71729u = this.f71727s;
            }
            playbackHeadPosition += this.f71729u;
        }
        if (g0.f74881a <= 29) {
            if (playbackHeadPosition == 0 && this.f71727s > 0 && playState == 3) {
                if (this.f71733y == -9223372036854775807L) {
                    this.f71733y = SystemClock.elapsedRealtime();
                }
                return this.f71727s;
            }
            this.f71733y = -9223372036854775807L;
        }
        if (this.f71727s > playbackHeadPosition) {
            this.f71728t++;
        }
        this.f71727s = playbackHeadPosition;
        return playbackHeadPosition + (this.f71728t << 32);
    }

    public final long a(long j10) {
        return (j10 * 1000000) / ((long) this.f71715g);
    }

    public final boolean a() {
        return this.f71716h && ((AudioTrack) io.odeeo.internal.s0.a.checkNotNull(this.f71711c)).getPlayState() == 2 && b() == 0;
    }

    public static boolean a(int i10) {
        return g0.f74881a < 23 && (i10 == 5 || i10 == 6);
    }
}
