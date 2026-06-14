package io.odeeo.internal.t;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.MimeTypes;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.t.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"InlinedApi"})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f75122a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("MediaCodecUtil.class")
    public static final HashMap<b, List<j>> f75123b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f75124c = -1;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f75125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f75126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f75127c;

        public b(String str, boolean z10, boolean z11) {
            this.f75125a = str;
            this.f75126b = z10;
            this.f75127c = z11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.f75125a, bVar.f75125a) && this.f75126b == bVar.f75126b && this.f75127c == bVar.f75127c;
        }

        public int hashCode() {
            return ((((this.f75125a.hashCode() + 31) * 31) + (this.f75126b ? 1231 : 1237)) * 31) + (this.f75127c ? 1231 : 1237);
        }
    }

    public static class c extends Exception {
        public c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    public interface d {
        int getCodecCount();

        MediaCodecInfo getCodecInfoAt(int i10);

        boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean secureDecodersExplicit();
    }

    public static final class e implements d {
        public e() {
        }

        @Override // io.odeeo.internal.t.m.d
        public int getCodecCount() {
            return MediaCodecList.getCodecCount();
        }

        @Override // io.odeeo.internal.t.m.d
        public MediaCodecInfo getCodecInfoAt(int i10) {
            return MediaCodecList.getCodecInfoAt(i10);
        }

        @Override // io.odeeo.internal.t.m.d
        public boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // io.odeeo.internal.t.m.d
        public boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // io.odeeo.internal.t.m.d
        public boolean secureDecodersExplicit() {
            return false;
        }
    }

    @RequiresApi(21)
    public static final class f implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public MediaCodecInfo[] f75129b;

        public f(boolean z10, boolean z11) {
            this.f75128a = (z10 || z11) ? 1 : 0;
        }

        public final void a() {
            if (this.f75129b == null) {
                this.f75129b = new MediaCodecList(this.f75128a).getCodecInfos();
            }
        }

        @Override // io.odeeo.internal.t.m.d
        public int getCodecCount() {
            a();
            return this.f75129b.length;
        }

        @Override // io.odeeo.internal.t.m.d
        public MediaCodecInfo getCodecInfoAt(int i10) {
            a();
            return this.f75129b[i10];
        }

        @Override // io.odeeo.internal.t.m.d
        public boolean isFeatureRequired(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // io.odeeo.internal.t.m.d
        public boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // io.odeeo.internal.t.m.d
        public boolean secureDecodersExplicit() {
            return true;
        }
    }

    public interface g<T> {
        int getScore(T t10);
    }

    public static int a(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    public static int b(int i10) {
        switch (i10) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i10) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i10) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i10) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i10) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    public static int c(int i10) {
        if (i10 == 1 || i10 == 2) {
            return 25344;
        }
        switch (i10) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    public static synchronized void clearDecoderInfoCache() {
        f75123b.clear();
    }

    public static int d(int i10) {
        if (i10 == 66) {
            return 1;
        }
        if (i10 == 77) {
            return 2;
        }
        if (i10 == 88) {
            return 4;
        }
        if (i10 == 100) {
            return 8;
        }
        if (i10 == 110) {
            return 16;
        }
        if (i10 != 122) {
            return i10 != 244 ? -1 : 64;
        }
        return 32;
    }

    public static int e(int i10) {
        int i11 = 17;
        if (i10 != 17) {
            i11 = 20;
            if (i10 != 20) {
                i11 = 23;
                if (i10 != 23) {
                    i11 = 29;
                    if (i10 != 29) {
                        i11 = 39;
                        if (i10 != 39) {
                            i11 = 42;
                            if (i10 != 42) {
                                switch (i10) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i11;
    }

    public static int f(int i10) {
        if (i10 == 10) {
            return 1;
        }
        if (i10 == 11) {
            return 2;
        }
        if (i10 == 20) {
            return 4;
        }
        if (i10 == 21) {
            return 8;
        }
        if (i10 == 30) {
            return 16;
        }
        if (i10 == 31) {
            return 32;
        }
        if (i10 == 40) {
            return 64;
        }
        if (i10 == 41) {
            return 128;
        }
        if (i10 == 50) {
            return 256;
        }
        if (i10 == 51) {
            return 512;
        }
        switch (i10) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    public static int g(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? -1 : 8;
        }
        return 4;
    }

    @Nullable
    public static Pair<Integer, Integer> getCodecProfileAndLevel(t tVar) {
        String str = tVar.f71245i;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(tVar.f71248l)) {
            return c(tVar.f71245i, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.hashCode();
        switch (str2) {
            case "av01":
                return a(tVar.f71245i, strArrSplit, tVar.f71260x);
            case "avc1":
            case "avc2":
                return b(tVar.f71245i, strArrSplit);
            case "hev1":
            case "hvc1":
                return d(tVar.f71245i, strArrSplit);
            case "mp4a":
                return a(tVar.f71245i, strArrSplit);
            case "vp09":
                return e(tVar.f71245i, strArrSplit);
            default:
                return null;
        }
    }

    @Nullable
    public static j getDecoderInfo(String str, boolean z10, boolean z11) throws c {
        List<j> decoderInfos = getDecoderInfos(str, z10, z11);
        if (decoderInfos.isEmpty()) {
            return null;
        }
        return decoderInfos.get(0);
    }

    public static synchronized List<j> getDecoderInfos(String str, boolean z10, boolean z11) throws c {
        try {
            b bVar = new b(str, z10, z11);
            HashMap<b, List<j>> map = f75123b;
            List<j> list = map.get(bVar);
            if (list != null) {
                return list;
            }
            int i10 = g0.f74881a;
            ArrayList<j> arrayListA = a(bVar, i10 >= 21 ? new f(z10, z11) : new e());
            if (z10 && arrayListA.isEmpty() && 21 <= i10 && i10 <= 23) {
                arrayListA = a(bVar, new e());
                if (!arrayListA.isEmpty()) {
                    p.w("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + arrayListA.get(0).f75066a);
                }
            }
            a(str, arrayListA);
            List<j> listUnmodifiableList = Collections.unmodifiableList(arrayListA);
            map.put(bVar, listUnmodifiableList);
            return listUnmodifiableList;
        } catch (Throwable th) {
            throw th;
        }
    }

    @CheckResult
    public static List<j> getDecoderInfosSortedByFormatSupport(List<j> list, final t tVar) {
        ArrayList arrayList = new ArrayList(list);
        a(arrayList, new g() { // from class: ac.h
            @Override // io.odeeo.internal.t.m.g
            public final int getScore(Object obj) {
                return m.a(tVar, (io.odeeo.internal.t.j) obj);
            }
        });
        return arrayList;
    }

    @Nullable
    public static j getDecryptOnlyDecoderInfo() throws c {
        return getDecoderInfo("audio/raw", false, false);
    }

    @RequiresApi(29)
    public static boolean h(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    public static int maxH264DecodableFrameSize() throws c {
        if (f75124c == -1) {
            int iMax = 0;
            j decoderInfo = getDecoderInfo("video/avc", false, false);
            if (decoderInfo != null) {
                MediaCodecInfo.CodecProfileLevel[] profileLevels = decoderInfo.getProfileLevels();
                int length = profileLevels.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(c(profileLevels[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, g0.f74881a >= 21 ? 345600 : 172800);
            }
            f75124c = iMax;
        }
        return f75124c;
    }

    public static void warmDecoderInfoCache(String str, boolean z10, boolean z11) {
        try {
            getDecoderInfos(str, z10, z11);
        } catch (c e10) {
            p.e("MediaCodecUtil", "Codec warming failed", e10);
        }
    }

    public static /* synthetic */ int a(t tVar, j jVar) {
        try {
            return jVar.isFormatSupported(tVar) ? 1 : 0;
        } catch (c unused) {
            return -1;
        }
    }

    public static /* synthetic */ int b(j jVar) {
        return jVar.f75066a.startsWith("OMX.google") ? 1 : 0;
    }

    public static boolean c(MediaCodecInfo mediaCodecInfo) {
        return g0.f74881a >= 29 ? d(mediaCodecInfo) : !e(mediaCodecInfo);
    }

    @RequiresApi(29)
    public static boolean d(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    public static boolean e(MediaCodecInfo mediaCodecInfo) {
        if (g0.f74881a >= 29) {
            return f(mediaCodecInfo);
        }
        String lowerCase = io.odeeo.internal.v0.c.toLowerCase(mediaCodecInfo.getName());
        if (lowerCase.startsWith("arc.")) {
            return false;
        }
        return lowerCase.startsWith("omx.google.") || lowerCase.startsWith("omx.ffmpeg.") || (lowerCase.startsWith("omx.sec.") && lowerCase.contains(".sw.")) || lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.") || !(lowerCase.startsWith("omx.") || lowerCase.startsWith("c2."));
    }

    @RequiresApi(29)
    public static boolean f(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    public static boolean g(MediaCodecInfo mediaCodecInfo) {
        if (g0.f74881a >= 29) {
            return h(mediaCodecInfo);
        }
        String lowerCase = io.odeeo.internal.v0.c.toLowerCase(mediaCodecInfo.getName());
        return (lowerCase.startsWith("omx.google.") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.")) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0105 A[Catch: Exception -> 0x012e, TRY_ENTER, TryCatch #1 {Exception -> 0x012e, blocks: (B:3:0x0008, B:5:0x001b, B:61:0x0124, B:8:0x002d, B:11:0x0038, B:55:0x00fd, B:58:0x0105, B:60:0x010b, B:64:0x0130, B:65:0x0153), top: B:71:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0130 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<io.odeeo.internal.t.j> a(io.odeeo.internal.t.m.b r24, io.odeeo.internal.t.m.d r25) throws io.odeeo.internal.t.m.c {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.t.m.a(io.odeeo.internal.t.m$b, io.odeeo.internal.t.m$d):java.util.ArrayList");
    }

    @RequiresApi(29)
    public static boolean b(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    @Nullable
    public static Pair<Integer, Integer> d(String str, String[] strArr) {
        if (strArr.length < 4) {
            p.w("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i10 = 1;
        Matcher matcher = f75122a.matcher(strArr[1]);
        if (!matcher.matches()) {
            p.w("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                p.w("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i10 = 2;
        }
        String str2 = strArr[3];
        Integer numC = c(str2);
        if (numC == null) {
            p.w("MediaCodecUtil", "Unknown HEVC level string: " + str2);
            return null;
        }
        return new Pair<>(Integer.valueOf(i10), numC);
    }

    @Nullable
    public static Pair<Integer, Integer> b(String str, String[] strArr) {
        int i10;
        int i11;
        if (strArr.length < 2) {
            p.w("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i11 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i10 = Integer.parseInt(strArr[1].substring(4), 16);
            } else if (strArr.length >= 3) {
                int i12 = Integer.parseInt(strArr[1]);
                i10 = Integer.parseInt(strArr[2]);
                i11 = i12;
            } else {
                p.w("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                return null;
            }
            int iD = d(i11);
            if (iD == -1) {
                p.w("MediaCodecUtil", "Unknown AVC profile: " + i11);
                return null;
            }
            int iB = b(i10);
            if (iB == -1) {
                p.w("MediaCodecUtil", "Unknown AVC level: " + i10);
                return null;
            }
            return new Pair<>(Integer.valueOf(iD), Integer.valueOf(iB));
        } catch (NumberFormatException unused) {
            p.w("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    @Nullable
    public static Pair<Integer, Integer> c(String str, String[] strArr) {
        if (strArr.length < 3) {
            p.w("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f75122a.matcher(strArr[1]);
        if (!matcher.matches()) {
            p.w("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numB = b(strGroup);
        if (numB == null) {
            p.w("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numA = a(str2);
        if (numA == null) {
            p.w("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
            return null;
        }
        return new Pair<>(numB, numA);
    }

    @Nullable
    public static Pair<Integer, Integer> e(String str, String[] strArr) {
        if (strArr.length < 3) {
            p.w("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int iG = g(i10);
            if (iG == -1) {
                p.w("MediaCodecUtil", "Unknown VP9 profile: " + i10);
                return null;
            }
            int iF = f(i11);
            if (iF == -1) {
                p.w("MediaCodecUtil", "Unknown VP9 level: " + i11);
                return null;
            }
            return new Pair<>(Integer.valueOf(iG), Integer.valueOf(iF));
        } catch (NumberFormatException unused) {
            p.w("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    @Nullable
    public static Integer c(@Nullable String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    @Nullable
    public static Integer b(@Nullable String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    @Nullable
    public static String a(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals(MimeTypes.VIDEO_DOLBY_VISION)) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    public static boolean a(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z10 && str.endsWith(".secure"))) {
            return false;
        }
        int i10 = g0.f74881a;
        if (i10 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i10 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = g0.f74882b;
            if ("a70".equals(str3) || ("Xiaomi".equals(g0.f74883c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i10 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = g0.f74882b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i10 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = g0.f74882b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i10 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(g0.f74883c))) {
            String str6 = g0.f74882b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i10 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(g0.f74883c)) {
            String str7 = g0.f74882b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i10 <= 19 && g0.f74882b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return ("audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    public static void a(String str, List<j> list) {
        if ("audio/raw".equals(str)) {
            if (g0.f74881a < 26 && g0.f74882b.equals("R9") && list.size() == 1 && list.get(0).f75066a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(j.newInstance("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            a(list, new g() { // from class: ac.f
                @Override // io.odeeo.internal.t.m.g
                public final int getScore(Object obj) {
                    return m.a((io.odeeo.internal.t.j) obj);
                }
            });
        }
        int i10 = g0.f74881a;
        if (i10 < 21 && list.size() > 1) {
            String str2 = list.get(0).f75066a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                a(list, new g() { // from class: ac.g
                    @Override // io.odeeo.internal.t.m.g
                    public final int getScore(Object obj) {
                        return m.b((io.odeeo.internal.t.j) obj);
                    }
                });
            }
        }
        if (i10 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f75066a)) {
            return;
        }
        list.add(list.remove(0));
    }

    public static /* synthetic */ int a(j jVar) {
        String str = jVar.f75066a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (g0.f74881a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    public static boolean a(MediaCodecInfo mediaCodecInfo) {
        return g0.f74881a >= 29 && b(mediaCodecInfo);
    }

    @Nullable
    public static Pair<Integer, Integer> a(String str, String[] strArr, @Nullable io.odeeo.internal.t0.b bVar) {
        int i10;
        if (strArr.length < 4) {
            p.w("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i11 = 1;
        try {
            int i12 = Integer.parseInt(strArr[1]);
            int i13 = Integer.parseInt(strArr[2].substring(0, 2));
            int i14 = Integer.parseInt(strArr[3]);
            if (i12 != 0) {
                p.w("MediaCodecUtil", "Unknown AV1 profile: " + i12);
                return null;
            }
            if (i14 != 8 && i14 != 10) {
                p.w("MediaCodecUtil", "Unknown AV1 bit depth: " + i14);
                return null;
            }
            if (i14 != 8) {
                i11 = (bVar == null || !(bVar.f75144d != null || (i10 = bVar.f75143c) == 7 || i10 == 6)) ? 2 : 4096;
            }
            int iA = a(i13);
            if (iA == -1) {
                p.w("MediaCodecUtil", "Unknown AV1 level: " + i13);
                return null;
            }
            return new Pair<>(Integer.valueOf(i11), Integer.valueOf(iA));
        } catch (NumberFormatException unused) {
            p.w("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    @Nullable
    public static Pair<Integer, Integer> a(String str, String[] strArr) {
        int iE;
        if (strArr.length != 3) {
            p.w("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(io.odeeo.internal.s0.t.getMimeTypeFromMp4ObjectType(Integer.parseInt(strArr[1], 16))) && (iE = e(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iE), 0);
            }
        } catch (NumberFormatException unused) {
            p.w("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    public static /* synthetic */ int a(g gVar, Object obj, Object obj2) {
        return gVar.getScore(obj2) - gVar.getScore(obj);
    }

    public static <T> void a(List<T> list, final g<T> gVar) {
        Collections.sort(list, new Comparator() { // from class: ac.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return m.a(gVar, obj, obj2);
            }
        });
    }

    @Nullable
    public static Integer a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }
}
