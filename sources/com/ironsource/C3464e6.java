package com.ironsource;

import android.app.Activity;
import com.ironsource.InterfaceC3753v6;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.e6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3464e6 extends AbstractC3592m implements InterfaceC3719t6, InterfaceC3736u6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final InterfaceC3498g6 f37003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final C3475f0 f37004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3753v6 f37005d;

    public /* synthetic */ C3464e6(InterfaceC3498g6 interfaceC3498g6, C3612n0 c3612n0, C3475f0 c3475f0, InterfaceC3753v6.b bVar, InterfaceC3685r6 interfaceC3685r6, int i10, kotlin.jvm.internal.l lVar) {
        this(interfaceC3498g6, c3612n0, c3475f0, (i10 & 8) != 0 ? new InterfaceC3753v6.b() : bVar, interfaceC3685r6);
    }

    public final void a(@NotNull Activity activity, @Nullable C3454dd c3454dd) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f37004c.a(c3454dd);
        this.f37005d.a(activity);
    }

    @Override // com.ironsource.InterfaceC3736u6
    public void b(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f37003b.onAdLoaded(adInfo);
    }

    @Override // com.ironsource.InterfaceC3736u6
    public void c(@Nullable IronSourceError ironSourceError) {
        InterfaceC3498g6 interfaceC3498g6 = this.f37003b;
        String string = this.f37004c.b().toString();
        Intrinsics.checkNotNullExpressionValue(string, "adProperties.adId.toString()");
        interfaceC3498g6.a(new LevelPlayAdError(ironSourceError, string, this.f37004c.c()));
    }

    @Override // com.ironsource.J0
    public void e() {
        this.f37003b.onAdClicked();
    }

    public final void m() {
        this.f37005d.loadAd();
    }

    @Override // com.ironsource.InterfaceC3736u6
    public void onAdInfoChanged(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f37003b.onAdInfoChanged(adInfo);
    }

    @Override // com.ironsource.InterfaceC3719t6
    public void onClosed() {
        this.f37003b.onAdClosed();
    }

    public C3464e6(@NotNull InterfaceC3498g6 listener, @NotNull C3612n0 adTools, @NotNull C3475f0 adProperties, @NotNull InterfaceC3753v6.b adUnitStrategyFactory, @NotNull InterfaceC3685r6 fullscreenAdUnitFactory) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(adUnitStrategyFactory, "adUnitStrategyFactory");
        Intrinsics.checkNotNullParameter(fullscreenAdUnitFactory, "fullscreenAdUnitFactory");
        this.f37003b = listener;
        this.f37004c = adProperties;
        this.f37005d = adUnitStrategyFactory.a(adTools, adTools.b(adProperties.e(), adProperties.c()), fullscreenAdUnitFactory, this, this);
    }

    @Override // com.ironsource.InterfaceC3736u6
    public void a(@Nullable IronSourceError ironSourceError) {
        InterfaceC3498g6 interfaceC3498g6 = this.f37003b;
        String string = this.f37004c.b().toString();
        Intrinsics.checkNotNullExpressionValue(string, "adProperties.adId.toString()");
        interfaceC3498g6.onAdLoadFailed(new LevelPlayAdError(ironSourceError, string, this.f37004c.c()));
    }

    @Override // com.ironsource.InterfaceC3736u6
    public void a(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f37003b.onAdDisplayed(adInfo);
    }

    @Override // com.ironsource.InterfaceC3719t6
    public void a(@NotNull LevelPlayReward reward) {
        Intrinsics.checkNotNullParameter(reward, "reward");
        this.f37003b.a(reward);
    }

    @Override // com.ironsource.InterfaceC3736u6
    public void a() {
        this.f37003b.a();
    }
}
