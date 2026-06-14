package io.odeeo.internal.s0;

import androidx.annotation.GuardedBy;
import androidx.media3.common.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes10.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public long f74871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public long f74872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public long f74873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal<Long> f74874d = new ThreadLocal<>();

    public e0(long j10) {
        reset(j10);
    }

    public static long ptsToUs(long j10) {
        return (j10 * 1000000) / 90000;
    }

    public static long usToNonWrappedPts(long j10) {
        return (j10 * 90000) / 1000000;
    }

    public static long usToWrappedPts(long j10) {
        return usToNonWrappedPts(j10) % 8589934592L;
    }

    public synchronized long adjustSampleTimestamp(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (this.f74872b == -9223372036854775807L) {
                long jLongValue = this.f74871a;
                if (jLongValue == TimestampAdjuster.MODE_SHARED) {
                    jLongValue = ((Long) a.checkNotNull(this.f74874d.get())).longValue();
                }
                this.f74872b = jLongValue - j10;
                notifyAll();
            }
            this.f74873c = j10;
            return j10 + this.f74872b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long adjustTsTimestamp(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f74873c;
            if (j11 != -9223372036854775807L) {
                long jUsToNonWrappedPts = usToNonWrappedPts(j11);
                long j12 = (4294967296L + jUsToNonWrappedPts) / 8589934592L;
                long j13 = ((j12 - 1) * 8589934592L) + j10;
                j10 += j12 * 8589934592L;
                if (Math.abs(j13 - jUsToNonWrappedPts) < Math.abs(j10 - jUsToNonWrappedPts)) {
                    j10 = j13;
                }
            }
            return adjustSampleTimestamp(ptsToUs(j10));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long getFirstSampleTimestampUs() {
        long j10;
        j10 = this.f74871a;
        if (j10 == Long.MAX_VALUE || j10 == TimestampAdjuster.MODE_SHARED) {
            j10 = -9223372036854775807L;
        }
        return j10;
    }

    public synchronized long getLastAdjustedTimestampUs() {
        long j10;
        try {
            j10 = this.f74873c;
        } catch (Throwable th) {
            throw th;
        }
        return j10 != -9223372036854775807L ? j10 + this.f74872b : getFirstSampleTimestampUs();
    }

    public synchronized long getTimestampOffsetUs() {
        return this.f74872b;
    }

    public synchronized void reset(long j10) {
        this.f74871a = j10;
        this.f74872b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f74873c = -9223372036854775807L;
    }

    public synchronized void sharedInitializeOrWait(boolean z10, long j10) throws InterruptedException {
        try {
            a.checkState(this.f74871a == TimestampAdjuster.MODE_SHARED);
            if (this.f74872b != -9223372036854775807L) {
                return;
            }
            if (z10) {
                this.f74874d.set(Long.valueOf(j10));
            } else {
                while (this.f74872b == -9223372036854775807L) {
                    wait();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
