package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f49962a = new a("STATIC_AD_LOAD_INTERNAL_TIMEOUT_ERROR", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f49963b = new a("VAST_AD_LOAD_INTERNAL_TIMEOUT_ERROR", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f49964c = new a("MRAID_AD_LOAD_INTERNAL_TIMEOUT_ERROR", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f49965e = new a("NATIVE_AD_LOAD_INTERNAL_TIMEOUT_ERROR", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f49966f = new a("VAST_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f49967g = new a("MRAID_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR", 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f49968h = new a("STATIC_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR", 6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f49969i = new a("VAST_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR", 7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f49970j = new a("MRAID_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR", 8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f49971k = new a("STATIC_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR", 9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ a[] f49972l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ kc.a f49973m;

    static {
        a[] aVarArrB = b();
        f49972l = aVarArrB;
        f49973m = EnumEntriesKt.enumEntries(aVarArrB);
    }

    public a(String str, int i10) {
    }

    public static final /* synthetic */ a[] b() {
        return new a[]{f49962a, f49963b, f49964c, f49965e, f49966f, f49967g, f49968h, f49969i, f49970j, f49971k};
    }

    @NotNull
    public static kc.a c() {
        return f49973m;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f49972l.clone();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
