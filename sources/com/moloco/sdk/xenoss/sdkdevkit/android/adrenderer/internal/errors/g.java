package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f50001a = new g("STATIC_AD_UNKNOWN_ERROR", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f50002b = new g("STATIC_AD_WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f50003c = new g("STATIC_AD_WEBVIEW_RECEIVED_ERROR", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f50004e = new g("STATIC_AD_WEBVIEW_RENDER_PROCESS_GONE_ERROR", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ g[] f50005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ kc.a f50006g;

    static {
        g[] gVarArrB = b();
        f50005f = gVarArrB;
        f50006g = EnumEntriesKt.enumEntries(gVarArrB);
    }

    public g(String str, int i10) {
    }

    public static final /* synthetic */ g[] b() {
        return new g[]{f50001a, f50002b, f50003c, f50004e};
    }

    @NotNull
    public static kc.a c() {
        return f50006g;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f50005f.clone();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
