package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f49977a = new d("MRAID_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f49978b = new d("MRAID_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f49979c = new d("MRAID_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f49980e = new d("MRAID_WEBVIEW_PAGE_DIDNT_LOAD_ERROR", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f49981f = new d("MRAID_WEBVIEW_INTERNAL_TIMEOUT_ERROR", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f49982g = new d("MRAID_FULLSCREEN_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR", 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f49983h = new d("MRAID_FULLSCREEN_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR", 6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f49984i = new d("MRAID_FULLSCREEN_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR", 7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f49985j = new d("MRAID_FULLSCREEN_WEBVIEW_PAGE_DIDNT_LOAD_ERROR", 8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f49986k = new d("MRAID_FULLSCREEN_AD_ACTIVITY_SHOW_FAILED_ERROR", 9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f49987l = new d("MRAID_BANNER_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR", 10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f49988m = new d("MRAID_BANNER_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR", 11);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f49989n = new d("MRAID_BANNER_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR", 12);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f49990o = new d("MRAID_BANNER_WEBVIEW_PAGE_DIDNT_LOAD_ERROR", 13);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ d[] f49991p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ kc.a f49992q;

    static {
        d[] dVarArrB = b();
        f49991p = dVarArrB;
        f49992q = EnumEntriesKt.enumEntries(dVarArrB);
    }

    public d(String str, int i10) {
    }

    public static final /* synthetic */ d[] b() {
        return new d[]{f49977a, f49978b, f49979c, f49980e, f49981f, f49982g, f49983h, f49984i, f49985j, f49986k, f49987l, f49988m, f49989n, f49990o};
    }

    @NotNull
    public static kc.a c() {
        return f49992q;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f49991p.clone();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
