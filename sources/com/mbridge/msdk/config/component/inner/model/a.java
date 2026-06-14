package com.mbridge.msdk.config.component.inner.model;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f40778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f40779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f40780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f40781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f40782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Map<String, Object> f40783f;

    public a(Map<String, Object> map) {
        a(map);
    }

    public void a(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("type");
            if (obj != null) {
                d(String.valueOf(obj));
            }
            Object obj2 = map.get("url");
            if (obj2 != null) {
                b(String.valueOf(obj2));
            }
            Object obj3 = map.get("store_info");
            if (obj3 instanceof Map) {
                Map<String, Object> map2 = (Map) obj3;
                b(map2);
                if (map2 != null && !map2.isEmpty()) {
                    c(String.valueOf(map2.get("target_name")));
                }
            }
            Object obj4 = map.get("action");
            if (obj4 != null) {
                a(String.valueOf(obj4));
            }
        }
    }

    public void b(String str) {
        this.f40780c = str;
    }

    public void c(String str) {
        this.f40781d = str;
    }

    public void d(String str) {
        this.f40779b = str;
    }

    public String e() {
        return this.f40781d;
    }

    public String f() {
        return this.f40779b;
    }

    public Map<String, Object> b() {
        return this.f40783f;
    }

    public String c() {
        return this.f40782e;
    }

    public String d() {
        return this.f40780c;
    }

    public void b(Map<String, Object> map) {
        this.f40783f = map;
    }

    public Context a() {
        return this.f40778a;
    }

    public void a(Context context) {
        this.f40778a = context;
    }

    public void a(String str) {
        this.f40782e = str;
    }
}
