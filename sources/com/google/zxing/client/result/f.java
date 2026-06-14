package com.google.zxing.client.result;

import androidx.core.net.MailTo;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f30487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f30488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f30489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f30490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f30491f;

    f(String str) {
        this(new String[]{str}, null, null, null, null);
    }

    public String[] getBCCs() {
        return this.f30489d;
    }

    public String getBody() {
        return this.f30491f;
    }

    public String[] getCCs() {
        return this.f30488c;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder sb2 = new StringBuilder(30);
        ParsedResult.maybeAppend(this.f30487b, sb2);
        ParsedResult.maybeAppend(this.f30488c, sb2);
        ParsedResult.maybeAppend(this.f30489d, sb2);
        ParsedResult.maybeAppend(this.f30490e, sb2);
        ParsedResult.maybeAppend(this.f30491f, sb2);
        return sb2.toString();
    }

    @Deprecated
    public String getEmailAddress() {
        String[] strArr = this.f30487b;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return strArr[0];
    }

    @Deprecated
    public String getMailtoURI() {
        return MailTo.MAILTO_SCHEME;
    }

    public String getSubject() {
        return this.f30490e;
    }

    public String[] getTos() {
        return this.f30487b;
    }

    f(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(ParsedResultType.EMAIL_ADDRESS);
        this.f30487b = strArr;
        this.f30488c = strArr2;
        this.f30489d = strArr3;
        this.f30490e = str;
        this.f30491f = str2;
    }
}
