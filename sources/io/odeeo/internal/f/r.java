package io.odeeo.internal.f;

import androidx.annotation.Nullable;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.OpusUtil;

/* JADX INFO: loaded from: classes10.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f71805a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f71806b = {44100, OpusUtil.SAMPLE_RATE, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f71807c = {32000, 64000, 96000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f71808d = {32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000, 176000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f71809e = {32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f71810f = {32000, MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f71811g = {8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 24000, 32000, MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000};

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f71812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f71813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f71814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f71815d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f71816e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f71817f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f71818g;

        public boolean setForHeaderData(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!r.b(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f71812a = i11;
            this.f71813b = r.f71805a[3 - i12];
            int i15 = r.f71806b[i14];
            this.f71815d = i15;
            if (i11 == 2) {
                this.f71815d = i15 / 2;
            } else if (i11 == 0) {
                this.f71815d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            this.f71818g = r.b(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? r.f71807c[i13 - 1] : r.f71808d[i13 - 1];
                this.f71817f = i17;
                this.f71814c = (((i17 * 12) / this.f71815d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i18 = i12 == 2 ? r.f71809e[i13 - 1] : r.f71810f[i13 - 1];
                    this.f71817f = i18;
                    this.f71814c = ((i18 * 144) / this.f71815d) + i16;
                } else {
                    int i19 = r.f71811g[i13 - 1];
                    this.f71817f = i19;
                    this.f71814c = (((i12 == 1 ? 72 : 144) * i19) / this.f71815d) + i16;
                }
            }
            this.f71816e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    public static boolean b(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    public static int getFrameSize(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (!b(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i15 = f71806b[i14];
        if (i11 == 2) {
            i15 /= 2;
        } else if (i11 == 0) {
            i15 /= 4;
        }
        int i16 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f71807c[i13 - 1] : f71808d[i13 - 1]) * 12) / i15) + i16) * 4;
        }
        int i17 = i11 == 3 ? i12 == 2 ? f71809e[i13 - 1] : f71810f[i13 - 1] : f71811g[i13 - 1];
        if (i11 == 3) {
            return ((i17 * 144) / i15) + i16;
        }
        return (((i12 == 1 ? 72 : 144) * i17) / i15) + i16;
    }

    public static int parseMpegAudioFrameSampleCount(int i10) {
        int i11;
        int i12;
        if (!b(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return b(i11, i12);
    }

    public static int b(int i10, int i11) {
        if (i11 == 1) {
            return i10 == 3 ? 1152 : 576;
        }
        if (i11 == 2) {
            return 1152;
        }
        if (i11 == 3) {
            return RendererCapabilities.MODE_SUPPORT_MASK;
        }
        throw new IllegalArgumentException();
    }
}
