package com.applovin.impl;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f8537b;

    private o4(String str, Map map) {
        this.f8536a = str;
        this.f8537b = map;
    }

    public static o4 a(String str) {
        return a(str, null);
    }

    public String b() {
        return this.f8536a;
    }

    public String toString() {
        return "PendingReward{result='" + this.f8536a + "'params='" + this.f8537b + "'}";
    }

    public static o4 a(String str, Map map) {
        return new o4(str, map);
    }

    public Map a() {
        return this.f8537b;
    }
}
