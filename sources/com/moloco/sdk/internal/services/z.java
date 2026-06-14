package com.moloco.sdk.internal.services;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f49494a = new z("SILENT", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f49495b = new z("VIBRATE", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f49496c = new z("NORMAL", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ z[] f49497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ kc.a f49498f;

    static {
        z[] zVarArrA = a();
        f49497e = zVarArrA;
        f49498f = EnumEntriesKt.enumEntries(zVarArrA);
    }

    public z(String str, int i10) {
    }

    public static final /* synthetic */ z[] a() {
        return new z[]{f49494a, f49495b, f49496c};
    }

    @NotNull
    public static kc.a b() {
        return f49498f;
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f49497e.clone();
    }
}
