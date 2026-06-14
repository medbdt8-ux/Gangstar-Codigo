package com.ironsource;

import android.app.Activity;
import com.ironsource.C3669q6;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.w6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3770w6 implements InterfaceC3753v6, C3669q6.b, C3669q6.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f39731f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f39732g = "Fullscreen ProgressiveOnLoaded Strategy";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3612n0 f39733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final InterfaceC3685r6 f39734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3719t6 f39735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3736u6 f39736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private B6 f39737e;

    /* JADX INFO: renamed from: com.ironsource.w6$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public C3770w6(@NotNull C3612n0 adTools, @NotNull InterfaceC3685r6 factory, @NotNull InterfaceC3719t6 fullscreenAdUnitListener, @NotNull InterfaceC3736u6 listener) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(fullscreenAdUnitListener, "fullscreenAdUnitListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f39733a = adTools;
        this.f39734b = factory;
        this.f39735c = fullscreenAdUnitListener;
        this.f39736d = listener;
        this.f39737e = new C3787x6(this);
    }

    @NotNull
    public final C3612n0 a() {
        return this.f39733a;
    }

    @NotNull
    public final InterfaceC3685r6 b() {
        return this.f39734b;
    }

    @NotNull
    public final InterfaceC3719t6 c() {
        return this.f39735c;
    }

    @NotNull
    public final InterfaceC3736u6 d() {
        return this.f39736d;
    }

    @Override // com.ironsource.InterfaceC3753v6
    public void loadAd() {
        this.f39737e.loadAd();
    }

    public final void a(@NotNull B6 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f39737e = state;
    }

    @Override // com.ironsource.C3669q6.b
    public void b(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f39737e.b(adUnit, adInfo);
    }

    @Override // com.ironsource.C3669q6.b
    public void c(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f39737e.c(adUnit, adInfo);
    }

    @Override // com.ironsource.InterfaceC3753v6
    public void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f39737e.a(activity);
    }

    @Override // com.ironsource.C3669q6.b
    public void b(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f39737e.b(adUnit, ironSourceError);
    }

    @Override // com.ironsource.C3669q6.b
    public void a(@NotNull C3669q6 adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f39737e.a(adUnit);
    }

    @Override // com.ironsource.C3669q6.a
    public void a(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f39737e.a(adUnit, adInfo);
    }

    @Override // com.ironsource.C3669q6.a
    public void a(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f39737e.a(adUnit, ironSourceError);
    }

    public final void a(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f39733a.e().h().f("Fullscreen ProgressiveOnLoaded Strategy - " + message);
    }
}
