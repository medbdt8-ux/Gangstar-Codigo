package com.ironsource.sdk.controller;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.view.InputDeviceCompat;
import com.ironsource.Be;
import com.ironsource.C3411b4;
import com.ironsource.C3451da;
import com.ironsource.C3633o4;
import com.ironsource.InterfaceC3508h;
import com.ironsource.O3;
import com.ironsource.P9;
import com.ironsource.Wf;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class OpenUrlActivity extends Activity {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f38987j = "OpenUrlActivity";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f38988k = SDKUtils.generateViewId();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f38989l = SDKUtils.generateViewId();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v f38991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ProgressBar f38992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f38993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RelativeLayout f38994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f38995f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f38990a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f38996g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f38997h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Runnable f38998i = new b();

    class a implements View.OnSystemUiVisibilityChangeListener {
        a() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i10) {
            if ((i10 & InputDeviceCompat.SOURCE_TOUCHSCREEN) == 0) {
                OpenUrlActivity openUrlActivity = OpenUrlActivity.this;
                openUrlActivity.f38996g.removeCallbacks(openUrlActivity.f38998i);
                OpenUrlActivity openUrlActivity2 = OpenUrlActivity.this;
                openUrlActivity2.f38996g.postDelayed(openUrlActivity2.f38998i, 500L);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenUrlActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(OpenUrlActivity.this.f38997h));
        }
    }

    private class c extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            OpenUrlActivity.this.f38992c.setVisibility(4);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            OpenUrlActivity.this.f38992c.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            v vVar;
            super.onReceivedError(webView, i10, str, str2);
            try {
                O3 featureFlagCatchUrlError = FeaturesManager.getInstance().getFeatureFlagCatchUrlError();
                if (featureFlagCatchUrlError.b()) {
                    if (featureFlagCatchUrlError.e() && (vVar = OpenUrlActivity.this.f38991b) != null) {
                        vVar.d(str, str2);
                    }
                    if (featureFlagCatchUrlError.d()) {
                        OpenUrlActivity.this.finish();
                    }
                }
            } catch (Throwable th) {
                C3633o4.d().a(th);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.e(OpenUrlActivity.f38987j, "Chromium process crashed - detail.didCrash():" + renderProcessGoneDetail.didCrash());
            OpenUrlActivity.this.finish();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!new Be(str, C3451da.e().d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().b()).a()) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            try {
                Wf.a(OpenUrlActivity.this, str);
                OpenUrlActivity.this.f38991b.z();
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                StringBuilder sb2 = new StringBuilder();
                if (e10 instanceof ActivityNotFoundException) {
                    sb2.append(C3411b4.c.f36573x);
                } else {
                    sb2.append(C3411b4.c.f36574y);
                }
                v vVar = OpenUrlActivity.this.f38991b;
                if (vVar != null) {
                    vVar.d(sb2.toString(), str);
                }
            }
            OpenUrlActivity.this.finish();
            return true;
        }

        private c() {
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final String f39002a = "is_store";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final String f39003b = "external_url";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final String f39004c = "secondary_web_view";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final String f39005d = "immersive";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final String f39006e = "no activity to handle url";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final String f39007f = "activity failed to open with unspecified reason";

        private d() {
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC3508h f39008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f39009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f39010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f39011d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f39012e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f39013f = false;

        public e(InterfaceC3508h interfaceC3508h) {
            this.f39008a = interfaceC3508h;
        }

        @NotNull
        e a(int i10) {
            this.f39009b = i10;
            return this;
        }

        @NotNull
        public e b(boolean z10) {
            this.f39011d = z10;
            return this;
        }

        @NotNull
        public e c(boolean z10) {
            this.f39012e = z10;
            return this;
        }

        @NotNull
        public e a(String str) {
            this.f39010c = str;
            return this;
        }

        @NotNull
        e a(boolean z10) {
            this.f39013f = z10;
            return this;
        }

        public Intent a(Context context) {
            Intent intentA = this.f39008a.a(context);
            intentA.putExtra("external_url", this.f39010c);
            intentA.putExtra("secondary_web_view", this.f39011d);
            intentA.putExtra("is_store", this.f39012e);
            intentA.putExtra(C3411b4.i.f36684v, this.f39013f);
            if (!(context instanceof Activity)) {
                intentA.setFlags(this.f39009b);
            }
            return intentA;
        }
    }

    private void f() {
        getWindow().setFlags(1024, 1024);
    }

    private void g() {
        ViewGroup viewGroup;
        v vVar = this.f38991b;
        if (vVar != null) {
            vVar.b(false, C3411b4.i.Y);
            if (this.f38994e == null || (viewGroup = (ViewGroup) this.f38990a.getParent()) == null) {
                return;
            }
            if (viewGroup.findViewById(f38988k) != null) {
                viewGroup.removeView(this.f38990a);
            }
            if (viewGroup.findViewById(f38989l) != null) {
                viewGroup.removeView(this.f38992c);
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        v vVar;
        if (this.f38993d && (vVar = this.f38991b) != null) {
            vVar.c(C3411b4.i.f36660j);
        }
        super.finish();
    }

    public void loadUrl(String str) {
        this.f38990a.stopLoading();
        this.f38990a.clearHistory();
        try {
            this.f38990a.loadUrl(str);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            Logger.e(f38987j, "OpenUrlActivity:: loadUrl: " + th.toString());
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f38990a.canGoBack()) {
            this.f38990a.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.i(f38987j, "onCreate()");
        try {
            this.f38991b = (v) P9.b((Context) this).a().k();
            e();
            f();
            Bundle extras = getIntent().getExtras();
            this.f38995f = extras.getString("external_url");
            this.f38993d = extras.getBoolean("secondary_web_view");
            boolean booleanExtra = getIntent().getBooleanExtra(C3411b4.i.f36684v, false);
            this.f38997h = booleanExtra;
            if (booleanExtra) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new a());
                runOnUiThread(this.f38998i);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f38994e = relativeLayout;
            setContentView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        c();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f38997h && (i10 == 25 || i10 == 24)) {
            this.f38996g.postDelayed(this.f38998i, 500L);
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        g();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (this.f38997h && z10) {
            runOnUiThread(this.f38998i);
        }
    }

    private void a() {
        if (this.f38992c == null) {
            ProgressBar progressBar = new ProgressBar(new ContextThemeWrapper(this, R.style.Theme.Holo.Light.Dialog));
            this.f38992c = progressBar;
            progressBar.setId(f38989l);
        }
        if (findViewById(f38989l) == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.f38992c.setLayoutParams(layoutParams);
            this.f38992c.setVisibility(4);
            this.f38994e.addView(this.f38992c);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void b() {
        if (this.f38990a == null) {
            WebView webView = new WebView(getApplicationContext());
            this.f38990a = webView;
            webView.setId(f38988k);
            this.f38990a.getSettings().setJavaScriptEnabled(true);
            this.f38990a.setWebViewClient(new c());
            loadUrl(this.f38995f);
        }
        if (findViewById(f38988k) == null) {
            this.f38994e.addView(this.f38990a, new RelativeLayout.LayoutParams(-1, -1));
        }
        a();
        v vVar = this.f38991b;
        if (vVar != null) {
            vVar.b(true, C3411b4.i.Y);
        }
    }

    private void c() {
        WebView webView = this.f38990a;
        if (webView != null) {
            webView.destroy();
        }
    }

    private void d() {
        getWindow().addFlags(16);
    }

    private void e() {
        requestWindowFeature(1);
    }
}
