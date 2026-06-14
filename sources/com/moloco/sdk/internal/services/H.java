package com.moloco.sdk.internal.services;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f49039a = new H("UNKNOWN", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H f49040b = new H("PORTRAIT", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final H f49041c = new H("LANDSCAPE", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ H[] f49042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ kc.a f49043f;

    static {
        H[] hArrA = a();
        f49042e = hArrA;
        f49043f = EnumEntriesKt.enumEntries(hArrA);
    }

    public H(String str, int i10) {
    }

    public static final /* synthetic */ H[] a() {
        return new H[]{f49039a, f49040b, f49041c};
    }

    @NotNull
    public static kc.a b() {
        return f49043f;
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f49042e.clone();
    }
}
