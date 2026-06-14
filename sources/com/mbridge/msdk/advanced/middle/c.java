package com.mbridge.msdk.advanced.middle;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    private static String G = "NativeAdvancedProvider";
    private boolean A;
    private boolean B;
    private boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f40223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f40224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MBridgeIds f40225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.advanced.manager.b f40226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.advanced.manager.c f40227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f40228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private NativeAdvancedAdListener f40229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f40230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MBNativeAdvancedView f40231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MBNativeAdvancedWebview f40232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.mbridge.msdk.advanced.view.a f40233k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l f40234l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f40235m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j f40236n;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private JSONObject f40246x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MBOutNativeAdvancedViewGroup f40248z;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f40237o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f40238p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f40239q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f40240r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f40241s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f40242t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f40243u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f40244v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f40245w = new Object();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f40247y = false;
    private boolean D = true;
    public boolean E = false;
    private ViewTreeObserver.OnScrollChangedListener F = new a();

    class a implements ViewTreeObserver.OnScrollChangedListener {

        /* JADX INFO: renamed from: com.mbridge.msdk.advanced.middle.c$a$a, reason: collision with other inner class name */
        class RunnableC0473a implements Runnable {
            RunnableC0473a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.D = true;
            }
        }

        a() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            if (c.this.D) {
                c.this.D = false;
                if (c.this.f40248z != null) {
                    c.this.f40248z.postDelayed(new RunnableC0473a(), 1000L);
                }
                try {
                    c.this.i();
                } catch (Exception e10) {
                    q0.b(c.G, e10.getMessage());
                }
            }
        }
    }

    public c(String str, String str2, Activity activity) {
        this.f40224b = TextUtils.isEmpty(str) ? "" : str;
        this.f40223a = str2;
        this.f40225c = new MBridgeIds(str, str2);
        a(activity);
    }

    private void e(int i10) {
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f40232j;
        if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
            return;
        }
        try {
            if (this.f40232j != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("netstat", i10);
                f.a().a((WebView) this.f40232j, "onNetstatChanged", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable th) {
            q0.a(G, th.getMessage());
        }
    }

    private void j() {
        a(this.f40237o);
        c(this.f40239q);
        g(this.f40241s);
        a(this.f40246x);
        e(m0.s(com.mbridge.msdk.foundation.controller.c.n().d()));
    }

    public MBOutNativeAdvancedViewGroup d() {
        return this.f40248z;
    }

    public int f() {
        return this.f40237o;
    }

    public boolean g() {
        return this.f40235m;
    }

    public void h(int i10) {
        this.f40242t = true;
        g(i10);
    }

    public void i(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    if (this.C) {
                        return;
                    } else {
                        this.C = true;
                    }
                }
            } else if (this.B) {
                return;
            } else {
                this.B = true;
            }
        } else if (this.A) {
            return;
        } else {
            this.A = true;
        }
        try {
            i();
        } catch (Exception e10) {
            q0.b(G, e10.getMessage());
        }
    }

    private void g(int i10) {
        if (this.f40242t) {
            this.f40241s = i10;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f40232j;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.advanced.signal.a.a(this.f40232j, "setVideoPlayMode", "autoPlay", Integer.valueOf(i10));
        }
    }

    public void b(JSONObject jSONObject) {
        this.f40247y = true;
        a(jSONObject);
    }

    public void c(String str) throws Throwable {
        b bVar = new b(this, this.f40225c);
        this.f40228f = bVar;
        bVar.a(this.f40229g);
        this.f40228f.a(str);
        a(str, 2);
    }

    public void d(String str) throws Throwable {
        if (!TextUtils.isEmpty(str)) {
            c(str);
            return;
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f40229g;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLoadFailed(this.f40225c, "bid  token is null or empty");
        }
    }

    public void f(int i10) {
        if (i10 == 1) {
            this.A = false;
        } else if (i10 == 2) {
            this.B = false;
        } else if (i10 == 3) {
            this.C = false;
        }
        h();
    }

    private void h() {
        com.mbridge.msdk.advanced.manager.c cVar = this.f40227e;
        if (cVar != null) {
            cVar.e();
        }
    }

    public void a(boolean z10) {
        this.f40235m = z10;
    }

    public boolean b(String str) {
        return (this.f40248z == null || com.mbridge.msdk.advanced.manager.d.a(this.f40231i, this.f40224b, this.f40223a, str, this.f40237o, false, true) == null) ? false : true;
    }

    private void a(JSONObject jSONObject) {
        if (this.f40247y) {
            this.f40246x = jSONObject;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f40232j;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.advanced.signal.a.a(this.f40232j, "setStyleList", "", jSONObject);
        }
    }

    public void b(int i10) {
        this.f40238p = true;
        a(i10);
    }

    private void c(int i10) {
        if (this.f40240r) {
            this.f40239q = i10;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f40232j;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.advanced.signal.a.a(this.f40232j, "setVolume", CampaignEx.JSON_NATIVE_VIDEO_MUTE, Integer.valueOf(i10));
        }
    }

    public void d(int i10) {
        this.f40240r = true;
        c(i10);
    }

    public void b(int i10, int i11) {
        a(i10, i11);
    }

    public String e() {
        if (this.E) {
            com.mbridge.msdk.advanced.manager.c cVar = this.f40227e;
            if (cVar != null) {
                return cVar.c();
            }
            return "";
        }
        com.mbridge.msdk.advanced.manager.b bVar = this.f40226d;
        if (bVar != null) {
            return bVar.d();
        }
        return "";
    }

    public void b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (this.f40234l == null) {
                this.f40234l = h.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), this.f40223a);
            }
            this.f40230h = new d(this, this.f40229g, campaignEx);
            q0.a(G, "show start");
            if (this.f40243u != 0 && this.f40244v != 0) {
                a(campaignEx, false);
                return;
            }
            d dVar = this.f40230h;
            if (dVar != null) {
                dVar.a(this.f40225c, "width or height is 0  or width or height is too small");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.A && this.B && this.C) {
            CampaignEx campaignExA = com.mbridge.msdk.advanced.manager.d.a(this.f40231i, this.f40224b, this.f40223a, "", this.f40237o, true, true);
            com.mbridge.msdk.advanced.manager.c cVar = this.f40227e;
            if (cVar != null) {
                cVar.f();
            }
            b(campaignExA);
        }
    }

    public void a(NativeAdvancedAdListener nativeAdvancedAdListener) {
        this.f40229g = nativeAdvancedAdListener;
    }

    private void a(int i10) {
        if (this.f40238p) {
            this.f40237o = i10;
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f40232j;
            if (mBNativeAdvancedWebview == null || mBNativeAdvancedWebview.isDestoryed()) {
                return;
            }
            int i11 = this.f40237o;
            if (i11 == 1) {
                this.f40227e.a(true);
                com.mbridge.msdk.advanced.signal.a.a(this.f40232j, "showCloseButton", "", null);
            } else if (i11 == 0) {
                this.f40227e.a(false);
                com.mbridge.msdk.advanced.signal.a.a(this.f40232j, "hideCloseButton", "", null);
            }
        }
    }

    public String c() {
        if (this.E) {
            com.mbridge.msdk.advanced.manager.c cVar = this.f40227e;
            if (cVar != null) {
                return cVar.a();
            }
            return "";
        }
        com.mbridge.msdk.advanced.manager.b bVar = this.f40226d;
        if (bVar != null) {
            return bVar.c();
        }
        return "";
    }

    public void b() {
        if (this.f40229g != null) {
            this.f40229g = null;
        }
        if (this.f40228f != null) {
            this.f40228f = null;
        }
        if (this.f40230h != null) {
            this.f40230h = null;
        }
        com.mbridge.msdk.advanced.manager.b bVar = this.f40226d;
        if (bVar != null) {
            bVar.a((MBNativeAdvancedView) null);
            this.f40226d.e();
        }
        com.mbridge.msdk.advanced.manager.c cVar = this.f40227e;
        if (cVar != null) {
            cVar.g();
        }
        MBNativeAdvancedView mBNativeAdvancedView = this.f40231i;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.destroy();
        }
        com.mbridge.msdk.advanced.common.c.b(this.f40224b + this.f40223a + e());
        com.mbridge.msdk.advanced.view.a aVar = this.f40233k;
        if (aVar != null) {
            aVar.b();
        }
        MBOutNativeAdvancedViewGroup mBOutNativeAdvancedViewGroup = this.f40248z;
        if (mBOutNativeAdvancedViewGroup != null) {
            mBOutNativeAdvancedViewGroup.getViewTreeObserver().removeOnScrollChangedListener(this.F);
            this.f40248z.removeAllViews();
            this.f40248z = null;
        }
    }

    void a(CampaignEx campaignEx, boolean z10) {
        j();
        MBOutNativeAdvancedViewGroup mBOutNativeAdvancedViewGroup = this.f40248z;
        if (mBOutNativeAdvancedViewGroup == null || mBOutNativeAdvancedViewGroup.getParent() == null) {
            return;
        }
        if (campaignEx != null && z10) {
            if (this.f40234l == null) {
                this.f40234l = h.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), this.f40223a);
            }
            this.f40230h = new d(this, this.f40229g, campaignEx);
        }
        if (this.f40227e == null) {
            com.mbridge.msdk.advanced.manager.c cVar = new com.mbridge.msdk.advanced.manager.c(com.mbridge.msdk.foundation.controller.c.n().d(), this.f40224b, this.f40223a);
            this.f40227e = cVar;
            cVar.a(this);
        }
        a(campaignEx);
    }

    private void a(CampaignEx campaignEx) {
        if (com.mbridge.msdk.advanced.manager.d.a(this.f40231i, campaignEx, this.f40224b, this.f40223a)) {
            this.f40227e.a(this.f40230h);
            q0.b(G, "start show process");
            this.f40227e.a(campaignEx, this.f40231i, true);
        }
    }

    private void a(String str, int i10) throws Throwable {
        boolean zB;
        this.D = true;
        synchronized (this.f40245w) {
            try {
                if (this.f40235m) {
                    if (this.f40228f != null) {
                        this.f40228f.a(new com.mbridge.msdk.foundation.error.b(880016, "current unit is loading"), i10);
                        this.f40235m = true;
                    }
                    return;
                }
                this.f40235m = true;
                if (this.f40243u != 0 && this.f40244v != 0) {
                    if (this.f40231i == null) {
                        if (this.f40228f != null) {
                            this.f40228f.a(new com.mbridge.msdk.foundation.error.b(880030), i10);
                            return;
                        }
                        return;
                    }
                    try {
                        zB = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.n().d());
                    } catch (Exception e10) {
                        q0.b(G, e10.getMessage());
                        zB = false;
                    }
                    if (!zB) {
                        if (this.f40228f != null) {
                            this.f40228f.a(new com.mbridge.msdk.foundation.error.b(880029), i10);
                            return;
                        }
                        return;
                    }
                    this.f40231i.clearResStateAndRemoveClose();
                    l lVarA = h.b().a(com.mbridge.msdk.foundation.controller.c.n().b(), this.f40223a);
                    this.f40234l = lVarA;
                    if (lVarA == null) {
                        this.f40234l = l.k(this.f40223a);
                    }
                    if (this.f40226d == null) {
                        this.f40226d = new com.mbridge.msdk.advanced.manager.b(this.f40224b, this.f40223a, 0L);
                    }
                    b bVar = this.f40228f;
                    if (bVar != null) {
                        bVar.a(str);
                        this.f40226d.a(this.f40228f);
                    }
                    this.f40231i.resetLoadState();
                    this.f40226d.a(this.f40231i);
                    this.f40226d.a(this.f40234l);
                    this.f40226d.a(this.f40243u, this.f40244v);
                    this.f40226d.a(this.f40237o);
                    this.f40226d.b(str, i10);
                    return;
                }
                if (this.f40228f != null) {
                    this.f40228f.a(new com.mbridge.msdk.foundation.error.b(880028), i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(Activity activity) {
        com.mbridge.msdk.advanced.view.a aVar;
        ViewGroup.LayoutParams layoutParams;
        if (this.f40227e == null) {
            com.mbridge.msdk.advanced.manager.c cVar = new com.mbridge.msdk.advanced.manager.c(com.mbridge.msdk.foundation.controller.c.n().d(), this.f40224b, this.f40223a);
            this.f40227e = cVar;
            cVar.a(this);
        }
        if (this.f40232j == null) {
            try {
                this.f40232j = new MBNativeAdvancedWebview(com.mbridge.msdk.foundation.controller.c.n().d());
            } catch (Exception e10) {
                q0.b(G, e10.getMessage());
            }
            if (this.f40233k == null) {
                try {
                    this.f40233k = new com.mbridge.msdk.advanced.view.a(this.f40223a, this.f40227e.b(), this);
                } catch (Exception e11) {
                    q0.b(G, e11.getMessage());
                }
            }
            MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f40232j;
            if (mBNativeAdvancedWebview != null && (aVar = this.f40233k) != null) {
                mBNativeAdvancedWebview.setWebViewClient(aVar);
            }
        }
        if (this.f40231i == null) {
            Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
            Context context = activity;
            if (activity == null) {
                context = contextD;
            }
            MBNativeAdvancedView mBNativeAdvancedView = new MBNativeAdvancedView(context);
            this.f40231i = mBNativeAdvancedView;
            mBNativeAdvancedView.setAdvancedNativeWebview(this.f40232j);
            MBNativeAdvancedWebview mBNativeAdvancedWebview2 = this.f40232j;
            if (mBNativeAdvancedWebview2 != null && mBNativeAdvancedWebview2.getParent() == null) {
                this.f40231i.addView(this.f40232j, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        if (this.f40248z == null) {
            this.f40248z = new MBOutNativeAdvancedViewGroup(com.mbridge.msdk.foundation.controller.c.n().d());
            if (this.f40243u != 0 && this.f40244v != 0) {
                layoutParams = new ViewGroup.LayoutParams(this.f40243u, this.f40244v);
            } else {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            this.f40248z.setLayoutParams(layoutParams);
            this.f40248z.setProvider(this);
            this.f40248z.addView(this.f40231i);
            this.f40248z.getViewTreeObserver().addOnScrollChangedListener(this.F);
        }
        if (this.f40236n == null) {
            this.f40236n = new j();
        }
        this.f40236n.a(com.mbridge.msdk.foundation.controller.c.n().d(), com.mbridge.msdk.foundation.controller.c.n().b(), com.mbridge.msdk.foundation.controller.c.n().c(), this.f40223a);
    }

    public String a(String str) {
        com.mbridge.msdk.advanced.manager.b bVar = this.f40226d;
        if (bVar != null) {
            return bVar.a(str);
        }
        return "";
    }

    private void a(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        this.f40244v = i10;
        this.f40243u = i11;
        this.f40248z.setLayoutParams(new ViewGroup.LayoutParams(i11, i10));
    }
}
