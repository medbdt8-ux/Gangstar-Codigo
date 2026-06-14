package com.google.android.exoplayer2.audio;

import androidx.media3.exoplayer.RendererCapabilities;

/* JADX INFO: loaded from: classes5.dex */
public final class MpegAudioUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f21523a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f21524b = {44100, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f21525c = {32000, 64000, 96000, 128000, 160000, androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, androidx.media3.extractor.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f21526d = {32000, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 56000, 64000, androidx.media3.extractor.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000, 176000, androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, androidx.media3.extractor.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f21527e = {32000, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 56000, 64000, androidx.media3.extractor.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, androidx.media3.extractor.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f21528f = {32000, androidx.media3.extractor.MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 56000, 64000, androidx.media3.extractor.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, androidx.media3.extractor.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f21529g = {8000, androidx.media3.extractor.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 24000, 32000, androidx.media3.extractor.MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 56000, 64000, androidx.media3.extractor.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000};

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21532c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f21533d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21534e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f21535f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f21536g;

        public boolean setForHeaderData(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!MpegAudioUtil.k(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f21530a = i11;
            this.f21531b = MpegAudioUtil.f21523a[3 - i12];
            int i15 = MpegAudioUtil.f21524b[i14];
            this.f21533d = i15;
            if (i11 == 2) {
                this.f21533d = i15 / 2;
            } else if (i11 == 0) {
                this.f21533d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            this.f21536g = MpegAudioUtil.j(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? MpegAudioUtil.f21525c[i13 - 1] : MpegAudioUtil.f21526d[i13 - 1];
                this.f21535f = i17;
                this.f21532c = (((i17 * 12) / this.f21533d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i18 = i12 == 2 ? MpegAudioUtil.f21527e[i13 - 1] : MpegAudioUtil.f21528f[i13 - 1];
                    this.f21535f = i18;
                    this.f21532c = ((i18 * 144) / this.f21533d) + i16;
                } else {
                    int i19 = MpegAudioUtil.f21529g[i13 - 1];
                    this.f21535f = i19;
                    this.f21532c = (((i12 == 1 ? 72 : 144) * i19) / this.f21533d) + i16;
                }
            }
            this.f21534e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    public static int getFrameSize(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (!k(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i15 = f21524b[i14];
        if (i11 == 2) {
            i15 /= 2;
        } else if (i11 == 0) {
            i15 /= 4;
        }
        int i16 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f21525c[i13 - 1] : f21526d[i13 - 1]) * 12) / i15) + i16) * 4;
        }
        int i17 = i11 == 3 ? i12 == 2 ? f21527e[i13 - 1] : f21528f[i13 - 1] : f21529g[i13 - 1];
        if (i11 == 3) {
            return ((i17 * 144) / i15) + i16;
        }
        return (((i12 == 1 ? 72 : 144) * i17) / i15) + i16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int j(int i10, int i11) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean k(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    public static int parseMpegAudioFrameSampleCount(int i10) {
        int i11;
        int i12;
        if (!k(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return j(i11, i12);
    }
}
