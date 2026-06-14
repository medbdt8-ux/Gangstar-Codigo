package io.bidmachine.media3.common.util;

/* JADX INFO: loaded from: classes9.dex */
public class SpeedProviderUtil {
    public static long getDurationAfterSpeedProviderApplied(io.bidmachine.media3.common.audio.h hVar, long j10) {
        long j11 = 0;
        double dMin = 0.0d;
        while (j11 < j10) {
            long jA = hVar.a(j11);
            if (jA == -9223372036854775807L) {
                jA = Long.MAX_VALUE;
            }
            dMin += (Math.min(jA, j10) - j11) / ((double) hVar.b(j11));
            j11 = jA;
        }
        return (long) Math.floor(dMin);
    }

    public static long getNextSpeedChangeSamplePosition(io.bidmachine.media3.common.audio.h hVar, long j10, int i10) {
        Assertions.checkArgument(j10 >= 0);
        Assertions.checkArgument(i10 > 0);
        long jA = hVar.a(Util.sampleCountToDurationUs(j10, i10));
        if (jA == -9223372036854775807L) {
            return -1L;
        }
        return Util.durationUsToSampleCount(jA, i10);
    }

    public static float getSampleAlignedSpeed(io.bidmachine.media3.common.audio.h hVar, long j10, int i10) {
        Assertions.checkArgument(j10 >= 0);
        Assertions.checkArgument(i10 > 0);
        return hVar.b(Util.sampleCountToDurationUs(j10, i10));
    }
}
