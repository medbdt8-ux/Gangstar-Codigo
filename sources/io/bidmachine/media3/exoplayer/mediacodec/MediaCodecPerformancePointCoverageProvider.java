package io.bidmachine.media3.exoplayer.mediacodec;

import android.media.MediaCodecInfo;
import androidx.annotation.RequiresApi;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class MediaCodecPerformancePointCoverageProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f60007a;

    @RequiresApi(29)
    private static final class Api29 {
        private static int a(boolean z10) {
            List supportedPerformancePoints;
            try {
                Format formatBuild = new Format.b().setSampleMimeType("video/avc").build();
                if (formatBuild.f57309o != null) {
                    List<MediaCodecInfo> decoderInfosSoftMatch = MediaCodecUtil.getDecoderInfosSoftMatch(o.f60112a, formatBuild, z10, false);
                    for (int i10 = 0; i10 < decoderInfosSoftMatch.size(); i10++) {
                        if (decoderInfosSoftMatch.get(i10).f59998d != null && decoderInfosSoftMatch.get(i10).f59998d.getVideoCapabilities() != null && (supportedPerformancePoints = decoderInfosSoftMatch.get(i10).f59998d.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            androidx.media3.exoplayer.mediacodec.j.a();
                            return b(supportedPerformancePoints, androidx.media3.exoplayer.mediacodec.i.a(1280, 720, 60));
                        }
                    }
                }
            } catch (MediaCodecUtil.DecoderQueryException unused) {
            }
            return 0;
        }

        public static int areResolutionAndFrameRateCovered(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            androidx.media3.exoplayer.mediacodec.j.a();
            int iB = b(supportedPerformancePoints, androidx.media3.exoplayer.mediacodec.i.a(i10, i11, (int) d10));
            if (iB == 1 && MediaCodecPerformancePointCoverageProvider.f60007a == null) {
                Boolean unused = MediaCodecPerformancePointCoverageProvider.f60007a = Boolean.valueOf(c());
                if (MediaCodecPerformancePointCoverageProvider.f60007a.booleanValue()) {
                    return 0;
                }
            }
            return iB;
        }

        private static int b(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (androidx.media3.exoplayer.mediacodec.g.a(list.get(i10)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        private static boolean c() {
            if (Util.f58026a >= 35) {
                return false;
            }
            int iA = a(false);
            int iA2 = a(true);
            if (iA == 0) {
                return true;
            }
            return iA2 == 0 ? iA != 2 : (iA == 2 && iA2 == 2) ? false : true;
        }
    }

    public static int areResolutionAndFrameRateCovered(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        if (Util.f58026a < 29) {
            return 0;
        }
        Boolean bool = f60007a;
        if (bool == null || !bool.booleanValue()) {
            return Api29.areResolutionAndFrameRateCovered(videoCapabilities, i10, i11, d10);
        }
        return 0;
    }
}
