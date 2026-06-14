package q3;

import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f81739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f81740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f81741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f81742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f81743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f81744i;

    public p(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    public String getAnonymousIdentity() {
        return this.f81742g;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder sb2 = new StringBuilder(80);
        ParsedResult.maybeAppend(this.f81737b, sb2);
        ParsedResult.maybeAppend(this.f81738c, sb2);
        ParsedResult.maybeAppend(this.f81739d, sb2);
        ParsedResult.maybeAppend(Boolean.toString(this.f81740e), sb2);
        return sb2.toString();
    }

    public String getEapMethod() {
        return this.f81743h;
    }

    public String getIdentity() {
        return this.f81741f;
    }

    public String getNetworkEncryption() {
        return this.f81738c;
    }

    public String getPassword() {
        return this.f81739d;
    }

    public String getPhase2Method() {
        return this.f81744i;
    }

    public String getSsid() {
        return this.f81737b;
    }

    public boolean isHidden() {
        return this.f81740e;
    }

    public p(String str, String str2, String str3, boolean z10) {
        this(str, str2, str3, z10, null, null, null, null);
    }

    public p(String str, String str2, String str3, boolean z10, String str4, String str5, String str6, String str7) {
        super(ParsedResultType.WIFI);
        this.f81737b = str2;
        this.f81738c = str;
        this.f81739d = str3;
        this.f81740e = z10;
        this.f81741f = str4;
        this.f81742g = str5;
        this.f81743h = str6;
        this.f81744i = str7;
    }
}
