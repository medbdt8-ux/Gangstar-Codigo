package io.bidmachine.media3.exoplayer;

import android.os.SystemClock;
import com.google.common.primitives.Longs;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f59896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f59897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f59898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f59899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f59900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f59901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f59902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f59903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f59904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f59905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f59906k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f59907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f59908m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f59909n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f59910o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f59911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f59912q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f59913r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f59914s;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f59915a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f59916b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f59917c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f59918d = 1.0E-7f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f59919e = Util.msToUs(20);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f59920f = Util.msToUs(500);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f59921g = 0.999f;

        public k build() {
            return new k(this.f59915a, this.f59916b, this.f59917c, this.f59918d, this.f59919e, this.f59920f, this.f59921g);
        }

        public b setFallbackMaxPlaybackSpeed(float f10) {
            Assertions.checkArgument(f10 >= 1.0f);
            this.f59916b = f10;
            return this;
        }

        public b setFallbackMinPlaybackSpeed(float f10) {
            Assertions.checkArgument(0.0f < f10 && f10 <= 1.0f);
            this.f59915a = f10;
            return this;
        }

        public b setMaxLiveOffsetErrorMsForUnitSpeed(long j10) {
            Assertions.checkArgument(j10 > 0);
            this.f59919e = Util.msToUs(j10);
            return this;
        }

        public b setMinPossibleLiveOffsetSmoothingFactor(float f10) {
            Assertions.checkArgument(f10 >= 0.0f && f10 < 1.0f);
            this.f59921g = f10;
            return this;
        }

        public b setMinUpdateIntervalMs(long j10) {
            Assertions.checkArgument(j10 > 0);
            this.f59917c = j10;
            return this;
        }

        public b setProportionalControlFactor(float f10) {
            Assertions.checkArgument(f10 > 0.0f);
            this.f59918d = f10 / 1000000.0f;
            return this;
        }

        public b setTargetLiveOffsetIncrementOnRebufferMs(long j10) {
            Assertions.checkArgument(j10 >= 0);
            this.f59920f = Util.msToUs(j10);
            return this;
        }
    }

    private void a(long j10) {
        long j11 = this.f59913r + (this.f59914s * 3);
        if (this.f59908m > j11) {
            float fMsToUs = Util.msToUs(this.f59898c);
            this.f59908m = Longs.max(j11, this.f59905j, this.f59908m - (((long) ((this.f59911p - 1.0f) * fMsToUs)) + ((long) ((this.f59909n - 1.0f) * fMsToUs))));
            return;
        }
        long jConstrainValue = Util.constrainValue(j10 - ((long) (Math.max(0.0f, this.f59911p - 1.0f) / this.f59899d)), this.f59908m, j11);
        this.f59908m = jConstrainValue;
        long j12 = this.f59907l;
        if (j12 == -9223372036854775807L || jConstrainValue <= j12) {
            return;
        }
        this.f59908m = j12;
    }

    private void b() {
        long j10;
        long j11 = this.f59903h;
        if (j11 != -9223372036854775807L) {
            j10 = this.f59904i;
            if (j10 == -9223372036854775807L) {
                long j12 = this.f59906k;
                if (j12 != -9223372036854775807L && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f59907l;
                if (j10 == -9223372036854775807L || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f59905j == j10) {
            return;
        }
        this.f59905j = j10;
        this.f59908m = j10;
        this.f59913r = -9223372036854775807L;
        this.f59914s = -9223372036854775807L;
        this.f59912q = -9223372036854775807L;
    }

    private static long c(long j10, long j11, float f10) {
        return (long) ((j10 * f10) + ((1.0f - f10) * j11));
    }

    private void d(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.f59913r;
        if (j13 == -9223372036854775807L) {
            this.f59913r = j12;
            this.f59914s = 0L;
        } else {
            long jMax = Math.max(j12, c(j13, j12, this.f59902g));
            this.f59913r = jMax;
            this.f59914s = c(this.f59914s, Math.abs(j12 - jMax), this.f59902g);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.j3
    public float getAdjustedPlaybackSpeed(long j10, long j11) {
        if (this.f59903h == -9223372036854775807L) {
            return 1.0f;
        }
        d(j10, j11);
        if (this.f59912q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f59912q < this.f59898c) {
            return this.f59911p;
        }
        this.f59912q = SystemClock.elapsedRealtime();
        a(j10);
        long j12 = j10 - this.f59908m;
        if (Math.abs(j12) < this.f59900e) {
            this.f59911p = 1.0f;
        } else {
            this.f59911p = Util.constrainValue((this.f59899d * j12) + 1.0f, this.f59910o, this.f59909n);
        }
        return this.f59911p;
    }

    @Override // io.bidmachine.media3.exoplayer.j3
    public long getTargetLiveOffsetUs() {
        return this.f59908m;
    }

    @Override // io.bidmachine.media3.exoplayer.j3
    public void notifyRebuffer() {
        long j10 = this.f59908m;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f59901f;
        this.f59908m = j11;
        long j12 = this.f59907l;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f59908m = j12;
        }
        this.f59912q = -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.exoplayer.j3
    public void setLiveConfiguration(MediaItem.LiveConfiguration liveConfiguration) {
        this.f59903h = Util.msToUs(liveConfiguration.f57428a);
        this.f59906k = Util.msToUs(liveConfiguration.f57429b);
        this.f59907l = Util.msToUs(liveConfiguration.f57430c);
        float f10 = liveConfiguration.f57431d;
        if (f10 == -3.4028235E38f) {
            f10 = this.f59896a;
        }
        this.f59910o = f10;
        float f11 = liveConfiguration.f57432e;
        if (f11 == -3.4028235E38f) {
            f11 = this.f59897b;
        }
        this.f59909n = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            this.f59903h = -9223372036854775807L;
        }
        b();
    }

    @Override // io.bidmachine.media3.exoplayer.j3
    public void setTargetLiveOffsetOverrideUs(long j10) {
        this.f59904i = j10;
        b();
    }

    private k(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.f59896a = f10;
        this.f59897b = f11;
        this.f59898c = j10;
        this.f59899d = f12;
        this.f59900e = j11;
        this.f59901f = j12;
        this.f59902g = f13;
        this.f59903h = -9223372036854775807L;
        this.f59904i = -9223372036854775807L;
        this.f59906k = -9223372036854775807L;
        this.f59907l = -9223372036854775807L;
        this.f59910o = f10;
        this.f59909n = f11;
        this.f59911p = 1.0f;
        this.f59912q = -9223372036854775807L;
        this.f59905j = -9223372036854775807L;
        this.f59908m = -9223372036854775807L;
        this.f59913r = -9223372036854775807L;
        this.f59914s = -9223372036854775807L;
    }
}
