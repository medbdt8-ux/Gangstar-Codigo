package q3;

import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ParsedResult {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f81671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f81672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f81673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f81674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f81675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f81676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String[] f81677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f81678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f81679j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String[] f81680k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String[] f81681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f81682m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f81683n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f81684o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String[] f81685p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String[] f81686q;

    public a(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7) {
        this(strArr, null, null, strArr2, strArr3, strArr4, strArr5, null, null, strArr6, strArr7, null, null, null, null, null);
    }

    public String[] getAddressTypes() {
        return this.f81681l;
    }

    public String[] getAddresses() {
        return this.f81680k;
    }

    public String getBirthday() {
        return this.f81683n;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder sb2 = new StringBuilder(100);
        ParsedResult.maybeAppend(this.f81671b, sb2);
        ParsedResult.maybeAppend(this.f81672c, sb2);
        ParsedResult.maybeAppend(this.f81673d, sb2);
        ParsedResult.maybeAppend(this.f81684o, sb2);
        ParsedResult.maybeAppend(this.f81682m, sb2);
        ParsedResult.maybeAppend(this.f81680k, sb2);
        ParsedResult.maybeAppend(this.f81674e, sb2);
        ParsedResult.maybeAppend(this.f81676g, sb2);
        ParsedResult.maybeAppend(this.f81678i, sb2);
        ParsedResult.maybeAppend(this.f81685p, sb2);
        ParsedResult.maybeAppend(this.f81683n, sb2);
        ParsedResult.maybeAppend(this.f81686q, sb2);
        ParsedResult.maybeAppend(this.f81679j, sb2);
        return sb2.toString();
    }

    public String[] getEmailTypes() {
        return this.f81677h;
    }

    public String[] getEmails() {
        return this.f81676g;
    }

    public String[] getGeo() {
        return this.f81686q;
    }

    public String getInstantMessenger() {
        return this.f81678i;
    }

    public String[] getNames() {
        return this.f81671b;
    }

    public String[] getNicknames() {
        return this.f81672c;
    }

    public String getNote() {
        return this.f81679j;
    }

    public String getOrg() {
        return this.f81682m;
    }

    public String[] getPhoneNumbers() {
        return this.f81674e;
    }

    public String[] getPhoneTypes() {
        return this.f81675f;
    }

    public String getPronunciation() {
        return this.f81673d;
    }

    public String getTitle() {
        return this.f81684o;
    }

    public String[] getURLs() {
        return this.f81685p;
    }

    public a(String[] strArr, String[] strArr2, String str, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String str2, String str3, String[] strArr7, String[] strArr8, String str4, String str5, String str6, String[] strArr9, String[] strArr10) {
        super(ParsedResultType.ADDRESSBOOK);
        if (strArr3 != null && strArr4 != null && strArr3.length != strArr4.length) {
            throw new IllegalArgumentException("Phone numbers and types lengths differ");
        }
        if (strArr5 != null && strArr6 != null && strArr5.length != strArr6.length) {
            throw new IllegalArgumentException("Emails and types lengths differ");
        }
        if (strArr7 != null && strArr8 != null && strArr7.length != strArr8.length) {
            throw new IllegalArgumentException("Addresses and types lengths differ");
        }
        this.f81671b = strArr;
        this.f81672c = strArr2;
        this.f81673d = str;
        this.f81674e = strArr3;
        this.f81675f = strArr4;
        this.f81676g = strArr5;
        this.f81677h = strArr6;
        this.f81678i = str2;
        this.f81679j = str3;
        this.f81680k = strArr7;
        this.f81681l = strArr8;
        this.f81682m = str4;
        this.f81683n = str5;
        this.f81684o = str6;
        this.f81685p = strArr9;
        this.f81686q = strArr10;
    }
}
