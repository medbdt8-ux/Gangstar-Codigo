package com.mbridge.msdk.foundation.same.net.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.tracker.network.toolbox.i;
import com.mbridge.msdk.tracker.p;
import com.mbridge.msdk.tracker.u;
import com.mbridge.msdk.tracker.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    public String A;
    private String B;
    public String C;
    public String D;
    private String E;
    public String F;
    private String G;
    public String H;
    private String I;
    public String J;
    public String K;
    private String L;
    public String M;
    private String N;
    public String O;
    private String P;
    public String Q;
    public String R;
    private String S;
    public String T;
    public String U;
    private String V;
    public String W;
    public String X;
    private String Y;
    public String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42586a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private String f42587a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f42588b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f42589b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42590c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private String f42591c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f42592d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f42593d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f42594e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f42595e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f42596f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f42597f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f42598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f42599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f42600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f42601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f42602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f42603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f42604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f42605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f42606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f42607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f42608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f42609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f42610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f42611t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<String> f42612u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f42613v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f42614w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ArrayList<String> f42615x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f42616y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f42617z;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f42618a = new d();
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("(https|http)://[-A-Za-z0-9{}+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]").matcher(str.trim()).matches();
    }

    private void b() {
        this.M = this.f42596f + this.L;
    }

    private void c() {
        this.A = this.f42616y + this.f42617z;
        this.H = this.f42616y + this.G;
        i.b().f(this.f42616y);
    }

    public static d h() {
        return b.f42618a;
    }

    public void d(int i10) {
        this.f42597f0 = i10;
    }

    public void e() {
        this.Q = this.f42600i + this.P;
        this.C = this.f42600i + this.B;
        this.T = this.f42600i + this.S;
        this.J = this.f42600i + this.I;
        this.W = this.f42600i + this.V;
    }

    public void f() {
        this.R = this.f42604m + this.P;
        this.D = this.f42604m + this.B;
        this.U = this.f42604m + this.S;
        this.K = this.f42604m + this.I;
        this.X = this.f42604m + this.V;
    }

    public boolean g() {
        try {
            if (this.f42610s) {
                ArrayList<String> arrayList = this.f42615x;
                if (arrayList != null && this.f42614w <= arrayList.size() - 1) {
                    if (!a(this.f42615x.get(this.f42614w))) {
                        this.f42604m = this.f42615x.get(this.f42614w);
                        f();
                    }
                    return true;
                }
            } else {
                ArrayList<String> arrayList2 = this.f42612u;
                if (arrayList2 != null && this.f42613v <= arrayList2.size() - 1) {
                    this.f42600i = this.f42612u.get(this.f42613v);
                    e();
                    return true;
                }
            }
            if (this.f42609r) {
                this.f42613v = 0;
                this.f42614w = 0;
            }
            return false;
        } catch (Throwable th) {
            q0.a("RequestUrlUtil", th.getMessage());
            return false;
        }
    }

    public int i() {
        return this.f42597f0;
    }

    public void j() {
        HashMap<String, String> mapC;
        g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        if (gVarD != null) {
            com.mbridge.msdk.setting.a aVarJ = gVarD.j();
            if (aVarJ != null) {
                this.f42603l = aVarJ.f();
                this.f42607p = aVarJ.g();
                this.f42599h = aVarJ.e();
                a();
            }
            com.mbridge.msdk.setting.d dVarY = gVarD.y();
            if (dVarY != null) {
                this.f42602k = dVarY.d();
                this.f42606o = dVarY.e();
                this.f42596f = dVarY.c();
                b();
                a(gVarD);
            }
            this.f42610s = gVarD.o0() == 2;
            this.f42611t = gVarD.o0();
            a(!gVarD.b(2));
            if (gVarD.C() != null && gVarD.C().size() > 0 && (mapC = gVarD.C()) != null && mapC.size() > 0) {
                if (mapC.containsKey("v") && !TextUtils.isEmpty(mapC.get("v")) && a(mapC.get("v"))) {
                    this.f42594e = mapC.get("v");
                    d();
                }
                if (mapC.containsKey(CampaignEx.JSON_KEY_HB) && !TextUtils.isEmpty(mapC.get(CampaignEx.JSON_KEY_HB)) && a(mapC.get(CampaignEx.JSON_KEY_HB))) {
                    this.f42616y = mapC.get(CampaignEx.JSON_KEY_HB);
                    c();
                }
                if (mapC.containsKey("lg") && !TextUtils.isEmpty(mapC.get("lg"))) {
                    String str = mapC.get("lg");
                    if (a(str)) {
                        this.f42592d = str;
                    } else {
                        this.f42601j = str;
                    }
                }
                if (mapC.containsKey("lgt") && !TextUtils.isEmpty(mapC.get("lgt"))) {
                    String str2 = mapC.get("lgt");
                    if (a(str2)) {
                        String strB = b(str2);
                        if (!TextUtils.isEmpty(strB)) {
                            this.f42601j = strB;
                        }
                    } else {
                        this.f42601j = str2;
                    }
                }
            }
            String strU = gVarD.u();
            if (!TextUtils.isEmpty(strU)) {
                this.f42600i = strU;
                e();
                this.f42612u.add(0, strU);
            }
            String strV = gVarD.v();
            if (TextUtils.isEmpty(strV)) {
                return;
            }
            this.f42604m = strV;
            f();
            this.f42615x.add(0, strV);
        }
    }

    private d() {
        this.f42586a = "RequestUrlUtil";
        this.f42588b = DomainNameUtils.getInstance().DEFAULT_HOST_APPLETS;
        this.f42590c = DomainNameUtils.getInstance().DEFAULT_CDN_SPARE_SETTING_URL;
        this.f42592d = DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS;
        this.f42594e = DomainNameUtils.getInstance().DEFAULT_HOST_API;
        this.f42596f = DomainNameUtils.getInstance().DEFAULT_HOST_MONITOR_DEFAULT;
        this.f42598g = DomainNameUtils.getInstance().DEFAULT_HOST_PRIVACY;
        this.f42599h = DomainNameUtils.getInstance().DEFAULT_HOST_REVENUE_DEFAULT;
        this.f42600i = DomainNameUtils.getInstance().DEFAULT_HOST_SETTING;
        this.f42601j = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_ANALYTICS;
        this.f42602k = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_MONITOR;
        this.f42603l = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_REVENUE;
        this.f42604m = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_SETTING;
        this.f42605n = 9377;
        this.f42606o = 9377;
        this.f42607p = 9988;
        this.f42608q = 9377;
        this.f42609r = false;
        this.f42610s = false;
        this.f42611t = 1;
        this.f42612u = DomainNameUtils.getInstance().SPARE_SETTING_HOST;
        this.f42613v = 0;
        this.f42614w = 0;
        this.f42615x = DomainNameUtils.getInstance().SPARE_TCP_SETTING_HOST;
        this.f42616y = DomainNameUtils.getInstance().DEFAULT_HB_HOST;
        this.f42617z = "/bid";
        this.A = this.f42616y + this.f42617z;
        this.B = "/sdk/customid";
        this.C = this.f42600i + this.B;
        this.D = this.f42604m + this.B;
        this.E = "/image";
        this.F = this.f42594e + this.E;
        this.G = "/load";
        this.H = this.f42616y + this.G;
        this.I = "/mapping";
        this.J = this.f42600i + this.I;
        this.K = this.f42604m + this.I;
        this.L = "";
        this.M = this.f42599h + this.L;
        this.N = "/batchPaidEvent";
        this.O = this.f42599h + this.N;
        this.P = "/setting";
        this.Q = this.f42600i + this.P;
        this.R = this.f42604m + this.P;
        this.S = "/rewardsetting";
        this.T = this.f42600i + this.S;
        this.U = this.f42604m + this.S;
        this.V = "/appwall/setting";
        this.W = this.f42600i + this.V;
        this.X = this.f42604m + this.V;
        this.Y = "/openapi/ad/v3";
        this.Z = this.f42594e + this.Y;
        this.f42587a0 = "/openapi/ad/v4";
        this.f42589b0 = this.f42594e + this.f42587a0;
        this.f42591c0 = "/openapi/ad/v5";
        this.f42593d0 = this.f42594e + this.f42591c0;
        this.f42595e0 = true;
        this.f42597f0 = 0;
    }

    private String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Uri.parse(str).getHost();
        } catch (Throwable th) {
            q0.b("RequestUrlUtil", th.getMessage());
            return "";
        }
    }

    private void d() {
        this.Z = this.f42594e + this.Y;
        this.f42589b0 = this.f42594e + this.f42587a0;
        this.f42593d0 = this.f42594e + this.f42591c0;
        this.F = this.f42594e + this.E;
    }

    public void c(int i10) {
        this.f42608q = i10;
    }

    public String a(String str, int i10) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("_");
                if (strArrSplit.length > 1) {
                    return a(true, strArrSplit[1]);
                }
                return a(true, "");
            }
        } catch (Exception e10) {
            q0.b("RequestUrlUtil", e10.getMessage());
        }
        return i10 % 2 == 0 ? this.f42593d0 : this.Z;
    }

    public void b(int i10) {
        this.f42605n = i10;
    }

    public String a(boolean z10, String str) {
        if (z10) {
            if (this.H.contains(JsonUtils.EMPTY_JSON) && !TextUtils.isEmpty(str)) {
                return this.H.replace(JsonUtils.EMPTY_JSON, str + "-");
            }
            return this.H.replace(JsonUtils.EMPTY_JSON, "");
        }
        return this.A.replace(JsonUtils.EMPTY_JSON, "");
    }

    public void a(boolean z10) {
        this.f42595e0 = z10;
    }

    private void a() {
        this.O = this.f42599h + this.N;
    }

    private void a(g gVar) {
        com.mbridge.msdk.setting.d dVarY;
        if (gVar == null || (dVarY = gVar.y()) == null || dVarY.a() == 1) {
            return;
        }
        int iB = s0.a().b("monitor", "type", s0.a().b("t_r_t", 1));
        if (iB != 0 && iB != 1) {
            iB = 0;
        }
        u.a().a(com.mbridge.msdk.foundation.controller.c.n().d(), new x.b().a(new com.mbridge.msdk.foundation.same.report.d()).a(new n()).a(iB, a(iB)).a(s0.a().b("t_m_e_t", 604800000)).b(s0.a().b("t_m_e_s", 50)).d(s0.a().b("t_m_r_c", 50)).c(s0.a().b("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS)).e(s0.a().b("t_m_r_t_s", 1)).a(), dVarY.b() * 1000, com.mbridge.msdk.foundation.same.report.c.b());
    }

    private p a(int i10) {
        if (i10 == 1) {
            return new p(new m((byte) 2), h().f42602k, h().f42606o);
        }
        return new p(new com.mbridge.msdk.tracker.network.toolbox.h(), h().M, 0);
    }
}
