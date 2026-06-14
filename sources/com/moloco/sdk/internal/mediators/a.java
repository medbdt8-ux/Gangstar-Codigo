package com.moloco.sdk.internal.mediators;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f48192a = new a("MAX", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f48193b = new a("LevelPlay", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f48194c = new a("X3MADS", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f48195e = new a("AdMob", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f48196f = new a("Custom_MAX", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f48197g = new a("Custom_LevelPlay", 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f48198h = new a("Custom_AdMob", 6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ a[] f48199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ kc.a f48200j;

    static {
        a[] aVarArrA = a();
        f48199i = aVarArrA;
        f48200j = EnumEntriesKt.enumEntries(aVarArrA);
    }

    public a(String str, int i10) {
    }

    public static final /* synthetic */ a[] a() {
        return new a[]{f48192a, f48193b, f48194c, f48195e, f48196f, f48197g, f48198h};
    }

    @NotNull
    public static kc.a b() {
        return f48200j;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f48199i.clone();
    }
}
