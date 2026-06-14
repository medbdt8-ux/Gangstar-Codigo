package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f50008a = new i("STATIC_BANNER_AD_UNKNOWN_ERROR", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f50009b = new i("STATIC_BANNER_AD_WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f50010c = new i("STATIC_BANNER_AD_WEBVIEW_RECEIVED_ERROR", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f50011e = new i("STATIC_BANNER_AD_WEBVIEW_RENDER_PROCESS_GONE_ERROR", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ i[] f50012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ kc.a f50013g;

    static {
        i[] iVarArrB = b();
        f50012f = iVarArrB;
        f50013g = EnumEntriesKt.enumEntries(iVarArrB);
    }

    public i(String str, int i10) {
    }

    public static final /* synthetic */ i[] b() {
        return new i[]{f50008a, f50009b, f50010c, f50011e};
    }

    @NotNull
    public static kc.a c() {
        return f50013g;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f50012f.clone();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
