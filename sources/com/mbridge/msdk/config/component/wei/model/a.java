package com.mbridge.msdk.config.component.wei.model;

import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.config.component.common.file.b;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f41197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f41198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f41199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f41200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f41201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AdSession f41202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f41203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f41204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<Map<String, Object>> f41205i;

    public a(Map<String, Object> map) {
        a(map);
    }

    public void a(String str) {
        this.f41200d = str;
    }

    public void b(String str) {
        this.f41199c = str;
    }

    public String c() {
        return this.f41204h;
    }

    public void d(String str) {
        this.f41197a = str;
    }

    public void e(String str) {
        this.f41201e = str;
    }

    public String f() {
        return this.f41198b;
    }

    public String g() {
        return this.f41197a;
    }

    public String h() {
        return this.f41201e;
    }

    public boolean i() {
        return this.f41203g;
    }

    public AdSession a() {
        return this.f41202f;
    }

    public String b() {
        return this.f41200d;
    }

    public void c(String str) {
        this.f41198b = str;
    }

    public String d() {
        return this.f41199c;
    }

    public List<Map<String, Object>> e() {
        return this.f41205i;
    }

    public void a(List<Map<String, Object>> list) {
        this.f41205i = list;
    }

    public void a(Map<String, Object> map) {
        b bVarA;
        if (map != null) {
            Object obj = map.get("url");
            if (obj != null) {
                String strValueOf = String.valueOf(obj);
                if (strValueOf.contains(".zip") && (bVarA = com.mbridge.msdk.config.component.common.file.a.a(strValueOf, 1, null)) != null && bVarA.e()) {
                    c(com.mbridge.msdk.config.component.common.file.a.a(strValueOf, bVarA.d()));
                }
                d(strValueOf);
            }
            Object obj2 = map.get("html_code");
            if (obj2 != null) {
                b(String.valueOf(obj2));
            }
            Object obj3 = map.get("action");
            if (obj3 != null) {
                a(String.valueOf(obj3));
            }
            Object obj4 = map.get("view_tag");
            if (obj4 != null) {
                e(String.valueOf(obj4));
            }
            Object obj5 = map.get("js_interaction");
            if (obj5 instanceof List) {
                a((List<Map<String, Object>>) obj5);
            }
        }
    }
}
