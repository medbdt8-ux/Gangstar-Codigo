package com.mbridge.msdk.setting;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f44351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f44352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f44353g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f44347a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f44348b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44349c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44350d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f44354h = 0;

    public static a a(String str) {
        Exception e10;
        a aVar;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            aVar = new a();
        } catch (Exception e11) {
            e10 = e11;
            aVar = null;
        }
        try {
            aVar.b(jSONObject.optString("http_domain", com.mbridge.msdk.foundation.same.net.utils.d.h().f42599h));
            aVar.c(jSONObject.optString("tcp_domain", com.mbridge.msdk.foundation.same.net.utils.d.h().f42603l));
            aVar.e(jSONObject.optInt("tcp_port", com.mbridge.msdk.foundation.same.net.utils.d.h().f42607p));
            aVar.f(jSONObject.optInt("type", 0));
            aVar.a(jSONObject.optInt("batch_size", 1));
            aVar.c(jSONObject.optInt("duration", 0));
            aVar.b(jSONObject.optInt("disable", 0));
            aVar.d(jSONObject.optInt("e_t_l", 0));
        } catch (Exception e12) {
            e10 = e12;
            e10.printStackTrace();
        }
        return aVar;
    }

    public int b() {
        return this.f44348b;
    }

    public int c() {
        return this.f44349c;
    }

    public int d() {
        return this.f44350d;
    }

    public String e() {
        return this.f44351e;
    }

    public String f() {
        return this.f44352f;
    }

    public int g() {
        return this.f44353g;
    }

    public int h() {
        return this.f44354h;
    }

    public void b(int i10) {
        this.f44348b = i10;
    }

    public void c(int i10) {
        this.f44349c = i10;
    }

    public void d(int i10) {
        this.f44350d = i10;
    }

    public void e(int i10) {
        this.f44353g = i10;
    }

    public void f(int i10) {
        this.f44354h = i10;
    }

    public void b(String str) {
        this.f44351e = str;
    }

    public void c(String str) {
        this.f44352f = str;
    }

    public int a() {
        return this.f44347a;
    }

    public void a(int i10) {
        if (i10 < 1) {
            i10 = 1;
        }
        this.f44347a = i10;
    }
}
