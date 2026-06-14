package com.ironsource;

import android.app.Activity;
import com.ironsource.C3669q6;
import com.ironsource.InterfaceC3753v6;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class J6 implements InterfaceC3753v6, C3669q6.b, C3669q6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3612n0 f35181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final InterfaceC3753v6.a f35182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3685r6 f35183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3719t6 f35184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final InterfaceC3736u6 f35185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private C3669q6 f35186f;

    public J6(@NotNull C3612n0 adTools, @NotNull InterfaceC3753v6.a config, @NotNull InterfaceC3685r6 fullscreenAdUnitFactory, @NotNull InterfaceC3719t6 fullscreenAdUnitListener, @NotNull InterfaceC3736u6 listener) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(fullscreenAdUnitFactory, "fullscreenAdUnitFactory");
        Intrinsics.checkNotNullParameter(fullscreenAdUnitListener, "fullscreenAdUnitListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f35181a = adTools;
        this.f35182b = config;
        this.f35183c = fullscreenAdUnitFactory;
        this.f35184d = fullscreenAdUnitListener;
        this.f35185e = listener;
    }

    @NotNull
    public final C3612n0 a() {
        return this.f35181a;
    }

    @NotNull
    public final InterfaceC3753v6.a b() {
        return this.f35182b;
    }

    @Override // com.ironsource.C3669q6.b
    public void c(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f35185e.onAdInfoChanged(adInfo);
    }

    @Override // com.ironsource.InterfaceC3753v6
    public void loadAd() {
        C3669q6 c3669q6A = this.f35183c.a(true, this.f35184d);
        c3669q6A.a(this);
        this.f35186f = c3669q6A;
    }

    @Override // com.ironsource.InterfaceC3753v6
    public void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C3669q6 c3669q6 = this.f35186f;
        if (c3669q6 != null) {
            c3669q6.a(activity, this);
        }
    }

    @Override // com.ironsource.C3669q6.b
    public void b(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f35185e.b(adInfo);
    }

    @Override // com.ironsource.C3669q6.b
    public void a(@NotNull C3669q6 adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f35186f = null;
        this.f35185e.a();
    }

    @Override // com.ironsource.C3669q6.b
    public void b(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f35185e.a(ironSourceError);
    }

    @Override // com.ironsource.C3669q6.a
    public void a(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f35185e.a(adInfo);
    }

    @Override // com.ironsource.C3669q6.a
    public void a(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f35185e.c(ironSourceError);
    }
}
