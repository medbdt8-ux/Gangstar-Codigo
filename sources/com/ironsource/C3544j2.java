package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3544j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f37434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final JSONObject f37435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final C3595m2 f37436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f37437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final String f37438e;

    public C3544j2(@NotNull String auctionId, @Nullable JSONObject jSONObject, @Nullable C3595m2 c3595m2, int i10, @NotNull String auctionFallback) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(auctionFallback, "auctionFallback");
        this.f37434a = auctionId;
        this.f37435b = jSONObject;
        this.f37436c = c3595m2;
        this.f37437d = i10;
        this.f37438e = auctionFallback;
    }

    @NotNull
    public final String a() {
        return this.f37434a;
    }

    @Nullable
    public final JSONObject b() {
        return this.f37435b;
    }

    @Nullable
    public final C3595m2 c() {
        return this.f37436c;
    }

    public final int d() {
        return this.f37437d;
    }

    @NotNull
    public final String e() {
        return this.f37438e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3544j2)) {
            return false;
        }
        C3544j2 c3544j2 = (C3544j2) obj;
        return Intrinsics.areEqual(this.f37434a, c3544j2.f37434a) && Intrinsics.areEqual(this.f37435b, c3544j2.f37435b) && Intrinsics.areEqual(this.f37436c, c3544j2.f37436c) && this.f37437d == c3544j2.f37437d && Intrinsics.areEqual(this.f37438e, c3544j2.f37438e);
    }

    @NotNull
    public final String f() {
        return this.f37438e;
    }

    @NotNull
    public final String g() {
        return this.f37434a;
    }

    @Nullable
    public final JSONObject h() {
        return this.f37435b;
    }

    public int hashCode() {
        int iHashCode = this.f37434a.hashCode() * 31;
        JSONObject jSONObject = this.f37435b;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        C3595m2 c3595m2 = this.f37436c;
        return ((((iHashCode2 + (c3595m2 != null ? c3595m2.hashCode() : 0)) * 31) + Integer.hashCode(this.f37437d)) * 31) + this.f37438e.hashCode();
    }

    public final int i() {
        return this.f37437d;
    }

    @Nullable
    public final C3595m2 j() {
        return this.f37436c;
    }

    @NotNull
    public String toString() {
        return "AuctionResponseData(auctionId=" + this.f37434a + ", auctionResponseGenericParam=" + this.f37435b + ", genericNotifications=" + this.f37436c + ", auctionTrial=" + this.f37437d + ", auctionFallback=" + this.f37438e + ")";
    }

    @NotNull
    public final C3544j2 a(@NotNull String auctionId, @Nullable JSONObject jSONObject, @Nullable C3595m2 c3595m2, int i10, @NotNull String auctionFallback) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(auctionFallback, "auctionFallback");
        return new C3544j2(auctionId, jSONObject, c3595m2, i10, auctionFallback);
    }

    public static /* synthetic */ C3544j2 a(C3544j2 c3544j2, String str, JSONObject jSONObject, C3595m2 c3595m2, int i10, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c3544j2.f37434a;
        }
        if ((i11 & 2) != 0) {
            jSONObject = c3544j2.f37435b;
        }
        JSONObject jSONObject2 = jSONObject;
        if ((i11 & 4) != 0) {
            c3595m2 = c3544j2.f37436c;
        }
        C3595m2 c3595m22 = c3595m2;
        if ((i11 & 8) != 0) {
            i10 = c3544j2.f37437d;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            str2 = c3544j2.f37438e;
        }
        return c3544j2.a(str, jSONObject2, c3595m22, i12, str2);
    }
}
