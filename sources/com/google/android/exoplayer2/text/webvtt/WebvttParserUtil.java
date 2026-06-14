package com.google.android.exoplayer2.text.webvtt;

import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class WebvttParserUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f24191a = Pattern.compile("^NOTE([ \t].*)?$");

    @Nullable
    public static Matcher findNextCueHeader(q qVar) {
        String line;
        while (true) {
            String line2 = qVar.readLine();
            if (line2 == null) {
                return null;
            }
            if (f24191a.matcher(line2).matches()) {
                do {
                    line = qVar.readLine();
                    if (line != null) {
                    }
                } while (!line.isEmpty());
            } else {
                Matcher matcher = WebvttCueParser.f24167a.matcher(line2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean isWebvttHeaderLine(q qVar) {
        String line = qVar.readLine();
        return line != null && line.startsWith("WEBVTT");
    }

    public static float parsePercentage(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long parseTimestampUs(String str) throws NumberFormatException {
        String[] strArrSplitAtFirst = Util.splitAtFirst(str, "\\.");
        long j10 = 0;
        for (String str2 : Util.split(strArrSplitAtFirst[0], CertificateUtil.DELIMITER)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrSplitAtFirst.length == 2) {
            j11 += Long.parseLong(strArrSplitAtFirst[1]);
        }
        return j11 * 1000;
    }

    public static void validateWebvttHeaderLine(q qVar) throws ParserException {
        int position = qVar.getPosition();
        if (isWebvttHeaderLine(qVar)) {
            return;
        }
        qVar.setPosition(position);
        throw ParserException.createForMalformedContainer("Expected WEBVTT. Got " + qVar.readLine(), null);
    }
}
