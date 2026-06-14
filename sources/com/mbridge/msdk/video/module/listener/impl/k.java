package com.mbridge.msdk.video.module.listener.impl;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3695s;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class k extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f46626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected CampaignEx f46627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List<CampaignEx> f46628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f46629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.download.a f46630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.entity.c f46631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f46632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String f46633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected com.mbridge.msdk.video.module.listener.a f46634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f46635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f46636k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f46637l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f46638m = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                k kVar = k.this;
                if (!kVar.f46626a || kVar.f46627b == null || !a1.b(kVar.f46632g) || com.mbridge.msdk.foundation.controller.c.n().d() == null) {
                    return;
                }
                com.mbridge.msdk.foundation.db.i iVarA = com.mbridge.msdk.foundation.db.i.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d()));
                com.mbridge.msdk.foundation.entity.f fVar = new com.mbridge.msdk.foundation.entity.f();
                fVar.a(System.currentTimeMillis());
                fVar.b(k.this.f46632g);
                fVar.a(k.this.f46627b.getId());
                iVarA.a(fVar);
            } catch (Throwable th) {
                q0.b("NotifyListener", th.getMessage(), th);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                k kVar = k.this;
                if (kVar.f46626a && kVar.f46627b != null && a1.b(kVar.f46632g)) {
                    com.mbridge.msdk.videocommon.cache.a aVarA = com.mbridge.msdk.videocommon.cache.a.a();
                    k kVar2 = k.this;
                    aVarA.a(kVar2.f46627b, kVar2.f46632g);
                }
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    e10.printStackTrace();
                }
            }
            try {
                com.mbridge.msdk.videocommon.cache.a aVarA2 = com.mbridge.msdk.videocommon.cache.a.a();
                k kVar3 = k.this;
                aVarA2.b(kVar3.f46633h, kVar3.f46627b.getAdType());
            } catch (Exception e11) {
                if (MBridgeConstans.DEBUG) {
                    e11.printStackTrace();
                }
            } catch (Throwable th) {
                q0.a("NotifyListener", th.getMessage());
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d())).b(k.this.f46627b.getId());
            } catch (Throwable th) {
                q0.b("NotifyListener", th.getMessage(), th);
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.videocommon.download.a aVar;
            try {
                if (s0.a().a("c_r_v_f_w_s_e", false)) {
                    return;
                }
                k kVar = k.this;
                if (!kVar.f46626a || (aVar = kVar.f46630e) == null) {
                    return;
                }
                if (aVar.h() != null && !TextUtils.isEmpty(k.this.f46630e.h().getVideoUrlEncode())) {
                    com.mbridge.msdk.foundation.db.m.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d())).a(k.this.f46630e.h().getVideoUrlEncode());
                }
                if (TextUtils.isEmpty(k.this.f46630e.p())) {
                    return;
                }
                File file = new File(k.this.f46630e.p());
                if (file.exists() && file.isFile() && file.delete()) {
                    q0.a("NotifyListener", "DEL File :" + file.getAbsolutePath());
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public k(CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar, com.mbridge.msdk.videocommon.entity.c cVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i10, boolean z10) {
        this.f46629d = false;
        this.f46634i = new f();
        this.f46635j = 1;
        if (!z10 && campaignEx != null && a1.b(str2) && aVar != null && aVar2 != null) {
            this.f46627b = campaignEx;
            this.f46633h = str;
            this.f46632g = str2;
            this.f46630e = aVar;
            this.f46631f = cVar;
            this.f46634i = aVar2;
            this.f46626a = true;
            this.f46635j = i10;
            this.f46629d = false;
            return;
        }
        if (!z10 || campaignEx == null || !a1.b(str2) || aVar2 == null) {
            return;
        }
        this.f46627b = campaignEx;
        this.f46633h = str;
        this.f46632g = str2;
        this.f46630e = aVar;
        this.f46631f = cVar;
        this.f46634i = aVar2;
        this.f46626a = true;
        this.f46635j = i10;
        this.f46629d = true;
    }

    private void d() {
        if (!this.f46626a || com.mbridge.msdk.foundation.same.buffer.b.f42494k == null || TextUtils.isEmpty(this.f46627b.getId())) {
            return;
        }
        com.mbridge.msdk.foundation.same.buffer.b.a(this.f46632g, this.f46627b, C3695s.f38891j);
    }

    private void f() {
        if (this.f46627b != null) {
            try {
                HashMap map = new HashMap();
                List<com.mbridge.msdk.foundation.entity.d> listA = com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(this.f46627b.getCampaignUnitId(), this.f46627b.getRequestId());
                if (listA == null || listA.size() <= 0 || listA.get(0) == null) {
                    return;
                }
                if (listA.get(0).c() == 1) {
                    map.put("encrypt_p=", "encrypt_p=" + listA.get(0).b());
                    map.put("irlfa=", "irlfa=1");
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        CampaignEx campaignEx = this.f46627b;
                        campaignEx.setImpressionURL(campaignEx.getImpressionURL().replaceAll(str, str2));
                        CampaignEx campaignEx2 = this.f46627b;
                        campaignEx2.setOnlyImpressionURL(campaignEx2.getOnlyImpressionURL().replaceAll(str, str2));
                    }
                }
                q0.a("BidReplaceCampignDao", "removeReplace count " + com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(this.f46627b.getRequestId()));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private void m() {
        new Thread(new c()).start();
    }

    public void a(CampaignEx campaignEx) {
        this.f46627b = campaignEx;
    }

    public void b(int i10) {
        if (this.f46627b != null) {
            if (i10 == 1 || i10 == 2) {
                com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f46627b, i10, this.f46635j);
            }
        }
    }

    public void c() {
        a aVar = new a();
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
        } else {
            aVar.run();
        }
    }

    protected void e() {
        d dVar = new d();
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(dVar);
        } else {
            dVar.run();
        }
    }

    public void g() {
        if (!this.f46626a || this.f46627b == null) {
            return;
        }
        com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("2000061", this.f46627b.getId(), this.f46627b.getRequestId(), this.f46627b.getRequestIdNotice(), this.f46632g, m0.s(com.mbridge.msdk.foundation.controller.c.n().d()));
        nVar.b(this.f46627b.isMraid() ? com.mbridge.msdk.foundation.entity.n.N : com.mbridge.msdk.foundation.entity.n.O);
        com.mbridge.msdk.foundation.same.report.g.b(nVar, com.mbridge.msdk.foundation.controller.c.n().d(), this.f46632g);
    }

    protected void h() {
        String str;
        try {
            if (!this.f46626a || this.f46636k || TextUtils.isEmpty(this.f46627b.getImpressionURL())) {
                return;
            }
            this.f46636k = true;
            if (this.f46627b.isBidCampaign()) {
                f();
            }
            String impressionURL = this.f46627b.getImpressionURL();
            if (this.f46627b.getSpareOfferFlag() == 1) {
                str = impressionURL + "&to=1&cbt=" + this.f46627b.getCbt() + "&tmorl=" + this.f46635j;
            } else {
                str = impressionURL + "&to=0&cbt=" + this.f46627b.getCbt() + "&tmorl=" + this.f46635j;
            }
            com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f46627b, this.f46632g, str, false, true, com.mbridge.msdk.click.retry.a.f40468m);
            com.mbridge.msdk.video.module.report.b.d(com.mbridge.msdk.foundation.controller.c.n().d(), this.f46627b);
            m();
            d();
        } catch (Throwable th) {
            q0.b("NotifyListener", th.getMessage(), th);
        }
    }

    protected void i() {
        CampaignEx campaignEx;
        Map<String, Long> map;
        String str;
        try {
            CampaignEx campaignEx2 = this.f46627b;
            if (campaignEx2 != null && campaignEx2.isDynamicView() && this.f46629d && !this.f46627b.isCampaignIsFiltered()) {
                this.f46637l = true;
                return;
            }
            if (!this.f46626a || (campaignEx = this.f46627b) == null || TextUtils.isEmpty(campaignEx.getOnlyImpressionURL()) || (map = com.mbridge.msdk.foundation.same.buffer.b.f42495l) == null || map.containsKey(this.f46627b.getOnlyImpressionURL()) || this.f46637l) {
                return;
            }
            com.mbridge.msdk.foundation.same.buffer.b.f42495l.put(this.f46627b.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
            String onlyImpressionURL = this.f46627b.getOnlyImpressionURL();
            if (this.f46627b.getSpareOfferFlag() == 1) {
                str = onlyImpressionURL + "&to=1&cbt=" + this.f46627b.getCbt() + "&tmorl=" + this.f46635j;
            } else {
                str = onlyImpressionURL + "&to=0&cbt=" + this.f46627b.getCbt() + "&tmorl=" + this.f46635j;
            }
            String str2 = str;
            if (!this.f46629d || this.f46627b.isCampaignIsFiltered()) {
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f46627b, this.f46632g, str2, false, true, com.mbridge.msdk.click.retry.a.f40469n);
                b();
            }
            this.f46637l = true;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    protected void j() {
        CampaignEx campaignEx;
        List<String> pv_urls;
        try {
            if (!this.f46626a || this.f46638m || (campaignEx = this.f46627b) == null) {
                return;
            }
            this.f46638m = true;
            if ((campaignEx.isDynamicView() && this.f46629d && !this.f46627b.isCampaignIsFiltered()) || (pv_urls = this.f46627b.getPv_urls()) == null || pv_urls.size() <= 0) {
                return;
            }
            Iterator<String> it = pv_urls.iterator();
            while (it.hasNext()) {
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f46627b, this.f46632g, it.next(), false, true);
            }
        } catch (Throwable th) {
            q0.b("NotifyListener", th.getMessage());
        }
    }

    protected void k() {
        CampaignEx campaignEx = this.f46627b;
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getCampaignUnitId()) || this.f46627b.getNativeVideoTracking() == null || this.f46627b.getNativeVideoTracking().n() == null) {
            return;
        }
        Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
        CampaignEx campaignEx2 = this.f46627b;
        com.mbridge.msdk.click.a.a(contextD, campaignEx2, campaignEx2.getCampaignUnitId(), this.f46627b.getNativeVideoTracking().n(), false, false);
    }

    protected void l() {
        com.mbridge.msdk.videocommon.download.a aVar = this.f46630e;
        if (aVar != null) {
            aVar.d(true);
        }
    }

    public void a(List<CampaignEx> list) {
        this.f46628c = list;
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int i10, Object obj) {
        super.a(i10, obj);
        this.f46634i.a(i10, obj);
    }

    public void b() {
        try {
            b bVar = new b();
            if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(bVar);
            } else {
                bVar.run();
            }
        } catch (Throwable th) {
            q0.b("NotifyListener", th.getMessage(), th);
        }
    }

    public void a(int i10, String str) {
        if (this.f46627b != null) {
            com.mbridge.msdk.foundation.same.report.g.c(new com.mbridge.msdk.foundation.entity.n("2000062", this.f46627b.getId(), this.f46627b.getRequestId(), this.f46627b.getRequestIdNotice(), this.f46632g, m0.s(com.mbridge.msdk.foundation.controller.c.n().d()), i10, str), com.mbridge.msdk.foundation.controller.c.n().d(), this.f46632g);
        }
    }

    protected void b(String str) {
        try {
            if (this.f46627b != null) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("url", this.f46627b.getVideoUrlEncode());
                eVar.a("reason", str);
                String noticeUrl = this.f46627b.getNoticeUrl();
                String clickURL = this.f46627b.getClickURL();
                if (TextUtils.isEmpty(noticeUrl)) {
                    if (!TextUtils.isEmpty(clickURL)) {
                        eVar.a("offer_url", clickURL);
                    }
                } else {
                    eVar.a("offer_url", noticeUrl);
                }
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000021", this.f46627b, eVar);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void a(int i10) {
        CampaignEx campaignEx = this.f46627b;
        if (campaignEx != null) {
            String noticeUrl = campaignEx.getNoticeUrl();
            if (TextUtils.isEmpty(noticeUrl)) {
                return;
            }
            if (i10 == 1 || i10 == 2) {
                if (!noticeUrl.contains("endscreen_type")) {
                    StringBuilder sb2 = new StringBuilder(noticeUrl);
                    if (noticeUrl.contains("?")) {
                        sb2.append("&endscreen_type=");
                        sb2.append(i10);
                    } else {
                        sb2.append("?endscreen_type=");
                        sb2.append(i10);
                    }
                    noticeUrl = sb2.toString();
                } else if (i10 == 2) {
                    if (noticeUrl.contains("endscreen_type=1")) {
                        noticeUrl = noticeUrl.replace("endscreen_type=1", "endscreen_type=2");
                    }
                } else if (noticeUrl.contains("endscreen_type=2")) {
                    noticeUrl = noticeUrl.replace("endscreen_type=2", "endscreen_type=1");
                }
                this.f46627b.setNoticeUrl(noticeUrl);
            }
        }
    }

    protected void a() {
        com.mbridge.msdk.videocommon.download.b.getInstance().a(false);
    }

    protected void a(String str) {
        List<CampaignEx> list;
        if (this.f46627b == null || (list = this.f46628c) == null || list.size() == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("camp_position")) {
                this.f46627b = this.f46628c.get(jSONObject.getInt("camp_position"));
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                q0.b("NotifyListener", e10.getMessage());
            }
        }
    }
}
