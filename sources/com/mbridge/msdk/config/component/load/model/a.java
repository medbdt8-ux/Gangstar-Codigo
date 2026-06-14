package com.mbridge.msdk.config.component.load.model;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f40963a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f40965c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40968f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f40964b = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40966d = 30;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40967e = 0;

    public a(Map<String, Object> map) {
        a(map);
    }

    public void a(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("url");
            if (obj != null) {
                this.f40963a = String.valueOf(obj);
            }
            Object obj2 = map.get("range");
            if (obj2 != null) {
                float f10 = Float.parseFloat(String.valueOf(obj2));
                if (f10 <= 0.0f || f10 > 1.0f) {
                    f10 = 1.0f;
                }
                this.f40964b = f10;
            }
            Object obj3 = map.get("action");
            if (obj3 != null) {
                this.f40965c = String.valueOf(obj3);
            }
            Object obj4 = map.get("timeout");
            if (obj4 != null) {
                int i10 = Integer.parseInt(String.valueOf(obj4));
                if (i10 == 0) {
                    i10 = 30;
                }
                this.f40966d = i10;
            }
            Object obj5 = map.get("retry");
            if (obj5 != null) {
                this.f40967e = Integer.parseInt(String.valueOf(obj5));
            }
            Object obj6 = map.get("max_concurrent");
            if (obj6 != null) {
                this.f40968f = Integer.parseInt(String.valueOf(obj6));
            }
        }
    }

    public float b() {
        return this.f40964b;
    }

    public int c() {
        return this.f40968f;
    }

    public String d() {
        return this.f40963a;
    }

    public int e() {
        return this.f40967e;
    }

    public int f() {
        return this.f40966d * 1000;
    }

    public String a() {
        return this.f40965c;
    }
}
