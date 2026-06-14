package com.moloco.sdk.internal.client_metrics_data;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f47943b = new e("SDKInit", 0, "sdk_init_time");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f47944c = new e("SDKPerformInitAttempt", 1, "sdk_perform_init_time_ms");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f47945e = new e("SDKInitHttpRequest", 2, "sdk_init_request_time_ms");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f47946f = new e("SDKInitCacheRead", 3, "sdk_init_cache_read_time_ms");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f47947g = new e("SDKInitCacheWrite", 4, "sdk_init_cache_write_time_ms");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f47948h = new e("SDKInitCacheClear", 5, "sdk_init_cache_clear_time_ms");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f47949i = new e("CreateAd", 6, "create_ad_time_ms");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f47950j = new e("CreateAdAwaitAdFactory", 7, "create_ad_await_ad_factory_time_ms");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f47951k = new e("LoadAd", 8, "load_ad_time");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final e f47952l = new e("NativePrepareAd", 9, "native_ad_load_prepare_time");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e f47953m = new e("BidTokenFetch", 10, "bid_token_fetch_time");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e f47954n = new e("ServerBidTokenFetch", 11, "sbt_fetch_time_ms");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final e f47955o = new e("ServerBidTokenApiFetchTime", 12, "sbt_api_fetch_time_ms");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e f47956p = new e("ClientBidTokenBuild", 13, "bid_token_build_time_ms");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f47957q = new e("LoadToShow", 14, "load_to_show_time");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e f47958r = new e("CreateToLoad", 15, "ad_create_to_load_ms");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e f47959s = new e("WebviewLoadAd", 16, "webview_load_ad_ms");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final e f47960t = new e("WebviewEventHandled", 17, "webview_event_handled_time_ms");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e f47961u = new e("WebviewEventHandlerLatency", 18, "webview_event_handler_latency_ms");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e f47962v = new e("WebviewPageLoadLatency", 19, "webview_page_load_ms");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final e f47963w = new e("WebviewRequiredContentLoadLatency", 20, "webview_required_content_load_ms");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ e[] f47964x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ kc.a f47965y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f47966a;

    static {
        e[] eVarArrA = a();
        f47964x = eVarArrA;
        f47965y = EnumEntriesKt.enumEntries(eVarArrA);
    }

    public e(String str, int i10, String str2) {
        this.f47966a = str2;
    }

    public static final /* synthetic */ e[] a() {
        return new e[]{f47943b, f47944c, f47945e, f47946f, f47947g, f47948h, f47949i, f47950j, f47951k, f47952l, f47953m, f47954n, f47955o, f47956p, f47957q, f47958r, f47959s, f47960t, f47961u, f47962v, f47963w};
    }

    @NotNull
    public static kc.a b() {
        return f47965y;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f47964x.clone();
    }

    @NotNull
    public final String c() {
        return this.f47966a;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.f47966a;
    }
}
