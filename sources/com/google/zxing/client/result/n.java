package com.google.zxing.client.result;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends ResultParser {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f30501f = Pattern.compile("[-._~:/?#\\[\\]@!$&'()*+,;=%A-Za-z0-9]+");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f30502g = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f30503h = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f30504i = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    static boolean m(String str) {
        if (str.contains(" ")) {
            return false;
        }
        Matcher matcher = f30503h.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = f30504i.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }

    static boolean n(String str) {
        return !f30501f.matcher(str).matches() || f30502g.matcher(str).find();
    }

    @Override // com.google.zxing.client.result.ResultParser
    public m parse(com.google.zxing.f fVar) {
        String strC = ResultParser.c(fVar);
        if (strC.startsWith("URL:") || strC.startsWith("URI:")) {
            return new m(strC.substring(4).trim(), null);
        }
        String strTrim = strC.trim();
        if (!m(strTrim) || n(strTrim)) {
            return null;
        }
        return new m(strTrim, null);
    }
}
