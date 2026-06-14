package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class l implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f50673a = new l("UNKNOWN_ERROR", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f50674b = new l("WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f50675c = new l("WEBVIEW_RECEIVED_ERROR", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f50676e = new l("WEBVIEW_REQUIRED_CONTENT_HTTP_ERROR", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f50677f = new l("WEBVIEW_RENDER_PROCESS_GONE_ERROR", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f50678g = new l("WEBVIEW_TIMEOUT_ERROR", 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l f50679h = new l("WEBVIEW_NOT_AVAILABLE_ERROR", 6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ l[] f50680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ kc.a f50681j;

    static {
        l[] lVarArrB = b();
        f50680i = lVarArrB;
        f50681j = EnumEntriesKt.enumEntries(lVarArrB);
    }

    public l(String str, int i10) {
    }

    public static final /* synthetic */ l[] b() {
        return new l[]{f50673a, f50674b, f50675c, f50676e, f50677f, f50678g, f50679h};
    }

    @NotNull
    public static kc.a c() {
        return f50681j;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f50680i.clone();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
