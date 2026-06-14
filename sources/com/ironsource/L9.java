package com.ironsource;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class L9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f35284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C3483f8 f35286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, String> f35287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Ec f35288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f35289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f35290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35291j;

    L9(String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13, String str3, Map<String, String> map, Ec ec2, C3483f8 c3483f8) {
        this.f35283b = str;
        this.f35284c = str2;
        this.f35282a = z10;
        this.f35285d = z11;
        this.f35287f = map;
        this.f35288g = ec2;
        this.f35286e = c3483f8;
        this.f35290i = z12;
        this.f35291j = z13;
        this.f35289h = str3;
    }

    public Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("instanceId", this.f35283b);
        map.put("instanceName", this.f35284c);
        map.put("rewarded", Boolean.toString(this.f35282a));
        map.put("inAppBidding", Boolean.toString(this.f35285d));
        map.put("isOneFlow", Boolean.toString(this.f35290i));
        map.put(C3411b4.f36517r, String.valueOf(2));
        C3483f8 c3483f8 = this.f35286e;
        map.put("width", c3483f8 != null ? Integer.toString(c3483f8.c()) : "0");
        C3483f8 c3483f82 = this.f35286e;
        map.put("height", c3483f82 != null ? Integer.toString(c3483f82.a()) : "0");
        C3483f8 c3483f83 = this.f35286e;
        map.put("label", c3483f83 != null ? c3483f83.b() : "");
        map.put(C3411b4.f36521v, Boolean.toString(i()));
        if (this.f35291j) {
            map.put("isMultipleAdObjects", "true");
        }
        String str = this.f35289h;
        if (str != null) {
            map.put("adUnitId", str);
        }
        Map<String, String> map2 = this.f35287f;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    public final Ec b() {
        return this.f35288g;
    }

    public String c() {
        return this.f35289h;
    }

    public Map<String, String> d() {
        return this.f35287f;
    }

    public String e() {
        return this.f35283b;
    }

    public String f() {
        return this.f35284c.replaceAll("IronSource_", "");
    }

    public String g() {
        return this.f35284c;
    }

    public C3483f8 h() {
        return this.f35286e;
    }

    public boolean i() {
        return h() != null && h().d();
    }

    public boolean j() {
        return this.f35285d;
    }

    public boolean k() {
        return j() || m();
    }

    public boolean l() {
        return this.f35291j;
    }

    public boolean m() {
        return this.f35290i;
    }

    public boolean n() {
        return this.f35282a;
    }

    public void a(Ec ec2) {
        this.f35288g = ec2;
    }

    public void a(String str) {
        this.f35289h = str;
    }
}
