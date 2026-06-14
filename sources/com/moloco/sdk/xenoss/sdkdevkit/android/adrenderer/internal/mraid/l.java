package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f50337a = new l("SkipOrClose", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f50338b = new l("ClickThrough", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ l[] f50339c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ kc.a f50340e;

    static {
        l[] lVarArrA = a();
        f50339c = lVarArrA;
        f50340e = EnumEntriesKt.enumEntries(lVarArrA);
    }

    public l(String str, int i10) {
    }

    public static final /* synthetic */ l[] a() {
        return new l[]{f50337a, f50338b};
    }

    @NotNull
    public static kc.a b() {
        return f50340e;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f50339c.clone();
    }
}
