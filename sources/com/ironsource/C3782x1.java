package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3782x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f39827a;

    /* JADX WARN: Multi-variable type inference failed */
    public C3782x1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final String a() {
        return this.f39827a;
    }

    @NotNull
    public final String b() {
        return this.f39827a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3782x1) && Intrinsics.areEqual(this.f39827a, ((C3782x1) obj).f39827a);
    }

    public int hashCode() {
        return this.f39827a.hashCode();
    }

    @NotNull
    public String toString() {
        return "ApplicationAuctionSettings(auctionData=" + this.f39827a + ")";
    }

    public C3782x1(@NotNull String auctionData) {
        Intrinsics.checkNotNullParameter(auctionData, "auctionData");
        this.f39827a = auctionData;
    }

    @NotNull
    public final C3782x1 a(@NotNull String auctionData) {
        Intrinsics.checkNotNullParameter(auctionData, "auctionData");
        return new C3782x1(auctionData);
    }

    public /* synthetic */ C3782x1(String str, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ C3782x1 a(C3782x1 c3782x1, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c3782x1.f39827a;
        }
        return c3782x1.a(str);
    }
}
