package com.google.android.exoplayer2;

import android.os.SystemClock;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Longs;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f22918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f22919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f22921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f22922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f22923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f22924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f22925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f22926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f22927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f22929l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f22930m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f22931n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f22932o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f22933p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f22934q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f22935r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f22936s;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f22937a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f22938b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f22939c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f22940d = 1.0E-7f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f22941e = Util.msToUs(20);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f22942f = Util.msToUs(500);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f22943g = 0.999f;

        public h build() {
            return new h(this.f22937a, this.f22938b, this.f22939c, this.f22940d, this.f22941e, this.f22942f, this.f22943g);
        }

        public b setFallbackMaxPlaybackSpeed(float f10) {
            Assertions.checkArgument(f10 >= 1.0f);
            this.f22938b = f10;
            return this;
        }

        public b setFallbackMinPlaybackSpeed(float f10) {
            Assertions.checkArgument(0.0f < f10 && f10 <= 1.0f);
            this.f22937a = f10;
            return this;
        }

        public b setMaxLiveOffsetErrorMsForUnitSpeed(long j10) {
            Assertions.checkArgument(j10 > 0);
            this.f22941e = Util.msToUs(j10);
            return this;
        }

        public b setMinPossibleLiveOffsetSmoothingFactor(float f10) {
            Assertions.checkArgument(f10 >= 0.0f && f10 < 1.0f);
            this.f22943g = f10;
            return this;
        }

        public b setMinUpdateIntervalMs(long j10) {
            Assertions.checkArgument(j10 > 0);
            this.f22939c = j10;
            return this;
        }

        public b setProportionalControlFactor(float f10) {
            Assertions.checkArgument(f10 > 0.0f);
            this.f22940d = f10 / 1000000.0f;
            return this;
        }

        public b setTargetLiveOffsetIncrementOnRebufferMs(long j10) {
            Assertions.checkArgument(j10 >= 0);
            this.f22942f = Util.msToUs(j10);
            return this;
        }
    }

    private void a(long j10) {
        long j11 = this.f22935r + (this.f22936s * 3);
        if (this.f22930m > j11) {
            float fMsToUs = Util.msToUs(this.f22920c);
            this.f22930m = Longs.max(j11, this.f22927j, this.f22930m - (((long) ((this.f22933p - 1.0f) * fMsToUs)) + ((long) ((this.f22931n - 1.0f) * fMsToUs))));
            return;
        }
        long jConstrainValue = Util.constrainValue(j10 - ((long) (Math.max(0.0f, this.f22933p - 1.0f) / this.f22921d)), this.f22930m, j11);
        this.f22930m = jConstrainValue;
        long j12 = this.f22929l;
        if (j12 == -9223372036854775807L || jConstrainValue <= j12) {
            return;
        }
        this.f22930m = j12;
    }

    private void b() {
        long j10 = this.f22925h;
        if (j10 != -9223372036854775807L) {
            long j11 = this.f22926i;
            if (j11 != -9223372036854775807L) {
                j10 = j11;
            }
            long j12 = this.f22928k;
            if (j12 != -9223372036854775807L && j10 < j12) {
                j10 = j12;
            }
            long j13 = this.f22929l;
            if (j13 != -9223372036854775807L && j10 > j13) {
                j10 = j13;
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f22927j == j10) {
            return;
        }
        this.f22927j = j10;
        this.f22930m = j10;
        this.f22935r = -9223372036854775807L;
        this.f22936s = -9223372036854775807L;
        this.f22934q = -9223372036854775807L;
    }

    private static long c(long j10, long j11, float f10) {
        return (long) ((j10 * f10) + ((1.0f - f10) * j11));
    }

    private void d(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.f22935r;
        if (j13 == -9223372036854775807L) {
            this.f22935r = j12;
            this.f22936s = 0L;
        } else {
            long jMax = Math.max(j12, c(j13, j12, this.f22924g));
            this.f22935r = jMax;
            this.f22936s = c(this.f22936s, Math.abs(j12 - jMax), this.f22924g);
        }
    }

    @Override // com.google.android.exoplayer2.g2
    public float getAdjustedPlaybackSpeed(long j10, long j11) {
        if (this.f22925h == -9223372036854775807L) {
            return 1.0f;
        }
        d(j10, j11);
        if (this.f22934q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f22934q < this.f22920c) {
            return this.f22933p;
        }
        this.f22934q = SystemClock.elapsedRealtime();
        a(j10);
        long j12 = j10 - this.f22930m;
        if (Math.abs(j12) < this.f22922e) {
            this.f22933p = 1.0f;
        } else {
            this.f22933p = Util.constrainValue((this.f22921d * j12) + 1.0f, this.f22932o, this.f22931n);
        }
        return this.f22933p;
    }

    @Override // com.google.android.exoplayer2.g2
    public long getTargetLiveOffsetUs() {
        return this.f22930m;
    }

    @Override // com.google.android.exoplayer2.g2
    public void notifyRebuffer() {
        long j10 = this.f22930m;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f22923f;
        this.f22930m = j11;
        long j12 = this.f22929l;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f22930m = j12;
        }
        this.f22934q = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.g2
    public void setLiveConfiguration(MediaItem.g gVar) {
        this.f22925h = Util.msToUs(gVar.f21199a);
        this.f22928k = Util.msToUs(gVar.f21200b);
        this.f22929l = Util.msToUs(gVar.f21201c);
        float f10 = gVar.f21202e;
        if (f10 == -3.4028235E38f) {
            f10 = this.f22918a;
        }
        this.f22932o = f10;
        float f11 = gVar.f21203f;
        if (f11 == -3.4028235E38f) {
            f11 = this.f22919b;
        }
        this.f22931n = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            this.f22925h = -9223372036854775807L;
        }
        b();
    }

    @Override // com.google.android.exoplayer2.g2
    public void setTargetLiveOffsetOverrideUs(long j10) {
        this.f22926i = j10;
        b();
    }

    private h(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.f22918a = f10;
        this.f22919b = f11;
        this.f22920c = j10;
        this.f22921d = f12;
        this.f22922e = j11;
        this.f22923f = j12;
        this.f22924g = f13;
        this.f22925h = -9223372036854775807L;
        this.f22926i = -9223372036854775807L;
        this.f22928k = -9223372036854775807L;
        this.f22929l = -9223372036854775807L;
        this.f22932o = f10;
        this.f22931n = f11;
        this.f22933p = 1.0f;
        this.f22934q = -9223372036854775807L;
        this.f22927j = -9223372036854775807L;
        this.f22930m = -9223372036854775807L;
        this.f22935r = -9223372036854775807L;
        this.f22936s = -9223372036854775807L;
    }
}
