package io.bidmachine.media3.exoplayer.audio;

import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.audio.DefaultAudioSink;

/* JADX INFO: loaded from: classes9.dex */
public class x implements DefaultAudioSink.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f58934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f58935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f58936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f58937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final int f58938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f58939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f58940h;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f58941a = 250000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f58942b = 750000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f58943c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f58944d = 250000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f58945e = 50000000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f58946f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f58947g = 4;

        public x build() {
            return new x(this);
        }

        public a setAc3BufferMultiplicationFactor(int i10) {
            this.f58946f = i10;
            return this;
        }

        public a setDtshdBufferMultiplicationFactor(int i10) {
            this.f58947g = i10;
            return this;
        }

        public a setMaxPcmBufferDurationUs(int i10) {
            this.f58942b = i10;
            return this;
        }

        public a setMinPcmBufferDurationUs(int i10) {
            this.f58941a = i10;
            return this;
        }

        public a setOffloadBufferDurationUs(int i10) {
            this.f58945e = i10;
            return this;
        }

        public a setPassthroughBufferDurationUs(int i10) {
            this.f58944d = i10;
            return this;
        }

        public a setPcmBufferMultiplicationFactor(int i10) {
            this.f58943c = i10;
            return this;
        }
    }

    protected x(a aVar) {
        this.f58934b = aVar.f58941a;
        this.f58935c = aVar.f58942b;
        this.f58936d = aVar.f58943c;
        this.f58937e = aVar.f58944d;
        this.f58938f = aVar.f58945e;
        this.f58939g = aVar.f58946f;
        this.f58940h = aVar.f58947g;
    }

    protected static int a(int i10, int i11, int i12) {
        return Ints.checkedCast(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    protected static int c(int i10) {
        if (i10 == 20) {
            return OpusUtil.MAX_BYTES_PER_SECOND;
        }
        if (i10 == 30) {
            return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
        }
        switch (i10) {
            case 5:
                return Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND;
            case 6:
                return Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
            case 7:
                return DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND;
            case 8:
                return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
            case 9:
                return MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
            case 10:
                return 100000;
            case 11:
                return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
            case 12:
                return 7000;
            default:
                switch (i10) {
                    case 14:
                        return Ac3Util.TRUEHD_MAX_RATE_BYTES_PER_SECOND;
                    case 15:
                        return 8000;
                    case 16:
                        return AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND;
                    case 17:
                        return Ac4Util.MAX_RATE_BYTES_PER_SECOND;
                    case 18:
                        return Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    protected int b(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i12 == 0) {
            return f(i10, i14, i13);
        }
        if (i12 == 1) {
            return d(i11);
        }
        if (i12 == 2) {
            return e(i11, i15);
        }
        throw new IllegalArgumentException();
    }

    protected int d(int i10) {
        return Ints.checkedCast((((long) this.f58938f) * ((long) c(i10))) / 1000000);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected int e(int r4, int r5) {
        /*
            r3 = this;
            int r0 = r3.f58937e
            r1 = 5
            r2 = 8
            if (r4 != r1) goto Lb
            int r1 = r3.f58939g
        L9:
            int r0 = r0 * r1
            goto L10
        Lb:
            if (r4 != r2) goto L10
            int r1 = r3.f58940h
            goto L9
        L10:
            r1 = -1
            if (r5 == r1) goto L1a
            java.math.RoundingMode r4 = java.math.RoundingMode.CEILING
            int r4 = com.google.common.math.IntMath.divide(r5, r2, r4)
            goto L1e
        L1a:
            int r4 = c(r4)
        L1e:
            long r0 = (long) r0
            long r4 = (long) r4
            long r0 = r0 * r4
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 / r4
            int r4 = com.google.common.primitives.Ints.checkedCast(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.audio.x.e(int, int):int");
    }

    protected int f(int i10, int i11, int i12) {
        return Util.constrainValue(i10 * this.f58936d, a(this.f58934b, i11, i12), a(this.f58935c, i11, i12));
    }

    @Override // io.bidmachine.media3.exoplayer.audio.DefaultAudioSink.d
    public int getBufferSizeInBytes(int i10, int i11, int i12, int i13, int i14, int i15, double d10) {
        return (((Math.max(i10, (int) (((double) b(i10, i11, i12, i13, i14, i15)) * d10)) + i13) - 1) / i13) * i13;
    }
}
