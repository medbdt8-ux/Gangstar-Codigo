package io.bidmachine.media3.exoplayer.dash;

/* JADX INFO: loaded from: classes9.dex */
public interface f {
    long getAvailableSegmentCount(long j10, long j11);

    long getDurationUs(long j10, long j11);

    long getFirstAvailableSegmentNum(long j10, long j11);

    long getFirstSegmentNum();

    long getNextSegmentAvailableTimeUs(long j10, long j11);

    long getSegmentCount(long j10);

    long getSegmentNum(long j10, long j11);

    s7.h getSegmentUrl(long j10);

    long getTimeUs(long j10);

    boolean isExplicit();
}
