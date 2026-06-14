package com.google.zxing.client.result;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends ResultParser {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f30498f = Pattern.compile("geo:([\\-0-9.]+),([\\-0-9.]+)(?:,([\\-0-9.]+))?(?:\\?(.*))?", 2);

    @Override // com.google.zxing.client.result.ResultParser
    public i parse(com.google.zxing.f fVar) {
        Matcher matcher = f30498f.matcher(ResultParser.c(fVar));
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(4);
        try {
            double d10 = Double.parseDouble(matcher.group(1));
            if (d10 <= 90.0d && d10 >= -90.0d) {
                double d11 = Double.parseDouble(matcher.group(2));
                if (d11 <= 180.0d && d11 >= -180.0d) {
                    double d12 = 0.0d;
                    if (matcher.group(3) != null) {
                        double d13 = Double.parseDouble(matcher.group(3));
                        if (d13 < 0.0d) {
                            return null;
                        }
                        d12 = d13;
                    }
                    return new i(d10, d11, d12, strGroup);
                }
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
