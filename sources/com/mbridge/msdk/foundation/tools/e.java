package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f42830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f42831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f42832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f42833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f42834h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f42836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f42837k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f42839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f42840n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f42841o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f42842p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f42844r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f42845s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f42846t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f42848v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f42843q = "android";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f42835i = m0.t();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f42847u = m0.q();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f42838l = g.d();

    public e(Context context) {
        int iS = m0.s(context);
        this.f42840n = String.valueOf(iS);
        this.f42841o = m0.a(context, iS);
        this.f42836j = m0.l(context);
        this.f42831e = com.mbridge.msdk.foundation.controller.c.n().c();
        this.f42830d = com.mbridge.msdk.foundation.controller.c.n().b();
        this.f42846t = String.valueOf(v0.g(context));
        this.f42845s = String.valueOf(v0.f(context));
        this.f42844r = String.valueOf(v0.d(context));
        this.f42848v = com.mbridge.msdk.foundation.controller.c.n().k().toString();
        this.f42833g = m0.s();
        this.f42839m = v0.a();
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f42842p = "landscape";
        } else {
            this.f42842p = "portrait";
        }
        this.f42832f = com.mbridge.msdk.foundation.same.a.V;
        this.f42834h = com.mbridge.msdk.foundation.same.a.f42459g;
        this.f42837k = m0.u();
        this.f42829c = g.e();
        this.f42827a = g.a();
        this.f42828b = com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? 1 : 0;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("device", this.f42835i);
                jSONObject.put("system_version", this.f42847u);
                jSONObject.put("network_type", this.f42840n);
                jSONObject.put("network_type_str", this.f42841o);
                jSONObject.put("device_ua", this.f42836j);
                jSONObject.put("has_wx", m0.D(com.mbridge.msdk.foundation.controller.c.n().d()));
                jSONObject.put("integrated_wx", m0.E());
                jSONObject.put("opensdk_ver", m0.B() + "");
                jSONObject.put("wx_api_ver", m0.e(com.mbridge.msdk.foundation.controller.c.n().j()) + "");
                jSONObject.put("brand", this.f42833g);
                jSONObject.put("mnc", m0.r(com.mbridge.msdk.foundation.controller.c.n().d()));
                jSONObject.put("mcc", m0.q(com.mbridge.msdk.foundation.controller.c.n().d()));
                jSONObject.put("adid_limit", this.f42827a);
                jSONObject.put("adid_limit_dev", this.f42828b);
            }
            jSONObject.put("plantform", this.f42843q);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f42838l);
                jSONObject.put("az_aid_info", this.f42829c);
            }
            jSONObject.put("appkey", this.f42831e);
            jSONObject.put("appId", this.f42830d);
            jSONObject.put("screen_width", this.f42846t);
            jSONObject.put("screen_height", this.f42845s);
            jSONObject.put("orientation", this.f42842p);
            jSONObject.put("scale", this.f42844r);
            jSONObject.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, this.f42832f);
            jSONObject.put("c", this.f42834h);
            jSONObject.put("web_env", this.f42848v);
            jSONObject.put(InneractiveMediationDefs.GENDER_FEMALE, this.f42837k);
            jSONObject.put("misk_spt", this.f42839m);
            if (m0.y() != 0) {
                jSONObject.put("tun", m0.y());
            }
            jSONObject.put(com.mbridge.msdk.foundation.same.net.wrapper.e.f42623f, com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c() + "");
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("adid_limit", this.f42827a);
                jSONObject2.put("adid_limit_dev", this.f42828b);
                jSONObject.put("dvi", k0.b(jSONObject2.toString()));
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
                jSONObject.put("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return jSONObject;
    }
}
