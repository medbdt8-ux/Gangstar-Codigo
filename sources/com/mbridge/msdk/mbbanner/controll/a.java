package com.mbridge.msdk.mbbanner.controll;

import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.e1;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbbanner.common.manager.c;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static String f43299x = "BannerController";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f43300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MBridgeIds f43303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f43304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f43305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MBBannerView f43306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f43307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f43308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f43309j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BannerAdListener f43311l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CampaignUnit f43312m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f43313n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private l f43314o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j f43315p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f43316q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f43317r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f43318s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f43319t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f43320u;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f43310k = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.listener.c f43321v = new C0516a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.listener.b f43322w = new b();

    public a(MBBannerView mBBannerView, BannerSize bannerSize, String str, String str2) {
        this.f43306g = mBBannerView;
        if (bannerSize != null) {
            this.f43307h = bannerSize.getHeight();
            this.f43308i = bannerSize.getWidth();
        }
        this.f43300a = str2;
        str = TextUtils.isEmpty(str) ? "" : str;
        this.f43301b = str;
        this.f43303d = new MBridgeIds(str, this.f43300a);
        f();
    }

    private int a(int i10) {
        if (i10 <= 0) {
            return i10;
        }
        int i11 = 10;
        if (i10 >= 10) {
            i11 = 180;
            if (i10 <= 180) {
                return i10;
            }
        }
        return i11;
    }

    private void l() {
        l lVarE = h.b().e(com.mbridge.msdk.foundation.controller.c.n().b(), this.f43300a);
        this.f43314o = lVarE;
        if (lVarE == null) {
            this.f43314o = l.i(this.f43300a);
        }
        if (this.f43310k == -1) {
            this.f43309j = a(this.f43314o.D());
        }
        if (this.f43305f == 0) {
            boolean z10 = this.f43314o.g() == 1;
            this.f43304e = z10;
            c cVar = this.f43313n;
            if (cVar != null) {
                cVar.c(z10);
            }
        }
    }

    class b implements com.mbridge.msdk.mbbanner.common.listener.b {
        b() {
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.b
        public void a(String str, CampaignUnit campaignUnit, boolean z10) {
            a.this.f43312m = campaignUnit;
            a.this.a(1, (com.mbridge.msdk.foundation.error.b) null);
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.b
        public void b(com.mbridge.msdk.foundation.error.b bVar) {
            a.this.a(bVar.k(), bVar);
            a.this.c();
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.b
        public void a(com.mbridge.msdk.foundation.error.b bVar) {
            a.this.a(2, bVar);
            a.this.a(bVar.k(), bVar);
            a.this.c();
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.b
        public void a(String str, int i10, boolean z10) {
            if (a.this.f43306g != null) {
                a.this.f43319t = true;
                a.this.j();
            }
        }
    }

    private boolean a(View view) {
        return true;
    }

    private void f() {
        b(com.mbridge.msdk.foundation.controller.c.n().b(), com.mbridge.msdk.foundation.controller.c.n().c());
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f43318s || !this.f43319t) {
            return;
        }
        if (!a(this.f43306g)) {
            a(new com.mbridge.msdk.foundation.error.b(880044));
        } else if (this.f43312m != null) {
            if (this.f43313n == null) {
                this.f43313n = new c(this.f43306g, this.f43321v, this.f43301b, this.f43300a, this.f43304e, this.f43314o);
            }
            this.f43313n.a(this.f43302c);
            this.f43313n.b(this.f43316q);
            this.f43313n.d(this.f43317r);
            this.f43313n.a(this.f43304e, this.f43305f);
            this.f43313n.b(this.f43312m);
        } else {
            a(new com.mbridge.msdk.foundation.error.b(880043));
        }
        this.f43319t = false;
    }

    private void k() {
        MBBannerView mBBannerView = this.f43306g;
        if (mBBannerView != null) {
            if (!this.f43316q || !this.f43317r || this.f43320u || e1.a(mBBannerView, 1)) {
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(2, this.f43301b, this.f43300a, null, null);
            } else {
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(3, this.f43301b, this.f43300a, new com.mbridge.msdk.mbbanner.common.data.a(this.f43308i + "x" + this.f43307h, this.f43309j * 1000), this.f43322w);
            }
            if (this.f43316q) {
                return;
            }
            com.mbridge.msdk.mbbanner.common.manager.a.b().a(4, this.f43301b, this.f43300a, null, null);
            com.mbridge.msdk.mbbanner.common.manager.a.b().b(this.f43300a);
        }
    }

    public void c() {
        if (this.f43318s) {
            return;
        }
        k();
        l();
        com.mbridge.msdk.mbbanner.common.data.a aVar = new com.mbridge.msdk.mbbanner.common.data.a(this.f43308i + "x" + this.f43307h, this.f43309j * 1000);
        aVar.c(this.f43301b);
        aVar.a(true);
        aVar.b(com.mbridge.msdk.mbbanner.common.report.a.b(""));
        com.mbridge.msdk.mbbanner.common.manager.a.b().a(this.f43301b, this.f43300a, aVar, this.f43322w);
    }

    public String d() {
        CampaignUnit campaignUnit = this.f43312m;
        return campaignUnit != null ? com.mbridge.msdk.foundation.same.c.b(campaignUnit.getAds()) : "";
    }

    public String e() {
        CampaignUnit campaignUnit = this.f43312m;
        return (campaignUnit == null || campaignUnit.getRequestId() == null) ? "" : this.f43312m.getRequestId();
    }

    public void g() {
        com.mbridge.msdk.mbbanner.common.manager.a.b().a(4, this.f43301b, this.f43300a, new com.mbridge.msdk.mbbanner.common.data.a(this.f43308i + "x" + this.f43307h, this.f43309j * 1000), this.f43322w);
    }

    public void h() {
        com.mbridge.msdk.mbbanner.common.manager.a.b().a(3, this.f43301b, this.f43300a, new com.mbridge.msdk.mbbanner.common.data.a(this.f43308i + "x" + this.f43307h, this.f43309j * 1000), this.f43322w);
    }

    public void i() {
        this.f43318s = true;
        if (this.f43311l != null) {
            this.f43311l = null;
        }
        if (this.f43322w != null) {
            this.f43322w = null;
        }
        if (this.f43321v != null) {
            this.f43321v = null;
        }
        if (this.f43306g != null) {
            this.f43306g = null;
        }
        com.mbridge.msdk.mbbanner.common.manager.a.b().a(4, this.f43301b, this.f43300a, null, null);
        com.mbridge.msdk.mbbanner.common.manager.a.b().b(this.f43300a);
        com.mbridge.msdk.mbbanner.common.manager.a.b().c();
        c cVar = this.f43313n;
        if (cVar != null) {
            cVar.h();
        }
    }

    public void b(int i10) {
        int iA = a(i10);
        this.f43310k = iA;
        this.f43309j = iA;
    }

    private void b(String str, String str2) {
        if (this.f43315p == null) {
            this.f43315p = new j();
        }
        this.f43315p.a(com.mbridge.msdk.foundation.controller.c.n().d(), str, str2, this.f43300a);
    }

    public void b(boolean z10) {
        this.f43316q = z10;
        b();
        j();
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.controll.a$a, reason: collision with other inner class name */
    class C0516a implements com.mbridge.msdk.mbbanner.common.listener.c {
        C0516a() {
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void a(List<CampaignEx> list) {
            q0.b(a.f43299x, "onShowSuccessed:");
            if (a.this.f43311l != null) {
                a.this.f43311l.onLoadSuccessed(a.this.f43303d);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(a.this.f43300a, list.get(0).getLocalRequestId());
                cVarA.b(list);
                cVarA.g(1);
                cVarA.d(TextUtils.isEmpty(list.get(0).getBannerUrl()) ? 2 : 1);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000048", cVarA, (e) null);
            } catch (Exception e10) {
                q0.b(a.f43299x, e10.getMessage());
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void b() {
            if (a.this.f43311l != null) {
                a.this.f43311l.onCloseBanner(a.this.f43303d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void c() {
            if (a.this.f43311l != null) {
                a.this.f43311l.onClick(a.this.f43303d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void d() {
            if (a.this.f43311l != null) {
                a.this.f43311l.closeFullScreen(a.this.f43303d);
                a.this.f43320u = false;
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(3, a.this.f43301b, a.this.f43300a, new com.mbridge.msdk.mbbanner.common.data.a(a.this.f43308i + "x" + a.this.f43307h, a.this.f43309j * 1000), a.this.f43322w);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void onLeaveApp() {
            if (a.this.f43311l != null) {
                a.this.f43311l.onLeaveApp(a.this.f43303d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void a(CampaignEx campaignEx) {
            a.this.c();
            if (a.this.f43311l != null) {
                a.this.f43311l.onLogImpression(a.this.f43303d);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(a.this.f43300a, campaignEx.getLocalRequestId());
                cVarA.a(campaignEx);
                cVarA.h(campaignEx.isBidCampaign() ? "1" : "0");
                int i10 = 1;
                cVarA.g(a.this.f43313n != null ? a.this.f43313n.c() : 1);
                if (a.this.f43309j != 0) {
                    i10 = 2;
                }
                cVarA.b(i10);
                cVarA.c(a.this.f43309j);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000128", cVarA, (e) null);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000130", cVarA, (e) null);
            } catch (Exception e10) {
                q0.b(a.f43299x, e10.getMessage());
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void a(com.mbridge.msdk.foundation.error.b bVar) {
            a.this.a(bVar);
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.c
        public void a() {
            if (a.this.f43311l != null) {
                a.this.f43311l.showFullScreen(a.this.f43303d);
                a.this.f43320u = true;
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(2, a.this.f43301b, a.this.f43300a, null, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, com.mbridge.msdk.foundation.error.b bVar) {
        CampaignUnit campaignUnit;
        String strL = "";
        if (bVar != null) {
            try {
                strL = bVar.l();
                if (TextUtils.isEmpty(str)) {
                    str = bVar.k();
                }
            } catch (Throwable th) {
                q0.b(f43299x, th.getMessage());
            }
        }
        if (TextUtils.isEmpty(str) && (campaignUnit = this.f43312m) != null) {
            str = campaignUnit.getLocalRequestId();
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f43300a, str);
        CampaignUnit campaignUnit2 = this.f43312m;
        cVarA.b(campaignUnit2 != null ? campaignUnit2.getAds() : null);
        cVarA.a(bVar);
        CampaignUnit campaignUnit3 = this.f43312m;
        if (campaignUnit3 != null && !campaignUnit3.getAds().isEmpty()) {
            cVarA.d(TextUtils.isEmpty(this.f43312m.getAds().get(0).getBannerUrl()) ? 1 : 2);
        }
        cVarA.b(true);
        com.mbridge.msdk.mbbanner.common.report.a.a("2000047", cVarA, (e) null);
        BannerAdListener bannerAdListener = this.f43311l;
        if (bannerAdListener != null) {
            bannerAdListener.onLoadFailed(this.f43303d, strL);
        }
    }

    public void b() {
        k();
        c cVar = this.f43313n;
        if (cVar != null) {
            cVar.b(this.f43316q);
            this.f43313n.d(this.f43317r);
        }
    }

    public void c(boolean z10) {
        this.f43317r = z10;
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, com.mbridge.msdk.foundation.error.b bVar) {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f43300a, bVar == null ? this.f43312m.getLocalRequestId() : bVar.k());
            e eVar = new e();
            eVar.a("result", Integer.valueOf(i10));
            CampaignUnit campaignUnit = this.f43312m;
            if (campaignUnit != null && !campaignUnit.getAds().isEmpty()) {
                CampaignEx campaignEx = this.f43312m.getAds().get(0);
                if (campaignEx != null) {
                    cVarA.d(TextUtils.isEmpty(campaignEx.getBannerUrl()) ? 2 : 1);
                }
                cVarA.b(this.f43312m.getAds());
            }
            if (bVar != null) {
                cVarA.a(bVar);
            }
            com.mbridge.msdk.mbbanner.common.report.a.a("2000126", cVarA, eVar);
        } catch (Exception e10) {
            q0.b(f43299x, e10.getMessage());
        }
    }

    public void a(BannerSize bannerSize) {
        if (bannerSize != null) {
            this.f43307h = bannerSize.getHeight();
            this.f43308i = bannerSize.getWidth();
        }
    }

    public void a(boolean z10) {
        this.f43304e = z10;
        this.f43305f = z10 ? 1 : 2;
    }

    public void a(String str, String str2) {
        boolean zB;
        if (this.f43307h >= 1 && this.f43308i >= 1) {
            try {
                zB = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.n().d());
            } catch (Exception e10) {
                q0.b(f43299x, e10.getMessage());
                zB = false;
            }
            if (!zB) {
                a(str2, new com.mbridge.msdk.foundation.error.b(880029));
                return;
            }
            this.f43302c = str2;
            com.mbridge.msdk.mbbanner.common.data.a aVar = new com.mbridge.msdk.mbbanner.common.data.a(this.f43308i + "x" + this.f43307h, this.f43309j * 1000);
            aVar.a(str);
            aVar.c(this.f43301b);
            aVar.b(str2);
            com.mbridge.msdk.mbbanner.common.manager.a.b().b(this.f43301b, this.f43300a, aVar, this.f43322w);
            com.mbridge.msdk.mbbanner.common.manager.a.b().a(1, this.f43301b, this.f43300a, aVar, this.f43322w);
            return;
        }
        a(str2, new com.mbridge.msdk.foundation.error.b(880037));
    }

    public void a(BannerAdListener bannerAdListener) {
        this.f43311l = bannerAdListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar) {
        a(this.f43302c, bVar);
        if (bVar.g() != 880044) {
            c();
        }
    }

    public void a(int i10, int i11, int i12, int i13) {
        c cVar = this.f43313n;
        if (cVar != null) {
            cVar.a(i10, i11, i12, i13);
        }
    }
}
