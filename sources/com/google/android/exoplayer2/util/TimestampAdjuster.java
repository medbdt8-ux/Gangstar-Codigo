package com.google.android.exoplayer2.util;

/* JADX INFO: loaded from: classes5.dex */
public final class TimestampAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f25283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f25284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f25285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal f25286d = new ThreadLocal();

    public TimestampAdjuster(long j10) {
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
            if (this.f25284b == -9223372036854775807L) {
                long jLongValue = this.f25283a;
                if (jLongValue == androidx.media3.common.util.TimestampAdjuster.MODE_SHARED) {
                    jLongValue = ((Long) Assertions.checkNotNull((Long) this.f25286d.get())).longValue();
                }
                this.f25284b = jLongValue - j10;
                notifyAll();
            }
            this.f25285c = j10;
            return j10 + this.f25284b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long adjustTsTimestamp(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f25285c;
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
        j10 = this.f25283a;
        if (j10 == Long.MAX_VALUE || j10 == androidx.media3.common.util.TimestampAdjuster.MODE_SHARED) {
            j10 = -9223372036854775807L;
        }
        return j10;
    }

    public synchronized long getLastAdjustedTimestampUs() {
        long j10;
        try {
            j10 = this.f25285c;
        } catch (Throwable th) {
            throw th;
        }
        return j10 != -9223372036854775807L ? j10 + this.f25284b : getFirstSampleTimestampUs();
    }

    public synchronized long getTimestampOffsetUs() {
        return this.f25284b;
    }

    public synchronized void reset(long j10) {
        this.f25283a = j10;
        this.f25284b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f25285c = -9223372036854775807L;
    }

    public synchronized void sharedInitializeOrWait(boolean z10, long j10) throws InterruptedException {
        try {
            Assertions.checkState(this.f25283a == androidx.media3.common.util.TimestampAdjuster.MODE_SHARED);
            if (this.f25284b != -9223372036854775807L) {
                return;
            }
            if (z10) {
                this.f25286d.set(Long.valueOf(j10));
            } else {
                while (this.f25284b == -9223372036854775807L) {
                    wait();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
