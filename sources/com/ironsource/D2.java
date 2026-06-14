package com.ironsource;

import com.unity3d.ironsourceads.banner.BannerAdView;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class D2 implements C2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC3647p1 f34548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Executor f34549b;

    public D2(@NotNull InterfaceC3647p1 analytics, @NotNull Executor callbackExecutor) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(callbackExecutor, "callbackExecutor");
        this.f34548a = analytics;
        this.f34549b = callbackExecutor;
    }

    @Override // com.ironsource.C2
    @NotNull
    public BannerAdView a(@NotNull L9 adInstance, @NotNull C3517h8 adContainer, @NotNull V1 auctionDataReporter) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        Intrinsics.checkNotNullParameter(auctionDataReporter, "auctionDataReporter");
        return new BannerAdView(new O2(adInstance, adContainer, auctionDataReporter, this.f34548a, null, null, null, null, 240, null));
    }
}
