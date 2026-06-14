package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.ironsource.adqualitysdk.sdk.i.bb;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class jp implements jk {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static Map<WebView, jp> f2828 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f2829;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private jt f2830;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Set<jk> f2831 = new HashSet();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jp$1, reason: invalid class name */
    final class AnonymousClass1 extends WebChromeClient {

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private boolean f2833 = false;

        AnonymousClass1() {
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            jp.this.mo4862(webView, str2);
            return false;
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i10) {
            if (i10 != 100 || this.f2833) {
                return;
            }
            this.f2833 = true;
            jp.this.mo4864(webView);
        }
    }

    private jp(WebView webView, String str) {
        this.f2829 = str;
        jt jtVar = new jt(webView);
        this.f2830 = jtVar;
        jtVar.m7321(new AnonymousClass4());
        this.f2830.m7320(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static jp m7293(WebView webView, String str) {
        jp jpVar = f2828.get(webView);
        if (jpVar != null) {
            return jpVar;
        }
        jp jpVar2 = new jp(webView, str);
        f2828.put(webView, jpVar2);
        return jpVar2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final boolean m7295() {
        return this.f2830.m7323();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m7298() {
        this.f2830.m7320(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7301() {
        this.f2830.m7321(new AnonymousClass4());
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jp$4, reason: invalid class name */
    final class AnonymousClass4 extends WebViewClient {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private boolean f2835 = false;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private boolean f2836 = false;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private String f2834 = null;

        AnonymousClass4() {
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private boolean m7302(WebView webView) {
            if (this.f2835 && this.f2836) {
                return true;
            }
            return (webView.getOriginalUrl() == null || this.f2834 == null || webView.getOriginalUrl().equals(this.f2834)) ? false : true;
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            jp.this.mo4864(webView);
            this.f2835 = false;
            this.f2836 = true;
            if (this.f2834 == null) {
                this.f2834 = webView.getOriginalUrl();
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            jp.this.mo4864(webView);
            this.f2835 = true;
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (m7303(webView, str)) {
                return true;
            }
            if (this.f2834 == null) {
                this.f2834 = webView.getOriginalUrl();
            }
            jp.this.mo4863(webView, str, m7302(webView));
            this.f2836 = true;
            this.f2835 = false;
            return false;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private boolean m7303(WebView webView, String str) {
            if (!str.startsWith(jp.this.f2829)) {
                return false;
            }
            this.f2834 = webView.getOriginalUrl();
            String strSubstring = str.substring(jp.this.f2829.length());
            jp jpVar = jp.this;
            jpVar.mo4865(webView, jpVar.f2829, strSubstring);
            return true;
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 24)
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.jk
    /* JADX INFO: renamed from: ﻐ */
    public final void mo4863(WebView webView, String str, boolean z10) {
        for (jk jkVar : new HashSet(this.f2831)) {
            if (jkVar != null) {
                jkVar.mo4863(webView, str, z10);
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m7300(jk jkVar) {
        this.f2831.add(jkVar);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final WebView m7299() {
        return this.f2830.m7319();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m7297(jk jkVar) {
        this.f2831.remove(jkVar);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.jk
    /* JADX INFO: renamed from: ｋ */
    public final void mo4865(WebView webView, String str, String str2) {
        for (jk jkVar : new HashSet(this.f2831)) {
            if (jkVar != null) {
                jkVar.mo4865(webView, str, str2);
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.jk
    /* JADX INFO: renamed from: ﻐ */
    public final void mo4862(WebView webView, String str) {
        for (jk jkVar : new HashSet(this.f2831)) {
            if (jkVar != null) {
                jkVar.mo4862(webView, str);
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final bb.e m7296() {
        return this.f2830.m7322();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.jk
    /* JADX INFO: renamed from: ﻛ */
    public final void mo4864(WebView webView) {
        for (jk jkVar : new HashSet(this.f2831)) {
            if (jkVar != null) {
                jkVar.mo4864(webView);
            }
        }
    }
}
