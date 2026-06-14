package com.mbridge.msdk.setting;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f44453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f44454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f44455h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f44448a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f44449b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44450c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44451d = 30;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44452e = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f44456i = 0;

    public static d a(String str) {
        Exception e10;
        d dVar;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            dVar = new d();
        } catch (Exception e11) {
            e10 = e11;
            dVar = null;
        }
        try {
            dVar.b(jSONObject.optString("h_d", com.mbridge.msdk.foundation.same.net.utils.d.h().f42596f));
            dVar.c(jSONObject.optString("t_d", com.mbridge.msdk.foundation.same.net.utils.d.h().f42602k));
            dVar.c(jSONObject.optInt("t_p", com.mbridge.msdk.foundation.same.net.utils.d.h().f42606o));
            dVar.d(jSONObject.optInt("type", 1));
            dVar.b(jSONObject.optInt("d_t", 30));
            dVar.a(jSONObject.optInt("d_a", 0));
        } catch (Exception e12) {
            e10 = e12;
            e10.printStackTrace();
        }
        return dVar;
    }

    public int b() {
        return this.f44451d;
    }

    public String c() {
        return this.f44453f;
    }

    public String d() {
        return this.f44454g;
    }

    public int e() {
        return this.f44455h;
    }

    public void b(int i10) {
        this.f44451d = i10;
    }

    public void c(String str) {
        this.f44454g = str;
    }

    public void d(int i10) {
        this.f44456i = i10;
    }

    public void b(String str) {
        this.f44453f = str;
    }

    public void c(int i10) {
        this.f44455h = i10;
    }

    public int a() {
        return this.f44450c;
    }

    public void a(int i10) {
        this.f44450c = i10;
    }
}
