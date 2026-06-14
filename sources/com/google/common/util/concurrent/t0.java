package com.google.common.util.concurrent;

import com.google.common.math.LongMath;
import com.google.common.util.concurrent.RateLimiter;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
abstract class t0 extends RateLimiter {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double f28428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double f28429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double f28430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f28431f;

    static final class b extends t0 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final double f28432g;

        b(RateLimiter.SleepingStopwatch sleepingStopwatch, double d10) {
            super(sleepingStopwatch);
            this.f28432g = d10;
        }

        @Override // com.google.common.util.concurrent.t0
        double l() {
            return this.f28430e;
        }

        @Override // com.google.common.util.concurrent.t0
        void m(double d10, double d11) {
            double d12 = this.f28429d;
            double d13 = this.f28432g * d10;
            this.f28429d = d13;
            if (d12 == Double.POSITIVE_INFINITY) {
                this.f28428c = d13;
            } else {
                this.f28428c = d12 != 0.0d ? (this.f28428c * d13) / d12 : 0.0d;
            }
        }

        @Override // com.google.common.util.concurrent.t0
        long o(double d10, double d11) {
            return 0L;
        }
    }

    static final class c extends t0 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f28433g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private double f28434h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private double f28435i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private double f28436j;

        c(RateLimiter.SleepingStopwatch sleepingStopwatch, long j10, TimeUnit timeUnit, double d10) {
            super(sleepingStopwatch);
            this.f28433g = timeUnit.toMicros(j10);
            this.f28436j = d10;
        }

        private double p(double d10) {
            return this.f28430e + (d10 * this.f28434h);
        }

        @Override // com.google.common.util.concurrent.t0
        double l() {
            return this.f28433g / this.f28429d;
        }

        @Override // com.google.common.util.concurrent.t0
        void m(double d10, double d11) {
            double d12 = this.f28429d;
            double d13 = this.f28436j * d11;
            long j10 = this.f28433g;
            double d14 = (j10 * 0.5d) / d11;
            this.f28435i = d14;
            double d15 = ((j10 * 2.0d) / (d11 + d13)) + d14;
            this.f28429d = d15;
            this.f28434h = (d13 - d11) / (d15 - d14);
            if (d12 == Double.POSITIVE_INFINITY) {
                this.f28428c = 0.0d;
                return;
            }
            if (d12 != 0.0d) {
                d15 = (this.f28428c * d15) / d12;
            }
            this.f28428c = d15;
        }

        @Override // com.google.common.util.concurrent.t0
        long o(double d10, double d11) {
            long jP;
            double d12 = d10 - this.f28435i;
            if (d12 > 0.0d) {
                double dMin = Math.min(d12, d11);
                jP = (long) (((p(d12) + p(d12 - dMin)) * dMin) / 2.0d);
                d11 -= dMin;
            } else {
                jP = 0;
            }
            return jP + ((long) (this.f28430e * d11));
        }
    }

    @Override // com.google.common.util.concurrent.RateLimiter
    final double e() {
        return TimeUnit.SECONDS.toMicros(1L) / this.f28430e;
    }

    @Override // com.google.common.util.concurrent.RateLimiter
    final void f(double d10, long j10) {
        n(j10);
        double micros = TimeUnit.SECONDS.toMicros(1L) / d10;
        this.f28430e = micros;
        m(d10, micros);
    }

    @Override // com.google.common.util.concurrent.RateLimiter
    final long h(long j10) {
        return this.f28431f;
    }

    @Override // com.google.common.util.concurrent.RateLimiter
    final long k(int i10, long j10) {
        n(j10);
        long j11 = this.f28431f;
        double d10 = i10;
        double dMin = Math.min(d10, this.f28428c);
        this.f28431f = LongMath.saturatedAdd(this.f28431f, o(this.f28428c, dMin) + ((long) ((d10 - dMin) * this.f28430e)));
        this.f28428c -= dMin;
        return j11;
    }

    abstract double l();

    abstract void m(double d10, double d11);

    void n(long j10) {
        if (j10 > this.f28431f) {
            this.f28428c = Math.min(this.f28429d, this.f28428c + ((j10 - r0) / l()));
            this.f28431f = j10;
        }
    }

    abstract long o(double d10, double d11);

    private t0(RateLimiter.SleepingStopwatch sleepingStopwatch) {
        super(sleepingStopwatch);
        this.f28431f = 0L;
    }
}
