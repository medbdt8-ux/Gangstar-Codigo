package com.ironsource;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class V4 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f35879h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f35880i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f35881j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f35882k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f35883l = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f35884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, String> f35887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private L9 f35890g;

    public V4(String str, String str2, Map<String, String> map, Ec ec2) {
        this.f35886c = -1;
        this.f35885b = str;
        this.f35884a = str2;
        this.f35887d = map;
        this.f35888e = 0;
        this.f35889f = false;
        this.f35890g = null;
    }

    public void a(boolean z10) {
        this.f35889f = z10;
    }

    public synchronized void b(int i10) {
        this.f35888e = i10;
    }

    public L9 c() {
        return this.f35890g;
    }

    public boolean d() {
        return this.f35889f;
    }

    public int e() {
        return this.f35888e;
    }

    public String f() {
        return this.f35884a;
    }

    public Map<String, String> g() {
        return this.f35887d;
    }

    public String h() {
        return this.f35885b;
    }

    public Ec i() {
        if (this.f35890g != null) {
            return c().b();
        }
        return null;
    }

    public int j() {
        return this.f35886c;
    }

    public boolean k() {
        Map<String, String> map = this.f35887d;
        if (map == null || !map.containsKey("rewarded")) {
            return false;
        }
        return Boolean.parseBoolean(this.f35887d.get("rewarded"));
    }

    public boolean a(int i10) {
        return this.f35886c == i10;
    }

    public Map<String, String> b() {
        HashMap map = new HashMap();
        map.put("demandSourceId", this.f35885b);
        map.put("demandSourceName", this.f35884a);
        Map<String, String> map2 = this.f35887d;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    public void c(int i10) {
        this.f35886c = i10;
    }

    public void a() {
        Map<String, String> map = this.f35887d;
        if (map != null) {
            map.clear();
        }
        this.f35887d = null;
    }

    public V4(L9 l92) {
        this(l92.e(), l92.g(), l92.a(), l92.b());
        this.f35890g = l92;
    }
}
