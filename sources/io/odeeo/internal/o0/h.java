package io.odeeo.internal.o0;

import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.x;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f73585a = Pattern.compile("^NOTE([ \t].*)?$");

    @Nullable
    public static Matcher findNextCueHeader(x xVar) {
        String line;
        while (true) {
            String line2 = xVar.readLine();
            if (line2 == null) {
                return null;
            }
            if (f73585a.matcher(line2).matches()) {
                do {
                    line = xVar.readLine();
                    if (line != null) {
                    }
                } while (!line.isEmpty());
            } else {
                Matcher matcher = f.f73559a.matcher(line2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean isWebvttHeaderLine(x xVar) {
        String line = xVar.readLine();
        return line != null && line.startsWith("WEBVTT");
    }

    public static float parsePercentage(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long parseTimestampUs(String str) throws NumberFormatException {
        String[] strArrSplitAtFirst = g0.splitAtFirst(str, "\\.");
        long j10 = 0;
        for (String str2 : g0.split(strArrSplitAtFirst[0], CertificateUtil.DELIMITER)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrSplitAtFirst.length == 2) {
            j11 += Long.parseLong(strArrSplitAtFirst[1]);
        }
        return j11 * 1000;
    }

    public static void validateWebvttHeaderLine(x xVar) throws io.odeeo.internal.d.g0 {
        int position = xVar.getPosition();
        if (isWebvttHeaderLine(xVar)) {
            return;
        }
        xVar.setPosition(position);
        throw io.odeeo.internal.d.g0.createForMalformedContainer("Expected WEBVTT. Got " + xVar.readLine(), null);
    }
}
