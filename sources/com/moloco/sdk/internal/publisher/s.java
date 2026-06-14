package com.moloco.sdk.internal.publisher;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f48892a = new s(com.ironsource.mediationsdk.l.f38098a, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f48893b = new s("BANNER_TABLET", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f48894c = new s("MREC", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f48895e = new s("NATIVE_AD_MEDIATION", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s f48896f = new s("NATIVE_BANNER", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final s f48897g = new s("INTERSTITIAL", 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final s f48898h = new s("REWARDED", 6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ s[] f48899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ a f48900j;

    static {
        s[] sVarArrA = a();
        f48899i = sVarArrA;
        f48900j = EnumEntriesKt.enumEntries(sVarArrA);
    }

    public s(String str, int i10) {
    }

    public static final /* synthetic */ s[] a() {
        return new s[]{f48892a, f48893b, f48894c, f48895e, f48896f, f48897g, f48898h};
    }

    @NotNull
    public static a b() {
        return f48900j;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f48899i.clone();
    }
}
