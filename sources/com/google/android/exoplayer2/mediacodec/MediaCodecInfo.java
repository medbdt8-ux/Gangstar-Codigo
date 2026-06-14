package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.ironsource.C3411b4;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaCodecInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f23010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f23011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f23014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f23015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f23016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f23017k;

    @RequiresApi(29)
    private static final class Api29 {
        @DoNotInline
        public static int areResolutionAndFrameRateCovered(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            androidx.media3.exoplayer.mediacodec.j.a();
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointA = androidx.media3.exoplayer.mediacodec.i.a(i10, i11, (int) d10);
            for (int i12 = 0; i12 < supportedPerformancePoints.size(); i12++) {
                if (androidx.media3.exoplayer.mediacodec.g.a(supportedPerformancePoints.get(i12)).covers(performancePointA)) {
                    return 2;
                }
            }
            return 1;
        }
    }

    MediaCodecInfo(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f23007a = (String) Assertions.checkNotNull(str);
        this.f23008b = str2;
        this.f23009c = str3;
        this.f23010d = codecCapabilities;
        this.f23014h = z10;
        this.f23015i = z11;
        this.f23016j = z12;
        this.f23011e = z13;
        this.f23012f = z14;
        this.f23013g = z15;
        this.f23017k = MimeTypes.isVideo(str2);
    }

    private static int a(String str, String str2, int i10) {
        if (i10 > 1 || ((Util.f25287a >= 26 && i10 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i10;
        }
        int i11 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
        Log.w("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i10 + " to " + i11 + C3411b4.j.f36702e);
        return i11;
    }

    private static Point b(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(Util.ceilDivide(i10, widthAlignment) * widthAlignment, Util.ceilDivide(i11, heightAlignment) * heightAlignment);
    }

    private static boolean c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointB = b(videoCapabilities, i10, i11);
        int i12 = pointB.x;
        int i13 = pointB.y;
        return (d10 == -1.0d || d10 < 1.0d) ? videoCapabilities.isSizeSupported(i12, i13) : videoCapabilities.areSizeAndRateSupported(i12, i13, Math.floor(d10));
    }

    private static MediaCodecInfo.CodecProfileLevel[] d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        int i10 = iIntValue >= 180000000 ? 1024 : iIntValue >= 120000000 ? 512 : iIntValue >= 60000000 ? 256 : iIntValue >= 30000000 ? 128 : iIntValue >= 18000000 ? 64 : iIntValue >= 12000000 ? 32 : iIntValue >= 7200000 ? 16 : iIntValue >= 3600000 ? 8 : iIntValue >= 1800000 ? 4 : iIntValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i10;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    private static int e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.getMaxSupportedInstances();
    }

    private static boolean f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f25287a >= 19 && g(codecCapabilities);
    }

    private static boolean g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private boolean h(Format format) {
        Pair<Integer, Integer> codecProfileAndLevel;
        if (format.f21095j == null || (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) == null) {
            return true;
        }
        int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
        int iIntValue2 = ((Integer) codecProfileAndLevel.second).intValue();
        if (androidx.media3.common.MimeTypes.VIDEO_DOLBY_VISION.equals(format.f21098m)) {
            if (!"video/avc".equals(this.f23008b)) {
                iIntValue = "video/hevc".equals(this.f23008b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f23017k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] profileLevels = getProfileLevels();
        if (Util.f25287a <= 23 && "video/x-vnd.on2.vp9".equals(this.f23008b) && profileLevels.length == 0) {
            profileLevels = d(this.f23010d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : profileLevels) {
            if (codecProfileLevel.profile == iIntValue && codecProfileLevel.level >= iIntValue2 && !s(this.f23008b, iIntValue)) {
                return true;
            }
        }
        o("codec.profileLevel, " + format.f21095j + ", " + this.f23009c);
        return false;
    }

    private boolean i(Format format) {
        return this.f23008b.equals(format.f21098m) || this.f23008b.equals(MediaCodecUtil.getAlternativeCodecMimeType(format));
    }

    private static boolean j(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f25287a >= 21 && k(codecCapabilities);
    }

    private static boolean k(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean l(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f25287a >= 21 && m(codecCapabilities);
    }

    private static boolean m(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void n(String str) {
        Log.d("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f23007a + ", " + this.f23008b + "] [" + Util.f25291e + C3411b4.j.f36702e);
    }

    public static MediaCodecInfo newInstance(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new MediaCodecInfo(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !f(codecCapabilities) || r(str)) ? false : true, codecCapabilities != null && l(codecCapabilities), z14 || (codecCapabilities != null && j(codecCapabilities)));
    }

    private void o(String str) {
        Log.d("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f23007a + ", " + this.f23008b + "] [" + Util.f25291e + C3411b4.j.f36702e);
    }

    private static boolean p(String str) {
        return "audio/opus".equals(str);
    }

    private static boolean q(String str) {
        return Util.f25290d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean r(String str) {
        if (Util.f25287a <= 22) {
            String str2 = Util.f25290d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    private static boolean s(String str, int i10) {
        if ("video/hevc".equals(str) && 2 == i10) {
            String str2 = Util.f25288b;
            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private static final boolean t(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Util.f25288b)) ? false : true;
    }

    @Nullable
    @RequiresApi(21)
    public Point alignVideoSizeV21(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f23010d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return b(videoCapabilities, i10, i11);
    }

    public k2.g canReuseCodec(Format format, Format format2) {
        int i10 = !Util.areEqual(format.f21098m, format2.f21098m) ? 8 : 0;
        if (this.f23017k) {
            if (format.f21106u != format2.f21106u) {
                i10 |= 1024;
            }
            if (!this.f23011e && (format.f21103r != format2.f21103r || format.f21104s != format2.f21104s)) {
                i10 |= 512;
            }
            if (!Util.areEqual(format.f21110y, format2.f21110y)) {
                i10 |= 2048;
            }
            if (q(this.f23007a) && !format.initializationDataEquals(format2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new k2.g(this.f23007a, format, format2, format.initializationDataEquals(format2) ? 3 : 2, 0);
            }
        } else {
            if (format.f21111z != format2.f21111z) {
                i10 |= 4096;
            }
            if (format.A != format2.A) {
                i10 |= 8192;
            }
            if (format.B != format2.B) {
                i10 |= 16384;
            }
            if (i10 == 0 && "audio/mp4a-latm".equals(this.f23008b)) {
                Pair<Integer, Integer> codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format);
                Pair<Integer, Integer> codecProfileAndLevel2 = MediaCodecUtil.getCodecProfileAndLevel(format2);
                if (codecProfileAndLevel != null && codecProfileAndLevel2 != null) {
                    int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
                    int iIntValue2 = ((Integer) codecProfileAndLevel2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new k2.g(this.f23007a, format, format2, 3, 0);
                    }
                }
            }
            if (!format.initializationDataEquals(format2)) {
                i10 |= 32;
            }
            if (p(this.f23008b)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new k2.g(this.f23007a, format, format2, 1, 0);
            }
        }
        return new k2.g(this.f23007a, format, format2, 0, i10);
    }

    public int getMaxSupportedInstances() {
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        if (Util.f25287a < 23 || (codecCapabilities = this.f23010d) == null) {
            return -1;
        }
        return e(codecCapabilities);
    }

    public MediaCodecInfo.CodecProfileLevel[] getProfileLevels() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f23010d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    @RequiresApi(21)
    public boolean isAudioChannelCountSupportedV21(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f23010d;
        if (codecCapabilities == null) {
            o("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            o("channelCount.aCaps");
            return false;
        }
        if (a(this.f23007a, this.f23008b, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        o("channelCount.support, " + i10);
        return false;
    }

    @RequiresApi(21)
    public boolean isAudioSampleRateSupportedV21(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f23010d;
        if (codecCapabilities == null) {
            o("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            o("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        o("sampleRate.support, " + i10);
        return false;
    }

    public boolean isFormatSupported(Format format) throws MediaCodecUtil.DecoderQueryException {
        int i10;
        if (!i(format) || !h(format)) {
            return false;
        }
        if (!this.f23017k) {
            if (Util.f25287a >= 21) {
                int i11 = format.A;
                if (i11 != -1 && !isAudioSampleRateSupportedV21(i11)) {
                    return false;
                }
                int i12 = format.f21111z;
                if (i12 != -1 && !isAudioChannelCountSupportedV21(i12)) {
                    return false;
                }
            }
            return true;
        }
        int i13 = format.f21103r;
        if (i13 <= 0 || (i10 = format.f21104s) <= 0) {
            return true;
        }
        if (Util.f25287a >= 21) {
            return isVideoSizeAndRateSupportedV21(i13, i10, format.f21105t);
        }
        boolean z10 = i13 * i10 <= MediaCodecUtil.maxH264DecodableFrameSize();
        if (!z10) {
            o("legacyFrameSize, " + format.f21103r + "x" + format.f21104s);
        }
        return z10;
    }

    public boolean isHdr10PlusOutOfBandMetadataSupported() {
        if (Util.f25287a >= 29 && "video/x-vnd.on2.vp9".equals(this.f23008b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : getProfileLevels()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isSeamlessAdaptationSupported(Format format) {
        if (this.f23017k) {
            return this.f23011e;
        }
        Pair<Integer, Integer> codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format);
        return codecProfileAndLevel != null && ((Integer) codecProfileAndLevel.first).intValue() == 42;
    }

    @RequiresApi(21)
    public boolean isVideoSizeAndRateSupportedV21(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f23010d;
        if (codecCapabilities == null) {
            o("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            o("sizeAndRate.vCaps");
            return false;
        }
        if (Util.f25287a >= 29) {
            int iAreResolutionAndFrameRateCovered = Api29.areResolutionAndFrameRateCovered(videoCapabilities, i10, i11, d10);
            if (iAreResolutionAndFrameRateCovered == 2) {
                return true;
            }
            if (iAreResolutionAndFrameRateCovered == 1) {
                o("sizeAndRate.cover, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
        }
        if (!c(videoCapabilities, i10, i11, d10)) {
            if (i10 >= i11 || !t(this.f23007a) || !c(videoCapabilities, i11, i10, d10)) {
                o("sizeAndRate.support, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
            n("sizeAndRate.rotated, " + i10 + "x" + i11 + "@" + d10);
        }
        return true;
    }

    public String toString() {
        return this.f23007a;
    }

    @Deprecated
    public boolean isSeamlessAdaptationSupported(Format format, Format format2, boolean z10) {
        if (!z10 && format.f21110y != null && format2.f21110y == null) {
            format2 = format2.buildUpon().setColorInfo(format.f21110y).build();
        }
        int i10 = canReuseCodec(format, format2).f77393d;
        return i10 == 2 || i10 == 3;
    }
}
