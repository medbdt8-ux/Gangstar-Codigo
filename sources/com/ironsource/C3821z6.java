package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.z6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3821z6 implements B6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3770w6 f39986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3669q6 f39987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39988c;

    public C3821z6(@NotNull C3770w6 strategy, @NotNull C3669q6 currentAdUnit, boolean z10) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        this.f39986a = strategy;
        this.f39987b = currentAdUnit;
        this.f39988c = z10;
    }

    @Override // com.ironsource.B6
    public void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f39986a.a("show called while loading");
    }

    @Override // com.ironsource.B6
    public void b(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (!this.f39988c) {
            this.f39986a.a(new C3804y6(this.f39986a, this.f39987b, null, false));
            return;
        }
        C3669q6 c3669q6A = this.f39986a.b().a(false, this.f39986a.c());
        this.f39986a.a(new C3804y6(this.f39986a, this.f39987b, c3669q6A, true));
        this.f39986a.d().b(adInfo);
        c3669q6A.a(this.f39986a);
    }

    @Override // com.ironsource.B6
    public void c(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f39986a.a("ad info changed while loading");
    }

    @Override // com.ironsource.B6
    public void loadAd() {
        if (this.f39988c) {
            this.f39986a.a("load called while loading");
        }
        this.f39988c = true;
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f39986a.a("show success while loading");
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f39986a.a("show failed while loading");
    }

    @Override // com.ironsource.B6
    public void a(@NotNull C3669q6 adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f39986a.a("ad expired while loading");
    }

    @Override // com.ironsource.B6
    public void b(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f39986a.a(new C3787x6(this.f39986a));
        if (this.f39988c) {
            this.f39986a.d().a(ironSourceError);
        }
    }
}
