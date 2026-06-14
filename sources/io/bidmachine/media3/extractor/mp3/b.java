package io.bidmachine.media3.extractor.mp3;

import androidx.media3.common.C;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.g;
import io.bidmachine.media3.extractor.h;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes9.dex */
final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f61880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f61881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f61882c;

    public b(long j10, long j11, long j12) {
        this.f61882c = new g(new long[]{j11}, new long[]{0}, j10);
        this.f61880a = j12;
        int i10 = C.RATE_UNSET_INT;
        if (j10 == -9223372036854775807L) {
            this.f61881b = C.RATE_UNSET_INT;
            return;
        }
        long jScaleLargeValue = Util.scaleLargeValue(j11 - j12, 8L, j10, RoundingMode.HALF_UP);
        if (jScaleLargeValue > 0 && jScaleLargeValue <= 2147483647L) {
            i10 = (int) jScaleLargeValue;
        }
        this.f61881b = i10;
    }

    void a(long j10) {
        this.f61882c.setDurationUs(j10);
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public int getAverageBitrate() {
        return this.f61881b;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public long getDataEndPosition() {
        return this.f61880a;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f61882c.getDurationUs();
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        return this.f61882c.getSeekPoints(j10);
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public long getTimeUs(long j10) {
        return this.f61882c.getTimeUs(j10);
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return this.f61882c.isSeekable();
    }

    public boolean isTimeUsInIndex(long j10) {
        return this.f61882c.isTimeUsInIndex(j10, 100000L);
    }

    public void maybeAddSeekPoint(long j10, long j11) {
        if (isTimeUsInIndex(j10)) {
            return;
        }
        this.f61882c.addSeekPoint(j10, j11);
    }
}
