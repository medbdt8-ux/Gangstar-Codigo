package io.bidmachine.media3.exoplayer.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import io.bidmachine.media3.common.ColorInfo;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class MediaCodecInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f59996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f59997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f59998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f59999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f60000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f60001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f60002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f60003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f60004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f60005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f60006l;

    MediaCodecInfo(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.f59995a = (String) Assertions.checkNotNull(str);
        this.f59996b = str2;
        this.f59997c = str3;
        this.f59998d = codecCapabilities;
        this.f60002h = z10;
        this.f60003i = z11;
        this.f60004j = z12;
        this.f59999e = z13;
        this.f60000f = z14;
        this.f60001g = z15;
        this.f60005k = z16;
        this.f60006l = MimeTypes.isVideo(str2);
    }

    private static int a(String str, String str2, int i10) {
        if (i10 > 1 || ((Util.f58026a >= 26 && i10 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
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
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean g(io.bidmachine.media3.common.Format r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecInfo.g(io.bidmachine.media3.common.Format, boolean):boolean");
    }

    private boolean h(Format format) {
        return (Objects.equals(format.f57309o, "audio/flac") && format.G == 22 && Util.f58026a < 34 && this.f59995a.equals("c2.android.flac.decoder")) ? false : true;
    }

    private static boolean i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f58026a >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface") && !q();
    }

    private boolean j(Format format) {
        return this.f59996b.equals(format.f57309o) || this.f59996b.equals(MediaCodecUtil.getAlternativeCodecMimeType(format));
    }

    private static boolean k(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean l(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void m(String str) {
        Log.d("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f59995a + ", " + this.f59996b + "] [" + Util.f58030e + C3411b4.j.f36702e);
    }

    private void n(String str) {
        Log.d("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f59995a + ", " + this.f59996b + "] [" + Util.f58030e + C3411b4.j.f36702e);
    }

    public static MediaCodecInfo newInstance(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new MediaCodecInfo(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !f(codecCapabilities) || r(str)) ? false : true, codecCapabilities != null && l(codecCapabilities), z14 || (codecCapabilities != null && k(codecCapabilities)), i(codecCapabilities));
    }

    private static boolean o(String str) {
        return "audio/opus".equals(str);
    }

    private static boolean p(String str) {
        return Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean q() {
        String str = Build.MANUFACTURER;
        return str.equals("Xiaomi") || str.equals("OPPO");
    }

    private static boolean r(String str) {
        if (Util.f58026a <= 22) {
            String str2 = Build.MODEL;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    private static boolean s(String str, int i10) {
        if ("video/hevc".equals(str) && 2 == i10) {
            String str2 = Build.DEVICE;
            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean t(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Build.DEVICE)) ? false : true;
    }

    @Nullable
    public Point alignVideoSizeV21(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f59998d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return b(videoCapabilities, i10, i11);
    }

    public io.bidmachine.media3.exoplayer.j canReuseCodec(Format format, Format format2) {
        int i10 = !Objects.equals(format.f57309o, format2.f57309o) ? 8 : 0;
        if (this.f60006l) {
            if (format.f57319y != format2.f57319y) {
                i10 |= 1024;
            }
            if (!this.f59999e && (format.f57316v != format2.f57316v || format.f57317w != format2.f57317w)) {
                i10 |= 512;
            }
            if ((!ColorInfo.isEquivalentToAssumedSdrDefault(format.C) || !ColorInfo.isEquivalentToAssumedSdrDefault(format2.C)) && !Objects.equals(format.C, format2.C)) {
                i10 |= 2048;
            }
            if (p(this.f59995a) && !format.initializationDataEquals(format2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new io.bidmachine.media3.exoplayer.j(this.f59995a, format, format2, format.initializationDataEquals(format2) ? 3 : 2, 0);
            }
        } else {
            if (format.E != format2.E) {
                i10 |= 4096;
            }
            if (format.F != format2.F) {
                i10 |= 8192;
            }
            if (format.G != format2.G) {
                i10 |= 16384;
            }
            if (i10 == 0 && "audio/mp4a-latm".equals(this.f59996b)) {
                Pair<Integer, Integer> codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format);
                Pair<Integer, Integer> codecProfileAndLevel2 = MediaCodecUtil.getCodecProfileAndLevel(format2);
                if (codecProfileAndLevel != null && codecProfileAndLevel2 != null) {
                    int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
                    int iIntValue2 = ((Integer) codecProfileAndLevel2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new io.bidmachine.media3.exoplayer.j(this.f59995a, format, format2, 3, 0);
                    }
                }
            }
            if (!format.initializationDataEquals(format2)) {
                i10 |= 32;
            }
            if (o(this.f59996b)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new io.bidmachine.media3.exoplayer.j(this.f59995a, format, format2, 1, 0);
            }
        }
        return new io.bidmachine.media3.exoplayer.j(this.f59995a, format, format2, 0, i10);
    }

    public int getMaxSupportedInstances() {
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        if (Util.f58026a < 23 || (codecCapabilities = this.f59998d) == null) {
            return -1;
        }
        return e(codecCapabilities);
    }

    public MediaCodecInfo.CodecProfileLevel[] getProfileLevels() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f59998d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean isAudioChannelCountSupportedV21(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f59998d;
        if (codecCapabilities == null) {
            n("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            n("channelCount.aCaps");
            return false;
        }
        if (a(this.f59995a, this.f59996b, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        n("channelCount.support, " + i10);
        return false;
    }

    public boolean isAudioSampleRateSupportedV21(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f59998d;
        if (codecCapabilities == null) {
            n("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            n("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        n("sampleRate.support, " + i10);
        return false;
    }

    public boolean isFormatFunctionallySupported(Format format) {
        return j(format) && g(format, false) && h(format);
    }

    public boolean isFormatSupported(Format format) throws MediaCodecUtil.DecoderQueryException {
        int i10;
        if (!j(format) || !g(format, true) || !h(format)) {
            return false;
        }
        if (this.f60006l) {
            int i11 = format.f57316v;
            if (i11 <= 0 || (i10 = format.f57317w) <= 0) {
                return true;
            }
            return isVideoSizeAndRateSupportedV21(i11, i10, format.f57318x);
        }
        int i12 = format.F;
        if (i12 != -1 && !isAudioSampleRateSupportedV21(i12)) {
            return false;
        }
        int i13 = format.E;
        return i13 == -1 || isAudioChannelCountSupportedV21(i13);
    }

    public boolean isHdr10PlusOutOfBandMetadataSupported() {
        if (Util.f58026a >= 29 && "video/x-vnd.on2.vp9".equals(this.f59996b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : getProfileLevels()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isSeamlessAdaptationSupported(Format format) {
        if (this.f60006l) {
            return this.f59999e;
        }
        Pair<Integer, Integer> codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format);
        return codecProfileAndLevel != null && ((Integer) codecProfileAndLevel.first).intValue() == 42;
    }

    public boolean isVideoSizeAndRateSupportedV21(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f59998d;
        if (codecCapabilities == null) {
            n("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            n("sizeAndRate.vCaps");
            return false;
        }
        if (Util.f58026a >= 29) {
            int iAreResolutionAndFrameRateCovered = MediaCodecPerformancePointCoverageProvider.areResolutionAndFrameRateCovered(videoCapabilities, i10, i11, d10);
            if (iAreResolutionAndFrameRateCovered == 2) {
                return true;
            }
            if (iAreResolutionAndFrameRateCovered == 1) {
                n("sizeAndRate.cover, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
        }
        if (!c(videoCapabilities, i10, i11, d10)) {
            if (i10 >= i11 || !t(this.f59995a) || !c(videoCapabilities, i11, i10, d10)) {
                n("sizeAndRate.support, " + i10 + "x" + i11 + "@" + d10);
                return false;
            }
            m("sizeAndRate.rotated, " + i10 + "x" + i11 + "@" + d10);
        }
        return true;
    }

    public String toString() {
        return this.f59995a;
    }
}
