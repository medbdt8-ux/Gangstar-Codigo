package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.webkit.ProxyConfig;
import com.audiomob.sdk.data.responses.TimeValue;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.mbridge.msdk.activity.MBCommonActivity;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class a implements BrowserView.e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f43005o = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f43006a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f43009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BaseTrackingListener f43010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BrowserView f43011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CampaignEx f43012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.click.a f43013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f43014i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private JumpLoaderResult f43016k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f43019n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f43007b = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f43017l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f43018m = new RunnableC0507a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Handler f43015j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.webview.a$a, reason: collision with other inner class name */
    class RunnableC0507a implements Runnable {
        RunnableC0507a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q0.b(a.f43005o, "webview js！超时上限：" + a.this.f43006a + TimeValue.UNIT_MILLISECOND);
            if (a.this.f43013h != null && a.this.f43016k != null) {
                a.this.f43016k.setSuccess(false);
                a.this.f43016k.setUrl(a.this.f43008c);
                a.this.f43016k.setType(2);
                a.this.f43016k.setExceptionMsg("linktype 8 time out");
                a.this.f43013h.a(a.this.f43016k, a.this.f43012g, 1, false);
            }
            a aVar = a.this;
            if (aVar.b(null, aVar.f43008c) && !a.this.f43017l) {
                a.this.f43017l = true;
                a aVar2 = a.this;
                aVar2.a(aVar2.f43014i, a.this.f43008c, a.this.f43012g);
            }
            if (a.this.f43010e != null) {
                a.this.f43010e.onFinishRedirection(a.this.f43012g, a.this.f43008c);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43021a;

        b(String str) {
            this.f43021a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f43013h != null && a.this.f43016k != null) {
                a.this.f43016k.setSuccess(true);
                a.this.f43016k.setUrl(this.f43021a);
                a.this.f43016k.setType(2);
                a.this.f43013h.a(a.this.f43016k, a.this.f43012g, 1, true);
            }
            if (a.this.f43010e != null) {
                a.this.f43010e.onFinishRedirection(a.this.f43012g, this.f43021a);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43023a;

        c(String str) {
            this.f43023a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f43010e != null) {
                a.this.f43010e.onFinishRedirection(a.this.f43012g, this.f43023a);
            }
            if (a.this.f43013h == null || a.this.f43016k == null) {
                return;
            }
            a.this.f43016k.setSuccess(true);
            a.this.f43016k.setUrl(this.f43023a);
            a.this.f43016k.setType(2);
            a.this.f43013h.a(a.this.f43016k, a.this.f43012g, 1, true);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f43026b;

        d(String str, String str2) {
            this.f43025a = str;
            this.f43026b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f43010e != null) {
                a.this.f43010e.onFinishRedirection(a.this.f43012g, this.f43025a);
            }
            if (a.this.f43013h == null || a.this.f43016k == null) {
                return;
            }
            a.this.f43016k.setSuccess(false);
            a.this.f43016k.setUrl(this.f43025a);
            a.this.f43016k.setType(2);
            a.this.f43016k.setExceptionMsg(this.f43026b);
            a.this.f43013h.a(a.this.f43016k, a.this.f43012g, 1, true);
        }
    }

    public a(Context context, CampaignEx campaignEx, com.mbridge.msdk.click.a aVar, BrowserView browserView, BaseTrackingListener baseTrackingListener) {
        this.f43006a = 10000;
        this.f43016k = null;
        this.f43014i = context;
        this.f43012g = campaignEx;
        this.f43011f = browserView;
        this.f43010e = baseTrackingListener;
        g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        gVarD = gVarD == null ? h.b().a() : gVarD;
        this.f43013h = aVar;
        this.f43016k = new JumpLoaderResult();
        this.f43006a = (int) gVarD.p0();
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public void a() {
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public void onPageFinished(WebView webView, String str) {
        q0.b(f43005o, "onPageFinished1  " + str);
        if (this.f43007b) {
            this.f43019n = 0L;
            this.f43007b = false;
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new c(str));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c();
            Uri uri = Uri.parse(str);
            if ((uri.getScheme().equals(ProxyConfig.MATCH_HTTP) || uri.getScheme().equals("https")) && !this.f43017l) {
                this.f43017l = true;
                a(this.f43014i, str, this.f43012g);
            }
        }
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (this.f43019n == 0) {
            this.f43019n = System.currentTimeMillis();
            if (!this.f43009d) {
                this.f43009d = true;
                d();
            }
            this.f43017l = false;
        }
        this.f43008c = str;
        this.f43007b = true;
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        q0.d(f43005o, str);
        c();
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new d(str2, str));
        if (!b(webView, str2) || this.f43017l) {
            return;
        }
        this.f43017l = true;
        a(this.f43014i, str2, this.f43012g);
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        q0.b(f43005o, "shouldOverrideUrlLoading1  " + str);
        this.f43007b = false;
        if (u0.a.b(str) && u0.a.a(this.f43014i, str, null)) {
            this.f43017l = true;
        }
        boolean zC = c(webView, str);
        if (zC) {
            this.f43019n = 0L;
            this.f43007b = false;
            c();
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new b(str));
        }
        return zC;
    }

    private boolean c(WebView webView, String str) {
        String str2;
        try {
        } catch (Throwable th) {
            q0.b(f43005o, th.getMessage());
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!uri.getScheme().equals(ProxyConfig.MATCH_HTTP) && !uri.getScheme().equals("https")) {
            if (uri.getScheme().equals(SDKConstants.PARAM_INTENT)) {
                Intent uri2 = Intent.parseUri(str, 1);
                try {
                    str2 = uri2.getPackage();
                } catch (Throwable th2) {
                    q0.b(f43005o, th2.getMessage());
                }
                if (!TextUtils.isEmpty(str2) && this.f43014i.getPackageManager().getLaunchIntentForPackage(str2) != null) {
                    uri2.setFlags(268435456);
                    this.f43014i.startActivity(uri2);
                    this.f43017l = true;
                    return true;
                }
                try {
                    String stringExtra = uri2.getStringExtra("browser_fallback_url");
                    if (!TextUtils.isEmpty(stringExtra)) {
                        Uri uri3 = Uri.parse(str);
                        if (!uri3.getScheme().equals(ProxyConfig.MATCH_HTTP) && !uri3.getScheme().equals("https")) {
                            str = stringExtra;
                        }
                        webView.loadUrl(stringExtra);
                        return false;
                    }
                } catch (Throwable th3) {
                    q0.b(f43005o, th3.getMessage());
                }
                q0.b(f43005o, th.getMessage());
                return false;
            }
            if (com.mbridge.msdk.click.c.d(this.f43014i, str)) {
                q0.b(f43005o, "openDeepLink");
                this.f43017l = true;
                return true;
            }
        }
        return false;
    }

    private void d() {
        this.f43015j.postDelayed(this.f43018m, this.f43006a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(WebView webView, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            Uri uri = Uri.parse(str);
            if (!uri.getScheme().equals(ProxyConfig.MATCH_HTTP) && !uri.getScheme().equals("https")) {
                if (uri.getScheme().equals(SDKConstants.PARAM_INTENT)) {
                    Intent uri2 = Intent.parseUri(str, 1);
                    try {
                        String str2 = uri2.getPackage();
                        if (!TextUtils.isEmpty(str2)) {
                            if (this.f43014i.getPackageManager().getLaunchIntentForPackage(str2) != null) {
                                return false;
                            }
                        }
                    } catch (Throwable th) {
                        q0.b(f43005o, th.getMessage());
                    }
                    try {
                        String stringExtra = uri2.getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            Uri uri3 = Uri.parse(str);
                            if (!uri3.getScheme().equals(ProxyConfig.MATCH_HTTP)) {
                                if (!uri3.getScheme().equals("https")) {
                                    str = stringExtra;
                                }
                            }
                            return true;
                        }
                    } catch (Throwable th2) {
                        q0.b(f43005o, th2.getMessage());
                    }
                }
                if (com.mbridge.msdk.click.c.d(this.f43014i, str)) {
                    q0.b(f43005o, "openDeepLink");
                    return false;
                }
            }
            return true;
        } catch (Throwable th3) {
            q0.b(f43005o, th3.getMessage());
            return true;
        }
    }

    @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
    public void a(WebView webView, String str) {
        if (this.f43019n == 0) {
            this.f43019n = System.currentTimeMillis();
            if (!this.f43009d) {
                this.f43009d = true;
                d();
            }
        }
        this.f43008c = str;
        this.f43007b = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, CampaignEx campaignEx) {
        if (context == null) {
            return;
        }
        if (campaignEx != null) {
            campaignEx.getCurrentLocalRid();
        }
        try {
            int i10 = MBCommonActivity.f40086e;
            Intent intent = new Intent(context, (Class<?>) MBCommonActivity.class);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.mbridge.msdk.foundation.webview.b.f43028a.put(str, this.f43011f);
            if (u0.a.d(str)) {
                str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
            }
            intent.putExtra("url", str);
            q0.c("url", "webview url = " + str);
            intent.setFlags(805306368);
            intent.putExtra("mvcommon", campaignEx);
            context.startActivity(intent);
        } catch (Exception unused) {
            u0.a(context, str, this.f43010e, campaignEx, new ArrayList());
        }
    }

    private void c() {
        this.f43015j.removeCallbacks(this.f43018m);
    }
}
