package com.mbridge.msdk.advanced.common;

import android.content.Context;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f40095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f40096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f40097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f40098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f40099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f40100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f40101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f40102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f40103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f40104n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f40105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f40106p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f40107q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f40093c = "android";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f40091a = m0.t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f40092b = m0.q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f40094d = g.d();

    public a(Context context) {
        int iS = m0.s(context);
        this.f40095e = String.valueOf(iS);
        this.f40096f = m0.a(context, iS);
        this.f40097g = m0.l(context);
        this.f40098h = com.mbridge.msdk.foundation.controller.c.n().c();
        this.f40099i = com.mbridge.msdk.foundation.controller.c.n().b();
        this.f40100j = String.valueOf(v0.g(context));
        this.f40101k = String.valueOf(v0.f(context));
        this.f40103m = String.valueOf(v0.d(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f40102l = "landscape";
        } else {
            this.f40102l = "portrait";
        }
        this.f40104n = m0.u();
        this.f40105o = g.e();
        this.f40106p = g.a();
        this.f40107q = com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? 1 : 0;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("device", this.f40091a);
                jSONObject.put("system_version", this.f40092b);
                jSONObject.put("network_type", this.f40095e);
                jSONObject.put("network_type_str", this.f40096f);
                jSONObject.put("device_ua", this.f40097g);
                jSONObject.put("has_wx", m0.D(com.mbridge.msdk.foundation.controller.c.n().d()));
                jSONObject.put("integrated_wx", m0.E());
                jSONObject.put("opensdk_ver", m0.B() + "");
                jSONObject.put("wx_api_ver", m0.e(com.mbridge.msdk.foundation.controller.c.n().j()) + "");
                jSONObject.put("mnc", m0.r(com.mbridge.msdk.foundation.controller.c.n().d()));
                jSONObject.put("mcc", m0.q(com.mbridge.msdk.foundation.controller.c.n().d()));
                jSONObject.put("adid_limit", this.f40106p);
                jSONObject.put("adid_limit_dev", this.f40107q);
            }
            jSONObject.put("plantform", this.f40093c);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f40094d);
                jSONObject.put("az_aid_info", this.f40105o);
            }
            jSONObject.put("appkey", this.f40098h);
            jSONObject.put("appId", this.f40099i);
            jSONObject.put("screen_width", this.f40100j);
            jSONObject.put("screen_height", this.f40101k);
            jSONObject.put("orientation", this.f40102l);
            jSONObject.put("scale", this.f40103m);
            if (m0.y() != 0) {
                jSONObject.put("tun", m0.y());
            }
            jSONObject.put(InneractiveMediationDefs.GENDER_FEMALE, this.f40104n);
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e10) {
            q0.b("BaseDeviceInfo", e10.getMessage());
        }
        return jSONObject;
    }
}
