package com.mbridge.msdk.splash.manager;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.click.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f44560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected MBSplashView f44561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected com.mbridge.msdk.splash.middle.d f44562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.mbridge.msdk.click.a f44563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f44565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f44566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected String f44567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f44568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected MBridgeIds f44569k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f44575q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f44576r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Context f44577s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ImageView f44579u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private i f44580v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AdSession f44581w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f44559a = "SplashShowManager";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f44570l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected String f44571m = "点击跳过|";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected String f44572n = "点击跳过|";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected String f44573o = "秒";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f44574p = "秒后自动关闭";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f44578t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f44582x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Handler f44583y = new HandlerC0552b(Looper.getMainLooper());

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f44584z = true;
    protected j A = new e();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.f44564f) {
                b.this.b(1);
                b.this.d(-1);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.splash.manager.b$b, reason: collision with other inner class name */
    class HandlerC0552b extends Handler {
        HandlerC0552b(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void handleMessage(@androidx.annotation.NonNull android.os.Message r9) {
            /*
                Method dump skipped, instruction units count: 242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.manager.b.HandlerC0552b.handleMessage(android.os.Message):void");
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.k();
        }
    }

    class e implements j {
        e() {
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            u0.a(campaign, b.this.f44561c);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            u0.a(campaign, b.this.f44561c);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            u0.b(campaign, b.this.f44561c);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f44590a;

        f(int i10) {
            this.f44590a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f44590a);
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f44592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f44593b;

        g(Context context, CampaignEx campaignEx) {
            this.f44592a = context;
            this.f44593b = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(this.f44592a)).b(this.f44593b.getId());
            } catch (Exception unused) {
                q0.b("SplashShowManager", "campain can't insert db");
            }
        }
    }

    class h implements com.mbridge.msdk.foundation.feedback.a {
        h() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            b.this.f();
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            b.this.g();
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            b.this.g();
        }
    }

    private class i implements com.mbridge.msdk.splash.middle.a {
        private i() {
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void a(CampaignEx campaignEx) {
            b.this.b(campaignEx, false, "");
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void close() {
            b.this.b(1);
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void toggleCloseBtn(int i10) {
            MBSplashView mBSplashView = b.this.f44561c;
            if (mBSplashView != null) {
                mBSplashView.changeCloseBtnState(i10);
            }
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void triggerCloseBtn(Object obj, String str) {
            b.this.b(1);
        }

        /* synthetic */ i(b bVar, a aVar) {
            this();
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void a(int i10) {
            q0.b("SplashShowManager", "resetCountdown" + i10);
            b bVar = b.this;
            bVar.f44570l = i10;
            bVar.f44583y.removeMessages(1);
            b.this.f44583y.sendEmptyMessageDelayed(1, 1000L);
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void a(boolean z10) {
            if (z10) {
                b.this.f44583y.removeMessages(1);
            }
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void a(boolean z10, String str) {
            try {
                if (b.this.f44562d != null) {
                    if (TextUtils.isEmpty(str)) {
                        b bVar = b.this;
                        bVar.f44562d.a(bVar.f44569k);
                    } else {
                        CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(b.this.f44560b));
                        campaignWithBackData.setClickTempSource(2);
                        campaignWithBackData.setClickType(2);
                        campaignWithBackData.setTriggerClickSource(2);
                        campaignWithBackData.setClickURL(str);
                        b.this.b(campaignWithBackData, true, str);
                    }
                }
            } catch (Exception e10) {
                q0.b("SplashShowManager", e10.getMessage());
            }
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void a(int i10, int i11) {
            if (i10 == 1) {
                b.this.f44583y.removeMessages(1);
            }
            if (i10 == 2) {
                b bVar = b.this;
                bVar.f44570l = i11;
                bVar.f44583y.removeMessages(1);
                b.this.f44583y.sendEmptyMessageDelayed(1, 1000L);
            }
        }
    }

    public b(Context context, String str, String str2) {
        this.f44567i = str2;
        this.f44568j = str;
        this.f44569k = new MBridgeIds(str, str2);
        this.f44577s = context;
        if (this.f44565g == null) {
            TextView textView = new TextView(context);
            this.f44565g = textView;
            textView.setGravity(1);
            this.f44565g.setTextIsSelectable(false);
            this.f44565g.setPadding(v0.a(context, 5.0f), v0.a(context, 5.0f), v0.a(context, 5.0f), v0.a(context, 5.0f));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f44565g.getLayoutParams();
            this.f44565g.setLayoutParams(layoutParams == null ? new RelativeLayout.LayoutParams(v0.a(context, 100.0f), v0.a(context, 50.0f)) : layoutParams);
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i() {
        MBSplashView mBSplashView;
        try {
            if (this.f44560b == null) {
                return;
            }
            this.f44576r = true;
            if (this.f44562d != null && (mBSplashView = this.f44561c) != null) {
                if (mBSplashView.getContext() != null && (this.f44561c.getContext() instanceof Activity) && ((Activity) this.f44561c.getContext()).isFinishing()) {
                    q0.a("SplashShowManager", "Activity is finishing");
                }
                if (this.f44561c.isShown()) {
                    this.f44562d.b(this.f44569k);
                } else {
                    this.f44562d.a(this.f44569k, "SplashView or container is not visibility");
                }
            }
            if (!this.f44560b.isReport()) {
                MBSplashView mBSplashView2 = this.f44561c;
                if (mBSplashView2 == null || mBSplashView2.isDynamicView()) {
                    a(this.f44560b);
                } else {
                    b(this.f44560b);
                }
                com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f44560b, this.f44567i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void j() {
        String str;
        if (this.f44564f) {
            str = this.f44572n + this.f44570l + this.f44573o;
        } else {
            str = this.f44570l + this.f44574p;
        }
        this.f44565g.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        MBSplashView mBSplashView;
        MBSplashWebview splashWebview;
        View splashWebview2 = this.f44561c.getSplashWebview();
        if (splashWebview2 == null) {
            splashWebview2 = this.f44561c.getSplashNativeView();
        }
        l lVarA = com.mbridge.msdk.foundation.tools.h.a(splashWebview2, this.f44560b.getImpReportType());
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f44560b);
        if (lVarA.a()) {
            com.mbridge.msdk.foundation.tools.h.a(arrayList, lVarA);
        } else if (this.f44584z) {
            this.f44584z = false;
            this.f44561c.postDelayed(new c(), 200L);
            return;
        } else {
            com.mbridge.msdk.foundation.tools.h.a(arrayList, lVarA);
            if (this.f44560b.getLocalCheckShow() == 1) {
                a("ad env is not available");
                return;
            }
        }
        CampaignEx campaignEx = this.f44560b;
        if (campaignEx != null && campaignEx.isActiveOm() && (mBSplashView = this.f44561c) != null && (splashWebview = mBSplashView.getSplashWebview()) != null) {
            try {
                AdSession adSessionA = com.mbridge.msdk.omsdk.b.a(com.mbridge.msdk.foundation.controller.c.n().d(), splashWebview, splashWebview.getUrl(), this.f44560b);
                this.f44581w = adSessionA;
                if (adSessionA != null) {
                    splashWebview.setAdSession(adSessionA);
                    this.f44581w.registerAdView(splashWebview);
                    this.f44581w.start();
                }
                q0.a("OMSDK", "adSession.start()");
            } catch (Throwable th) {
                q0.a("OMSDK", th.getMessage());
                CampaignEx campaignEx2 = this.f44560b;
                if (campaignEx2 != null) {
                    String requestId = campaignEx2.getRequestId();
                    String requestIdNotice = this.f44560b.getRequestIdNotice();
                    String id2 = this.f44560b.getId();
                    new com.mbridge.msdk.foundation.same.report.h(splashWebview.getContext()).a(requestId, requestIdNotice, id2, this.f44567i, "fetch OM failed, exception" + th.getMessage());
                }
            }
        }
        com.mbridge.msdk.splash.manager.d.b(this.f44567i);
        this.f44583y.removeMessages(1);
        this.f44583y.sendEmptyMessageDelayed(1, 1000L);
        this.f44583y.sendEmptyMessageDelayed(2, 1000L);
        b();
        if (!this.f44560b.isMraid()) {
            a();
        }
        com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f44560b.getMaitve(), this.f44560b.getMaitve_src());
        try {
            BitmapDrawable bitmapDrawableA = com.mbridge.msdk.foundation.controller.c.n().a(this.f44567i, this.f44560b.getAdType());
            if (bitmapDrawableA != null) {
                if (this.f44579u == null) {
                    this.f44579u = new ImageView(com.mbridge.msdk.foundation.controller.c.n().d());
                }
                if (this.f44579u.getVisibility() != 0) {
                    this.f44579u.setVisibility(0);
                }
                v0.a(this.f44579u, bitmapDrawableA, this.f44561c.getResources().getDisplayMetrics());
                if (this.f44579u.getParent() == null) {
                    this.f44561c.addView(this.f44579u, new ViewGroup.LayoutParams(-1, -1));
                }
                AdSession adSession = this.f44581w;
                if (adSession != null) {
                    adSession.addFriendlyObstruction(this.f44579u, FriendlyObstructionPurpose.OTHER, null);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void b(CampaignEx campaignEx, boolean z10, String str) {
        throw null;
    }

    public void g() {
        MBSplashView mBSplashView;
        Handler handler;
        this.f44578t = true;
        if (this.f44561c != null && this.f44570l > 0 && (handler = this.f44583y) != null) {
            handler.removeMessages(1);
            View splashWebview = this.f44561c.getSplashWebview();
            if (splashWebview == null) {
                splashWebview = this.f44561c.getSplashNativeView();
            }
            CampaignEx campaignEx = this.f44560b;
            if (campaignEx != null ? com.mbridge.msdk.foundation.tools.h.b(campaignEx, null, splashWebview, campaignEx.getImpReportType()) : true) {
                this.f44583y.sendEmptyMessageDelayed(1, 1000L);
            }
        }
        if (com.mbridge.msdk.foundation.feedback.b.f42413f || (mBSplashView = this.f44561c) == null) {
            return;
        }
        mBSplashView.onResume();
        MBSplashWebview splashWebview2 = this.f44561c.getSplashWebview();
        if (splashWebview2 == null || splashWebview2.isDestoryed()) {
            return;
        }
        com.mbridge.msdk.splash.signal.c.a(splashWebview2, "onSystemPause", "");
    }

    public void h() {
        if (this.f44562d != null) {
            this.f44562d = null;
        }
        if (this.f44580v != null) {
            this.f44580v = null;
        }
        if (this.f44582x != null) {
            this.f44582x = null;
        }
        MBSplashView mBSplashView = this.f44561c;
        if (mBSplashView != null) {
            mBSplashView.destroy();
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f44567i);
    }

    private void e() {
        Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
        if (contextD != null) {
            String strI = com.mbridge.msdk.foundation.controller.c.n().i();
            int identifier = contextD.getResources().getIdentifier("mbridge_splash_count_time_can_skip", TypedValues.Custom.S_STRING, strI);
            int identifier2 = contextD.getResources().getIdentifier("mbridge_splash_count_time_can_skip_not", TypedValues.Custom.S_STRING, strI);
            int identifier3 = contextD.getResources().getIdentifier("mbridge_splash_count_time_can_skip_s", TypedValues.Custom.S_STRING, strI);
            this.f44572n = contextD.getResources().getString(identifier);
            String string = contextD.getResources().getString(identifier2);
            this.f44574p = string;
            this.f44571m = string;
            this.f44573o = contextD.getResources().getString(identifier3);
            this.f44565g.setBackgroundResource(contextD.getResources().getIdentifier("mbridge_splash_close_bg", "drawable", com.mbridge.msdk.foundation.controller.c.n().i()));
            this.f44565g.setTextColor(contextD.getResources().getColor(contextD.getResources().getIdentifier("mbridge_splash_count_time_skip_text_color", "color", strI)));
        }
    }

    public void c(int i10) {
        this.f44570l = i10;
    }

    public String d() {
        CampaignEx campaignEx = this.f44560b;
        return (campaignEx == null || campaignEx.getRequestId() == null) ? "" : this.f44560b.getRequestId();
    }

    public void f() {
        Handler handler;
        this.f44578t = false;
        if (this.f44561c != null && this.f44570l > 0 && (handler = this.f44583y) != null) {
            handler.removeMessages(1);
        }
        MBSplashView mBSplashView = this.f44561c;
        if (mBSplashView != null) {
            mBSplashView.onPause();
            MBSplashWebview splashWebview = this.f44561c.getSplashWebview();
            if (splashWebview == null || splashWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.splash.signal.c.a(splashWebview, "onSystemPause", "");
        }
    }

    public String c() {
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = this.f44560b;
        if (campaignEx != null) {
            arrayList.add(campaignEx);
        }
        return com.mbridge.msdk.foundation.same.c.b(arrayList);
    }

    private void b(CampaignEx campaignEx) {
        if (campaignEx.isHasMBTplMark()) {
            return;
        }
        a(campaignEx, com.mbridge.msdk.foundation.controller.c.n().d(), this.f44567i);
        campaignEx.setReport(true);
        com.mbridge.msdk.foundation.same.buffer.b.a(this.f44567i, campaignEx, "splash");
        b(campaignEx, com.mbridge.msdk.foundation.controller.c.n().d(), this.f44567i);
        c(campaignEx, com.mbridge.msdk.foundation.controller.c.n().d(), this.f44567i);
    }

    public void a(com.mbridge.msdk.splash.middle.d dVar) {
        this.f44562d = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i10) {
        MBSplashView mBSplashView = this.f44561c;
        if (mBSplashView != null) {
            mBSplashView.updateCountdown(i10);
            if (this.f44561c.getSplashSignalCommunicationImpl() != null) {
                this.f44561c.getSplashSignalCommunicationImpl().c(i10);
            }
        }
        if (i10 < 0) {
            this.f44570l = i10;
            return;
        }
        com.mbridge.msdk.splash.middle.d dVar = this.f44562d;
        if (dVar != null) {
            dVar.a(this.f44569k, i10 * 1000);
        }
        if (this.f44566h == null) {
            j();
        }
    }

    public void a(ViewGroup viewGroup) {
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this.f44582x);
        }
        this.f44566h = viewGroup;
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
                q0.b("SplashShowManager", th.getMessage());
            }
        }
    }

    public void a(CampaignEx campaignEx, MBSplashView mBSplashView) {
        a(this.f44564f);
        this.f44560b = campaignEx;
        this.f44561c = mBSplashView;
        com.mbridge.msdk.splash.signal.b splashSignalCommunicationImpl = mBSplashView.getSplashSignalCommunicationImpl();
        if (splashSignalCommunicationImpl == null) {
            splashSignalCommunicationImpl = new com.mbridge.msdk.splash.signal.b(mBSplashView.getContext(), this.f44568j, this.f44567i);
            ArrayList arrayList = new ArrayList();
            arrayList.add(campaignEx);
            splashSignalCommunicationImpl.a(arrayList);
        }
        splashSignalCommunicationImpl.b(this.f44570l);
        splashSignalCommunicationImpl.a(this.f44564f ? 1 : 0);
        if (this.f44580v == null) {
            this.f44580v = new i(this, null);
        }
        splashSignalCommunicationImpl.a(this.f44580v);
        mBSplashView.setSplashSignalCommunicationImpl(splashSignalCommunicationImpl);
        boolean zIsHasMBTplMark = campaignEx.isHasMBTplMark();
        View view = this.f44566h;
        if (view == null) {
            if (zIsHasMBTplMark) {
                this.f44565g.setVisibility(8);
            }
            j();
            a(this.f44565g);
            mBSplashView.setCloseView(this.f44565g);
        } else {
            if (zIsHasMBTplMark) {
                view.setVisibility(8);
            }
            a(this.f44566h);
            mBSplashView.setCloseView(this.f44566h);
        }
        b1.a(mBSplashView.getSplashWebview() != null ? mBSplashView.getSplashWebview() : mBSplashView.getSplashNativeView(), this.f44560b.getLocalRequestId(), this.f44560b.getLocalAllowTrackClick(), mBSplashView.getAllowClickSplashTouchListener());
        mBSplashView.show(campaignEx);
        this.f44584z = true;
        k();
    }

    class d implements com.mbridge.msdk.foundation.feedback.a {
        d() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            String string;
            b.this.f();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.n().d() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                q0.b("SplashShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) b.this.f44561c.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            String string;
            b.this.g();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.n().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                q0.b("SplashShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) b.this.f44561c.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            String string;
            b.this.g();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.n().d() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                q0.b("SplashShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) b.this.f44561c.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    protected void b(int i10) {
        CampaignEx campaignEx;
        MBSplashWebview splashWebview;
        MBSplashView mBSplashView = this.f44561c;
        if (mBSplashView != null && (splashWebview = mBSplashView.getSplashWebview()) != null) {
            splashWebview.finishAdSession();
        }
        if (this.f44583y != null && (campaignEx = this.f44560b) != null && campaignEx.isActiveOm()) {
            this.f44583y.postDelayed(new f(i10), 1500L);
        } else {
            a(i10);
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
                q0.b("SplashShowManager", th.getMessage());
            }
        }
    }

    public void b() {
        MBSplashView mBSplashView;
        Context context;
        CampaignEx campaignEx = this.f44560b;
        if (campaignEx == null || campaignEx.getPrivacyButtonTemplateVisibility() != 1 || (mBSplashView = this.f44561c) == null || mBSplashView.getSplashWebview() == null || this.f44561c.isDynamicView() || !this.f44560b.isMraid() || (context = this.f44561c.getContext()) == null) {
            return;
        }
        try {
            int iA = i0.a(context, "mbridge_splash_notice", "drawable");
            int iA2 = v0.a(context, 35.0f);
            int iA3 = v0.a(context, 9.0f);
            ImageView imageView = new ImageView(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA2, iA2);
            layoutParams.addRule(9);
            layoutParams.addRule(10);
            layoutParams.setMargins(iA3, iA3, iA3, iA3);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setBackgroundResource(iA);
            v0.a(3, imageView, this.f44560b, context, true, new h());
            this.f44561c.addView(imageView);
        } catch (Throwable th) {
            q0.b("SplashShowManager", th.getMessage());
        }
    }

    private void a() {
        RelativeLayout.LayoutParams layoutParams;
        CampaignEx campaignEx = this.f44560b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.f44567i);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f44567i, 3);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f44567i, this.f44560b);
        }
        if (com.mbridge.msdk.foundation.feedback.b.b().a()) {
            MBSplashView mBSplashView = this.f44561c;
            if (mBSplashView == null || !mBSplashView.isDynamicView()) {
                com.mbridge.msdk.foundation.feedback.b.b().a(this.f44567i, new d());
                FeedBackButton feedBackButtonA = com.mbridge.msdk.foundation.feedback.b.b().a(this.f44567i);
                if (feedBackButtonA != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) feedBackButtonA.getLayoutParams();
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        layoutParams = null;
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.feedback.b.f42412e, com.mbridge.msdk.foundation.feedback.b.f42411d);
                    }
                    layoutParams.topMargin = v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), 10.0f);
                    layoutParams.leftMargin = v0.a(com.mbridge.msdk.foundation.controller.c.n().d(), 10.0f);
                    ViewGroup viewGroup = (ViewGroup) feedBackButtonA.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(feedBackButtonA);
                    }
                    MBSplashView mBSplashView2 = this.f44561c;
                    if (mBSplashView2 != null) {
                        mBSplashView2.addView(feedBackButtonA, layoutParams);
                    }
                }
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        b(campaignEx, com.mbridge.msdk.foundation.controller.c.n().d(), this.f44567i);
        a(campaignEx, com.mbridge.msdk.foundation.controller.c.n().d(), this.f44567i);
        c(campaignEx, com.mbridge.msdk.foundation.controller.c.n().d(), this.f44567i);
        campaignEx.setReport(true);
        com.mbridge.msdk.foundation.same.buffer.b.a(this.f44567i, campaignEx, "splash");
    }

    private void a(String str) {
        com.mbridge.msdk.splash.middle.d dVar = this.f44562d;
        if (dVar != null) {
            dVar.a(this.f44569k, "web show failed:" + str);
        }
        MBSplashView mBSplashView = this.f44561c;
        if (mBSplashView == null || mBSplashView.getParent() == null || !(this.f44561c.getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) this.f44561c.getParent()).removeView(this.f44561c);
    }

    public void a(boolean z10) {
        this.f44564f = z10;
        if (z10) {
            this.f44571m = this.f44572n;
        } else {
            this.f44571m = this.f44574p;
        }
    }

    protected void a(CampaignEx campaignEx, boolean z10, String str) {
        if (this.f44563e == null) {
            com.mbridge.msdk.click.a aVar = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f44567i);
            this.f44563e = aVar;
            aVar.a(this.A);
        }
        campaignEx.setCampaignUnitId(this.f44567i);
        this.f44563e.a(campaignEx);
        if (!this.f44560b.isReportClick()) {
            this.f44560b.setReportClick(true);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), campaignEx);
        }
        com.mbridge.msdk.splash.middle.d dVar = this.f44562d;
        if (dVar != null) {
            dVar.a(this.f44569k);
            b(3);
        }
        if (!z10 || TextUtils.isEmpty(str)) {
            return;
        }
        com.mbridge.msdk.splash.report.a.a(campaignEx, this.f44567i, str);
    }

    private void a(View view) {
        if (view != null) {
            view.setOnClickListener(this.f44582x);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        MBSplashView mBSplashView;
        try {
            com.mbridge.msdk.splash.middle.d dVar = this.f44562d;
            if (dVar != null) {
                dVar.a(this.f44569k, i10);
                this.f44562d = null;
                com.mbridge.msdk.splash.report.a.a(this.f44567i, this.f44560b);
            }
            ImageView imageView = this.f44579u;
            if (imageView != null && imageView.getParent() != null && (mBSplashView = this.f44561c) != null) {
                mBSplashView.removeView(this.f44579u);
                this.f44579u.setVisibility(8);
            }
            this.f44576r = false;
            com.mbridge.msdk.splash.report.a.a(this.f44567i, i10, this.f44560b);
            Handler handler = this.f44583y;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Exception e10) {
            q0.b("SplashShowManager", e10.getMessage());
        }
    }

    private void a(CampaignEx campaignEx, Context context, String str) {
        com.mbridge.msdk.foundation.controller.c.n().a(context);
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new g(context, campaignEx)).start();
            com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.f40468m);
        }
        if (TextUtils.isEmpty(str) || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().p() == null) {
            return;
        }
        com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getNativeVideoTracking().p(), false, false);
    }
}
