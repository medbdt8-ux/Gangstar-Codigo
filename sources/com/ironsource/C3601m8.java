package com.ironsource;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.C3411b4;
import com.ironsource.H8;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.controller.k;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.m8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3601m8 implements H8 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f37736g = "loadWithUrl | webView is not null";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f37737h = "m8";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f37738i = "file://";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f37740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebView f37741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C3567k8 f37742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C3483f8 f37743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f37744f;

    /* JADX INFO: renamed from: com.ironsource.m8$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f37745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f37746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f37747c;

        a(String str, JSONObject jSONObject, String str2) {
            this.f37745a = str;
            this.f37746b = jSONObject;
            this.f37747c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3601m8.this.f37741c != null) {
                C3789x8.a(Xd.f36097q, new C3704s8().a(D5.A, C3601m8.f37736g).a());
            }
            try {
                C3601m8.this.b(this.f37745a);
                C3601m8.this.f37741c.loadUrl(C3601m8.this.a(this.f37746b.getString("urlForWebView")));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", C3601m8.this.f37739a);
                C3601m8.this.f37742d.a(this.f37747c, jSONObject);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                C3601m8.this.b(this.f37745a, e10.getMessage());
                C3789x8.a(Xd.f36097q, new C3704s8().a(D5.A, e10.getMessage()).a());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m8$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f37749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f37750b;

        b(String str, String str2) {
            this.f37749a = str;
            this.f37750b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebView webView = C3601m8.this.f37741c;
                if (webView != null) {
                    webView.destroy();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", C3601m8.this.f37739a);
                C3567k8 c3567k8 = C3601m8.this.f37742d;
                if (c3567k8 != null) {
                    c3567k8.a(this.f37749a, jSONObject);
                    C3601m8.this.f37742d.b();
                }
                C3601m8 c3601m8 = C3601m8.this;
                c3601m8.f37742d = null;
                c3601m8.f37744f = null;
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                Log.e(C3601m8.f37737h, "performCleanup | could not destroy ISNAdView webView ID: " + C3601m8.this.f37739a);
                C3789x8.a(Xd.f36098r, new C3704s8().a(D5.A, e10.getMessage()).a());
                C3601m8.this.b(this.f37750b, e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m8$c */
    class c implements H8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f37752a;

        c(String str) {
            this.f37752a = str;
        }

        @Override // com.ironsource.H8.a
        public void a(String str) {
            Logger.i(C3601m8.f37737h, "ISNAdViewWebPresenter | WebViewClient | reportOnError: " + str);
            C3601m8.this.b(this.f37752a, str);
        }

        @Override // com.ironsource.H8.a
        public void b(String str) {
            Logger.i(C3601m8.f37737h, "ISNAdViewWebPresenter | WebViewClient | onRenderProcessGone: " + str);
            try {
                ((ViewGroup) C3601m8.this.f37741c.getParent()).removeView(C3601m8.this.f37741c);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            C3601m8.this.d();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m8$d */
    private class d extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(C3601m8.this.new d());
            webView2.setWebViewClient(new e());
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.i("onCreateWindow", "onCreateWindow");
            return true;
        }

        private d() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m8$e */
    private class e extends WebViewClient {
        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.e(C3601m8.f37737h, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Context context = webView.getContext();
            Intent intentA = new OpenUrlActivity.e(new k.c()).a(str).b(false).a(context);
            intentA.addFlags(268435456);
            context.startActivity(intentA);
            return true;
        }

        private e() {
        }
    }

    public C3601m8(InterfaceC3534i8 interfaceC3534i8, Context context, String str, C3483f8 c3483f8) {
        this.f37744f = context;
        C3567k8 c3567k8 = new C3567k8();
        this.f37742d = c3567k8;
        c3567k8.g(str);
        this.f37739a = str;
        this.f37742d.a(interfaceC3534i8);
        this.f37743e = c3483f8;
    }

    @Override // com.ironsource.H8
    public WebView getPresentingView() {
        return this.f37741c;
    }

    @JavascriptInterface
    public void handleMessageFromAd(String str) {
        this.f37742d.c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void d() {
        a("", "");
    }

    public String a() {
        return this.f37739a;
    }

    public C3567k8 b() {
        return this.f37742d;
    }

    public C3483f8 c() {
        return this.f37743e;
    }

    public void e(String str) {
        this.f37740b = str;
    }

    private String d(String str) {
        String strSubstring = str.substring(str.indexOf("/") + 1);
        return strSubstring.substring(strSubstring.indexOf("/"));
    }

    @Override // com.ironsource.H8
    public void a(JSONObject jSONObject, String str, String str2) {
        try {
            this.f37742d.e(str);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            Logger.i(f37737h, "sendHandleGetViewVisibility fail with reason: " + e10.getMessage());
        }
    }

    @Override // com.ironsource.H8
    public void b(JSONObject jSONObject, String str, String str2) {
        S7.f35745a.d(new a(str2, jSONObject, str));
    }

    @Override // com.ironsource.H8
    public void c(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            this.f37742d.a(jSONObject.getString("params"), str, str2);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            Logger.i(f37737h, "sendMessageToAd fail message: " + e10.getMessage());
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"AddJavascriptInterface"})
    public void b(String str) {
        Logger.i(f37737h, "ISNAdViewWebPresenter | createWebView");
        WebView webView = new WebView(this.f37744f);
        this.f37741c = webView;
        webView.addJavascriptInterface(new C3550j8(this), C3500g8.f37199e);
        this.f37741c.setWebViewClient(new C3584l8(new c(str)));
        this.f37741c.setWebChromeClient(new d());
        Ag.a(this.f37741c);
        this.f37742d.a(this.f37741c);
    }

    @Override // com.ironsource.H8
    public synchronized void a(String str, String str2) {
        if (this.f37744f == null) {
            return;
        }
        Logger.i(f37737h, "performCleanup");
        S7.f35745a.d(new b(str, str2));
    }

    private boolean c(String str) {
        return str.startsWith(".");
    }

    @Override // com.ironsource.H8
    public void a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            b(str3, C3411b4.c.D);
            return;
        }
        Logger.i(f37737h, "trying to perform WebView Action: " + str);
        try {
            if (str.equals(C3411b4.i.f36681t0)) {
                this.f37741c.onPause();
                this.f37742d.f(str2);
            } else if (str.equals(C3411b4.i.f36683u0)) {
                this.f37741c.onResume();
                this.f37742d.f(str2);
            } else {
                b(str3, C3411b4.c.C);
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            b(str3, C3411b4.c.E);
        }
    }

    public void b(String str, String str2) {
        C3567k8 c3567k8 = this.f37742d;
        if (c3567k8 != null) {
            c3567k8.a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        if (!c(str)) {
            return str;
        }
        return "file://" + this.f37740b + d(str);
    }
}
