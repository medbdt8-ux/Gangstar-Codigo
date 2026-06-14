package io.bidmachine.media3.extractor.mp3;

import androidx.annotation.Nullable;
import e8.o;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.MpegAudioUtil;
import io.bidmachine.media3.extractor.h;

/* JADX INFO: loaded from: classes9.dex */
final class XingSeeker implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f61868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f61869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f61870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f61871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f61872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f61873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long[] f61874g;

    private XingSeeker(long j10, int i10, long j11, int i11) {
        this(j10, i10, j11, i11, -1L, null);
    }

    private long a(int i10) {
        return (this.f61870c * ((long) i10)) / 100;
    }

    @Nullable
    public static XingSeeker create(XingFrame xingFrame, long j10) {
        long[] jArr;
        long jComputeDurationUs = xingFrame.computeDurationUs();
        if (jComputeDurationUs == -9223372036854775807L) {
            return null;
        }
        long j11 = xingFrame.f61864c;
        if (j11 == -1 || (jArr = xingFrame.f61867f) == null) {
            MpegAudioUtil.a aVar = xingFrame.f61862a;
            return new XingSeeker(j10, aVar.f61571c, jComputeDurationUs, aVar.f61574f);
        }
        MpegAudioUtil.a aVar2 = xingFrame.f61862a;
        return new XingSeeker(j10, aVar2.f61571c, jComputeDurationUs, aVar2.f61574f, j11, jArr);
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public int getAverageBitrate() {
        return this.f61871d;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public long getDataEndPosition() {
        return this.f61873f;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f61870c;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        if (!isSeekable()) {
            return new h.a(new o(0L, this.f61868a + ((long) this.f61869b)));
        }
        long jConstrainValue = Util.constrainValue(j10, 0L, this.f61870c);
        double d10 = (jConstrainValue * 100.0d) / this.f61870c;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                double d12 = ((long[]) Assertions.checkStateNotNull(this.f61874g))[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : r3[i10 + 1]) - d12));
            }
        }
        return new h.a(new o(jConstrainValue, this.f61868a + Util.constrainValue(Math.round((d11 / 256.0d) * this.f61872e), this.f61869b, this.f61872e - 1)));
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public long getTimeUs(long j10) {
        long j11 = j10 - this.f61868a;
        if (!isSeekable() || j11 <= this.f61869b) {
            return 0L;
        }
        long[] jArr = (long[]) Assertions.checkStateNotNull(this.f61874g);
        double d10 = (j11 * 256.0d) / this.f61872e;
        int iBinarySearchFloor = Util.binarySearchFloor(jArr, (long) d10, true, true);
        long jA = a(iBinarySearchFloor);
        long j12 = jArr[iBinarySearchFloor];
        int i10 = iBinarySearchFloor + 1;
        long jA2 = a(i10);
        return jA + Math.round((j12 == (iBinarySearchFloor == 99 ? 256L : jArr[i10]) ? 0.0d : (d10 - j12) / (r0 - j12)) * (jA2 - jA));
    }

    @Override // io.bidmachine.media3.extractor.mp3.f, io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return this.f61874g != null;
    }

    private XingSeeker(long j10, int i10, long j11, int i11, long j12, long[] jArr) {
        this.f61868a = j10;
        this.f61869b = i10;
        this.f61870c = j11;
        this.f61871d = i11;
        this.f61872e = j12;
        this.f61874g = jArr;
        this.f61873f = j12 != -1 ? j10 + j12 : -1L;
    }
}
