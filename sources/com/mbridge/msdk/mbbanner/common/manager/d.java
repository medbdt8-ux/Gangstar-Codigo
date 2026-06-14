package com.mbridge.msdk.mbbanner.common.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.e1;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbanner.view.MBBannerWebView;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.widget.MBAdChoice;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    private com.mbridge.msdk.mbbanner.common.communication.b A;
    private AdSession B;
    private AdEvents C;
    private float F;
    private float G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.mbridge.msdk.mbbanner.common.listener.c f43232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f43233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected CampaignEx f43234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final MBBannerView f43235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f43236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MBBannerWebView f43237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f43238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f43239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f43240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f43241j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f43242k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f43243l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f43244m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f43245n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected boolean f43246o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final String f43247p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f43248q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f43249r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    com.mbridge.msdk.click.a f43251t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<CampaignEx> f43252u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnTouchListener f43254w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f43256y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f43250s = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f43253v = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f43255x = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final long f43257z = 15000;
    private final Handler D = new e(Looper.getMainLooper());
    private final com.mbridge.msdk.foundation.same.task.a E = new f();
    private final View.OnClickListener H = new g();
    private com.mbridge.msdk.mbbanner.common.listener.a I = new h();
    private com.mbridge.msdk.mbsignalcommon.listener.b J = new c();

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f43259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f43260b;

        b(Context context, CampaignEx campaignEx) {
            this.f43259a = context;
            this.f43260b = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(this.f43259a)).b(this.f43260b.getId());
            } catch (Exception e10) {
                q0.b("BannerShowManager", e10.getMessage());
            }
        }
    }

    class c extends com.mbridge.msdk.mbsignalcommon.listener.b {
        c() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onPageFinished(WebView webView, String str) {
            d.this.f43242k = true;
            com.mbridge.msdk.mbbanner.common.communication.a.a(webView);
            d.this.f43244m = true;
            CampaignEx campaignEx = d.this.f43234c;
            if (campaignEx == null || campaignEx.isHasMBTplMark()) {
                return;
            }
            d.this.p();
            d.this.a("", 1);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880000);
            bVar.c(i10 + " WebView receive error: " + i10 + "  message : " + str);
            bVar.b(d.this.f43249r);
            d.this.a(bVar);
            d.this.a(str, 2);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onRenderProcessGone(WebView webView) {
            d.this.g();
        }
    }

    class e extends Handler {
        e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            try {
                if (d.this.B != null) {
                    d dVar = d.this;
                    dVar.C = AdEvents.createAdEvents(dVar.B);
                    if (d.this.C != null) {
                        d.this.C.loaded();
                        d.this.C.impressionOccurred();
                    }
                }
            } catch (Throwable th) {
                q0.a("BannerShowManager", th.getMessage());
            }
        }
    }

    class f extends com.mbridge.msdk.foundation.same.task.a {
        f() {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void pauseTask(boolean z10) {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void runTask() {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880045);
            bVar.b(d.this.f43234c.getLocalRequestId());
            d.this.a(bVar);
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = d.this;
            if (dVar.f43246o) {
                dVar.f43250s = 1;
                d.this.b();
            }
        }
    }

    class h implements com.mbridge.msdk.mbbanner.common.listener.a {
        h() {
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void a(CampaignEx campaignEx) {
            d.this.a(campaignEx, false, "");
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void close() {
            d.this.f43250s = 2;
            d.this.b();
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void readyStatus(int i10) {
            if (i10 != 1) {
                d.this.g();
            } else {
                d.this.p();
                d.this.a("", 1);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void toggleCloseBtn(int i10) {
            if (i10 == 2) {
                d.this.e();
            } else {
                d.this.n();
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void triggerCloseBtn(String str) {
            d.this.f43250s = 2;
            d.this.b();
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void a(boolean z10) {
            d dVar = d.this;
            if (dVar.f43232a != null) {
                dVar.f43245n = z10;
                if (z10) {
                    d.this.f43232a.a();
                } else {
                    d.this.f43232a.d();
                }
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void a(boolean z10, String str) {
            try {
                if (d.this.f43232a != null) {
                    if (TextUtils.isEmpty(str)) {
                        d.this.f43232a.c();
                        d.this.f43232a.onLeaveApp();
                    } else {
                        CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(d.this.f43234c));
                        campaignWithBackData.setClickTempSource(2);
                        campaignWithBackData.setClickType(2);
                        campaignWithBackData.setTriggerClickSource(2);
                        campaignWithBackData.setClickURL(str);
                        d.this.a(campaignWithBackData, z10, str);
                    }
                }
            } catch (Exception e10) {
                q0.b("BannerShowManager", e10.getMessage());
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f43237f != null) {
                    String str = d.this.f43253v == 2 ? TJAdUnitConstants.String.FALSE : "true";
                    d.this.f43237f.evaluateJavascript("(function() {\n    var videos = document.getElementsByTagName('video');\n    for (var i = 0; i < videos.length; i++) {\n    videos[i].muted = " + str + ";\n    }\n    var audios = document.getElementsByTagName('audio');\n    for (var i = 0; i < audios.length; i++) {\n    audios[i].muted = " + str + ";\n    }\n    })()", null);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    class j implements View.OnTouchListener {
        j() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            d.this.F = motionEvent.getRawX();
            d.this.G = motionEvent.getRawY();
            q0.b("BannerShowManager", d.this.F + "  " + d.this.G);
            return false;
        }
    }

    class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.a(BannerUtils.managerCampaignEX(com.mbridge.msdk.mbsignalcommon.communication.d.a(d.this.F, d.this.G), d.this.f43234c), false, "");
        }
    }

    class l implements com.mbridge.msdk.foundation.same.image.c {
        l() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880039);
            bVar.b(d.this.f43249r);
            d.this.a(bVar);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (d.this.f43236e != null) {
                d.this.f43236e.setImageBitmap(bitmap);
            }
            d.this.f43242k = true;
            d.this.o();
            d.this.n();
            d.this.m();
            d dVar = d.this;
            if (dVar.f43246o) {
                return;
            }
            dVar.p();
        }
    }

    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.p();
        }
    }

    public d(MBBannerView mBBannerView, com.mbridge.msdk.mbbanner.common.listener.c cVar, String str, String str2, boolean z10, com.mbridge.msdk.setting.l lVar) {
        this.f43233b = z10;
        this.f43235d = mBBannerView;
        this.f43247p = str2;
        this.f43248q = str;
        this.f43232a = new com.mbridge.msdk.mbbanner.common.listener.e(cVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        MBBannerView mBBannerView;
        if (this.f43242k && !this.f43243l && this.f43232a != null) {
            this.f43243l = true;
            this.D.removeCallbacks(this.E);
            CampaignEx campaignEx = this.f43234c;
            if (campaignEx != null && !campaignEx.isCallbacked()) {
                this.f43234c.setCallbacked(true);
                this.f43232a.a(this.f43252u);
                com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f43234c.getMaitve(), this.f43234c.getMaitve_src());
            }
        }
        if (this.f43242k && this.f43240i && this.f43241j && this.f43243l && this.f43234c != null && !d()) {
            boolean zA = a();
            if (!zA && (mBBannerView = this.f43235d) != null) {
                mBBannerView.postDelayed(new m(), 1000L);
            }
            if (this.f43244m && zA) {
                q0.b("BannerShowManager", "onBannerWebViewShow && transInfoToMraid");
                int[] iArr = new int[2];
                this.f43235d.getLocationInWindow(iArr);
                com.mbridge.msdk.mbbanner.common.communication.a.a(this.f43237f, iArr[0], iArr[1]);
                com.mbridge.msdk.mbbanner.common.communication.a.a(this.f43237f, iArr[0], iArr[1], this.f43235d.getWidth(), this.f43235d.getHeight());
                this.f43244m = false;
                this.f43255x = 1;
                if (!TextUtils.isEmpty(this.f43234c.getImageUrl())) {
                    com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(this.f43234c.getImageUrl());
                }
                l();
            }
            q0.b("BannerShowManager", "showSuccessed:" + this.f43234c.getId());
            CampaignEx campaignEx2 = this.f43234c;
            if (!zA) {
                campaignEx2.setReport(false);
                return;
            }
            ImageView imageView = this.f43236e;
            if (imageView == null || imageView.getVisibility() != 0) {
                List<CampaignEx> list = this.f43252u;
                if (list != null && list.size() > 0) {
                    campaignEx2 = this.f43252u.get(0);
                    boolean z10 = false;
                    int i10 = 0;
                    for (int i11 = 0; i11 < this.f43252u.size(); i11++) {
                        if (!this.f43252u.get(i11).isHasMBTplMark() && (i11 == 0 || !this.f43252u.get(i11).isReport())) {
                            a(this.f43252u.get(i11), com.mbridge.msdk.foundation.controller.c.n().d(), this.f43247p);
                            this.f43252u.get(i11).setReport(true);
                            com.mbridge.msdk.foundation.same.buffer.b.a(this.f43247p, this.f43252u.get(i11), "banner");
                            i10 = i11;
                            z10 = true;
                        }
                    }
                    if (z10) {
                        b(this.f43252u.get(i10), com.mbridge.msdk.foundation.controller.c.n().d(), this.f43247p);
                        c(this.f43252u.get(i10), com.mbridge.msdk.foundation.controller.c.n().d(), this.f43247p);
                    }
                }
            } else {
                CampaignEx campaignEx3 = this.f43234c;
                if (campaignEx3 != null) {
                    b(campaignEx3);
                    this.f43234c.setReport(true);
                    this.f43255x = 2;
                    com.mbridge.msdk.foundation.same.buffer.b.a(this.f43247p, this.f43234c, "banner");
                }
            }
            this.f43246o = true;
            if (campaignEx2 == null || this.f43232a == null || e1.a(this.f43235d, campaignEx2.getImpReportType())) {
                return;
            }
            this.f43232a.a(this.f43234c);
            try {
                CampaignEx campaignEx4 = this.f43234c;
                if (campaignEx4 != null && campaignEx4.isActiveOm()) {
                    Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
                    MBBannerWebView mBBannerWebView = this.f43237f;
                    AdSession adSessionA = com.mbridge.msdk.omsdk.b.a(contextD, mBBannerWebView, mBBannerWebView.getUrl(), this.f43234c);
                    this.B = adSessionA;
                    if (adSessionA != null) {
                        try {
                            adSessionA.registerAdView(this.f43237f);
                            ImageView imageView2 = this.f43238g;
                            if (imageView2 != null) {
                                this.B.addFriendlyObstruction(imageView2, FriendlyObstructionPurpose.CLOSE_AD, null);
                            }
                            ImageView imageView3 = this.f43236e;
                            if (imageView3 != null) {
                                this.B.addFriendlyObstruction(imageView3, FriendlyObstructionPurpose.OTHER, null);
                            }
                            this.B.start();
                        } catch (Exception e10) {
                            q0.a("OMSDK", e10.getMessage());
                        }
                    } else {
                        CampaignEx campaignEx5 = this.f43234c;
                        if (campaignEx5 != null) {
                            new com.mbridge.msdk.foundation.same.report.h(com.mbridge.msdk.foundation.controller.c.n().d()).a(campaignEx5.getRequestId(), this.f43234c.getRequestIdNotice(), this.f43234c.getId(), this.f43247p, "fetch OM failed, context null");
                        }
                    }
                }
            } catch (Exception unused) {
                CampaignEx campaignEx6 = this.f43234c;
                if (campaignEx6 != null) {
                    new com.mbridge.msdk.foundation.same.report.h(com.mbridge.msdk.foundation.controller.c.n().d()).a(campaignEx6.getRequestId(), this.f43234c.getRequestIdNotice(), this.f43234c.getId(), this.f43247p, "fetch OM failed, context null");
                }
            }
            this.D.sendEmptyMessageDelayed(1, 1000L);
            BitmapDrawable bitmapDrawableA = com.mbridge.msdk.foundation.controller.c.n().a(this.f43247p, this.f43234c.getAdType());
            if (bitmapDrawableA != null) {
                if (this.f43239h == null) {
                    this.f43239h = new ImageView(com.mbridge.msdk.foundation.controller.c.n().d());
                }
                if (this.f43239h.getVisibility() != 0) {
                    this.f43239h.setVisibility(0);
                }
                v0.a(this.f43239h, bitmapDrawableA, this.f43235d.getResources().getDisplayMetrics());
                if (this.f43239h.getParent() == null) {
                    this.f43235d.addView(this.f43239h, new ViewGroup.LayoutParams(-1, -1));
                }
                AdSession adSession = this.B;
                if (adSession != null) {
                    adSession.addFriendlyObstruction(this.f43239h, FriendlyObstructionPurpose.OTHER, null);
                }
            }
        }
    }

    private boolean q() {
        String strA = a(this.f43234c);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        if (this.f43235d != null) {
            if (this.f43237f == null) {
                try {
                    MBBannerWebView mBBannerWebView = new MBBannerWebView(com.mbridge.msdk.foundation.controller.c.n().d());
                    this.f43237f = mBBannerWebView;
                    mBBannerWebView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.f43237f.setWebViewClient(new com.mbridge.msdk.mbbanner.view.a(this.f43247p, this.f43252u, this.I));
                } catch (Throwable unused) {
                    a(com.mbridge.msdk.foundation.error.a.a(880029), 1);
                    return false;
                }
            }
            ImageView imageView = this.f43236e;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (this.f43237f.getVisibility() != 0) {
                this.f43237f.setVisibility(0);
            }
            if (this.f43237f.getParent() == null) {
                this.f43235d.addView(this.f43237f);
                a(this.f43234c.isMraid());
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("adtp", 296);
            if (TextUtils.isEmpty(this.f43234c.getBidToken())) {
                eVar.a(CampaignEx.JSON_KEY_HB, 0);
            } else {
                eVar.a(CampaignEx.JSON_KEY_HB, 1);
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f43247p, this.f43234c.getLocalRequestId());
            cVarA.a(CampaignEx.KEY_LOCAL_CHECK_STATE, eVar);
            b1.a(this.f43237f, cVarA.t(), this.f43234c.getLocalAllowTrackClick());
            if (this.f43234c.isMraid()) {
                m();
            }
            n();
            com.mbridge.msdk.mbbanner.common.communication.b bVar = new com.mbridge.msdk.mbbanner.common.communication.b(this.f43235d.getContext(), this.f43248q, this.f43247p);
            this.A = bVar;
            bVar.a(this.f43252u);
            this.A.a(this.I);
            this.A.a(this.f43256y);
            this.f43237f.setWebViewListener(this.J);
            this.f43237f.setObject(this.A);
            this.f43237f.loadUrl(strA);
            MBBannerWebView mBBannerWebView2 = this.f43237f;
            if (mBBannerWebView2 != null) {
                mBBannerWebView2.postDelayed(new i(), 1000L);
            }
        } else {
            a(com.mbridge.msdk.foundation.error.a.a(880046), 2);
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880046);
            bVar2.b(this.f43249r);
            a(bVar2);
        }
        return true;
    }

    public void a(CampaignEx campaignEx, boolean z10, String str) {
        throw null;
    }

    private synchronized boolean d() {
        boolean zIsReport;
        zIsReport = this.f43234c.isReport();
        if (!zIsReport) {
            this.f43234c.setReport(true);
        }
        return zIsReport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        ImageView imageView;
        if (this.f43233b && (imageView = this.f43238g) != null && imageView.getVisibility() == 0) {
            this.f43238g.setVisibility(8);
            this.f43238g.setOnClickListener(null);
            if (this.f43235d == null || this.f43238g.getParent() == null) {
                return;
            }
            this.f43235d.removeView(this.f43238g);
        }
    }

    private void f() {
        if (this.f43233b && this.f43238g == null) {
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.n().d());
            this.f43238g = imageView;
            imageView.setBackgroundResource(i0.a(com.mbridge.msdk.foundation.controller.c.n().d(), "mbridge_banner_close", "drawable"));
            this.f43238g.setVisibility(8);
            this.f43238g.setContentDescription(TJAdUnitConstants.String.CLOSE_BUTTON);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void g() {
        if (this.f43235d == null) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880046);
            bVar.b(this.f43249r);
            a(bVar);
            return;
        }
        MBBannerWebView mBBannerWebView = this.f43237f;
        if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
            this.f43235d.removeView(this.f43237f);
        }
        if (this.f43236e == null) {
            this.f43236e = new ImageView(com.mbridge.msdk.foundation.controller.c.n().d());
            this.f43254w = new j();
            this.f43236e.setOnClickListener(new k());
        }
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", 296);
        if (TextUtils.isEmpty(this.f43234c.getBidToken())) {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        }
        com.mbridge.msdk.mbbanner.common.report.a.a(this.f43247p, this.f43234c.getLocalRequestId()).a(CampaignEx.KEY_LOCAL_CHECK_STATE, eVar);
        b1.a(this.f43236e, this.f43234c.getLocalRequestId(), this.f43234c.getLocalAllowTrackClick(), this.f43254w);
        String imageUrl = this.f43234c.getImageUrl();
        if (!TextUtils.isEmpty(imageUrl)) {
            com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(imageUrl, new l());
            return;
        }
        com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880047);
        bVar2.b(this.f43249r);
        a(bVar2);
    }

    private void i() {
        AdSession adSession = this.B;
        if (adSession != null) {
            adSession.finish();
            this.B = null;
            q0.a("omsdk", " adSession.finish() ");
        }
    }

    private void j() {
        try {
            CampaignEx campaignEx = this.f43234c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f43247p, campaignEx.getLocalRequestId());
                cVarA.g(this.f43255x);
                cVarA.b(true);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000152", cVarA, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
            }
        } catch (Throwable th) {
            q0.b("BannerShowManager", th.getMessage());
        }
    }

    private void k() {
        try {
            CampaignEx campaignEx = this.f43234c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f43247p, campaignEx.getLocalRequestId());
                cVarA.g(this.f43255x);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("close_click_type", Integer.valueOf(this.f43250s));
                eVar.a(CampaignEx.JSON_KEY_CREATIVE_ID, Long.valueOf(this.f43234c.getCreativeId()));
                com.mbridge.msdk.mbbanner.common.report.a.a("2000069", cVarA, eVar);
            }
        } catch (Throwable th) {
            q0.b("BannerShowManager", th.getMessage());
        }
    }

    private void l() {
        try {
            CampaignEx campaignEx = this.f43234c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f43247p, campaignEx.getLocalRequestId());
                cVarA.g(this.f43255x);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000133", cVarA, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
            }
        } catch (Throwable th) {
            q0.b("BannerShowManager", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (this.f43235d == null) {
            return;
        }
        CampaignEx campaignEx = this.f43234c;
        if (campaignEx == null || campaignEx.getPrivacyButtonTemplateVisibility() == 1) {
            MBAdChoice mBAdChoice = new MBAdChoice(com.mbridge.msdk.foundation.controller.c.n().d());
            mBAdChoice.setCampaign(this.f43234c);
            mBAdChoice.setFeedbackDialogEventListener(new a());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), 6.0f), v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), 6.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            this.f43235d.addView(mBAdChoice, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        ImageView imageView;
        if (!this.f43233b || (imageView = this.f43238g) == null) {
            return;
        }
        if (imageView.getVisibility() != 0) {
            this.f43238g.setVisibility(0);
            this.f43238g.setOnClickListener(this.H);
        }
        if (this.f43238g.getParent() != null || this.f43235d == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), 12.0f), v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), 12.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        this.f43235d.addView(this.f43238g, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.f43236e != null) {
            MBBannerWebView mBBannerWebView = this.f43237f;
            if (mBBannerWebView != null) {
                mBBannerWebView.setVisibility(8);
            }
            if (this.f43236e.getVisibility() != 0) {
                this.f43236e.setVisibility(0);
            }
            this.f43255x = 2;
            if (this.f43235d != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                this.f43236e.setScaleType(ImageView.ScaleType.FIT_XY);
                if (this.f43236e.getParent() == null) {
                    this.f43235d.addView(this.f43236e, layoutParams);
                }
                a(true);
            }
        }
    }

    public void h() {
        i();
        com.mbridge.msdk.mbbanner.common.report.a.a(this.f43234c, this.f43247p);
        if (this.f43232a != null) {
            this.f43232a = null;
        }
        MBBannerWebView mBBannerWebView = this.f43237f;
        if (mBBannerWebView != null) {
            mBBannerWebView.setWebViewListener(null);
        }
        if (this.J != null) {
            this.J = null;
        }
        ImageView imageView = this.f43238g;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        ImageView imageView2 = this.f43236e;
        if (imageView2 != null) {
            imageView2.setOnClickListener(null);
        }
        MBBannerView mBBannerView = this.f43235d;
        if (mBBannerView != null) {
            mBBannerView.removeAllViews();
        }
        MBBannerWebView mBBannerWebView2 = this.f43237f;
        if (mBBannerWebView2 != null) {
            mBBannerWebView2.release();
        }
        com.mbridge.msdk.mbbanner.common.communication.b bVar = this.A;
        if (bVar != null) {
            bVar.a();
        }
        if (this.I != null) {
            this.I = null;
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f43247p);
        com.mbridge.msdk.mbbanner.common.report.a.a(this.f43247p);
    }

    public void c(boolean z10) {
        this.f43233b = z10;
    }

    private void c(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, str, it.next(), false, true);
                }
            } catch (Throwable th) {
                q0.b("BannerShowManager", th.getMessage());
            }
        }
    }

    public void b(CampaignUnit campaignUnit) {
        CampaignEx campaignExA = a(campaignUnit);
        this.f43234c = campaignExA;
        if (campaignExA == null) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880043);
            bVar.b(this.f43249r);
            a(bVar);
            return;
        }
        if (!com.mbridge.msdk.foundation.tools.h.a(campaignExA, (Context) null, this.f43235d, campaignExA.getImpReportType())) {
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880044);
            bVar2.b(this.f43249r);
            a(bVar2);
            return;
        }
        this.D.removeCallbacks(this.E);
        f();
        this.f43242k = false;
        this.f43243l = false;
        this.f43246o = false;
        if (!TextUtils.isEmpty(this.f43234c.getBannerHtml()) || !TextUtils.isEmpty(this.f43234c.getBannerUrl())) {
            com.mbridge.msdk.mbbanner.common.report.a.a(this.f43247p, this.f43234c);
        }
        this.D.postDelayed(this.E, 15000L);
        if (q()) {
            return;
        }
        if (!TextUtils.isEmpty(this.f43234c.getBannerHtml()) || !TextUtils.isEmpty(this.f43234c.getBannerUrl())) {
            a(com.mbridge.msdk.foundation.error.a.a(880048), 2);
        }
        g();
    }

    public void d(boolean z10) {
        this.f43241j = z10;
        p();
    }

    class a implements com.mbridge.msdk.foundation.feedback.a {
        a() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.n().d() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                q0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f43237f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.n().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                q0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f43237f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.n().d() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                q0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f43237f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.manager.d$d, reason: collision with other inner class name */
    class C0512d implements com.mbridge.msdk.foundation.feedback.a {
        C0512d() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            String string;
            d.this.f43235d.onPause();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.n().d() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                q0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f43237f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            String string;
            d.this.f43235d.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.n().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                q0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f43237f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            String string;
            d.this.f43235d.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.n().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                q0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f43237f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public void a(boolean z10, int i10) {
        this.f43256y = i10;
        if (i10 != 0) {
            this.f43233b = z10;
            return;
        }
        com.mbridge.msdk.setting.l lVarE = com.mbridge.msdk.setting.h.b().e(com.mbridge.msdk.foundation.controller.c.n().b(), this.f43247p);
        if (lVarE != null) {
            this.f43233b = lVarE.g() == 1;
        }
    }

    public int c() {
        return this.f43255x;
    }

    private CampaignEx a(CampaignUnit campaignUnit) {
        if (campaignUnit != null) {
            ArrayList<CampaignEx> ads = campaignUnit.getAds();
            this.f43252u = ads;
            if (ads != null && ads.size() > 0) {
                return this.f43252u.get(0);
            }
        }
        return null;
    }

    private String a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return "";
        }
        try {
            String bannerUrl = campaignEx.getBannerUrl();
            if (!TextUtils.isEmpty(bannerUrl)) {
                return bannerUrl;
            }
            String bannerHtml = campaignEx.getBannerHtml();
            File file = new File(bannerHtml);
            if (!file.exists() || !file.isFile() || !file.canRead()) {
                return bannerHtml;
            }
            return "file:////" + bannerHtml;
        } catch (Throwable th) {
            q0.b("BannerShowManager", th.getMessage());
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        k();
        MBBannerWebView mBBannerWebView = this.f43237f;
        if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
            this.f43235d.removeView(this.f43237f);
        }
        ImageView imageView = this.f43236e;
        if (imageView != null && imageView.getParent() != null) {
            this.f43236e.setVisibility(8);
            this.f43235d.removeView(this.f43236e);
        }
        ImageView imageView2 = this.f43238g;
        if (imageView2 != null && imageView2.getParent() != null) {
            this.f43235d.removeView(this.f43238g);
            this.f43238g.setVisibility(8);
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f43247p);
        ImageView imageView3 = this.f43239h;
        if (imageView3 != null && imageView3.getParent() != null) {
            this.f43235d.removeView(this.f43239h);
            this.f43239h.setVisibility(8);
        }
        BannerUtils.inserCloseId(this.f43247p, this.f43252u);
        j();
        com.mbridge.msdk.mbbanner.common.listener.c cVar = this.f43232a;
        if (cVar != null) {
            cVar.b();
        }
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar) {
        if (this.f43234c == null || d()) {
            return;
        }
        this.D.removeCallbacks(this.E);
        com.mbridge.msdk.mbbanner.common.listener.c cVar = this.f43232a;
        if (cVar != null) {
            cVar.a(bVar);
        }
    }

    private boolean a() {
        if (this.f43235d == null) {
            return false;
        }
        CampaignEx campaignEx = this.f43234c;
        return (e1.a(this.f43235d, campaignEx != null ? campaignEx.getImpReportType() : 0) || this.f43245n) ? false : true;
    }

    private void a(CampaignEx campaignEx, Context context, String str) {
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new b(context, campaignEx)).start();
            com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.f40468m);
        }
        if (TextUtils.isEmpty(str) || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().p() == null) {
            return;
        }
        com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getNativeVideoTracking().p(), false, false);
    }

    public void a(int i10, int i11, int i12, int i13) {
        if (i10 == i12 && i11 == i13) {
            return;
        }
        com.mbridge.msdk.mbbanner.common.communication.a.a((WebView) this.f43237f, i10, i11);
    }

    private void a(boolean z10) {
        if (this.f43235d != null) {
            View viewA = com.mbridge.msdk.foundation.feedback.b.b().a(this.f43247p);
            if (com.mbridge.msdk.foundation.feedback.b.b().a() && z10 && viewA != null) {
                ViewGroup viewGroup = (ViewGroup) viewA.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewA);
                }
                viewA.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewA.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.feedback.b.f42412e, com.mbridge.msdk.foundation.feedback.b.f42411d);
                }
                layoutParams.addRule(12);
                viewA.setLayoutParams(layoutParams);
                this.f43235d.addView(viewA);
            }
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f43247p, new C0512d());
            this.f43234c.setCampaignUnitId(this.f43247p);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f43247p, this.f43234c);
        }
    }

    public void b(boolean z10) {
        this.f43240i = z10;
        p();
    }

    private void b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            a(campaignEx, com.mbridge.msdk.foundation.controller.c.n().d(), this.f43247p);
            b(campaignEx, com.mbridge.msdk.foundation.controller.c.n().d(), this.f43247p);
            c(campaignEx, com.mbridge.msdk.foundation.controller.c.n().d(), this.f43247p);
        }
    }

    private void b(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getOnlyImpressionURL())) {
                    return;
                }
                com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.f40469n);
            } catch (Throwable th) {
                q0.b("BannerShowManager", th.getMessage());
            }
        }
    }

    public void a(String str) {
        this.f43249r = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i10) {
        try {
            CampaignEx campaignEx = this.f43234c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f43247p, campaignEx.getLocalRequestId());
                cVarA.g(this.f43255x);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", Integer.valueOf(i10));
                if (TextUtils.isEmpty(str)) {
                    str = "";
                }
                eVar.a("reason", str);
                cVarA.d(TextUtils.isEmpty(this.f43234c.getBannerUrl()) ? 2 : 1);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000068", cVarA, eVar);
            }
        } catch (Throwable th) {
            q0.b("BannerShowManager", th.getMessage());
        }
    }
}
