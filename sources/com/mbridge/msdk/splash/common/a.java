package com.mbridge.msdk.splash.common;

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

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f44514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f44515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f44516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f44517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f44518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f44519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f44520k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f44521l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f44522m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f44523n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f44524o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f44525p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f44526q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f44512c = "android";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f44510a = m0.t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f44511b = m0.q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f44513d = g.d();

    public a(Context context) {
        int iS = m0.s(context);
        this.f44514e = String.valueOf(iS);
        this.f44515f = m0.a(context, iS);
        this.f44516g = m0.l(context);
        this.f44517h = com.mbridge.msdk.foundation.controller.c.n().c();
        this.f44518i = com.mbridge.msdk.foundation.controller.c.n().b();
        this.f44519j = String.valueOf(v0.g(context));
        this.f44520k = String.valueOf(v0.f(context));
        this.f44522m = String.valueOf(v0.d(context));
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f44521l = "landscape";
        } else {
            this.f44521l = "portrait";
        }
        this.f44523n = m0.u();
        this.f44524o = g.e();
        this.f44525p = g.a();
        this.f44526q = com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? 1 : 0;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("device", this.f44510a);
                jSONObject.put("system_version", this.f44511b);
                jSONObject.put("network_type", this.f44514e);
                jSONObject.put("network_type_str", this.f44515f);
                jSONObject.put("device_ua", this.f44516g);
                jSONObject.put("has_wx", m0.D(com.mbridge.msdk.foundation.controller.c.n().d()));
                jSONObject.put("integrated_wx", m0.E());
                jSONObject.put("mnc", m0.r(com.mbridge.msdk.foundation.controller.c.n().d()));
                jSONObject.put("mcc", m0.q(com.mbridge.msdk.foundation.controller.c.n().d()));
                jSONObject.put("adid_limit", this.f44525p);
                jSONObject.put("adid_limit_dev", this.f44526q);
            }
            jSONObject.put("plantform", this.f44512c);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f44513d);
                jSONObject.put("az_aid_info", this.f44524o);
            }
            jSONObject.put("appkey", this.f44517h);
            jSONObject.put("appId", this.f44518i);
            jSONObject.put("screen_width", this.f44519j);
            jSONObject.put("screen_height", this.f44520k);
            jSONObject.put("orientation", this.f44521l);
            jSONObject.put("scale", this.f44522m);
            if (m0.y() != 0) {
                jSONObject.put("tun", m0.y());
            }
            jSONObject.put(InneractiveMediationDefs.GENDER_FEMALE, this.f44523n);
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e10) {
            q0.b("BaseDeviceInfo", e10.getMessage());
        }
        return jSONObject;
    }
}
