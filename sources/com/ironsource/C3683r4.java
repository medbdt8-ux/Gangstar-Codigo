package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.r4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3683r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f38847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f38848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f38849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f38850d;

    public C3683r4() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    public final String a() {
        return this.f38847a;
    }

    @NotNull
    public final String b() {
        return this.f38848b;
    }

    @NotNull
    public final String c() {
        return this.f38849c;
    }

    @NotNull
    public final String d() {
        return this.f38850d;
    }

    @NotNull
    public final String e() {
        return this.f38850d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3683r4)) {
            return false;
        }
        C3683r4 c3683r4 = (C3683r4) obj;
        return Intrinsics.areEqual(this.f38847a, c3683r4.f38847a) && Intrinsics.areEqual(this.f38848b, c3683r4.f38848b) && Intrinsics.areEqual(this.f38849c, c3683r4.f38849c) && Intrinsics.areEqual(this.f38850d, c3683r4.f38850d);
    }

    @NotNull
    public final String f() {
        return this.f38849c;
    }

    @NotNull
    public final String g() {
        return this.f38847a;
    }

    @NotNull
    public final String h() {
        return this.f38848b;
    }

    public int hashCode() {
        return (((((this.f38847a.hashCode() * 31) + this.f38848b.hashCode()) * 31) + this.f38849c.hashCode()) * 31) + this.f38850d.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomAdapterSettings(customNetworkAdapterName=" + this.f38847a + ", customRewardedVideoAdapterName=" + this.f38848b + ", customInterstitialAdapterName=" + this.f38849c + ", customBannerAdapterName=" + this.f38850d + ")";
    }

    public C3683r4(@NotNull String customNetworkAdapterName, @NotNull String customRewardedVideoAdapterName, @NotNull String customInterstitialAdapterName, @NotNull String customBannerAdapterName) {
        Intrinsics.checkNotNullParameter(customNetworkAdapterName, "customNetworkAdapterName");
        Intrinsics.checkNotNullParameter(customRewardedVideoAdapterName, "customRewardedVideoAdapterName");
        Intrinsics.checkNotNullParameter(customInterstitialAdapterName, "customInterstitialAdapterName");
        Intrinsics.checkNotNullParameter(customBannerAdapterName, "customBannerAdapterName");
        this.f38847a = customNetworkAdapterName;
        this.f38848b = customRewardedVideoAdapterName;
        this.f38849c = customInterstitialAdapterName;
        this.f38850d = customBannerAdapterName;
    }

    @NotNull
    public final C3683r4 a(@NotNull String customNetworkAdapterName, @NotNull String customRewardedVideoAdapterName, @NotNull String customInterstitialAdapterName, @NotNull String customBannerAdapterName) {
        Intrinsics.checkNotNullParameter(customNetworkAdapterName, "customNetworkAdapterName");
        Intrinsics.checkNotNullParameter(customRewardedVideoAdapterName, "customRewardedVideoAdapterName");
        Intrinsics.checkNotNullParameter(customInterstitialAdapterName, "customInterstitialAdapterName");
        Intrinsics.checkNotNullParameter(customBannerAdapterName, "customBannerAdapterName");
        return new C3683r4(customNetworkAdapterName, customRewardedVideoAdapterName, customInterstitialAdapterName, customBannerAdapterName);
    }

    public static /* synthetic */ C3683r4 a(C3683r4 c3683r4, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c3683r4.f38847a;
        }
        if ((i10 & 2) != 0) {
            str2 = c3683r4.f38848b;
        }
        if ((i10 & 4) != 0) {
            str3 = c3683r4.f38849c;
        }
        if ((i10 & 8) != 0) {
            str4 = c3683r4.f38850d;
        }
        return c3683r4.a(str, str2, str3, str4);
    }

    public /* synthetic */ C3683r4(String str, String str2, String str3, String str4, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4);
    }
}
