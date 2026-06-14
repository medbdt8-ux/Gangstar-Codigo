package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class G6 implements I6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C6 f34966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3669q6 f34967b;

    public G6(@NotNull C6 strategy, @NotNull C3669q6 adUnit) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f34966a = strategy;
        this.f34967b = adUnit;
    }

    @Override // com.ironsource.I6
    public void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f34967b.a(activity, this.f34966a);
    }

    @Override // com.ironsource.I6
    public void b(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34966a.d().onAdInfoChanged(adInfo);
    }

    @Override // com.ironsource.I6
    public void c(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34966a.a("Ad unit is already loaded");
    }

    @Override // com.ironsource.I6
    public void loadAd() {
        C6 c62 = this.f34966a;
        c62.a(new D6(c62, null, false, 4, null));
        this.f34966a.loadAd();
    }

    @Override // com.ironsource.I6
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f34966a.a("load failed after ad unit is already loaded");
    }

    @Override // com.ironsource.I6
    public void c(@Nullable IronSourceError ironSourceError) {
        if (!C3429c5.f36851a.a(ironSourceError)) {
            C6 c62 = this.f34966a;
            c62.a(new D6(c62, null, false, 4, null));
        }
        this.f34966a.d().c(ironSourceError);
    }

    @Override // com.ironsource.I6
    public void a() {
        C6 c62 = this.f34966a;
        c62.a(new D6(c62, null, true));
        this.f34966a.d().a();
    }

    @Override // com.ironsource.I6
    public void a(@NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34966a.d().a(adInfo);
        C3669q6 c3669q6A = this.f34966a.b().a(false, this.f34966a.c());
        C6 c62 = this.f34966a;
        c62.a(new F6(c62, this.f34967b, c3669q6A));
        c3669q6A.a(this.f34966a);
    }
}
