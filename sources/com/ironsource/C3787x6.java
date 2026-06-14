package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.x6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3787x6 implements B6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3770w6 f39834a;

    public C3787x6(@NotNull C3770w6 strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.f39834a = strategy;
    }

    @Override // com.ironsource.B6
    public void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f39834a.a("show called before load success");
    }

    @Override // com.ironsource.B6
    public void b(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f39834a.a("load success before load called");
    }

    @Override // com.ironsource.B6
    public void c(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f39834a.a("load success with better ad before load called");
    }

    @Override // com.ironsource.B6
    public void loadAd() {
        C3669q6 c3669q6A = this.f39834a.b().a(true, this.f39834a.c());
        this.f39834a.a(new C3821z6(this.f39834a, c3669q6A, true));
        c3669q6A.a(this.f39834a);
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f39834a.a("ad expired before load called");
    }

    @Override // com.ironsource.B6
    public void b(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f39834a.a("load failed before load called");
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f39834a.a("ad display success before load called");
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f39834a.a("ad display failed before load called");
    }
}
