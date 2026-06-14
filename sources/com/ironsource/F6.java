package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class F6 implements I6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C6 f34888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3669q6 f34889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final C3669q6 f34890c;

    public F6(@NotNull C6 strategy, @NotNull C3669q6 currentAdUnit, @NotNull C3669q6 progressiveAdUnit) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        Intrinsics.checkNotNullParameter(progressiveAdUnit, "progressiveAdUnit");
        this.f34888a = strategy;
        this.f34889b = currentAdUnit;
        this.f34890c = progressiveAdUnit;
    }

    @Override // com.ironsource.I6
    public void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f34888a.d().c(new IronSourceError(LevelPlayAdError.ERROR_CODE_SHOW_WHILE_LOAD, "Show called while progressive loading another ad"));
    }

    @Override // com.ironsource.I6
    public void b(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34888a.a("load success with better ad before progressive load success");
    }

    @Override // com.ironsource.I6
    public void c(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        C6 c62 = this.f34888a;
        c62.a(new E6(c62, this.f34889b, this.f34890c, adInfo));
    }

    @Override // com.ironsource.I6
    public void loadAd() {
        C6 c62 = this.f34888a;
        c62.a(new H6(c62, this.f34890c));
    }

    @Override // com.ironsource.I6
    public void a(@Nullable IronSourceError ironSourceError) {
        C6 c62 = this.f34888a;
        c62.a(new D6(c62, this.f34889b, false, 4, null));
    }

    @Override // com.ironsource.I6
    public void a() {
        this.f34888a.a("ad expired before progressive load success");
    }

    @Override // com.ironsource.I6
    public void a(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34888a.a("show success before progressive load success");
    }

    @Override // com.ironsource.I6
    public void c(@Nullable IronSourceError ironSourceError) {
        this.f34888a.a("show failed before progressive load success");
    }
}
