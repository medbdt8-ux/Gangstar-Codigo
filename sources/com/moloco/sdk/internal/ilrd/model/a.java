package com.moloco.sdk.internal.ilrd.model;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f48144a = new a("MAX", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f48145b = new a("LEVELPLAY", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a[] f48146c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ kc.a f48147e;

    static {
        a[] aVarArrA = a();
        f48146c = aVarArrA;
        f48147e = EnumEntriesKt.enumEntries(aVarArrA);
    }

    public a(String str, int i10) {
    }

    public static final /* synthetic */ a[] a() {
        return new a[]{f48144a, f48145b};
    }

    @NotNull
    public static kc.a b() {
        return f48147e;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f48146c.clone();
    }
}
