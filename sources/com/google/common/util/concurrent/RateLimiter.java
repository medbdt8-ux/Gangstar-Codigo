package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.util.concurrent.t0;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RateLimiter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SleepingStopwatch f28312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f28313b;

    static abstract class SleepingStopwatch {

        class a extends SleepingStopwatch {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Stopwatch f28314a = Stopwatch.createStarted();

            a() {
            }

            @Override // com.google.common.util.concurrent.RateLimiter.SleepingStopwatch
            protected long a() {
                return this.f28314a.elapsed(TimeUnit.MICROSECONDS);
            }

            @Override // com.google.common.util.concurrent.RateLimiter.SleepingStopwatch
            protected void b(long j10) {
                if (j10 > 0) {
                    Uninterruptibles.sleepUninterruptibly(j10, TimeUnit.MICROSECONDS);
                }
            }
        }

        protected SleepingStopwatch() {
        }

        public static SleepingStopwatch createFromSystemTimer() {
            return new a();
        }

        protected abstract long a();

        protected abstract void b(long j10);
    }

    RateLimiter(SleepingStopwatch sleepingStopwatch) {
        this.f28312a = (SleepingStopwatch) Preconditions.checkNotNull(sleepingStopwatch);
    }

    private boolean a(long j10, long j11) {
        return h(j10) - j11 <= j10;
    }

    private static void b(int i10) {
        Preconditions.checkArgument(i10 > 0, "Requested permits (%s) must be positive", i10);
    }

    static RateLimiter c(double d10, long j10, TimeUnit timeUnit, double d11, SleepingStopwatch sleepingStopwatch) {
        t0.c cVar = new t0.c(sleepingStopwatch, j10, timeUnit, d11);
        cVar.setRate(d10);
        return cVar;
    }

    public static RateLimiter create(double d10) {
        return d(d10, SleepingStopwatch.createFromSystemTimer());
    }

    static RateLimiter d(double d10, SleepingStopwatch sleepingStopwatch) {
        t0.b bVar = new t0.b(sleepingStopwatch, 1.0d);
        bVar.setRate(d10);
        return bVar;
    }

    private Object g() {
        Object obj = this.f28313b;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f28313b;
                    if (obj == null) {
                        obj = new Object();
                        this.f28313b = obj;
                    }
                } finally {
                }
            }
        }
        return obj;
    }

    public double acquire() {
        return acquire(1);
    }

    abstract double e();

    abstract void f(double d10, long j10);

    public final double getRate() {
        double dE;
        synchronized (g()) {
            dE = e();
        }
        return dE;
    }

    abstract long h(long j10);

    final long i(int i10) {
        long j10;
        b(i10);
        synchronized (g()) {
            j10 = j(i10, this.f28312a.a());
        }
        return j10;
    }

    final long j(int i10, long j10) {
        return Math.max(k(i10, j10) - j10, 0L);
    }

    abstract long k(int i10, long j10);

    public final void setRate(double d10) {
        Preconditions.checkArgument(d10 > 0.0d, "rate must be positive");
        synchronized (g()) {
            f(d10, this.f28312a.a());
        }
    }

    public String toString() {
        return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", Double.valueOf(getRate()));
    }

    public boolean tryAcquire(long j10, TimeUnit timeUnit) {
        return tryAcquire(1, j10, timeUnit);
    }

    public static RateLimiter create(double d10, long j10, TimeUnit timeUnit) {
        Preconditions.checkArgument(j10 >= 0, "warmupPeriod must not be negative: %s", j10);
        return c(d10, j10, timeUnit, 3.0d, SleepingStopwatch.createFromSystemTimer());
    }

    public double acquire(int i10) {
        long jI = i(i10);
        this.f28312a.b(jI);
        return (jI * 1.0d) / TimeUnit.SECONDS.toMicros(1L);
    }

    public boolean tryAcquire(int i10) {
        return tryAcquire(i10, 0L, TimeUnit.MICROSECONDS);
    }

    public boolean tryAcquire() {
        return tryAcquire(1, 0L, TimeUnit.MICROSECONDS);
    }

    public boolean tryAcquire(int i10, long j10, TimeUnit timeUnit) {
        long jMax = Math.max(timeUnit.toMicros(j10), 0L);
        b(i10);
        synchronized (g()) {
            try {
                long jA = this.f28312a.a();
                if (!a(jA, jMax)) {
                    return false;
                }
                this.f28312a.b(j(i10, jA));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
