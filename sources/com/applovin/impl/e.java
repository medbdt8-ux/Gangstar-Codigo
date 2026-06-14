package com.applovin.impl;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f7230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7231d;

    public e(String str, String str2) {
        this(str, str2, null, false);
    }

    public String a() {
        return this.f7229b;
    }

    public Map b() {
        return this.f7230c;
    }

    public String c() {
        return this.f7228a;
    }

    public boolean d() {
        return this.f7231d;
    }

    public String toString() {
        return "AdEventPostback{url='" + this.f7228a + "', backupUrl='" + this.f7229b + "', headers='" + this.f7230c + "', shouldFireInWebView='" + this.f7231d + "'}";
    }

    public e(String str, String str2, Map map, boolean z10) {
        this.f7228a = str;
        this.f7229b = str2;
        this.f7230c = map;
        this.f7231d = z10;
    }
}
