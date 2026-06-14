package q3;

import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81718c;

    g(String str, String str2) {
        super(ParsedResultType.PRODUCT);
        this.f81717b = str;
        this.f81718c = str2;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        return this.f81717b;
    }

    public String getNormalizedProductID() {
        return this.f81718c;
    }

    public String getProductID() {
        return this.f81717b;
    }
}
