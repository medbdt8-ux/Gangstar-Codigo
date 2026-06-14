package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f50355b = new r("Inline", 0, "inline");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f50356c = new r("Interstitial", 1, "interstitial");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ r[] f50357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ kc.a f50358f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f50359a;

    static {
        r[] rVarArrA = a();
        f50357e = rVarArrA;
        f50358f = EnumEntriesKt.enumEntries(rVarArrA);
    }

    public r(String str, int i10, String str2) {
        this.f50359a = str2;
    }

    public static final /* synthetic */ r[] a() {
        return new r[]{f50355b, f50356c};
    }

    @NotNull
    public static kc.a b() {
        return f50358f;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f50357e.clone();
    }

    @NotNull
    public final String c() {
        return this.f50359a;
    }
}
