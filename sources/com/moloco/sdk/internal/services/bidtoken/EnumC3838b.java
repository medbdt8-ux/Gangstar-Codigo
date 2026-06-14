package com.moloco.sdk.internal.services.bidtoken;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.moloco.sdk.internal.services.bidtoken.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
public final class EnumC3838b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3838b f49072b = new EnumC3838b("UNKNOWN", 0, -100);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3838b f49073c = new EnumC3838b("HTTP_REQUEST_TIMEOUT", 1, -101);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC3838b f49074e = new EnumC3838b("UNKNOWN_HOST", 2, -102);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC3838b[] f49075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a f49076g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49077a;

    static {
        EnumC3838b[] enumC3838bArrA = a();
        f49075f = enumC3838bArrA;
        f49076g = EnumEntriesKt.enumEntries(enumC3838bArrA);
    }

    public EnumC3838b(String str, int i10, int i11) {
        this.f49077a = i11;
    }

    public static final /* synthetic */ EnumC3838b[] a() {
        return new EnumC3838b[]{f49072b, f49073c, f49074e};
    }

    @NotNull
    public static a b() {
        return f49076g;
    }

    public static EnumC3838b valueOf(String str) {
        return (EnumC3838b) Enum.valueOf(EnumC3838b.class, str);
    }

    public static EnumC3838b[] values() {
        return (EnumC3838b[]) f49075f.clone();
    }

    public final int c() {
        return this.f49077a;
    }
}
