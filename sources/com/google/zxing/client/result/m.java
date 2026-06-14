package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f30500c;

    public m(String str, String str2) {
        super(ParsedResultType.URI);
        this.f30499b = b(str);
        this.f30500c = str2;
    }

    private static boolean a(String str, int i10) {
        int i11 = i10 + 1;
        int iIndexOf = str.indexOf(47, i11);
        if (iIndexOf < 0) {
            iIndexOf = str.length();
        }
        return ResultParser.e(str, i11, iIndexOf - i11);
    }

    private static String b(String str) {
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(58);
        if (iIndexOf >= 0 && !a(strTrim, iIndexOf)) {
            return strTrim;
        }
        return "http://" + strTrim;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder sb2 = new StringBuilder(30);
        ParsedResult.maybeAppend(this.f30500c, sb2);
        ParsedResult.maybeAppend(this.f30499b, sb2);
        return sb2.toString();
    }

    public String getTitle() {
        return this.f30500c;
    }

    public String getURI() {
        return this.f30499b;
    }

    @Deprecated
    public boolean isPossiblyMaliciousURI() {
        return n.n(this.f30499b);
    }
}
