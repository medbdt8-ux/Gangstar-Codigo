package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;

/* JADX INFO: loaded from: classes5.dex */
public class t implements DefaultAudioSink.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f21614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f21615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f21616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f21617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final int f21618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21619g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21620a = 250000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21621b = 750000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f21622c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f21623d = 250000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f21624e = 50000000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f21625f = 2;

        public t build() {
            return new t(this);
        }

        public a setAc3BufferMultiplicationFactor(int i10) {
            this.f21625f = i10;
            return this;
        }

        public a setMaxPcmBufferDurationUs(int i10) {
            this.f21621b = i10;
            return this;
        }

        public a setMinPcmBufferDurationUs(int i10) {
            this.f21620a = i10;
            return this;
        }

        public a setOffloadBufferDurationUs(int i10) {
            this.f21624e = i10;
            return this;
        }

        public a setPassthroughBufferDurationUs(int i10) {
            this.f21623d = i10;
            return this;
        }

        public a setPcmBufferMultiplicationFactor(int i10) {
            this.f21622c = i10;
            return this;
        }
    }

    protected t(a aVar) {
        this.f21614b = aVar.f21620a;
        this.f21615c = aVar.f21621b;
        this.f21616d = aVar.f21622c;
        this.f21617e = aVar.f21623d;
        this.f21618f = aVar.f21624e;
        this.f21619g = aVar.f21625f;
    }

    protected static int a(int i10, int i11, int i12) {
        return Ints.checkedCast(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    protected static int c(int i10) {
        switch (i10) {
            case 5:
                return androidx.media3.extractor.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND;
            case 6:
            case 18:
                return androidx.media3.extractor.Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
            case 7:
                return androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND;
            case 8:
                return androidx.media3.extractor.DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
            case 9:
                return androidx.media3.extractor.MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
            case 10:
                return 100000;
            case 11:
                return androidx.media3.extractor.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
            case 12:
                return 7000;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                return androidx.media3.extractor.Ac3Util.TRUEHD_MAX_RATE_BYTES_PER_SECOND;
            case 15:
                return 8000;
            case 16:
                return androidx.media3.extractor.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND;
            case 17:
                return androidx.media3.extractor.Ac4Util.MAX_RATE_BYTES_PER_SECOND;
        }
    }

    protected int b(int i10, int i11, int i12, int i13, int i14) {
        if (i12 == 0) {
            return f(i10, i14, i13);
        }
        if (i12 == 1) {
            return d(i11);
        }
        if (i12 == 2) {
            return e(i11);
        }
        throw new IllegalArgumentException();
    }

    protected int d(int i10) {
        return Ints.checkedCast((((long) this.f21618f) * ((long) c(i10))) / 1000000);
    }

    protected int e(int i10) {
        int i11 = this.f21617e;
        if (i10 == 5) {
            i11 *= this.f21619g;
        }
        return Ints.checkedCast((((long) i11) * ((long) c(i10))) / 1000000);
    }

    protected int f(int i10, int i11, int i12) {
        return Util.constrainValue(i10 * this.f21616d, a(this.f21614b, i11, i12), a(this.f21615c, i11, i12));
    }

    @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.d
    public int getBufferSizeInBytes(int i10, int i11, int i12, int i13, int i14, double d10) {
        return (((Math.max(i10, (int) (((double) b(i10, i11, i12, i13, i14)) * d10)) + i13) - 1) / i13) * i13;
    }
}
