package q3;

import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81716b;

    e(String str) {
        super(ParsedResultType.ISBN);
        this.f81716b = str;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        return this.f81716b;
    }

    public String getISBN() {
        return this.f81716b;
    }
}
