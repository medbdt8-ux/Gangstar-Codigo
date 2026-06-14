package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class A6 implements B6, InterfaceC3719t6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3770w6 f34404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3669q6 f34405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private C3669q6 f34406c;

    public A6(@NotNull C3770w6 strategy, @NotNull C3669q6 currentAdUnit, @Nullable C3669q6 c3669q6) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        this.f34404a = strategy;
        this.f34405b = currentAdUnit;
        this.f34406c = c3669q6;
        currentAdUnit.a(this);
    }

    @Override // com.ironsource.B6
    public void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f34404a.a("show called while showing");
    }

    @Override // com.ironsource.B6
    public void b(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (adUnit == this.f34405b) {
            this.f34404a.a("load success while current ad is showing");
        }
    }

    @Override // com.ironsource.B6
    public void c(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (adUnit == this.f34405b) {
            this.f34404a.a("ad info changed while current ad is showing");
        }
    }

    @Override // com.ironsource.J0
    public void e() {
        this.f34404a.c().e();
    }

    @Override // com.ironsource.B6
    public void loadAd() {
        this.f34404a.a("load called while showing");
    }

    @Override // com.ironsource.InterfaceC3719t6
    public void onClosed() {
        this.f34404a.a(a(this, null, 1, null));
        this.f34404a.c().onClosed();
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (Intrinsics.areEqual(adUnit, this.f34405b)) {
            this.f34404a.d().a(adInfo);
        } else {
            this.f34404a.a("progressive show success while showing current ad");
        }
    }

    @Override // com.ironsource.B6
    public void b(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        if (adUnit == this.f34406c) {
            this.f34406c = null;
        } else {
            this.f34404a.a("load failed while current ad is showing");
        }
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        if (!Intrinsics.areEqual(adUnit, this.f34405b)) {
            this.f34404a.a("progressive show failed while showing current ad");
            return;
        }
        this.f34404a.a(a(ironSourceError));
        this.f34404a.d().c(ironSourceError);
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        if (adUnit == this.f34406c) {
            this.f34406c = null;
        } else {
            this.f34404a.a("ad expired while current ad is showing");
        }
    }

    @Override // com.ironsource.InterfaceC3719t6
    public void a(@NotNull LevelPlayReward reward) {
        Intrinsics.checkNotNullParameter(reward, "reward");
        this.f34404a.c().a(reward);
    }

    static /* synthetic */ B6 a(A6 a62, IronSourceError ironSourceError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            ironSourceError = null;
        }
        return a62.a(ironSourceError);
    }

    private final B6 a(IronSourceError ironSourceError) {
        if (C3429c5.f36851a.a(ironSourceError)) {
            return new C3804y6(this.f34404a, this.f34405b, this.f34406c, true);
        }
        C3669q6 c3669q6 = this.f34406c;
        if (c3669q6 == null) {
            return new C3787x6(this.f34404a);
        }
        if (c3669q6.e() != null) {
            return new C3804y6(this.f34404a, c3669q6, null, false, 8, null);
        }
        return new C3821z6(this.f34404a, c3669q6, false);
    }
}
