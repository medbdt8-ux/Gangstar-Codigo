package com.moloco.sdk.internal.client_metrics_data;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static final /* synthetic */ b[] R;
    public static final /* synthetic */ kc.a T;

    @NotNull
    public final String S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f47905a = new b("SDKInitAttempt", 0, "sdk_init_attempt");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f47906b = new b("SDKInitSuccess", 1, "sdk_init_success");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f47907c = new b("SDKInitFailure", 2, "sdk_init_failure");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f47908e = new b("SDKPerformInitAttempt", 3, "sdk_perform_init_attempt");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f47909f = new b("SDKFetchInitAttempt", 4, "sdk_fetch_init_attempt");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f47910g = new b("SDKInitCacheRead", 5, "sdk_init_cache_read");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f47911h = new b("SDKInitCacheWrite", 6, "sdk_init_cache_write");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f47912i = new b("SDKInitCacheClear", 7, "sdk_init_cache_clear");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f47913j = new b("SDKInitFailureDifferentAppKey", 8, "sdk_init_failure_different_app_key");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f47914k = new b("CreateAd", 9, "create_ad");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f47915l = new b("LoadAdAttempt", 10, "load_ad_attempted");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f47916m = new b("LoadAdSuccess", 11, "load_ad_success");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f47917n = new b("LoadAdFailed", 12, "load_ad_failed");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f47918o = new b("NativeAdLoadAdAttempted", 13, "native_ad_load_attempted");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f47919p = new b("NativeLoadAd", 14, "native_ad_load");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f47920q = new b("BidTokenGetRequest", 15, "bid_token_get_request");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f47921r = new b("BidTokenGetResponse", 16, "bid_token_get_response");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f47922s = new b("BidTokenFetch", 17, "bid_token_fetch");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f47923t = new b("BidTokenDurationTimeoutOneSecond", 18, "bid_token_duration_crossed_1s");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f47924u = new b("BidTokenDurationTimeoutThreeSecond", 19, "bid_token_duration_crossed_3s");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f47925v = new b("ServerBidTokenFetch", 20, "sbt_fetch");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f47926w = new b("ServerBidTokenCached", 21, "sbt_cached");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final b f47927x = new b("ServerBidTokenApiFetch", 22, "sbt_api_fetch");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f47928y = new b("ServerBidTokenAsyncRefresh", 23, "sbt_async_fetch");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f47929z = new b("ClientBidTokenBuild", 24, "bid_token_build");
    public static final b A = new b("ClientBidTokenCached", 25, "cbt_cached");
    public static final b B = new b("ShowAdAttempt", 26, "show_ad_attempted");
    public static final b C = new b("ShowAdSuccess", 27, "show_ad_success");
    public static final b D = new b("ShowAdFailed", 28, "show_ad_failed");
    public static final b E = new b("AdClicked", 29, "ad_clicked");
    public static final b F = new b("AdClickedDeduped", 30, "ad_clicked_deduped");
    public static final b G = new b("CrashDetected", 31, "crash_detected");
    public static final b H = new b("WebviewLoadAd", 32, "webview_load_ad");
    public static final b I = new b("WebviewHtmlAdError", 33, "webview_html_ad_error");
    public static final b J = new b("WebviewHtmlAdRetryAttempt", 34, "webview_html_ad_retry_attempt");
    public static final b K = new b("WebviewHtmlAdIgnoredError", 35, "webview_html_ad_ignored_error");
    public static final b L = new b("WebviewEventHandled", 36, "webview_event_handled");
    public static final b M = new b("WebviewEventMultipleHandlers", 37, "webview_event_multiple_handlers");
    public static final b N = new b("WebviewPageLoadStart", 38, "webview_page_load_start");
    public static final b O = new b("WebviewPageLoadEnd", 39, "webview_page_load_end");
    public static final b P = new b("WebviewPageLoadFinishCallback", 40, "webview_page_load_finish_callback");
    public static final b Q = new b("WebviewRequiredContentLoaded", 41, "webview_required_content_loaded");

    static {
        b[] bVarArrA = a();
        R = bVarArrA;
        T = EnumEntriesKt.enumEntries(bVarArrA);
    }

    public b(String str, int i10, String str2) {
        this.S = str2;
    }

    public static final /* synthetic */ b[] a() {
        return new b[]{f47905a, f47906b, f47907c, f47908e, f47909f, f47910g, f47911h, f47912i, f47913j, f47914k, f47915l, f47916m, f47917n, f47918o, f47919p, f47920q, f47921r, f47922s, f47923t, f47924u, f47925v, f47926w, f47927x, f47928y, f47929z, A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q};
    }

    @NotNull
    public static kc.a b() {
        return T;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) R.clone();
    }

    @NotNull
    public final String c() {
        return this.S;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.S;
    }
}
