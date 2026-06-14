package q3;

import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f81725d;

    public k(String str, String str2, String str3) {
        super(ParsedResultType.TEL);
        this.f81723b = str;
        this.f81724c = str2;
        this.f81725d = str3;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder sb2 = new StringBuilder(20);
        ParsedResult.maybeAppend(this.f81723b, sb2);
        ParsedResult.maybeAppend(this.f81725d, sb2);
        return sb2.toString();
    }

    public String getNumber() {
        return this.f81723b;
    }

    public String getTelURI() {
        return this.f81724c;
    }

    public String getTitle() {
        return this.f81725d;
    }
}
