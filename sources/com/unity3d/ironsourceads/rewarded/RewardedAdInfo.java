package com.unity3d.ironsourceads.rewarded;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RewardedAdInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f53931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f53932b;

    public RewardedAdInfo(@NotNull String instanceId, @NotNull String adId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(adId, "adId");
        this.f53931a = instanceId;
        this.f53932b = adId;
    }

    @NotNull
    public final String getAdId() {
        return this.f53932b;
    }

    @NotNull
    public final String getInstanceId() {
        return this.f53931a;
    }

    @NotNull
    public String toString() {
        return "[instanceId: '" + this.f53931a + "', adId: '" + this.f53932b + "']";
    }
}
