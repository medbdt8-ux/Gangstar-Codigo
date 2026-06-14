package com.unity3d.ironsourceads.banner;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class BannerAdInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f53884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f53885b;

    public BannerAdInfo(@NotNull String instanceId, @NotNull String adId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(adId, "adId");
        this.f53884a = instanceId;
        this.f53885b = adId;
    }

    public static /* synthetic */ BannerAdInfo copy$default(BannerAdInfo bannerAdInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bannerAdInfo.f53884a;
        }
        if ((i10 & 2) != 0) {
            str2 = bannerAdInfo.f53885b;
        }
        return bannerAdInfo.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.f53884a;
    }

    @NotNull
    public final String component2() {
        return this.f53885b;
    }

    @NotNull
    public final BannerAdInfo copy(@NotNull String instanceId, @NotNull String adId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(adId, "adId");
        return new BannerAdInfo(instanceId, adId);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerAdInfo)) {
            return false;
        }
        BannerAdInfo bannerAdInfo = (BannerAdInfo) obj;
        return Intrinsics.areEqual(this.f53884a, bannerAdInfo.f53884a) && Intrinsics.areEqual(this.f53885b, bannerAdInfo.f53885b);
    }

    @NotNull
    public final String getAdId() {
        return this.f53885b;
    }

    @NotNull
    public final String getInstanceId() {
        return this.f53884a;
    }

    public int hashCode() {
        return (this.f53884a.hashCode() * 31) + this.f53885b.hashCode();
    }

    @NotNull
    public String toString() {
        return "[instanceId: '" + this.f53884a + "', adId: '" + this.f53885b + "']";
    }
}
