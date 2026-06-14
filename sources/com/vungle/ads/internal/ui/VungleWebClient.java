package com.vungle.ads.internal.ui;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.ProxyConfig;
import com.ironsource.C3411b4;
import com.ironsource.N6;
import com.mbridge.msdk.foundation.download.Command;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.EvaluateJsError;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.view.e;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.r;
import com.vungle.ads.v;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class VungleWebClient extends WebViewClient implements com.vungle.ads.internal.ui.view.e {

    @NotNull
    private static final String COMMAND_COMPLETE = "window.vungle.mraidBridge.notifyCommandComplete()";

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    private static final String TAG = "VungleWebClient";

    @NotNull
    private final AdPayload advertisement;
    private boolean collectConsent;

    @Nullable
    private final com.vungle.ads.internal.presenter.l delegate;

    @Nullable
    private e.b errorHandler;

    @Nullable
    private String gdprAccept;

    @Nullable
    private String gdprBody;

    @Nullable
    private String gdprDeny;

    @Nullable
    private String gdprTitle;

    @NotNull
    private final Handler handler;

    @Nullable
    private Boolean isViewable;

    @Nullable
    private final Long loadDuration;

    @Nullable
    private WebView loadedWebView;

    @Nullable
    private e.a mraidDelegate;

    @NotNull
    private final ExecutorService offloadExecutor;

    @NotNull
    private final r partialDownloadErrorMetric;

    @NotNull
    private final r partialDownloadMetric;

    @NotNull
    private final Placement placement;

    @Nullable
    private final com.vungle.ads.internal.platform.d platform;
    private boolean ready;

    @NotNull
    private final v skippedUrlMetric;

    @Nullable
    private com.vungle.ads.internal.omsdk.c webViewObserver;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends WebViewRenderProcessClient {

        @Nullable
        private e.b errorHandler;

        public b(@Nullable e.b bVar) {
            this.errorHandler = bVar;
        }

        public void onRenderProcessResponsive(@NotNull WebView webView, @Nullable WebViewRenderProcess webViewRenderProcess) {
            Intrinsics.checkNotNullParameter(webView, "webView");
        }

        public void onRenderProcessUnresponsive(@NotNull WebView webView, @Nullable WebViewRenderProcess webViewRenderProcess) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            Logger.a aVar = Logger.Companion;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onRenderProcessUnresponsive(Title = ");
            sb2.append(webView.getTitle());
            sb2.append(", URL = ");
            sb2.append(webView.getOriginalUrl());
            sb2.append(", (webViewRenderProcess != null) = ");
            sb2.append(webViewRenderProcess != null);
            aVar.w(VungleWebClient.TAG, sb2.toString());
            e.b bVar = this.errorHandler;
            if (bVar != null) {
                bVar.onRenderProcessUnresponsive(webView, webViewRenderProcess);
            }
        }
    }

    public /* synthetic */ VungleWebClient(AdPayload adPayload, Placement placement, ExecutorService executorService, com.vungle.ads.internal.platform.d dVar, com.vungle.ads.internal.presenter.l lVar, Long l10, int i10, kotlin.jvm.internal.l lVar2) {
        this(adPayload, placement, executorService, (i10 & 8) != 0 ? null : dVar, (i10 & 16) != 0 ? null : lVar, (i10 & 32) != 0 ? null : l10);
    }

    @VisibleForTesting
    public static /* synthetic */ void getCollectConsent$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getErrorHandler$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getGdprAccept$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getGdprBody$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getGdprDeny$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getGdprTitle$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getLoadedWebView$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getMraidDelegate$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getReady$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getWebViewObserver$vungle_ads_release$annotations() {
    }

    private final void handleWebViewError(String str, String str2, boolean z10) {
        String str3 = str2 + ' ' + str;
        e.b bVar = this.errorHandler;
        if (bVar != null) {
            bVar.onReceivedError(str3, z10);
        }
    }

    private final boolean isCriticalAsset(String str) {
        if (str.length() > 0) {
            return this.advertisement.isCriticalAsset(str);
        }
        return false;
    }

    @VisibleForTesting
    public static /* synthetic */ void isViewable$vungle_ads_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyPropertiesChange$lambda-25, reason: not valid java name */
    public static final void m7923notifyPropertiesChange$lambda25(boolean z10, final VungleWebClient this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        s sVar = new s();
        JsonElementBuildersKt.put(sVar, "placementType", this$0.advertisement.templateType());
        Boolean bool = this$0.isViewable;
        if (bool != null) {
            JsonElementBuildersKt.put(sVar, C3411b4.i.f36670o, bool);
        }
        JsonElementBuildersKt.put(sVar, N6.F, "android");
        JsonElementBuildersKt.put(sVar, "osVersion", String.valueOf(Build.VERSION.SDK_INT));
        JsonElementBuildersKt.put(sVar, "incentivized", Boolean.valueOf(this$0.placement.isRewardedVideo()));
        com.vungle.ads.internal.platform.d dVar = this$0.platform;
        if (dVar != null) {
            JsonElementBuildersKt.put(sVar, "isSilent", Boolean.valueOf(dVar.isSilentModeEnabled()));
        }
        if (this$0.loadDuration != null) {
            JsonElementBuildersKt.put(sVar, "timeLoaded", this$0.loadDuration);
        }
        if (this$0.collectConsent) {
            JsonElementBuildersKt.put(sVar, "consentRequired", Boolean.TRUE);
            JsonElementBuildersKt.put(sVar, "consentTitleText", this$0.gdprTitle);
            JsonElementBuildersKt.put(sVar, "consentBodyText", this$0.gdprBody);
            JsonElementBuildersKt.put(sVar, "consentAcceptButtonText", this$0.gdprAccept);
            JsonElementBuildersKt.put(sVar, "consentDenyButtonText", this$0.gdprDeny);
        } else {
            JsonElementBuildersKt.put(sVar, "consentRequired", Boolean.FALSE);
        }
        JsonElementBuildersKt.put(sVar, "sdkVersion", com.vungle.ads.h.VERSION_NAME);
        final String str = "window.vungle.mraidBridge.notifyPropertiesChange(" + sVar.build() + ',' + z10 + ')';
        this$0.handler.post(new Runnable() { // from class: com.vungle.ads.internal.ui.h
            @Override // java.lang.Runnable
            public final void run() {
                VungleWebClient.m7924notifyPropertiesChange$lambda25$lambda24(this.f54170a, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyPropertiesChange$lambda-25$lambda-24, reason: not valid java name */
    public static final void m7924notifyPropertiesChange$lambda25$lambda24(VungleWebClient this$0, String injectJs) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(injectJs, "$injectJs");
        WebView webView = this$0.loadedWebView;
        if (webView != null) {
            this$0.runJavascriptOnWebView(webView, injectJs);
        }
    }

    private final void runJavascriptOnWebView(WebView webView, String str) {
        try {
            Logger.Companion.w(TAG, "mraid Injecting JS " + str);
            if (webView != null) {
                webView.evaluateJavascript(str, null);
            }
        } catch (Throwable th) {
            new EvaluateJsError("Evaluate js failed " + th.getLocalizedMessage()).setLogEntry$vungle_ads_release(this.advertisement.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-16$lambda-10, reason: not valid java name */
    public static final void m7925shouldOverrideUrlLoading$lambda16$lambda10(final VungleWebClient this$0, final WebView webView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.vungle.ads.internal.presenter.l lVar = this$0.delegate;
        if (lVar != null) {
            lVar.onAdFailedToPlay();
        }
        this$0.handler.post(new Runnable() { // from class: com.vungle.ads.internal.ui.g
            @Override // java.lang.Runnable
            public final void run() {
                VungleWebClient.m7926shouldOverrideUrlLoading$lambda16$lambda10$lambda9(this.f54168a, webView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-16$lambda-10$lambda-9, reason: not valid java name */
    public static final void m7926shouldOverrideUrlLoading$lambda16$lambda10$lambda9(VungleWebClient this$0, WebView webView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.runJavascriptOnWebView(webView, COMMAND_COMPLETE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-16$lambda-11, reason: not valid java name */
    public static final void m7927shouldOverrideUrlLoading$lambda16$lambda11(VungleWebClient this$0, WebView webView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.runJavascriptOnWebView(webView, COMMAND_COMPLETE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-16$lambda-15$lambda-14, reason: not valid java name */
    public static final void m7928shouldOverrideUrlLoading$lambda16$lambda15$lambda14(e.a it, String command, JsonObject args, final VungleWebClient this$0, final WebView webView) {
        Intrinsics.checkNotNullParameter(it, "$it");
        Intrinsics.checkNotNullParameter(command, "$command");
        Intrinsics.checkNotNullParameter(args, "$args");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (it.processCommand(command, args)) {
            this$0.handler.post(new Runnable() { // from class: com.vungle.ads.internal.ui.k
                @Override // java.lang.Runnable
                public final void run() {
                    VungleWebClient.m7929shouldOverrideUrlLoading$lambda16$lambda15$lambda14$lambda13(this.f54177a, webView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-16$lambda-15$lambda-14$lambda-13, reason: not valid java name */
    public static final void m7929shouldOverrideUrlLoading$lambda16$lambda15$lambda14$lambda13(VungleWebClient this$0, WebView webView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.runJavascriptOnWebView(webView, COMMAND_COMPLETE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-16$lambda-6, reason: not valid java name */
    public static final void m7930shouldOverrideUrlLoading$lambda16$lambda6(final VungleWebClient this$0, final WebView webView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final String str = "window.vungle.mraidBridge.notifyReadyEvent(" + this$0.advertisement.createMRAIDArgs() + ')';
        this$0.handler.post(new Runnable() { // from class: com.vungle.ads.internal.ui.i
            @Override // java.lang.Runnable
            public final void run() {
                VungleWebClient.m7931shouldOverrideUrlLoading$lambda16$lambda6$lambda5(this.f54172a, webView, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-16$lambda-6$lambda-5, reason: not valid java name */
    public static final void m7931shouldOverrideUrlLoading$lambda16$lambda6$lambda5(VungleWebClient this$0, WebView webView, String injectJs) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(injectJs, "$injectJs");
        this$0.runJavascriptOnWebView(webView, injectJs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-16$lambda-8, reason: not valid java name */
    public static final void m7932shouldOverrideUrlLoading$lambda16$lambda8(final VungleWebClient this$0, final WebView webView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.vungle.ads.internal.presenter.l lVar = this$0.delegate;
        if (lVar != null) {
            lVar.onAdReadyToPlay();
        }
        this$0.handler.post(new Runnable() { // from class: com.vungle.ads.internal.ui.f
            @Override // java.lang.Runnable
            public final void run() {
                VungleWebClient.m7933shouldOverrideUrlLoading$lambda16$lambda8$lambda7(this.f54166a, webView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: shouldOverrideUrlLoading$lambda-16$lambda-8$lambda-7, reason: not valid java name */
    public static final void m7933shouldOverrideUrlLoading$lambda16$lambda8$lambda7(VungleWebClient this$0, WebView webView) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.runJavascriptOnWebView(webView, COMMAND_COMPLETE);
    }

    public final boolean getCollectConsent$vungle_ads_release() {
        return this.collectConsent;
    }

    @Nullable
    public final e.b getErrorHandler$vungle_ads_release() {
        return this.errorHandler;
    }

    @Nullable
    public final String getGdprAccept$vungle_ads_release() {
        return this.gdprAccept;
    }

    @Nullable
    public final String getGdprBody$vungle_ads_release() {
        return this.gdprBody;
    }

    @Nullable
    public final String getGdprDeny$vungle_ads_release() {
        return this.gdprDeny;
    }

    @Nullable
    public final String getGdprTitle$vungle_ads_release() {
        return this.gdprTitle;
    }

    @NotNull
    public final Handler getHandler$vungle_ads_release() {
        return this.handler;
    }

    @Nullable
    public final WebView getLoadedWebView$vungle_ads_release() {
        return this.loadedWebView;
    }

    @Nullable
    public final e.a getMraidDelegate$vungle_ads_release() {
        return this.mraidDelegate;
    }

    public final boolean getReady$vungle_ads_release() {
        return this.ready;
    }

    @Nullable
    public final com.vungle.ads.internal.omsdk.c getWebViewObserver$vungle_ads_release() {
        return this.webViewObserver;
    }

    @Nullable
    public final Boolean isViewable$vungle_ads_release() {
        return this.isViewable;
    }

    public final void notifyDiskAvailableSize(long j10, long j11) {
        WebView webView = this.loadedWebView;
        if (webView != null) {
            runJavascriptOnWebView(webView, "window.vungle.mraidBridgeExt.notifyAvailableDiskSpace(" + j10 + '-' + j11 + ')');
        }
    }

    @Override // com.vungle.ads.internal.ui.view.e
    public void notifyPropertiesChange(final boolean z10) {
        this.offloadExecutor.submit(new Runnable() { // from class: com.vungle.ads.internal.ui.j
            @Override // java.lang.Runnable
            public final void run() {
                VungleWebClient.m7923notifyPropertiesChange$lambda25(z10, this);
            }
        });
    }

    public final void notifySilentModeChange(boolean z10) {
        WebView webView = this.loadedWebView;
        if (webView != null) {
            s sVar = new s();
            JsonElementBuildersKt.put(sVar, "isSilent", Boolean.valueOf(z10));
            runJavascriptOnWebView(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + sVar.build() + ')');
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
        super.onPageFinished(webView, str);
        Logger.Companion.w(TAG, "onPageFinished.");
        if (webView == null) {
            return;
        }
        this.loadedWebView = webView;
        webView.setVisibility(0);
        notifyPropertiesChange(true);
        if (Build.VERSION.SDK_INT >= 29) {
            webView.setWebViewRenderProcessClient(c.a(new b(this.errorHandler)));
        }
        com.vungle.ads.internal.omsdk.c cVar = this.webViewObserver;
        if (cVar != null) {
            cVar.onPageFinished(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@Nullable WebView webView, int i10, @NotNull String description, @NotNull String failingUrl) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        super.onReceivedError(webView, i10, description, failingUrl);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        String strValueOf = String.valueOf(webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null);
        String strValueOf2 = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        boolean z10 = false;
        boolean z11 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        Logger.Companion.e(TAG, "Http Error desc " + strValueOf + ' ' + z11 + " for URL " + strValueOf2);
        if (isCriticalAsset(strValueOf2) && z11) {
            z10 = true;
        }
        handleWebViewError(strValueOf, strValueOf2, z10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(@Nullable WebView webView, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
        this.loadedWebView = null;
        if (Build.VERSION.SDK_INT < 26) {
            Logger.a aVar = Logger.Companion;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onRenderProcessGone url: ");
            sb2.append(webView != null ? webView.getUrl() : null);
            aVar.w(TAG, sb2.toString());
            e.b bVar = this.errorHandler;
            if (bVar != null) {
                return bVar.onWebRenderingProcessGone(webView, Boolean.TRUE);
            }
            return true;
        }
        Logger.a aVar2 = Logger.Companion;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("onRenderProcessGone url: ");
        sb3.append(webView != null ? webView.getUrl() : null);
        sb3.append(", did crash: ");
        sb3.append(renderProcessGoneDetail != null ? Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null);
        aVar2.w(TAG, sb3.toString());
        e.b bVar2 = this.errorHandler;
        if (bVar2 != null) {
            return bVar2.onWebRenderingProcessGone(webView, renderProcessGoneDetail != null ? Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null);
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @NotNull
    public final Pair<Long, Long> parseRange$vungle_ads_release(@Nullable String str, long j10) {
        Object objM8231constructorimpl;
        Pair pair;
        try {
            Result.a aVar = Result.f77513a;
            if (str == null || !kotlin.text.j.startsWith$default(str, "bytes=", false, 2, (Object) null)) {
                pair = new Pair(0L, null);
            } else {
                List listSplit$default = kotlin.text.j.split$default((CharSequence) kotlin.text.j.removePrefix(str, (CharSequence) "bytes="), new String[]{"-"}, false, 0, 6, (Object) null);
                String str2 = (String) b0.getOrNull(listSplit$default, 0);
                Long longOrNull = str2 != null ? kotlin.text.j.toLongOrNull(str2) : null;
                String str3 = (String) b0.getOrNull(listSplit$default, 1);
                Long longOrNull2 = str3 != null ? kotlin.text.j.toLongOrNull(str3) : null;
                if (longOrNull == null) {
                    if (longOrNull2 == null) {
                        longOrNull = 0L;
                    } else {
                        longOrNull = Long.valueOf(j10 - longOrNull2.longValue());
                        longOrNull2 = null;
                    }
                }
                pair = new Pair(longOrNull, longOrNull2);
            }
            objM8231constructorimpl = Result.m8231constructorimpl(pair);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8234exceptionOrNullimpl(objM8231constructorimpl) != null) {
            objM8231constructorimpl = new Pair(0L, null);
        }
        return (Pair) objM8231constructorimpl;
    }

    @Override // com.vungle.ads.internal.ui.view.e
    public void setAdVisibility(boolean z10) {
        this.isViewable = Boolean.valueOf(z10);
        notifyPropertiesChange(false);
    }

    public final void setCollectConsent$vungle_ads_release(boolean z10) {
        this.collectConsent = z10;
    }

    @Override // com.vungle.ads.internal.ui.view.e
    public void setConsentStatus(boolean z10, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.collectConsent = z10;
        this.gdprTitle = str;
        this.gdprBody = str2;
        this.gdprAccept = str3;
        this.gdprDeny = str4;
    }

    @Override // com.vungle.ads.internal.ui.view.e
    public void setErrorHandler(@NotNull e.b errorHandler) {
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        this.errorHandler = errorHandler;
    }

    public final void setErrorHandler$vungle_ads_release(@Nullable e.b bVar) {
        this.errorHandler = bVar;
    }

    public final void setGdprAccept$vungle_ads_release(@Nullable String str) {
        this.gdprAccept = str;
    }

    public final void setGdprBody$vungle_ads_release(@Nullable String str) {
        this.gdprBody = str;
    }

    public final void setGdprDeny$vungle_ads_release(@Nullable String str) {
        this.gdprDeny = str;
    }

    public final void setGdprTitle$vungle_ads_release(@Nullable String str) {
        this.gdprTitle = str;
    }

    public final void setLoadedWebView$vungle_ads_release(@Nullable WebView webView) {
        this.loadedWebView = webView;
    }

    @Override // com.vungle.ads.internal.ui.view.e
    public void setMraidDelegate(@Nullable e.a aVar) {
        this.mraidDelegate = aVar;
    }

    public final void setMraidDelegate$vungle_ads_release(@Nullable e.a aVar) {
        this.mraidDelegate = aVar;
    }

    public final void setReady$vungle_ads_release(boolean z10) {
        this.ready = z10;
    }

    public final void setViewable$vungle_ads_release(@Nullable Boolean bool) {
        this.isViewable = bool;
    }

    @Override // com.vungle.ads.internal.ui.view.e
    public void setWebViewObserver(@Nullable com.vungle.ads.internal.omsdk.c cVar) {
        this.webViewObserver = cVar;
    }

    public final void setWebViewObserver$vungle_ads_release(@Nullable com.vungle.ads.internal.omsdk.c cVar) {
        this.webViewObserver = cVar;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
        String scheme;
        Uri url = webResourceRequest != null ? webResourceRequest.getUrl() : null;
        if (url == null || (scheme = url.getScheme()) == null) {
            return null;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = scheme.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (lowerCase == null) {
            return null;
        }
        if (!Intrinsics.areEqual(lowerCase, ProxyConfig.MATCH_HTTP) && !Intrinsics.areEqual(lowerCase, "https")) {
            return null;
        }
        if (!this.advertisement.isPartialDownloadEnabled()) {
            Logger.Companion.w(TAG, "shouldInterceptRequest called but partial download is disabled.");
            return null;
        }
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        AdAsset localPartialDownloadAssets = this.advertisement.getLocalPartialDownloadAssets(string);
        String localPath = localPartialDownloadAssets != null ? localPartialDownloadAssets.getLocalPath() : null;
        if (localPath == null || localPath.length() == 0) {
            return null;
        }
        File file = new File(localPath);
        if (!file.exists()) {
            return null;
        }
        long contentLength = localPartialDownloadAssets.getContentLength();
        if (contentLength <= 0) {
            return null;
        }
        long length = file.length();
        String str = webResourceRequest.getRequestHeaders().get(Command.HTTP_HEADER_RANGE);
        this.partialDownloadMetric.setMeta(str + " cached:" + length + ' ' + string);
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.partialDownloadMetric, this.advertisement.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        Pair<Long, Long> range$vungle_ads_release = parseRange$vungle_ads_release(str, contentLength);
        localPartialDownloadAssets.setRangeStart(range$vungle_ads_release.getFirst().longValue());
        localPartialDownloadAssets.setRangeEnd(range$vungle_ads_release.getSecond());
        long jLongValue = range$vungle_ads_release.component1().longValue();
        Long lComponent2 = range$vungle_ads_release.component2();
        long j10 = length - jLongValue;
        Logger.a aVar = Logger.Companion;
        aVar.i(TAG, ">>request: " + str + " rangeStart=" + jLongValue + " rangeEnd=" + lComponent2 + " cachedFileLength=" + length + " availableBytes=" + j10 + " contentLength=" + contentLength + ' ');
        if (j10 <= 0) {
            aVar.w(TAG, "Requested range exceeds cached file: " + str);
            localPartialDownloadAssets.waitForDownload();
            length = file.length();
        }
        long jLongValue2 = lComponent2 != null ? lComponent2.longValue() : length - 1;
        long j11 = (jLongValue2 - jLongValue) + 1;
        try {
            Result.a aVar2 = Result.f77513a;
            FileInputStream fileInputStream = new FileInputStream(file);
            WebResourceResponse webResourceResponse = new WebResourceResponse("video/mp4", "UTF-8", 206, "Partial Content", o0.mapOf(TuplesKt.to("Content-Type", "video/mp4"), TuplesKt.to("Accept-Ranges", "bytes"), TuplesKt.to("Content-Length", String.valueOf(j11)), TuplesKt.to("Content-Range", "bytes " + jLongValue + '-' + jLongValue2 + '/' + contentLength)), new BufferedInputStream(fileInputStream, 1024));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("<<Return:");
            sb2.append(webResourceResponse.getResponseHeaders());
            aVar.i(TAG, sb2.toString());
            return webResourceResponse;
        } catch (Throwable th) {
            Result.a aVar3 = Result.f77513a;
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(Result.m8231constructorimpl(ResultKt.createFailure(th)));
            if (thM8234exceptionOrNullimpl != null) {
                Logger.Companion.e(TAG, "Error serving local range video: " + thM8234exceptionOrNullimpl.getMessage(), thM8234exceptionOrNullimpl);
                this.partialDownloadErrorMetric.setMeta(string + ' ' + thM8234exceptionOrNullimpl.getMessage());
                AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.partialDownloadErrorMetric, this.advertisement.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00aa A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:3:0x0003, B:5:0x001b, B:8:0x0023, B:10:0x0032, B:13:0x003a, B:15:0x0047, B:17:0x004d, B:39:0x00a6, B:41:0x00aa, B:44:0x00b7, B:45:0x00c4, B:47:0x00ca, B:48:0x00dd, B:24:0x0061, B:27:0x006a, B:30:0x0079, B:33:0x0082, B:34:0x008d, B:36:0x0095, B:38:0x0099, B:55:0x0100, B:50:0x00ef, B:52:0x00f7, B:57:0x013b, B:59:0x0153, B:62:0x0168), top: B:68:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean shouldOverrideUrlLoading(@org.jetbrains.annotations.Nullable final android.webkit.WebView r14, @org.jetbrains.annotations.Nullable java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ui.VungleWebClient.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
    }

    public VungleWebClient(@NotNull AdPayload advertisement, @NotNull Placement placement, @NotNull ExecutorService offloadExecutor, @Nullable com.vungle.ads.internal.platform.d dVar, @Nullable com.vungle.ads.internal.presenter.l lVar, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(advertisement, "advertisement");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(offloadExecutor, "offloadExecutor");
        this.advertisement = advertisement;
        this.placement = placement;
        this.offloadExecutor = offloadExecutor;
        this.platform = dVar;
        this.delegate = lVar;
        this.loadDuration = l10;
        this.handler = new Handler(Looper.getMainLooper());
        Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET;
        this.partialDownloadMetric = new r(sDKMetricType);
        this.partialDownloadErrorMetric = new r(sDKMetricType);
        this.skippedUrlMetric = new v(Sdk.SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        String strValueOf = String.valueOf(webResourceError != null ? webResourceError.getDescription() : null);
        String strValueOf2 = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        boolean z10 = false;
        boolean z11 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        Logger.Companion.e(TAG, "Error desc " + strValueOf + ' ' + z11 + " for URL " + strValueOf2);
        if (isCriticalAsset(strValueOf2) && z11) {
            z10 = true;
        }
        handleWebViewError(strValueOf, strValueOf2, z10);
    }
}
