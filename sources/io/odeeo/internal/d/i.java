package io.odeeo.internal.d;

import android.os.SystemClock;
import io.odeeo.internal.d.z;

/* JADX INFO: loaded from: classes10.dex */
public final class i implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f70993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f70994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f70995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f70997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f70998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f70999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f71000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f71001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f71002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f71003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f71004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f71005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f71006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f71007o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f71008p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f71009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f71010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f71011s;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f71012a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f71013b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f71014c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f71015d = 1.0E-7f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f71016e = io.odeeo.internal.s0.g0.msToUs(20);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f71017f = io.odeeo.internal.s0.g0.msToUs(500);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f71018g = 0.999f;

        public i build() {
            return new i(this.f71012a, this.f71013b, this.f71014c, this.f71015d, this.f71016e, this.f71017f, this.f71018g);
        }

        public b setFallbackMaxPlaybackSpeed(float f10) {
            io.odeeo.internal.s0.a.checkArgument(f10 >= 1.0f);
            this.f71013b = f10;
            return this;
        }

        public b setFallbackMinPlaybackSpeed(float f10) {
            io.odeeo.internal.s0.a.checkArgument(0.0f < f10 && f10 <= 1.0f);
            this.f71012a = f10;
            return this;
        }

        public b setMaxLiveOffsetErrorMsForUnitSpeed(long j10) {
            io.odeeo.internal.s0.a.checkArgument(j10 > 0);
            this.f71016e = io.odeeo.internal.s0.g0.msToUs(j10);
            return this;
        }

        public b setMinPossibleLiveOffsetSmoothingFactor(float f10) {
            io.odeeo.internal.s0.a.checkArgument(f10 >= 0.0f && f10 < 1.0f);
            this.f71018g = f10;
            return this;
        }

        public b setMinUpdateIntervalMs(long j10) {
            io.odeeo.internal.s0.a.checkArgument(j10 > 0);
            this.f71014c = j10;
            return this;
        }

        public b setProportionalControlFactor(float f10) {
            io.odeeo.internal.s0.a.checkArgument(f10 > 0.0f);
            this.f71015d = f10 / 1000000.0f;
            return this;
        }

        public b setTargetLiveOffsetIncrementOnRebufferMs(long j10) {
            io.odeeo.internal.s0.a.checkArgument(j10 >= 0);
            this.f71017f = io.odeeo.internal.s0.g0.msToUs(j10);
            return this;
        }
    }

    public static long a(long j10, long j11, float f10) {
        return (long) ((j10 * f10) + ((1.0f - f10) * j11));
    }

    @Override // io.odeeo.internal.d.x
    public float getAdjustedPlaybackSpeed(long j10, long j11) {
        if (this.f71000h == -9223372036854775807L) {
            return 1.0f;
        }
        a(j10, j11);
        if (this.f71009q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f71009q < this.f70995c) {
            return this.f71008p;
        }
        this.f71009q = SystemClock.elapsedRealtime();
        a(j10);
        long j12 = j10 - this.f71005m;
        if (Math.abs(j12) < this.f70997e) {
            this.f71008p = 1.0f;
        } else {
            this.f71008p = io.odeeo.internal.s0.g0.constrainValue((this.f70996d * j12) + 1.0f, this.f71007o, this.f71006n);
        }
        return this.f71008p;
    }

    @Override // io.odeeo.internal.d.x
    public long getTargetLiveOffsetUs() {
        return this.f71005m;
    }

    @Override // io.odeeo.internal.d.x
    public void notifyRebuffer() {
        long j10 = this.f71005m;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f70998f;
        this.f71005m = j11;
        long j12 = this.f71004l;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f71005m = j12;
        }
        this.f71009q = -9223372036854775807L;
    }

    @Override // io.odeeo.internal.d.x
    public void setLiveConfiguration(z.g gVar) {
        this.f71000h = io.odeeo.internal.s0.g0.msToUs(gVar.f71443a);
        this.f71003k = io.odeeo.internal.s0.g0.msToUs(gVar.f71444b);
        this.f71004l = io.odeeo.internal.s0.g0.msToUs(gVar.f71445c);
        float f10 = gVar.f71446d;
        if (f10 == -3.4028235E38f) {
            f10 = this.f70993a;
        }
        this.f71007o = f10;
        float f11 = gVar.f71447e;
        if (f11 == -3.4028235E38f) {
            f11 = this.f70994b;
        }
        this.f71006n = f11;
        a();
    }

    @Override // io.odeeo.internal.d.x
    public void setTargetLiveOffsetOverrideUs(long j10) {
        this.f71001i = j10;
        a();
    }

    public i(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.f70993a = f10;
        this.f70994b = f11;
        this.f70995c = j10;
        this.f70996d = f12;
        this.f70997e = j11;
        this.f70998f = j12;
        this.f70999g = f13;
        this.f71000h = -9223372036854775807L;
        this.f71001i = -9223372036854775807L;
        this.f71003k = -9223372036854775807L;
        this.f71004l = -9223372036854775807L;
        this.f71007o = f10;
        this.f71006n = f11;
        this.f71008p = 1.0f;
        this.f71009q = -9223372036854775807L;
        this.f71002j = -9223372036854775807L;
        this.f71005m = -9223372036854775807L;
        this.f71010r = -9223372036854775807L;
        this.f71011s = -9223372036854775807L;
    }

    public final void a() {
        long j10 = this.f71000h;
        if (j10 != -9223372036854775807L) {
            long j11 = this.f71001i;
            if (j11 != -9223372036854775807L) {
                j10 = j11;
            }
            long j12 = this.f71003k;
            if (j12 != -9223372036854775807L && j10 < j12) {
                j10 = j12;
            }
            long j13 = this.f71004l;
            if (j13 != -9223372036854775807L && j10 > j13) {
                j10 = j13;
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f71002j == j10) {
            return;
        }
        this.f71002j = j10;
        this.f71005m = j10;
        this.f71010r = -9223372036854775807L;
        this.f71011s = -9223372036854775807L;
        this.f71009q = -9223372036854775807L;
    }

    public final void a(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.f71010r;
        if (j13 == -9223372036854775807L) {
            this.f71010r = j12;
            this.f71011s = 0L;
        } else {
            long jMax = Math.max(j12, a(j13, j12, this.f70999g));
            this.f71010r = jMax;
            this.f71011s = a(this.f71011s, Math.abs(j12 - jMax), this.f70999g);
        }
    }

    public final void a(long j10) {
        long j11 = this.f71010r + (this.f71011s * 3);
        if (this.f71005m > j11) {
            float fMsToUs = io.odeeo.internal.s0.g0.msToUs(this.f70995c);
            this.f71005m = io.odeeo.internal.y0.e.max(j11, this.f71002j, this.f71005m - (((long) ((this.f71008p - 1.0f) * fMsToUs)) + ((long) ((this.f71006n - 1.0f) * fMsToUs))));
            return;
        }
        long jConstrainValue = io.odeeo.internal.s0.g0.constrainValue(j10 - ((long) (Math.max(0.0f, this.f71008p - 1.0f) / this.f70996d)), this.f71005m, j11);
        this.f71005m = jConstrainValue;
        long j12 = this.f71004l;
        if (j12 == -9223372036854775807L || jConstrainValue <= j12) {
            return;
        }
        this.f71005m = j12;
    }
}
