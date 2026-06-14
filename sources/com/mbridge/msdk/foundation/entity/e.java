package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.ironsource.C3411b4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f42297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f42299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f42302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f42303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f42304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f42305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f42306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f42307k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f42308l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f42309m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f42310n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f42311o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f42312p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f42313q;

    public String a() {
        return this.f42297a;
    }

    public String b() {
        return this.f42299c;
    }

    public int c() {
        return this.f42300d;
    }

    public String d() {
        return this.f42298b;
    }

    public void e(int i10) {
        this.f42309m = i10;
    }

    public void f(int i10) {
        this.f42312p = i10;
    }

    public String g() {
        return this.f42303g;
    }

    public void h(String str) {
        this.f42308l = str;
    }

    public void i(String str) {
        this.f42310n = str;
    }

    public String j() {
        return this.f42306j;
    }

    public void k(String str) {
        this.f42313q = str;
    }

    public String l() {
        return this.f42308l;
    }

    public int m() {
        return this.f42309m;
    }

    public String n() {
        return this.f42310n;
    }

    public String o() {
        return this.f42311o;
    }

    public int p() {
        return this.f42312p;
    }

    public String q() {
        return this.f42313q;
    }

    public String toString() {
        return "ClickTime [campaignId=" + this.f42297a + ", click_duration=" + this.f42298b + ", lastUrl=" + this.f42306j + ", code=" + this.f42301e + ", excepiton=" + this.f42303g + ", header=" + this.f42304h + ", content=" + this.f42302f + ", type=" + this.f42312p + ", click_type=" + this.f42300d + C3411b4.j.f36702e;
    }

    public void a(int i10) {
        this.f42300d = i10;
    }

    public void b(String str) {
        this.f42299c = str;
    }

    public void c(int i10) {
        this.f42305i = i10;
    }

    public void d(int i10) {
        this.f42307k = i10;
    }

    public int e() {
        return this.f42301e;
    }

    public String f() {
        return this.f42302f;
    }

    public void g(String str) {
        this.f42306j = str;
    }

    public String h() {
        return this.f42304h;
    }

    public int i() {
        return this.f42305i;
    }

    public void j(String str) {
        this.f42311o = str;
    }

    public int k() {
        return this.f42307k;
    }

    public void a(String str) {
        this.f42297a = str;
    }

    public void b(int i10) {
        this.f42301e = i10;
    }

    public void c(String str) {
        this.f42298b = str;
    }

    public void d(String str) {
        this.f42302f = str;
    }

    public void e(String str) {
        this.f42303g = str;
    }

    public void f(String str) {
        this.f42304h = str;
    }

    public static JSONObject a(e eVar) {
        if (eVar == null) {
            return null;
        }
        String strJ = eVar.j();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rid", eVar.n());
            jSONObject.put("rid_n", eVar.o());
            jSONObject.put("click_type", eVar.c());
            jSONObject.put("type", eVar.p());
            jSONObject.put("cid", eVar.a());
            jSONObject.put("click_duration", eVar.d());
            jSONObject.put("key", "2000012");
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, eVar.q());
            jSONObject.put("last_url", strJ);
            jSONObject.put("code", eVar.e());
            jSONObject.put("exception", eVar.g());
            jSONObject.put(CampaignEx.JSON_KEY_LANDING_TYPE, eVar.i());
            jSONObject.put(CampaignEx.JSON_KEY_LINK_TYPE, eVar.k());
            jSONObject.put("click_time", eVar.b());
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("network_type", eVar.m());
                jSONObject.put("network_str", eVar.l());
            }
            return jSONObject;
        } catch (Throwable th) {
            q0.b("ClickTime", th.getMessage());
            return null;
        }
    }

    public static ArrayList<JSONObject> a(List<e> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<JSONObject> arrayList = new ArrayList<>();
        for (e eVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rid", eVar.n());
                jSONObject.put("rid_n", eVar.o());
                jSONObject.put("cid", eVar.a());
                jSONObject.put("click_type", eVar.c());
                jSONObject.put("type", eVar.p());
                jSONObject.put("click_duration", eVar.d());
                jSONObject.put("key", "2000013");
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, eVar.q());
                jSONObject.put("last_url", eVar.j());
                jSONObject.put("content", eVar.f());
                jSONObject.put("code", eVar.e());
                jSONObject.put("exception", eVar.g());
                jSONObject.put("header", eVar.h());
                jSONObject.put(CampaignEx.JSON_KEY_LANDING_TYPE, eVar.i());
                jSONObject.put(CampaignEx.JSON_KEY_LINK_TYPE, eVar.k());
                jSONObject.put("click_time", eVar.b());
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", eVar.m());
                    jSONObject.put("network_str", eVar.l());
                }
                String strQ = eVar.q();
                if (!TextUtils.isEmpty(strQ)) {
                    String str = com.mbridge.msdk.foundation.controller.a.f42120r.get(strQ);
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put("u_stid", str);
                }
                arrayList.add(jSONObject);
            } catch (Throwable th) {
                q0.b("ClickTime", th.getMessage());
            }
        }
        return arrayList;
    }
}
