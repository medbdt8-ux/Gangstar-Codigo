package q3;

import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81727c;

    public m(String str, String str2) {
        super(ParsedResultType.TEXT);
        this.f81726b = str;
        this.f81727c = str2;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        return this.f81726b;
    }

    public String getLanguage() {
        return this.f81727c;
    }

    public String getText() {
        return this.f81726b;
    }
}
