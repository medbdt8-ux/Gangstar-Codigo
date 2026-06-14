package com.moloco.sdk.internal.services.bidtoken;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f49065a = new B("NEEDS_REFRESH", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B f49066b = new B("EXPIRING", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B f49067c = new B("NO_REFRESH_NEEDED", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ B[] f49068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a f49069f;

    static {
        B[] bArrA = a();
        f49068e = bArrA;
        f49069f = EnumEntriesKt.enumEntries(bArrA);
    }

    public B(String str, int i10) {
    }

    public static final /* synthetic */ B[] a() {
        return new B[]{f49065a, f49066b, f49067c};
    }

    @NotNull
    public static a c() {
        return f49069f;
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) f49068e.clone();
    }

    public final boolean b() {
        return this == f49066b || this == f49067c;
    }
}
