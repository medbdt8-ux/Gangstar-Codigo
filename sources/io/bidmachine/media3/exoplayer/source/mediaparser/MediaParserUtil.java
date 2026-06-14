package io.bidmachine.media3.exoplayer.source.mediaparser;

import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.metrics.LogSessionId;
import androidx.annotation.RequiresApi;
import io.bidmachine.media3.common.Format;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public final class MediaParserUtil {

    @RequiresApi(31)
    private static final class Api31 {
        public static void setLogSessionIdOnMediaParser(MediaParser mediaParser, b2 b2Var) {
            LogSessionId logSessionId = b2Var.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            mediaParser.setLogSessionId(logSessionId);
        }
    }

    @RequiresApi(31)
    public static void setLogSessionIdOnMediaParser(MediaParser mediaParser, b2 b2Var) {
        Api31.setLogSessionIdOnMediaParser(mediaParser, b2Var);
    }

    public static MediaFormat toCaptionsMediaFormat(Format format) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", format.f57309o);
        int i10 = format.J;
        if (i10 != -1) {
            mediaFormat.setInteger("caption-service-number", i10);
        }
        return mediaFormat;
    }
}
