package com.google.android.exoplayer2.source.mediaparser;

import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.metrics.LogSessionId;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import i2.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaParserUtil {

    @RequiresApi(31)
    private static final class Api31 {
        @DoNotInline
        public static void setLogSessionIdOnMediaParser(MediaParser mediaParser, u1 u1Var) {
            LogSessionId logSessionId = u1Var.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            mediaParser.setLogSessionId(logSessionId);
        }
    }

    @RequiresApi(31)
    public static void setLogSessionIdOnMediaParser(MediaParser mediaParser, u1 u1Var) {
        Api31.setLogSessionIdOnMediaParser(mediaParser, u1Var);
    }

    public static MediaFormat toCaptionsMediaFormat(Format format) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", format.f21098m);
        int i10 = format.E;
        if (i10 != -1) {
            mediaFormat.setInteger("caption-service-number", i10);
        }
        return mediaFormat;
    }
}
