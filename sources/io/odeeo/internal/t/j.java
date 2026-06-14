package io.odeeo.internal.t;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.ironsource.C3411b4;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.t;
import io.odeeo.internal.t.m;

/* JADX INFO: loaded from: classes10.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f75067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final MediaCodecInfo.CodecCapabilities f75069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f75070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f75071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f75072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f75073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f75074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f75075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f75076k;

    @VisibleForTesting
    public j(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f75066a = (String) io.odeeo.internal.s0.a.checkNotNull(str);
        this.f75067b = str2;
        this.f75068c = str3;
        this.f75069d = codecCapabilities;
        this.f75073h = z10;
        this.f75074i = z11;
        this.f75075j = z12;
        this.f75070e = z13;
        this.f75071f = z14;
        this.f75072g = z15;
        this.f75076k = t.isVideo(str2);
    }

    public static boolean c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return g0.f74881a >= 19 && d(codecCapabilities);
    }

    @RequiresApi(19)
    public static boolean d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    public static boolean e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return g0.f74881a >= 21 && f(codecCapabilities);
    }

    @RequiresApi(21)
    public static boolean f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    public static boolean g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return g0.f74881a >= 21 && h(codecCapabilities);
    }

    @RequiresApi(21)
    public static boolean h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    public static j newInstance(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new j(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !c(codecCapabilities) || e(str)) ? false : true, codecCapabilities != null && g(codecCapabilities), z14 || (codecCapabilities != null && e(codecCapabilities)));
    }

    public final void a(String str) {
        p.d("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f75066a + ", " + this.f75067b + "] [" + g0.f74885e + C3411b4.j.f36702e);
    }

    @Nullable
    @RequiresApi(21)
    public Point alignVideoSizeV21(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f75069d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return a(videoCapabilities, i10, i11);
    }

    public final void b(String str) {
        p.d("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f75066a + ", " + this.f75067b + "] [" + g0.f74885e + C3411b4.j.f36702e);
    }

    public io.odeeo.internal.g.i canReuseCodec(io.odeeo.internal.d.t tVar, io.odeeo.internal.d.t tVar2) {
        int i10 = !g0.areEqual(tVar.f71248l, tVar2.f71248l) ? 8 : 0;
        if (this.f75076k) {
            if (tVar.f71256t != tVar2.f71256t) {
                i10 |= 1024;
            }
            if (!this.f75070e && (tVar.f71253q != tVar2.f71253q || tVar.f71254r != tVar2.f71254r)) {
                i10 |= 512;
            }
            if (!g0.areEqual(tVar.f71260x, tVar2.f71260x)) {
                i10 |= 2048;
            }
            if (d(this.f75066a) && !tVar.initializationDataEquals(tVar2)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new io.odeeo.internal.g.i(this.f75066a, tVar, tVar2, tVar.initializationDataEquals(tVar2) ? 3 : 2, 0);
            }
        } else {
            if (tVar.f71261y != tVar2.f71261y) {
                i10 |= 4096;
            }
            if (tVar.f71262z != tVar2.f71262z) {
                i10 |= 8192;
            }
            if (tVar.A != tVar2.A) {
                i10 |= 16384;
            }
            if (i10 == 0 && "audio/mp4a-latm".equals(this.f75067b)) {
                Pair<Integer, Integer> codecProfileAndLevel = m.getCodecProfileAndLevel(tVar);
                Pair<Integer, Integer> codecProfileAndLevel2 = m.getCodecProfileAndLevel(tVar2);
                if (codecProfileAndLevel != null && codecProfileAndLevel2 != null) {
                    int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
                    int iIntValue2 = ((Integer) codecProfileAndLevel2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new io.odeeo.internal.g.i(this.f75066a, tVar, tVar2, 3, 0);
                    }
                }
            }
            if (!tVar.initializationDataEquals(tVar2)) {
                i10 |= 32;
            }
            if (c(this.f75067b)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new io.odeeo.internal.g.i(this.f75066a, tVar, tVar2, 1, 0);
            }
        }
        return new io.odeeo.internal.g.i(this.f75066a, tVar, tVar2, 0, i10);
    }

    public int getMaxSupportedInstances() {
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        if (g0.f74881a < 23 || (codecCapabilities = this.f75069d) == null) {
            return -1;
        }
        return b(codecCapabilities);
    }

    public MediaCodecInfo.CodecProfileLevel[] getProfileLevels() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f75069d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    @RequiresApi(21)
    public boolean isAudioChannelCountSupportedV21(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f75069d;
        if (codecCapabilities == null) {
            b("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            b("channelCount.aCaps");
            return false;
        }
        if (a(this.f75066a, this.f75067b, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        b("channelCount.support, " + i10);
        return false;
    }

    @RequiresApi(21)
    public boolean isAudioSampleRateSupportedV21(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f75069d;
        if (codecCapabilities == null) {
            b("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            b("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        b("sampleRate.support, " + i10);
        return false;
    }

    public boolean isCodecSupported(io.odeeo.internal.d.t tVar) {
        String mediaMimeType;
        String str = tVar.f71245i;
        if (str == null || this.f75067b == null || (mediaMimeType = t.getMediaMimeType(str)) == null) {
            return true;
        }
        if (!this.f75067b.equals(mediaMimeType)) {
            b("codec.mime " + tVar.f71245i + ", " + mediaMimeType);
            return false;
        }
        Pair<Integer, Integer> codecProfileAndLevel = m.getCodecProfileAndLevel(tVar);
        if (codecProfileAndLevel == null) {
            return true;
        }
        int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
        int iIntValue2 = ((Integer) codecProfileAndLevel.second).intValue();
        if (!this.f75076k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] profileLevels = getProfileLevels();
        if (g0.f74881a <= 23 && "video/x-vnd.on2.vp9".equals(this.f75067b) && profileLevels.length == 0) {
            profileLevels = a(this.f75069d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : profileLevels) {
            if (codecProfileLevel.profile == iIntValue && codecProfileLevel.level >= iIntValue2) {
                return true;
            }
        }
        b("codec.profileLevel, " + tVar.f71245i + ", " + mediaMimeType);
        return false;
    }

    public boolean isFormatSupported(io.odeeo.internal.d.t tVar) throws m.c {
        int i10;
        if (!isCodecSupported(tVar)) {
            return false;
        }
        if (!this.f75076k) {
            if (g0.f74881a >= 21) {
                int i11 = tVar.f71262z;
                if (i11 != -1 && !isAudioSampleRateSupportedV21(i11)) {
                    return false;
                }
                int i12 = tVar.f71261y;
                if (i12 != -1 && !isAudioChannelCountSupportedV21(i12)) {
                    return false;
                }
            }
            return true;
        }
        int i13 = tVar.f71253q;
        if (i13 <= 0 || (i10 = tVar.f71254r) <= 0) {
            return true;
        }
        if (g0.f74881a >= 21) {
            return isVideoSizeAndRateSupportedV21(i13, i10, tVar.f71255s);
        }
        boolean z10 = i13 * i10 <= m.maxH264DecodableFrameSize();
        if (!z10) {
            b("legacyFrameSize, " + tVar.f71253q + "x" + tVar.f71254r);
        }
        return z10;
    }

    public boolean isHdr10PlusOutOfBandMetadataSupported() {
        if (g0.f74881a >= 29 && "video/x-vnd.on2.vp9".equals(this.f75067b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : getProfileLevels()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isSeamlessAdaptationSupported(io.odeeo.internal.d.t tVar) {
        if (this.f75076k) {
            return this.f75070e;
        }
        Pair<Integer, Integer> codecProfileAndLevel = m.getCodecProfileAndLevel(tVar);
        return codecProfileAndLevel != null && ((Integer) codecProfileAndLevel.first).intValue() == 42;
    }

    @RequiresApi(21)
    public boolean isVideoSizeAndRateSupportedV21(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f75069d;
        if (codecCapabilities == null) {
            b("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            b("sizeAndRate.vCaps");
            return false;
        }
        if (a(videoCapabilities, i10, i11, d10)) {
            return true;
        }
        if (i10 < i11 && f(this.f75066a) && a(videoCapabilities, i11, i10, d10)) {
            a("sizeAndRate.rotated, " + i10 + "x" + i11 + "x" + d10);
            return true;
        }
        b("sizeAndRate.support, " + i10 + "x" + i11 + "x" + d10);
        return false;
    }

    public String toString() {
        return this.f75066a;
    }

    public static int a(String str, String str2, int i10) {
        if (i10 > 1 || ((g0.f74881a >= 26 && i10 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i10;
        }
        int i11 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
        p.w("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i10 + " to " + i11 + C3411b4.j.f36702e);
        return i11;
    }

    @RequiresApi(23)
    public static int b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.getMaxSupportedInstances();
    }

    public static boolean c(String str) {
        return "audio/opus".equals(str);
    }

    public static boolean d(String str) {
        return g0.f74884d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    public static boolean e(String str) {
        if (g0.f74881a <= 22) {
            String str2 = g0.f74884d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(g0.f74882b)) ? false : true;
    }

    @Deprecated
    public boolean isSeamlessAdaptationSupported(io.odeeo.internal.d.t tVar, io.odeeo.internal.d.t tVar2, boolean z10) {
        if (!z10 && tVar.f71260x != null && tVar2.f71260x == null) {
            tVar2 = tVar2.buildUpon().setColorInfo(tVar.f71260x).build();
        }
        int i10 = canReuseCodec(tVar, tVar2).f72059d;
        return i10 == 2 || i10 == 3;
    }

    @RequiresApi(21)
    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointA = a(videoCapabilities, i10, i11);
        int i12 = pointA.x;
        int i13 = pointA.y;
        if (d10 != -1.0d && d10 >= 1.0d) {
            return videoCapabilities.areSizeAndRateSupported(i12, i13, Math.floor(d10));
        }
        return videoCapabilities.isSizeSupported(i12, i13);
    }

    @RequiresApi(21)
    public static Point a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(g0.ceilDivide(i10, widthAlignment) * widthAlignment, g0.ceilDivide(i11, heightAlignment) * heightAlignment);
    }

    public static MediaCodecInfo.CodecProfileLevel[] a(@Nullable MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        int i10 = iIntValue >= 180000000 ? 1024 : iIntValue >= 120000000 ? 512 : iIntValue >= 60000000 ? 256 : iIntValue >= 30000000 ? 128 : iIntValue >= 18000000 ? 64 : iIntValue >= 12000000 ? 32 : iIntValue >= 7200000 ? 16 : iIntValue >= 3600000 ? 8 : iIntValue >= 1800000 ? 4 : iIntValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i10;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }
}
