package io.bidmachine.media3.extractor.text.webvtt;

import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public final class WebvttParserUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f62424a = Pattern.compile("^NOTE([ \t].*)?$");

    @Nullable
    public static Matcher findNextCueHeader(v vVar) {
        String line;
        while (true) {
            String line2 = vVar.readLine();
            if (line2 == null) {
                return null;
            }
            if (f62424a.matcher(line2).matches()) {
                do {
                    line = vVar.readLine();
                    if (line != null) {
                    }
                } while (!line.isEmpty());
            } else {
                Matcher matcher = WebvttCueParser.f62400a.matcher(line2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean isWebvttHeaderLine(v vVar) {
        String line = vVar.readLine();
        return line != null && line.startsWith("WEBVTT");
    }

    public static float parsePercentage(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long parseTimestampUs(String str) {
        String[] strArrSplitAtFirst = Util.splitAtFirst(str, "\\.");
        long j10 = 0;
        for (String str2 : Util.split(strArrSplitAtFirst[0], CertificateUtil.DELIMITER)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrSplitAtFirst.length == 2) {
            String strTrim = strArrSplitAtFirst[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: " + strTrim);
            }
            j11 += Long.parseLong(strTrim);
        }
        return j11 * 1000;
    }

    public static void validateWebvttHeaderLine(v vVar) throws ParserException {
        int position = vVar.getPosition();
        if (isWebvttHeaderLine(vVar)) {
            return;
        }
        vVar.setPosition(position);
        throw ParserException.createForMalformedContainer("Expected WEBVTT. Got " + vVar.readLine(), null);
    }
}
