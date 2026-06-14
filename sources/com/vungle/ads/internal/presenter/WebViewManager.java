package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.webkit.WebView;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.presenter.WebViewManager;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.VungleWebClient;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.internal.util.ThreadUtil;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class WebViewManager {

    @NotNull
    private static final String TAG = "WebViewManager";

    @NotNull
    public static final WebViewManager INSTANCE = new WebViewManager();

    @NotNull
    private static final ReentrantLock lock = new ReentrantLock();

    @NotNull
    private static final LinkedHashMap<String, WebViewEntry> webViewCache = new LinkedHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    static final class WebViewEntry {

        @NotNull
        private final WebView webView;

        @NotNull
        private final VungleWebClient webViewClient;

        public WebViewEntry(@NotNull WebView webView, @NotNull VungleWebClient webViewClient) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(webViewClient, "webViewClient");
            this.webView = webView;
            this.webViewClient = webViewClient;
        }

        public static /* synthetic */ WebViewEntry copy$default(WebViewEntry webViewEntry, WebView webView, VungleWebClient vungleWebClient, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                webView = webViewEntry.webView;
            }
            if ((i10 & 2) != 0) {
                vungleWebClient = webViewEntry.webViewClient;
            }
            return webViewEntry.copy(webView, vungleWebClient);
        }

        @NotNull
        public final WebView component1() {
            return this.webView;
        }

        @NotNull
        public final VungleWebClient component2() {
            return this.webViewClient;
        }

        @NotNull
        public final WebViewEntry copy(@NotNull WebView webView, @NotNull VungleWebClient webViewClient) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(webViewClient, "webViewClient");
            return new WebViewEntry(webView, webViewClient);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WebViewEntry)) {
                return false;
            }
            WebViewEntry webViewEntry = (WebViewEntry) obj;
            return Intrinsics.areEqual(this.webView, webViewEntry.webView) && Intrinsics.areEqual(this.webViewClient, webViewEntry.webViewClient);
        }

        @NotNull
        public final WebView getWebView() {
            return this.webView;
        }

        @NotNull
        public final VungleWebClient getWebViewClient() {
            return this.webViewClient;
        }

        public int hashCode() {
            return (this.webView.hashCode() * 31) + this.webViewClient.hashCode();
        }

        @NotNull
        public String toString() {
            return "WebViewEntry(webView=" + this.webView + ", webViewClient=" + this.webViewClient + ')';
        }
    }

    private WebViewManager() {
    }

    private final void destroyWebViewInternal(String str) {
        webViewCache.remove(str);
    }

    public final void destroyWebView(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            INSTANCE.destroyWebViewInternal(key);
            kotlin.m mVar = kotlin.m.f77947a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    public final WebView getOrCreateWebView(@NotNull Context context, @Nullable String str) {
        WebView webView;
        Intrinsics.checkNotNullParameter(context, "context");
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            LinkedHashMap<String, WebViewEntry> linkedHashMap = webViewCache;
            WebViewEntry webViewEntry = linkedHashMap.get(str);
            if (webViewEntry != null) {
                Logger.Companion.d(TAG, "Reusing cached webview. Cache size: " + linkedHashMap.size());
                webView = webViewEntry.getWebView();
            } else {
                Logger.Companion.d(TAG, "Creating new webview. Cache size: " + linkedHashMap.size());
                webView = new WebView(context);
            }
            reentrantLock.unlock();
            return webView;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @NotNull
    public final VungleWebClient getOrCreateWebViewClient(@NotNull AdPayload advertisement, @NotNull Placement placement, @NotNull VungleThreadPoolExecutor offloadExecutor, @NotNull com.vungle.ads.internal.platform.d platform) {
        Intrinsics.checkNotNullParameter(advertisement, "advertisement");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(offloadExecutor, "offloadExecutor");
        Intrinsics.checkNotNullParameter(platform, "platform");
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            WebViewEntry webViewEntry = webViewCache.get(advertisement.eventId());
            VungleWebClient webViewClient = webViewEntry != null ? webViewEntry.getWebViewClient() : null;
            if (webViewClient == null) {
                webViewClient = new VungleWebClient(advertisement, placement, offloadExecutor, platform, null, null, 48, null);
            }
            reentrantLock.unlock();
            return webViewClient;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void preloadWebView$vungle_ads_release(@NotNull final Context context, @NotNull final AdPayload adv, @NotNull final Placement placement, @NotNull final String templatePath, @Nullable final AdPayload.WebViewSettings webViewSettings, @NotNull final l delegate, @Nullable final Long l10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adv, "adv");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(templatePath, "templatePath");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            Logger.a aVar = Logger.Companion;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Preload webview start. Cache size: ");
            LinkedHashMap<String, WebViewEntry> linkedHashMap = webViewCache;
            sb2.append(linkedHashMap.size());
            aVar.d(TAG, sb2.toString());
            final String strEventId = adv.eventId();
            if (!linkedHashMap.containsKey(strEventId)) {
                ThreadUtil.INSTANCE.runOnUiThread(new oc.a() { // from class: com.vungle.ads.internal.presenter.WebViewManager$preloadWebView$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke$lambda-3$lambda-1, reason: not valid java name */
                    private static final com.vungle.ads.internal.executor.a m7907invoke$lambda3$lambda1(kotlin.f fVar) {
                        return (com.vungle.ads.internal.executor.a) fVar.getValue();
                    }

                    /* JADX INFO: renamed from: invoke$lambda-3$lambda-2, reason: not valid java name */
                    private static final com.vungle.ads.internal.platform.d m7908invoke$lambda3$lambda2(kotlin.f fVar) {
                        return (com.vungle.ads.internal.platform.d) fVar.getValue();
                    }

                    @Override // oc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m7909invoke();
                        return kotlin.m.f77947a;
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
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m7909invoke() {
                        Object objM8231constructorimpl;
                        WebViewManager webViewManager = WebViewManager.INSTANCE;
                        final Context context2 = context;
                        AdPayload adPayload = adv;
                        Placement placement2 = placement;
                        l lVar = delegate;
                        Long l11 = l10;
                        String str = templatePath;
                        String str2 = strEventId;
                        AdPayload.WebViewSettings webViewSettings2 = webViewSettings;
                        try {
                            Result.a aVar2 = Result.f77513a;
                            WebView webView = new WebView(context2.getApplicationContext());
                            com.vungle.ads.internal.platform.e.INSTANCE.applyWebSettings(webView, webViewSettings2);
                            ServiceLocator.Companion companion = ServiceLocator.Companion;
                            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f77504a;
                            VungleWebClient vungleWebClient = new VungleWebClient(adPayload, placement2, m7907invoke$lambda3$lambda1(kotlin.g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: com.vungle.ads.internal.presenter.WebViewManager$preloadWebView$1$1$invoke$lambda-3$$inlined$inject$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.executor.a, java.lang.Object] */
                                @Override // oc.a
                                @NotNull
                                public final com.vungle.ads.internal.executor.a invoke() {
                                    return ServiceLocator.Companion.getInstance(context2).getService(com.vungle.ads.internal.executor.a.class);
                                }
                            })).getOffloadExecutor(), m7908invoke$lambda3$lambda2(kotlin.g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: com.vungle.ads.internal.presenter.WebViewManager$preloadWebView$1$1$invoke$lambda-3$$inlined$inject$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.platform.d, java.lang.Object] */
                                @Override // oc.a
                                @NotNull
                                public final com.vungle.ads.internal.platform.d invoke() {
                                    return ServiceLocator.Companion.getInstance(context2).getService(com.vungle.ads.internal.platform.d.class);
                                }
                            })), lVar, l11);
                            ConfigManager configManager = ConfigManager.INSTANCE;
                            vungleWebClient.setConsentStatus(configManager.getGDPRIsCountryDataProtected() && Intrinsics.areEqual("unknown", PrivacyManager.INSTANCE.getConsentStatus()), configManager.getGDPRConsentTitle(), configManager.getGDPRConsentMessage(), configManager.getGDPRButtonAccept(), configManager.getGDPRButtonDeny());
                            webView.setWebViewClient(vungleWebClient);
                            webView.loadUrl(str);
                            WebViewManager.webViewCache.put(String.valueOf(str2), new WebViewManager.WebViewEntry(webView, vungleWebClient));
                            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.CONCURRENT_CACHED_WEBVIEW_COUNT, WebViewManager.webViewCache.size(), adPayload.getLogEntry$vungle_ads_release(), null, 8, null);
                            objM8231constructorimpl = Result.m8231constructorimpl(Integer.valueOf(Logger.Companion.d("WebViewManager", "Preload complete. Cache size: " + WebViewManager.webViewCache.size())));
                        } catch (Throwable th) {
                            Result.a aVar3 = Result.f77513a;
                            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
                        }
                        l lVar2 = delegate;
                        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
                        if (thM8234exceptionOrNullimpl != null) {
                            Logger.Companion.e("WebViewManager", "Preload webview failed", thM8234exceptionOrNullimpl);
                            lVar2.onAdReadyToPlay();
                        }
                    }
                });
            }
            kotlin.m mVar = kotlin.m.f77947a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
