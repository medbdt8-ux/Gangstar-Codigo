package q3;

import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f81702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f81703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f81704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f81705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f81706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f81707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f81708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f81709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f81710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f81711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f81712m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f81713n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f81714o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map f81715p;

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map) {
        super(ParsedResultType.PRODUCT);
        this.f81701b = str;
        this.f81702c = str2;
        this.f81703d = str3;
        this.f81704e = str4;
        this.f81705f = str5;
        this.f81706g = str6;
        this.f81707h = str7;
        this.f81708i = str8;
        this.f81709j = str9;
        this.f81710k = str10;
        this.f81711l = str11;
        this.f81712m = str12;
        this.f81713n = str13;
        this.f81714o = str14;
        this.f81715p = map;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Objects.equals(this.f81702c, cVar.f81702c) && Objects.equals(this.f81703d, cVar.f81703d) && Objects.equals(this.f81704e, cVar.f81704e) && Objects.equals(this.f81705f, cVar.f81705f) && Objects.equals(this.f81707h, cVar.f81707h) && Objects.equals(this.f81708i, cVar.f81708i) && Objects.equals(this.f81709j, cVar.f81709j) && Objects.equals(this.f81710k, cVar.f81710k) && Objects.equals(this.f81711l, cVar.f81711l) && Objects.equals(this.f81712m, cVar.f81712m) && Objects.equals(this.f81713n, cVar.f81713n) && Objects.equals(this.f81714o, cVar.f81714o) && Objects.equals(this.f81715p, cVar.f81715p);
    }

    public String getBestBeforeDate() {
        return this.f81707h;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        return String.valueOf(this.f81701b);
    }

    public String getExpirationDate() {
        return this.f81708i;
    }

    public String getLotNumber() {
        return this.f81704e;
    }

    public String getPackagingDate() {
        return this.f81706g;
    }

    public String getPrice() {
        return this.f81712m;
    }

    public String getPriceCurrency() {
        return this.f81714o;
    }

    public String getPriceIncrement() {
        return this.f81713n;
    }

    public String getProductID() {
        return this.f81702c;
    }

    public String getProductionDate() {
        return this.f81705f;
    }

    public String getRawText() {
        return this.f81701b;
    }

    public String getSscc() {
        return this.f81703d;
    }

    public Map<String, String> getUncommonAIs() {
        return this.f81715p;
    }

    public String getWeight() {
        return this.f81709j;
    }

    public String getWeightIncrement() {
        return this.f81711l;
    }

    public String getWeightType() {
        return this.f81710k;
    }

    public int hashCode() {
        return (((((((((((Objects.hashCode(this.f81702c) ^ Objects.hashCode(this.f81703d)) ^ Objects.hashCode(this.f81704e)) ^ Objects.hashCode(this.f81705f)) ^ Objects.hashCode(this.f81707h)) ^ Objects.hashCode(this.f81708i)) ^ Objects.hashCode(this.f81709j)) ^ Objects.hashCode(this.f81710k)) ^ Objects.hashCode(this.f81711l)) ^ Objects.hashCode(this.f81712m)) ^ Objects.hashCode(this.f81713n)) ^ Objects.hashCode(this.f81714o)) ^ Objects.hashCode(this.f81715p);
    }
}
