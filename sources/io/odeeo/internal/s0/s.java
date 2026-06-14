package io.odeeo.internal.s0;

import android.annotation.SuppressLint;
import android.media.MediaFormat;
import androidx.annotation.Nullable;
import androidx.media3.common.util.MediaFormatUtil;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class s {
    public static void a(MediaFormat mediaFormat, String str, int i10) {
        mediaFormat.setInteger(str, i10 != 0 ? 1 : 0);
    }

    @SuppressLint({"InlinedApi"})
    public static MediaFormat createMediaFormatFromFormat(io.odeeo.internal.d.t tVar) {
        MediaFormat mediaFormat = new MediaFormat();
        maybeSetInteger(mediaFormat, "bitrate", tVar.f71244h);
        maybeSetInteger(mediaFormat, "channel-count", tVar.f71261y);
        maybeSetColorInfo(mediaFormat, tVar.f71260x);
        maybeSetString(mediaFormat, "mime", tVar.f71248l);
        maybeSetString(mediaFormat, "codecs-string", tVar.f71245i);
        maybeSetFloat(mediaFormat, "frame-rate", tVar.f71255s);
        maybeSetInteger(mediaFormat, "width", tVar.f71253q);
        maybeSetInteger(mediaFormat, "height", tVar.f71254r);
        setCsdBuffers(mediaFormat, tVar.f71250n);
        a(mediaFormat, tVar.A);
        maybeSetString(mediaFormat, "language", tVar.f71239c);
        maybeSetInteger(mediaFormat, "max-input-size", tVar.f71249m);
        maybeSetInteger(mediaFormat, "sample-rate", tVar.f71262z);
        maybeSetInteger(mediaFormat, "caption-service-number", tVar.D);
        mediaFormat.setInteger("rotation-degrees", tVar.f71256t);
        int i10 = tVar.f71240d;
        a(mediaFormat, "is-autoselect", i10 & 4);
        a(mediaFormat, "is-default", i10 & 1);
        a(mediaFormat, "is-forced-subtitle", i10 & 2);
        mediaFormat.setInteger("encoder-delay", tVar.B);
        mediaFormat.setInteger("encoder-padding", tVar.C);
        a(mediaFormat, tVar.f71257u);
        return mediaFormat;
    }

    public static void maybeSetByteBuffer(MediaFormat mediaFormat, String str, @Nullable byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    public static void maybeSetColorInfo(MediaFormat mediaFormat, @Nullable io.odeeo.internal.t0.b bVar) {
        if (bVar != null) {
            maybeSetInteger(mediaFormat, "color-transfer", bVar.f75143c);
            maybeSetInteger(mediaFormat, "color-standard", bVar.f75141a);
            maybeSetInteger(mediaFormat, "color-range", bVar.f75142b);
            maybeSetByteBuffer(mediaFormat, "hdr-static-info", bVar.f75144d);
        }
    }

    public static void maybeSetFloat(MediaFormat mediaFormat, String str, float f10) {
        if (f10 != -1.0f) {
            mediaFormat.setFloat(str, f10);
        }
    }

    public static void maybeSetInteger(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }

    public static void maybeSetString(MediaFormat mediaFormat, String str, @Nullable String str2) {
        if (str2 != null) {
            mediaFormat.setString(str, str2);
        }
    }

    public static void setCsdBuffers(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            mediaFormat.setByteBuffer("csd-" + i10, ByteBuffer.wrap(list.get(i10)));
        }
    }

    @SuppressLint({"InlinedApi"})
    public static void a(MediaFormat mediaFormat, float f10) {
        int i10;
        mediaFormat.setFloat(MediaFormatUtil.KEY_PIXEL_WIDTH_HEIGHT_RATIO_FLOAT, f10);
        int i11 = 1073741824;
        if (f10 < 1.0f) {
            i11 = (int) (f10 * 1073741824);
            i10 = 1073741824;
        } else if (f10 > 1.0f) {
            i10 = (int) (1073741824 / f10);
        } else {
            i11 = 1;
            i10 = 1;
        }
        mediaFormat.setInteger("sar-width", i11);
        mediaFormat.setInteger("sar-height", i10);
    }

    @SuppressLint({"InlinedApi"})
    public static void a(MediaFormat mediaFormat, int i10) {
        if (i10 == -1) {
            return;
        }
        maybeSetInteger(mediaFormat, MediaFormatUtil.KEY_PCM_ENCODING_EXTENDED, i10);
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                i11 = 4;
                if (i10 != 4) {
                    return;
                }
            }
        }
        mediaFormat.setInteger("pcm-encoding", i11);
    }
}
