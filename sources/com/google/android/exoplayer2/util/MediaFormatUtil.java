package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.media.MediaFormat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.video.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaFormatUtil {
    private static boolean a(int i10) {
        return i10 == 2 || i10 == 1 || i10 == -1;
    }

    private static boolean b(int i10) {
        return i10 == 2 || i10 == 1 || i10 == 6 || i10 == -1;
    }

    private static boolean c(int i10) {
        return i10 == 3 || i10 == 6 || i10 == 7 || i10 == -1;
    }

    @SuppressLint({"InlinedApi"})
    public static MediaFormat createMediaFormatFromFormat(Format format) {
        MediaFormat mediaFormat = new MediaFormat();
        maybeSetInteger(mediaFormat, "bitrate", format.f21094i);
        maybeSetInteger(mediaFormat, androidx.media3.common.util.MediaFormatUtil.KEY_MAX_BIT_RATE, format.f21093h);
        maybeSetInteger(mediaFormat, "channel-count", format.f21111z);
        maybeSetColorInfo(mediaFormat, format.f21110y);
        maybeSetString(mediaFormat, "mime", format.f21098m);
        maybeSetString(mediaFormat, "codecs-string", format.f21095j);
        maybeSetFloat(mediaFormat, "frame-rate", format.f21105t);
        maybeSetInteger(mediaFormat, "width", format.f21103r);
        maybeSetInteger(mediaFormat, "height", format.f21104s);
        setCsdBuffers(mediaFormat, format.f21100o);
        d(mediaFormat, format.B);
        maybeSetString(mediaFormat, "language", format.f21089c);
        maybeSetInteger(mediaFormat, "max-input-size", format.f21099n);
        maybeSetInteger(mediaFormat, "sample-rate", format.A);
        maybeSetInteger(mediaFormat, "caption-service-number", format.E);
        mediaFormat.setInteger("rotation-degrees", format.f21106u);
        int i10 = format.f21090e;
        f(mediaFormat, "is-autoselect", i10 & 4);
        f(mediaFormat, "is-default", i10 & 1);
        f(mediaFormat, "is-forced-subtitle", i10 & 2);
        mediaFormat.setInteger("encoder-delay", format.C);
        mediaFormat.setInteger("encoder-padding", format.D);
        e(mediaFormat, format.f21107v);
        return mediaFormat;
    }

    private static void d(MediaFormat mediaFormat, int i10) {
        int i11;
        if (i10 == -1) {
            return;
        }
        maybeSetInteger(mediaFormat, androidx.media3.common.util.MediaFormatUtil.KEY_PCM_ENCODING_EXTENDED, i10);
        if (i10 == 0) {
            i11 = 0;
        } else if (i10 == 536870912) {
            i11 = 21;
        } else if (i10 != 805306368) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 4;
                    if (i10 != 4) {
                        return;
                    }
                }
            }
        } else {
            i11 = 22;
        }
        mediaFormat.setInteger("pcm-encoding", i11);
    }

    private static void e(MediaFormat mediaFormat, float f10) {
        int i10;
        mediaFormat.setFloat(androidx.media3.common.util.MediaFormatUtil.KEY_PIXEL_WIDTH_HEIGHT_RATIO_FLOAT, f10);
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

    private static void f(MediaFormat mediaFormat, String str, int i10) {
        mediaFormat.setInteger(str, i10 != 0 ? 1 : 0);
    }

    public static byte[] getArray(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    @Nullable
    public static ColorInfo getColorInfo(MediaFormat mediaFormat) {
        if (Util.f25287a < 29) {
            return null;
        }
        int integer = mediaFormat.getInteger("color-standard", -1);
        int integer2 = mediaFormat.getInteger("color-range", -1);
        int integer3 = mediaFormat.getInteger("color-transfer", -1);
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
        byte[] array = byteBuffer != null ? getArray(byteBuffer) : null;
        if (!b(integer)) {
            integer = -1;
        }
        if (!a(integer2)) {
            integer2 = -1;
        }
        if (!c(integer3)) {
            integer3 = -1;
        }
        if (integer == -1 && integer2 == -1 && integer3 == -1 && array == null) {
            return null;
        }
        return new ColorInfo(integer, integer2, integer3, array);
    }

    public static void maybeSetByteBuffer(MediaFormat mediaFormat, String str, @Nullable byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    public static void maybeSetColorInfo(MediaFormat mediaFormat, @Nullable ColorInfo colorInfo) {
        if (colorInfo != null) {
            maybeSetInteger(mediaFormat, "color-transfer", colorInfo.f25399c);
            maybeSetInteger(mediaFormat, "color-standard", colorInfo.f25397a);
            maybeSetInteger(mediaFormat, "color-range", colorInfo.f25398b);
            maybeSetByteBuffer(mediaFormat, "hdr-static-info", colorInfo.f25400e);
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
}
