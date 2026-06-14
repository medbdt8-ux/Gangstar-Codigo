package com.unity3d.ironsourceads.interstitial;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class InterstitialAdInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f53918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f53919b;

    public InterstitialAdInfo(@NotNull String instanceId, @NotNull String adId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(adId, "adId");
        this.f53918a = instanceId;
        this.f53919b = adId;
    }

    @NotNull
    public final String getAdId() {
        return this.f53919b;
    }

    @NotNull
    public final String getInstanceId() {
        return this.f53918a;
    }

    @NotNull
    public String toString() {
        return "[instanceId: '" + this.f53918a + "', adId: '" + this.f53919b + "']";
    }
}
