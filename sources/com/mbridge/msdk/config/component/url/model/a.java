package com.mbridge.msdk.config.component.url.model;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f41162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f41163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f41164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<Object, Object> f41165d;

    public a(Map<String, Object> map) {
        a(map);
    }

    public void a(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("target_name");
            if (obj != null) {
                a(String.valueOf(obj));
            }
            Object obj2 = map.get("scheme");
            if (obj2 != null) {
                b(String.valueOf(obj2));
            }
            Object obj3 = map.get("extra");
            if (obj3 instanceof Map) {
                b((Map<Object, Object>) obj3);
            }
        }
    }

    public void b(String str) {
        this.f41164c = str;
    }

    public String c() {
        return this.f41163b;
    }

    public String d() {
        return this.f41164c;
    }

    public Map<Object, Object> b() {
        return this.f41165d;
    }

    public void b(Map<Object, Object> map) {
        this.f41165d = map;
    }

    public Context a() {
        return this.f41162a;
    }

    public void a(Context context) {
        this.f41162a = context;
    }

    public void a(String str) {
        this.f41163b = str;
    }
}
