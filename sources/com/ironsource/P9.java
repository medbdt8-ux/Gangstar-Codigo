package com.ironsource;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3411b4;
import com.ironsource.C3671q8;
import com.ironsource.N8;
import com.ironsource.O;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class P9 implements Zd, InterfaceC3751v4, InterfaceC3734u4, InterfaceC3700s4, InterfaceC3717t4, V9, Kc {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f35566m = "IronSourceAdsPublisherAgent";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static P9 f35567n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.ironsource.sdk.controller.e f35568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f35570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private W4 f35571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C3588lc f35572e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C3462e4 f35574g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35573f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FeaturesManager f35575h = FeaturesManager.getInstance();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private N8.a f35576i = Ib.O().j();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O.a f35577j = Ib.O().E();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private O f35578k = Ib.U().G();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC3637o8 f35579l = Ib.U().t();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f35580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f35581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ V4 f35582c;

        a(String str, String str2, V4 v42) {
            this.f35580a = str;
            this.f35581b = str2;
            this.f35582c = v42;
        }

        @Override // java.lang.Runnable
        public void run() {
            P9 p92 = P9.this;
            p92.f35568a.a(this.f35580a, this.f35581b, this.f35582c, (InterfaceC3751v4) p92);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f35584a;

        b(JSONObject jSONObject) {
            this.f35584a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            P9 p92 = P9.this;
            p92.f35568a.a(this.f35584a, (InterfaceC3751v4) p92);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f35586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f35587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ V4 f35588c;

        c(String str, String str2, V4 v42) {
            this.f35586a = str;
            this.f35587b = str2;
            this.f35588c = v42;
        }

        @Override // java.lang.Runnable
        public void run() {
            P9 p92 = P9.this;
            p92.f35568a.a(this.f35586a, this.f35587b, this.f35588c, (InterfaceC3734u4) p92);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f35590a;

        d(String str) {
            this.f35590a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            P9 p92 = P9.this;
            p92.f35568a.a(this.f35590a, p92);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f35592a;

        e(JSONObject jSONObject) {
            this.f35592a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            P9 p92 = P9.this;
            p92.f35568a.a(this.f35592a, (InterfaceC3734u4) p92);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ L9 f35594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f35595b;

        f(L9 l92, Map map) {
            this.f35594a = l92;
            this.f35595b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3671q8.e eVar = this.f35594a.i() ? C3671q8.e.Banner : C3671q8.e.Interstitial;
            V4 v4A = P9.this.f35571d.a(eVar, this.f35594a);
            C3704s8 c3704s8 = new C3704s8();
            c3704s8.a(D5.f34591x, Boolean.valueOf(this.f35594a.j())).a(D5.G, Boolean.valueOf(this.f35594a.m())).a(D5.f34589v, this.f35594a.g()).a(D5.f34590w, W9.a(this.f35594a)).a(D5.I, Long.valueOf(L.f35233a.b(this.f35594a.e())));
            C3789x8.a(Xd.f36088h, c3704s8.a());
            if (eVar == C3671q8.e.Banner) {
                P9 p92 = P9.this;
                p92.f35568a.a(p92.f35569b, p92.f35570c, v4A, (InterfaceC3717t4) p92);
                P9 p93 = P9.this;
                p93.f35568a.a(v4A, this.f35595b, (InterfaceC3717t4) p93);
                return;
            }
            P9 p94 = P9.this;
            p94.f35568a.a(p94.f35569b, p94.f35570c, v4A, (InterfaceC3734u4) p94);
            P9 p95 = P9.this;
            p95.f35568a.b(v4A, this.f35595b, p95);
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ V4 f35597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f35598b;

        g(V4 v42, Map map) {
            this.f35597a = v42;
            this.f35598b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            P9 p92 = P9.this;
            p92.f35568a.a(this.f35597a, this.f35598b, (InterfaceC3734u4) p92);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ L9 f35600a;

        h(L9 l92) {
            this.f35600a = l92;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3671q8.e eVar = this.f35600a.i() ? C3671q8.e.Banner : C3671q8.e.Interstitial;
            V4 v4A = P9.this.f35571d.a(eVar, this.f35600a);
            C3704s8 c3704s8 = new C3704s8();
            c3704s8.a(D5.f34591x, Boolean.valueOf(this.f35600a.j())).a(D5.f34589v, this.f35600a.g()).a(D5.f34590w, W9.a(this.f35600a)).a("isMultipleAdObjects", Boolean.valueOf(this.f35600a.l()));
            C3789x8.a(Xd.f36093m, c3704s8.a());
            if (eVar == C3671q8.e.Banner) {
                P9.this.f35568a.a(v4A);
            } else {
                v4A.a(false);
                P9.this.f35568a.b(v4A);
            }
        }
    }

    private P9(Context context, int i10) {
        c(context);
    }

    @Override // com.ironsource.InterfaceC3734u4
    public void onInterstitialAdRewarded(String str, int i10) {
        V4 v4D = d(C3671q8.e.Interstitial, str);
        Hc hcB = b(v4D);
        if (v4D == null || hcB == null) {
            return;
        }
        hcB.onInterstitialAdRewarded(str, i10);
    }

    @Override // com.ironsource.Zd, com.ironsource.V9
    public void onPause(Activity activity) {
        if (this.f35573f) {
            return;
        }
        b(activity);
    }

    @Override // com.ironsource.Zd, com.ironsource.V9
    public void onResume(Activity activity) {
        if (this.f35573f) {
            return;
        }
        c(activity);
    }

    public static V9 a(Context context, String str, String str2) {
        return a(str, str2, context);
    }

    public static synchronized P9 b(Context context) throws Exception {
        return a(context, 0);
    }

    private void c(Context context) {
        try {
            SDKUtils.getNetworkConfiguration();
            C3451da.a(context);
            IronSourceStorageUtils.initializeCacheDirectory(context, new C3574kf(SDKUtils.getNetworkConfiguration().optJSONObject(C3411b4.a.f36534k)));
            C3451da.e().d(SDKUtils.getSDKVersion());
            this.f35571d = new W4();
            C3462e4 c3462e4 = new C3462e4();
            this.f35574g = c3462e4;
            if (context instanceof Activity) {
                c3462e4.a((Activity) context);
            }
            int debugMode = this.f35575h.getDebugMode();
            this.f35572e = new C3588lc();
            this.f35568a = new com.ironsource.sdk.controller.e(context, this.f35574g, this.f35571d, S7.f35745a, debugMode, this.f35575h.getDataManagerConfig(), this.f35569b, this.f35570c, this.f35572e);
            Logger.enableLogging(debugMode);
            Logger.i(f35566m, "C'tor");
            a(context);
            this.f35572e.d();
            this.f35572e.e();
            this.f35572e.a(context);
            this.f35572e.b();
            this.f35572e.a();
            this.f35572e.b(context);
            this.f35572e.c();
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.InterfaceC3734u4
    public void d(String str, String str2) {
        V4 v4D = d(C3671q8.e.Interstitial, str);
        if (v4D != null) {
            L9 l9C = v4D.c();
            this.f35577j.a(EnumC3593m0.SHOW_FAIL, l9C.e());
            if (c(l9C)) {
                this.f35576i.a(new Te(this.f35578k.a(l9C.e())));
            }
            Hc hcB = b(v4D);
            if (hcB != null) {
                hcB.onInterstitialShowFailed(str2);
            }
        }
    }

    public static synchronized V9 a(String str, String str2, Context context) {
        try {
            if (f35567n == null) {
                C3789x8.a(Xd.f36081a);
                f35567n = new P9(str, str2, context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f35567n;
    }

    private Hc b(V4 v42) {
        if (v42 == null) {
            return null;
        }
        return (Hc) v42.i();
    }

    @Override // com.ironsource.Zd
    public void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("demandSourceName");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        this.f35568a.a(new d(strOptString));
    }

    public static synchronized P9 a(Context context, int i10) throws Exception {
        try {
            Logger.i(f35566m, "getInstance()");
            if (f35567n == null) {
                f35567n = new P9(context, i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f35567n;
    }

    @Override // com.ironsource.InterfaceC3700s4
    public void b(C3671q8.e eVar, String str) {
        Hc hcB;
        V4 v4D = d(eVar, str);
        if (v4D != null) {
            if (eVar == C3671q8.e.RewardedVideo) {
                Mc mcC = c(v4D);
                if (mcC != null) {
                    mcC.d();
                    return;
                }
                return;
            }
            if (eVar != C3671q8.e.Interstitial || (hcB = b(v4D)) == null) {
                return;
            }
            hcB.onInterstitialClose();
        }
    }

    P9(String str, String str2, Context context) {
        this.f35569b = str;
        this.f35570c = str2;
        c(context);
    }

    @Override // com.ironsource.V9
    public com.ironsource.sdk.controller.e a() {
        return this.f35568a;
    }

    private Fc a(V4 v42) {
        if (v42 == null) {
            return null;
        }
        return (Fc) v42.i();
    }

    private V4 d(C3671q8.e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f35571d.a(eVar, str);
    }

    @Override // com.ironsource.Zd
    public void a(String str, String str2, String str3, Map<String, String> map, Mc mc2) {
        this.f35569b = str;
        this.f35570c = str2;
        this.f35568a.a(new a(str, str2, this.f35571d.a(C3671q8.e.RewardedVideo, str3, map, mc2)));
    }

    @Override // com.ironsource.InterfaceC3751v4
    public void b(String str, String str2) {
        Mc mcC;
        V4 v4D = d(C3671q8.e.RewardedVideo, str);
        if (v4D == null || (mcC = c(v4D)) == null) {
            return;
        }
        mcC.a(str2);
    }

    @Override // com.ironsource.Zd
    public void a(JSONObject jSONObject) {
        this.f35568a.a(new b(jSONObject));
    }

    @Override // com.ironsource.InterfaceC3734u4
    public void b(String str) {
        V4 v4D = d(C3671q8.e.Interstitial, str);
        if (v4D != null) {
            L9 l9C = v4D.c();
            this.f35577j.a(EnumC3593m0.SHOW_SUCCESS, l9C.e());
            if (c(l9C)) {
                this.f35576i.a(new Ue(this.f35578k.a(l9C.e())));
            }
            Hc hcB = b(v4D);
            if (hcB != null) {
                hcB.onInterstitialShowSuccess();
            }
        }
    }

    @Override // com.ironsource.Zd
    public void a(String str, String str2, String str3, Map<String, String> map, Hc hc2) {
        this.f35569b = str;
        this.f35570c = str2;
        this.f35568a.a(new c(str, str2, this.f35571d.a(C3671q8.e.Interstitial, str3, map, hc2)));
    }

    @Override // com.ironsource.Zd
    public boolean a(String str) {
        return this.f35568a.a(str);
    }

    @Override // com.ironsource.Zd, com.ironsource.V9
    public void a(Activity activity) {
        try {
            Logger.i(f35566m, "release()");
            Z4.g();
            this.f35574g.b();
            this.f35568a.a((Context) activity);
            this.f35568a.a();
            this.f35568a = null;
        } catch (Exception e10) {
            C3633o4.d().a(e10);
        }
        f35567n = null;
    }

    @Override // com.ironsource.X9
    public void b(Activity activity, L9 l92, Map<String, String> map) {
        if (Ib.U().g().c()) {
            this.f35574g.a(activity);
        }
        a(l92, map);
    }

    private Mc c(V4 v42) {
        if (v42 == null) {
            return null;
        }
        return (Mc) v42.i();
    }

    @Override // com.ironsource.Zd
    public void c(JSONObject jSONObject) {
        this.f35568a.a(new e(jSONObject));
    }

    private void b(L9 l92, Map<String, String> map) {
        Logger.d(f35566m, "loadOnNewInstance " + l92.e());
        this.f35568a.a(new f(l92, map));
    }

    @Override // com.ironsource.InterfaceC3751v4
    public void c(String str) {
        Mc mcC;
        V4 v4D = d(C3671q8.e.RewardedVideo, str);
        if (v4D == null || (mcC = c(v4D)) == null) {
            return;
        }
        mcC.c();
    }

    @Override // com.ironsource.InterfaceC3700s4
    public void a(C3671q8.e eVar, String str, Y0 y02) {
        Fc fcA;
        V4 v4D = d(eVar, str);
        if (v4D != null) {
            v4D.b(2);
            if (eVar == C3671q8.e.RewardedVideo) {
                Mc mcC = c(v4D);
                if (mcC != null) {
                    mcC.a(y02);
                    return;
                }
                return;
            }
            if (eVar == C3671q8.e.Interstitial) {
                Hc hcB = b(v4D);
                if (hcB != null) {
                    hcB.onInterstitialInitSuccess();
                    return;
                }
                return;
            }
            if (eVar != C3671q8.e.Banner || (fcA = a(v4D)) == null) {
                return;
            }
            fcA.onBannerInitSuccess();
        }
    }

    @Override // com.ironsource.X9
    public void b(L9 l92) {
        Logger.d(f35566m, "destroyInstance " + l92.e());
        if (c(l92)) {
            this.f35577j.a(EnumC3593m0.DESTROYED, l92.e());
            this.f35576i.a(new Qe(this.f35578k.a(l92.e())));
        }
        this.f35568a.a(new h(l92));
    }

    @Override // com.ironsource.InterfaceC3700s4
    public void c(C3671q8.e eVar, String str) {
        Mc mcC;
        V4 v4D = d(eVar, str);
        if (v4D != null) {
            if (eVar == C3671q8.e.Interstitial) {
                Hc hcB = b(v4D);
                if (hcB != null) {
                    hcB.onInterstitialOpen();
                    return;
                }
                return;
            }
            if (eVar != C3671q8.e.RewardedVideo || (mcC = c(v4D)) == null) {
                return;
            }
            mcC.b();
        }
    }

    @Override // com.ironsource.Kc
    public void b(Activity activity) {
        try {
            this.f35568a.e();
            this.f35568a.a((Context) activity);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.InterfaceC3717t4
    public void c(String str, String str2) {
        Fc fcA;
        V4 v4D = d(C3671q8.e.Banner, str);
        if (v4D == null || (fcA = a(v4D)) == null) {
            return;
        }
        fcA.onBannerLoadFail(str2);
    }

    @Override // com.ironsource.InterfaceC3700s4
    public void a(C3671q8.e eVar, String str, String str2) {
        Fc fcA;
        V4 v4D = d(eVar, str);
        C3704s8 c3704s8A = new C3704s8().a(D5.f34589v, str).a(D5.f34590w, eVar).a(D5.A, str2);
        if (v4D != null) {
            L l10 = L.f35233a;
            c3704s8A.a(D5.I, Long.valueOf(l10.b(v4D.h())));
            c3704s8A.a(D5.f34591x, Boolean.valueOf(C3806y8.a(v4D)));
            l10.a(v4D.h());
            v4D.b(3);
            if (eVar == C3671q8.e.RewardedVideo) {
                Mc mcC = c(v4D);
                if (mcC != null) {
                    mcC.b(str2);
                }
            } else if (eVar == C3671q8.e.Interstitial) {
                Hc hcB = b(v4D);
                if (hcB != null) {
                    hcB.onInterstitialInitFailed(str2);
                }
            } else if (eVar == C3671q8.e.Banner && (fcA = a(v4D)) != null) {
                fcA.onBannerLoadFail(str2);
            }
        }
        C3789x8.a(Xd.f36089i, c3704s8A.a());
    }

    private void c(L9 l92, Map<String, String> map) {
        try {
            map = a(map);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            C3704s8 c3704s8A = new C3704s8().a(D5.A, e10.getMessage()).a(D5.f34591x, Boolean.valueOf(l92.j())).a(D5.G, Boolean.valueOf(l92.m())).a(D5.f34589v, l92.g()).a(D5.f34590w, W9.a(l92)).a(D5.I, Long.valueOf(L.f35233a.b(l92.e())));
            L.f35233a.a(l92.e());
            C3789x8.a(Xd.f36091k, c3704s8A.a());
            IronLog.INTERNAL.error(e10.toString());
            Logger.d(f35566m, "loadInAppBiddingAd failed decoding  ADM " + e10.getMessage());
        }
        b(l92, map);
    }

    @Override // com.ironsource.Kc
    public void c(Activity activity) {
        this.f35574g.a(activity);
        this.f35568a.g();
        this.f35568a.b(activity);
    }

    @Override // com.ironsource.InterfaceC3751v4
    public void a(String str, int i10) {
        Mc mcC;
        V4 v4D = d(C3671q8.e.RewardedVideo, str);
        if (v4D == null || (mcC = c(v4D)) == null) {
            return;
        }
        mcC.a(i10);
    }

    public boolean c(L9 l92) {
        return l92.l() && !l92.i() && a(l92);
    }

    @Override // com.ironsource.InterfaceC3700s4
    public void a(C3671q8.e eVar, String str) {
        Fc fcA;
        V4 v4D = d(eVar, str);
        if (v4D != null) {
            if (eVar == C3671q8.e.RewardedVideo) {
                Mc mcC = c(v4D);
                if (mcC != null) {
                    mcC.a();
                    return;
                }
                return;
            }
            if (eVar == C3671q8.e.Interstitial) {
                Hc hcB = b(v4D);
                if (hcB != null) {
                    hcB.onInterstitialClick();
                    return;
                }
                return;
            }
            if (eVar != C3671q8.e.Banner || (fcA = a(v4D)) == null) {
                return;
            }
            fcA.onBannerClick();
        }
    }

    @Override // com.ironsource.InterfaceC3700s4
    public void a(C3671q8.e eVar, String str, String str2, JSONObject jSONObject) {
        Fc fcA;
        V4 v4D = d(eVar, str);
        if (v4D == null || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            Logger.i(f35566m, "Received Event Notification: " + str2 + " for demand source: " + v4D.f());
            if (eVar == C3671q8.e.Interstitial) {
                Hc hcB = b(v4D);
                if (hcB != null) {
                    jSONObject.put("demandSourceName", str);
                    hcB.onInterstitialEventNotificationReceived(str2, jSONObject);
                }
            } else if (eVar == C3671q8.e.RewardedVideo) {
                Mc mcC = c(v4D);
                if (mcC != null) {
                    jSONObject.put("demandSourceName", str);
                    mcC.a(str2, jSONObject);
                }
            } else if (eVar == C3671q8.e.Banner && (fcA = a(v4D)) != null) {
                jSONObject.put("demandSourceName", str);
                if (str2.equalsIgnoreCase("impressions")) {
                    fcA.onBannerShowSuccess();
                }
            }
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.InterfaceC3734u4
    public void a(String str, JSONObject jSONObject) {
        C3671q8.e eVar = C3671q8.e.Interstitial;
        V4 v4D = d(eVar, str);
        C3704s8 c3704s8A = new C3704s8().a(D5.f34589v, str);
        if (v4D != null) {
            L9 l9C = v4D.c();
            this.f35577j.a(jSONObject, EnumC3593m0.LOAD_SUCCESS, l9C.e());
            if (c(l9C)) {
                this.f35576i.a(new Se(this.f35578k.a(l9C.e())));
            }
            C3704s8 c3704s8A2 = c3704s8A.a(D5.f34590w, C3806y8.a(v4D, eVar)).a(D5.f34591x, Boolean.valueOf(C3806y8.a(v4D)));
            L l10 = L.f35233a;
            c3704s8A2.a(D5.I, Long.valueOf(l10.b(v4D.h())));
            l10.a(v4D.h());
            Hc hcB = b(v4D);
            if (hcB != null) {
                hcB.onInterstitialLoadSuccess(v4D.c());
            }
        }
        C3789x8.a(Xd.f36092l, c3704s8A.a());
    }

    @Override // com.ironsource.InterfaceC3734u4
    public void a(String str, String str2) {
        Object obj;
        C3671q8.e eVar = C3671q8.e.Interstitial;
        V4 v4D = d(eVar, str);
        C3704s8 c3704s8 = new C3704s8();
        c3704s8.a(D5.A, str2).a(D5.f34589v, str);
        if (v4D != null) {
            C3704s8 c3704s8A = c3704s8.a(D5.f34590w, C3806y8.a(v4D, eVar));
            if (v4D.e() == 2) {
                obj = D5.E;
            } else {
                obj = D5.F;
            }
            C3704s8 c3704s8A2 = c3704s8A.a(D5.f34592y, obj).a(D5.f34591x, Boolean.valueOf(C3806y8.a(v4D)));
            L l10 = L.f35233a;
            c3704s8A2.a(D5.I, Long.valueOf(l10.b(v4D.h())));
            l10.a(v4D.h());
            Hc hcB = b(v4D);
            if (hcB != null) {
                hcB.onInterstitialLoadFailed(str2);
            }
        }
        C3789x8.a(Xd.f36087g, c3704s8.a());
    }

    @Override // com.ironsource.Zd
    public void a(String str, String str2, int i10) {
        C3671q8.e productType;
        V4 v4A;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (productType = SDKUtils.getProductType(str)) == null || (v4A = this.f35571d.a(productType, str2)) == null) {
            return;
        }
        v4A.c(i10);
    }

    @Override // com.ironsource.InterfaceC3717t4
    public void a(String str, C3517h8 c3517h8) {
        Fc fcA;
        V4 v4D = d(C3671q8.e.Banner, str);
        if (v4D == null || (fcA = a(v4D)) == null) {
            return;
        }
        fcA.onBannerLoadSuccess(v4D.c(), c3517h8);
    }

    @Override // com.ironsource.X9
    public void a(L9 l92, Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put(C3411b4.i.f36691y0, String.valueOf(jCurrentTimeMillis));
        L.f35233a.a(l92.e(), jCurrentTimeMillis);
        C3704s8 c3704s8 = new C3704s8();
        c3704s8.a(D5.f34591x, Boolean.valueOf(l92.j())).a(D5.G, Boolean.valueOf(l92.m())).a(D5.f34589v, l92.g()).a(D5.f34590w, W9.a(l92)).a(D5.I, Long.valueOf(jCurrentTimeMillis));
        C3789x8.a(Xd.f36086f, c3704s8.a());
        Logger.d(f35566m, "loadAd " + l92.e());
        N n10 = new N(l92);
        this.f35577j.a(n10);
        this.f35577j.a(new JSONObject(map), EnumC3593m0.LOAD_REQUEST, n10.c());
        if (c(l92)) {
            this.f35576i.a(new Re(n10));
        }
        if (l92.k()) {
            c(l92, map);
        } else {
            b(l92, map);
        }
    }

    private Map<String, String> a(Map<String, String> map) {
        map.put("adm", SDKUtils.decodeString(map.get("adm")));
        return map;
    }

    @Override // com.ironsource.X9
    public void a(Activity activity, L9 l92, Map<String, String> map) {
        this.f35574g.a(activity);
        Logger.i(f35566m, "showAd " + l92.e());
        V4 v4A = this.f35571d.a(C3671q8.e.Interstitial, l92.e());
        if (v4A == null) {
            return;
        }
        this.f35568a.a(new g(v4A, map));
    }

    @Override // com.ironsource.X9
    public boolean a(L9 l92) {
        Logger.d(f35566m, "isAdAvailable " + l92.e());
        V4 v4A = this.f35571d.a(C3671q8.e.Interstitial, l92.e());
        if (v4A == null) {
            return false;
        }
        return v4A.d();
    }

    public void a(Context context) {
        this.f35573f = false;
        Boolean boolC = this.f35579l.c(C3411b4.a.f36530g);
        if (boolC == null) {
            boolC = Boolean.FALSE;
        }
        boolean zBooleanValue = boolC.booleanValue();
        this.f35573f = zBooleanValue;
        if (zBooleanValue) {
            try {
                ((Application) context).registerActivityLifecycleCallbacks(new C3525i(this));
            } catch (Throwable th) {
                C3633o4.d().a(th);
                C3704s8 c3704s8 = new C3704s8();
                c3704s8.a(D5.f34592y, th.getMessage());
                C3789x8.a(Xd.f36101u, c3704s8.a());
            }
        }
    }
}
