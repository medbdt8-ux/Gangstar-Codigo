package q3;

import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f81719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f81720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f81721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f81722e;

    public i(String str, String str2, String str3, String str4) {
        super(ParsedResultType.SMS);
        this.f81719b = new String[]{str};
        this.f81720c = new String[]{str2};
        this.f81721d = str3;
        this.f81722e = str4;
    }

    public String getBody() {
        return this.f81722e;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder sb2 = new StringBuilder(100);
        ParsedResult.maybeAppend(this.f81719b, sb2);
        ParsedResult.maybeAppend(this.f81721d, sb2);
        ParsedResult.maybeAppend(this.f81722e, sb2);
        return sb2.toString();
    }

    public String[] getNumbers() {
        return this.f81719b;
    }

    public String getSMSURI() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sms:");
        boolean z10 = true;
        for (int i10 = 0; i10 < this.f81719b.length; i10++) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(',');
            }
            sb2.append(this.f81719b[i10]);
            String[] strArr = this.f81720c;
            if (strArr != null && strArr[i10] != null) {
                sb2.append(";via=");
                sb2.append(this.f81720c[i10]);
            }
        }
        boolean z11 = this.f81722e != null;
        boolean z12 = this.f81721d != null;
        if (z11 || z12) {
            sb2.append('?');
            if (z11) {
                sb2.append("body=");
                sb2.append(this.f81722e);
            }
            if (z12) {
                if (z11) {
                    sb2.append('&');
                }
                sb2.append("subject=");
                sb2.append(this.f81721d);
            }
        }
        return sb2.toString();
    }

    public String getSubject() {
        return this.f81721d;
    }

    public String[] getVias() {
        return this.f81720c;
    }

    public i(String[] strArr, String[] strArr2, String str, String str2) {
        super(ParsedResultType.SMS);
        this.f81719b = strArr;
        this.f81720c = strArr2;
        this.f81721d = str;
        this.f81722e = str2;
    }
}
