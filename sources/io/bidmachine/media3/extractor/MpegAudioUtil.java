package io.bidmachine.media3.extractor;

import androidx.media3.exoplayer.RendererCapabilities;

/* JADX INFO: loaded from: classes9.dex */
public final class MpegAudioUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f61562a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f61563b = {44100, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f61564c = {32000, 64000, 96000, 128000, 160000, androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, androidx.media3.extractor.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f61565d = {32000, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 56000, 64000, androidx.media3.extractor.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000, 176000, androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, androidx.media3.extractor.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f61566e = {32000, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 56000, 64000, androidx.media3.extractor.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, androidx.media3.extractor.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f61567f = {32000, androidx.media3.extractor.MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 56000, 64000, androidx.media3.extractor.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, androidx.media3.extractor.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f61568g = {8000, androidx.media3.extractor.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 24000, 32000, androidx.media3.extractor.MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 56000, 64000, androidx.media3.extractor.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000};

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f61569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f61570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f61572d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f61573e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f61574f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f61575g;

        public a() {
        }

        public boolean setForHeaderData(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!MpegAudioUtil.k(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f61569a = i11;
            this.f61570b = MpegAudioUtil.f61562a[3 - i12];
            int i15 = MpegAudioUtil.f61563b[i14];
            this.f61572d = i15;
            if (i11 == 2) {
                this.f61572d = i15 / 2;
            } else if (i11 == 0) {
                this.f61572d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            this.f61575g = MpegAudioUtil.j(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? MpegAudioUtil.f61564c[i13 - 1] : MpegAudioUtil.f61565d[i13 - 1];
                this.f61574f = i17;
                this.f61571c = (((i17 * 12) / this.f61572d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i18 = i12 == 2 ? MpegAudioUtil.f61566e[i13 - 1] : MpegAudioUtil.f61567f[i13 - 1];
                    this.f61574f = i18;
                    this.f61571c = ((i18 * 144) / this.f61572d) + i16;
                } else {
                    int i19 = MpegAudioUtil.f61568g[i13 - 1];
                    this.f61574f = i19;
                    this.f61571c = (((i12 == 1 ? 72 : 144) * i19) / this.f61572d) + i16;
                }
            }
            this.f61573e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        public a(a aVar) {
            this.f61569a = aVar.f61569a;
            this.f61570b = aVar.f61570b;
            this.f61571c = aVar.f61571c;
            this.f61572d = aVar.f61572d;
            this.f61573e = aVar.f61573e;
            this.f61574f = aVar.f61574f;
            this.f61575g = aVar.f61575g;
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
        int i15 = f61563b[i14];
        if (i11 == 2) {
            i15 /= 2;
        } else if (i11 == 0) {
            i15 /= 4;
        }
        int i16 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f61564c[i13 - 1] : f61565d[i13 - 1]) * 12) / i15) + i16) * 4;
        }
        int i17 = i11 == 3 ? i12 == 2 ? f61566e[i13 - 1] : f61567f[i13 - 1] : f61568g[i13 - 1];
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
