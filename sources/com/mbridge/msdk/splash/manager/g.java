package com.mbridge.msdk.splash.manager;

import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f44662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f44663b;

    class a extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f44664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MBSplashView f44665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CampaignEx f44666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f44667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f44668e;

        a(c cVar, MBSplashView mBSplashView, CampaignEx campaignEx, String str, long j10) {
            this.f44664a = cVar;
            this.f44665b = mBSplashView;
            this.f44666c = campaignEx;
            this.f44667d = str;
            this.f44668e = j10;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i10) {
            super.a(webView, i10);
            c cVar = this.f44664a;
            if (cVar != null) {
                cVar.a(i10);
            }
            if (i10 == 1) {
                g.this.f44662a = true;
                this.f44665b.setH5Ready(true);
                com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f44666c, this.f44667d, "", this.f44668e, 1);
                com.mbridge.msdk.splash.report.a.a(1, "", this.f44667d, this.f44666c);
                return;
            }
            g.this.f44662a = false;
            this.f44665b.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(2, "readyState 2", this.f44667d, this.f44666c);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f44666c, this.f44667d, "readyState 2", this.f44668e, 3);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            c cVar = this.f44664a;
            if (cVar != null) {
                cVar.a();
            }
            g.this.f44663b = true;
            if (!this.f44666c.isHasMBTplMark()) {
                this.f44665b.setH5Ready(true);
                com.mbridge.msdk.splash.report.a.a(1, "", this.f44667d, this.f44666c);
                com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f44666c, this.f44667d, "", this.f44668e, 1);
            }
            com.mbridge.msdk.splash.signal.c.a(webView);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            c cVar = this.f44664a;
            if (cVar != null) {
                cVar.onError(str);
            }
            g.this.b();
            this.f44665b.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(2, "error code:" + i10 + str, this.f44667d, this.f44666c);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f44666c, this.f44667d, "error code:" + i10 + str, this.f44668e, 3);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            c cVar = this.f44664a;
            if (cVar != null) {
                cVar.onError(sslError.toString());
            }
            g.this.b();
            this.f44665b.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(2, "error url:" + sslError.getUrl(), this.f44667d, this.f44666c);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f44666c, this.f44667d, "error url:" + sslError.getUrl(), this.f44668e, 3);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f44670a = new g(null);
    }

    public interface c {
        void a();

        void a(int i10);

        void onError(String str);
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f44671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f44672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CampaignEx f44673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f44674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f44675e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f44676f;

        public void a(String str) {
            this.f44674d = str;
        }

        public void b(String str) {
            this.f44671a = str;
        }

        public String c() {
            return this.f44674d;
        }

        public String d() {
            return this.f44671a;
        }

        public String e() {
            return this.f44672b;
        }

        public boolean f() {
            return this.f44675e;
        }

        public CampaignEx a() {
            return this.f44673c;
        }

        public int b() {
            return this.f44676f;
        }

        public void c(String str) {
            this.f44672b = str;
        }

        public void a(CampaignEx campaignEx) {
            this.f44673c = campaignEx;
        }

        public void a(boolean z10) {
            this.f44675e = z10;
        }

        public void a(int i10) {
            this.f44676f = i10;
        }
    }

    /* synthetic */ g(a aVar) {
        this();
    }

    private g() {
        this.f44662a = false;
        this.f44663b = false;
    }

    public static g a() {
        return b.f44670a;
    }

    public void b() {
        this.f44662a = false;
        this.f44663b = false;
    }

    public void a(MBSplashView mBSplashView, d dVar, c cVar) {
        String requestId;
        if (mBSplashView == null || dVar == null) {
            return;
        }
        String strE = dVar.e();
        String strD = dVar.d();
        CampaignEx campaignExA = dVar.a();
        String strC = dVar.c();
        boolean zF = dVar.f();
        int iB = dVar.b();
        MBSplashWebview splashWebview = mBSplashView.getSplashWebview();
        if (splashWebview == null) {
            return;
        }
        com.mbridge.msdk.splash.signal.b bVar = new com.mbridge.msdk.splash.signal.b(mBSplashView.getContext(), strD, strE);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignExA);
        bVar.a(arrayList);
        bVar.a(zF ? 1 : 0);
        bVar.b(iB);
        mBSplashView.setSplashSignalCommunicationImpl(bVar);
        if (TextUtils.isEmpty(campaignExA.getRequestId())) {
            requestId = campaignExA.getRequestIdNotice();
        } else {
            requestId = campaignExA.getRequestId();
        }
        String requestId2 = splashWebview.getRequestId();
        q0.b("WebViewRenderManager", "CampaignEx RequestId = " + requestId + " WebView RequestId = " + requestId2);
        if (!TextUtils.isEmpty(requestId2) && requestId2.equals(requestId) && (this.f44662a || this.f44663b)) {
            mBSplashView.setH5Ready(true);
            if (cVar != null) {
                cVar.a(1);
                return;
            }
            return;
        }
        b();
        splashWebview.setRequestId(requestId);
        com.mbridge.msdk.splash.report.a.b(strE, campaignExA);
        long jCurrentTimeMillis = System.currentTimeMillis();
        splashWebview.setWebViewListener(new a(cVar, mBSplashView, campaignExA, strE, jCurrentTimeMillis));
        if (!splashWebview.isDestoryed()) {
            splashWebview.loadUrl(strC);
        } else {
            mBSplashView.setH5Ready(false);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), campaignExA, strE, "webview had destory", jCurrentTimeMillis, 3);
        }
    }
}
