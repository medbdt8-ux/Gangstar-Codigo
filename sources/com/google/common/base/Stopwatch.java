package com.google.common.base;

import com.audiomob.sdk.data.responses.TimeValue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class Stopwatch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ticker f26113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f26115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f26116d;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26117a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f26117a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26117a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26117a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26117a[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26117a[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26117a[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26117a[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    Stopwatch() {
        this.f26113a = Ticker.systemTicker();
    }

    private static String a(TimeUnit timeUnit) {
        switch (a.f26117a[timeUnit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "μs";
            case 3:
                return TimeValue.UNIT_MILLISECOND;
            case 4:
                return "s";
            case 5:
                return "min";
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new AssertionError();
        }
    }

    private static TimeUnit b(long j10) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(j10, timeUnit2) > 0) {
            return timeUnit;
        }
        TimeUnit timeUnit3 = TimeUnit.HOURS;
        if (timeUnit3.convert(j10, timeUnit2) > 0) {
            return timeUnit3;
        }
        TimeUnit timeUnit4 = TimeUnit.MINUTES;
        if (timeUnit4.convert(j10, timeUnit2) > 0) {
            return timeUnit4;
        }
        TimeUnit timeUnit5 = TimeUnit.SECONDS;
        if (timeUnit5.convert(j10, timeUnit2) > 0) {
            return timeUnit5;
        }
        TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
        if (timeUnit6.convert(j10, timeUnit2) > 0) {
            return timeUnit6;
        }
        TimeUnit timeUnit7 = TimeUnit.MICROSECONDS;
        return timeUnit7.convert(j10, timeUnit2) > 0 ? timeUnit7 : timeUnit2;
    }

    private long c() {
        return this.f26114b ? (this.f26113a.read() - this.f26116d) + this.f26115c : this.f26115c;
    }

    public static Stopwatch createStarted() {
        return new Stopwatch().start();
    }

    public static Stopwatch createUnstarted() {
        return new Stopwatch();
    }

    public long elapsed(TimeUnit timeUnit) {
        return timeUnit.convert(c(), TimeUnit.NANOSECONDS);
    }

    public boolean isRunning() {
        return this.f26114b;
    }

    public Stopwatch reset() {
        this.f26115c = 0L;
        this.f26114b = false;
        return this;
    }

    public Stopwatch start() {
        Preconditions.checkState(!this.f26114b, "This stopwatch is already running.");
        this.f26114b = true;
        this.f26116d = this.f26113a.read();
        return this;
    }

    public Stopwatch stop() {
        long j10 = this.f26113a.read();
        Preconditions.checkState(this.f26114b, "This stopwatch is already stopped.");
        this.f26114b = false;
        this.f26115c += j10 - this.f26116d;
        return this;
    }

    public String toString() {
        long jC = c();
        TimeUnit timeUnitB = b(jC);
        return h.c(jC / TimeUnit.NANOSECONDS.convert(1L, timeUnitB)) + " " + a(timeUnitB);
    }

    public static Stopwatch createStarted(Ticker ticker) {
        return new Stopwatch(ticker).start();
    }

    public static Stopwatch createUnstarted(Ticker ticker) {
        return new Stopwatch(ticker);
    }

    Stopwatch(Ticker ticker) {
        this.f26113a = (Ticker) Preconditions.checkNotNull(ticker, "ticker");
    }
}
