package com.ironsource;

/* JADX INFO: loaded from: classes7.dex */
public class Y0 extends Yd {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f36110h = "type";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f36111i = "numOfAdUnits";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f36112j = "firstCampaignCredits";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f36113k = "totalNumberCredits";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f36114l = "productType";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f36115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f36116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f36117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f36118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f36119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36120g;

    public Y0(String str) {
        super(str);
        if (a(f36110h)) {
            k(d(f36110h));
        }
        if (a(f36111i)) {
            h(d(f36111i));
            a(true);
        } else {
            a(false);
        }
        if (a(f36112j)) {
            g(d(f36112j));
        }
        if (a(f36113k)) {
            j(d(f36113k));
        }
        if (a(f36114l)) {
            i(d(f36114l));
        }
    }

    private void a(boolean z10) {
        this.f36120g = z10;
    }

    public String b() {
        return this.f36118e;
    }

    public String c() {
        return this.f36117d;
    }

    public String d() {
        return this.f36116c;
    }

    public String e() {
        return this.f36119f;
    }

    public String f() {
        return this.f36115b;
    }

    public void g(String str) {
        this.f36118e = str;
    }

    public void h(String str) {
        this.f36117d = str;
    }

    public void i(String str) {
        this.f36116c = str;
    }

    public void j(String str) {
        this.f36119f = str;
    }

    public void k(String str) {
        this.f36115b = str;
    }

    public boolean g() {
        return this.f36120g;
    }
}
