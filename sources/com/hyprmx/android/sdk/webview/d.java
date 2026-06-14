package com.hyprmx.android.sdk.webview;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.core.n0;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import io.didomi.sdk.user.model.UserAuth;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends FrameLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebView f32304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w f32305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Activity f32306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f32307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y f32309f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet, int i10, String str, WebView webView) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.f32304a = webView;
        this.f32307d = webView.getUrl();
        this.f32308e = this.f32304a.getProgress();
        a(this.f32304a);
    }

    private final com.hyprmx.android.sdk.presentation.r getPresenterFactory() {
        com.hyprmx.android.sdk.core.x xVar = n0.f31712a.f31662i;
        if (xVar != null) {
            return xVar.f31753a.j();
        }
        return null;
    }

    public final void a(WebView webView) {
        webView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(webView);
    }

    public final void b(String url, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        HyprMXLog.d("Attaching JS Interfaces");
        w wVar = this.f32305b;
        if (wVar != null) {
            this.f32304a.addJavascriptInterface(new com.hyprmx.android.sdk.jsinterface.a(wVar), "AndroidOfferViewerJavascriptInterface");
            this.f32304a.addJavascriptInterface(new com.hyprmx.android.sdk.jsinterface.b(wVar), "mraidJSInterface");
        }
        HyprMXLog.d("loadUrl(" + url + ") with userAgent = " + str);
        if (str != null && (!kotlin.text.j.isBlank(str))) {
            this.f32304a.getSettings().setUserAgentString(str);
        }
        this.f32304a.loadUrl(url);
    }

    public final void c() {
        HyprMXLog.d("Removing JS Interfaces");
        if (this.f32305b != null) {
            this.f32304a.removeJavascriptInterface("AndroidOfferViewerJavascriptInterface");
            this.f32304a.removeJavascriptInterface("mraidJSInterface");
        }
    }

    public final void d() {
        this.f32304a.onResume();
    }

    public final void e() {
        y yVar = this.f32309f;
        if (yVar != null) {
            a(yVar.f32355a);
            WebView webView = this.f32304a;
            webView.setBackgroundColor(Color.parseColor(UserAuth.SUFFIX_SEPARATOR + yVar.f32366l));
            webView.setOverScrollMode(yVar.f32356b ? 0 : 2);
            String str = yVar.f32367m;
            if (str != null && str.length() > 0) {
                webView.getSettings().setUserAgentString(yVar.f32367m);
            }
            webView.getSettings().setJavaScriptEnabled(yVar.f32359e);
            webView.getSettings().setDomStorageEnabled(yVar.f32360f);
            webView.getSettings().setLoadWithOverviewMode(yVar.f32361g);
            webView.getSettings().setUseWideViewPort(yVar.f32362h);
            webView.getSettings().setSupportZoom(yVar.f32357c);
            webView.getSettings().setDisplayZoomControls(yVar.f32363i);
            webView.getSettings().setBuiltInZoomControls(yVar.f32364j);
            webView.getSettings().setSupportMultipleWindows(yVar.f32365k);
            webView.getSettings().setMediaPlaybackRequiresUserGesture(yVar.f32368n);
        }
    }

    @Nullable
    public Activity getContainingActivity() {
        return this.f32306c;
    }

    @Nullable
    public String getCurrentUrl() {
        return this.f32307d;
    }

    public int getProgress() {
        return this.f32308e;
    }

    @NotNull
    public final WebView getWebView() {
        return this.f32304a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        StringBuilder sb2 = new StringBuilder("onAttachedToWindow ");
        w wVar = this.f32305b;
        sb2.append(wVar != null ? wVar.f32336d.a() : null);
        HyprMXLog.d(sb2.toString());
        w wVar2 = this.f32305b;
        if (wVar2 != null) {
            Intrinsics.checkNotNullParameter("onAttachedToWindow", NotificationCompat.CATEGORY_EVENT);
            wVar2.f32337e.e("onAttachedToWindow");
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        StringBuilder sb2 = new StringBuilder("onDetachedFromWindow ");
        w wVar = this.f32305b;
        sb2.append(wVar != null ? wVar.f32336d.a() : null);
        HyprMXLog.d(sb2.toString());
        super.onDetachedFromWindow();
        w wVar2 = this.f32305b;
        if (wVar2 != null) {
            Intrinsics.checkNotNullParameter("onDetachedFromWindow", NotificationCompat.CATEGORY_EVENT);
            wVar2.f32337e.e("onDetachedFromWindow");
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        w wVar = this.f32305b;
        if (wVar != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            float fB = com.hyprmx.android.sdk.utility.z.b(i10, context);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            wVar.f32336d.a(fB, com.hyprmx.android.sdk.utility.z.b(i11, context2));
        }
    }

    public void setContainingActivity(@Nullable Activity activity) {
        this.f32306c = activity;
    }

    public void setUserAgent(@NotNull String userAgent) {
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        this.f32304a.getSettings().setUserAgentString(userAgent);
    }

    public final void setWebView(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "<set-?>");
        this.f32304a = webView;
    }

    public /* synthetic */ d(Context context, String str, WebView webView, int i10) {
        this(context, null, 0, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? j.a(context) : webView);
    }

    public final void a() {
        w wVar = this.f32305b;
        if (wVar != null && wVar.f32336d.u()) {
            this.f32304a.loadUrl(AndroidWebViewClient.BLANK_PAGE);
        }
        w wVar2 = this.f32305b;
        if (wVar2 != null) {
            wVar2.f32333a = null;
        }
        this.f32305b = null;
        setContainingActivity(null);
        c();
        this.f32304a.setWebChromeClient(null);
        this.f32304a.setWebViewClient(new WebViewClient());
        this.f32304a.destroy();
    }

    public final void b() {
        this.f32304a.onPause();
    }

    public static final void b(JsResult jsResult, DialogInterface dialogInterface, int i10) {
        Intrinsics.checkNotNullParameter(jsResult, "$jsResult");
        dialogInterface.dismiss();
        jsResult.cancel();
    }

    public final void a(boolean z10) {
        if (z10) {
            this.f32304a.setOnTouchListener(null);
            return;
        }
        this.f32304a.setOnTouchListener(new View.OnTouchListener() { // from class: b5.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return com.hyprmx.android.sdk.webview.d.a(view, motionEvent);
            }
        });
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
    }

    public static final boolean a(View view, MotionEvent motionEvent) {
        return motionEvent.getAction() == 2;
    }

    public final void a(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        this.f32304a.evaluateJavascript(script, null);
    }

    public final void a(String viewModelIdentifier, String str) {
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        if (str != null && !kotlin.text.j.isBlank(str)) {
            this.f32304a.getSettings().setUserAgentString(str);
        }
        w nativeObject = this.f32305b;
        if (nativeObject != null) {
            Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
            if (Intrinsics.areEqual(nativeObject.f32336d.a(), viewModelIdentifier)) {
                return;
            }
            HyprMXLog.d("Rebind webview from " + nativeObject.f32336d.a() + " to " + viewModelIdentifier);
            Intrinsics.checkNotNullParameter(viewModelIdentifier, "<set-?>");
            nativeObject.f32336d.b(viewModelIdentifier);
            Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
            nativeObject.f32336d.b(nativeObject);
            return;
        }
        com.hyprmx.android.sdk.presentation.r presenterFactory = getPresenterFactory();
        if (presenterFactory != null) {
            com.hyprmx.android.sdk.presentation.k kVar = (com.hyprmx.android.sdk.presentation.k) presenterFactory;
            Intrinsics.checkNotNullParameter(this, "view");
            Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
            com.hyprmx.android.sdk.presentation.l lVarC = com.hyprmx.android.sdk.presentation.q.c(kVar.f32205a, viewModelIdentifier);
            com.hyprmx.android.sdk.core.js.a aVar = kVar.f32205a;
            kotlinx.coroutines.s sVar = kVar.f32206b;
            w wVar = new w(this, viewModelIdentifier, aVar, sVar, lVarC, new com.hyprmx.android.sdk.utility.i(lVarC, sVar), new com.hyprmx.android.sdk.mvp.b(lVarC, sVar), new b0(lVarC));
            HyprMXLog.d("Updating webview with chrome, client, download, js listeners");
            this.f32304a.setWebViewClient(new g(wVar));
            this.f32304a.setWebChromeClient(new f(wVar, 0));
            this.f32304a.setDownloadListener(wVar);
            this.f32305b = wVar;
        }
        HyprMXLog.d("Attaching JS Interfaces");
        w wVar2 = this.f32305b;
        if (wVar2 != null) {
            this.f32304a.addJavascriptInterface(new com.hyprmx.android.sdk.jsinterface.a(wVar2), "AndroidOfferViewerJavascriptInterface");
            this.f32304a.addJavascriptInterface(new com.hyprmx.android.sdk.jsinterface.b(wVar2), "mraidJSInterface");
        }
    }

    public final void a(boolean z10, String message, final JsResult jsResult) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(jsResult, "jsResult");
        Activity containingActivity = getContainingActivity();
        if (containingActivity != null) {
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(containingActivity).setMessage(message).setPositiveButton(R.string.hyprmx_ok, new DialogInterface.OnClickListener() { // from class: b5.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    com.hyprmx.android.sdk.webview.d.a(jsResult, dialogInterface, i10);
                }
            });
            if (z10) {
                positiveButton.setNegativeButton(R.string.hyprmx_cancel, new DialogInterface.OnClickListener() { // from class: b5.b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        com.hyprmx.android.sdk.webview.d.b(jsResult, dialogInterface, i10);
                    }
                }).setCancelable(true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: b5.c
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        com.hyprmx.android.sdk.webview.d.a(jsResult, dialogInterface);
                    }
                });
            }
            AlertDialog alertDialogCreate = positiveButton.create();
            alertDialogCreate.setCanceledOnTouchOutside(true);
            alertDialogCreate.show();
        }
    }

    public static final void a(JsResult jsResult, DialogInterface dialogInterface, int i10) {
        Intrinsics.checkNotNullParameter(jsResult, "$jsResult");
        dialogInterface.dismiss();
        jsResult.confirm();
    }

    public static final void a(JsResult jsResult, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(jsResult, "$jsResult");
        jsResult.cancel();
    }
}
