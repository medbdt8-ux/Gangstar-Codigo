package com.ironsource;

import android.app.Activity;
import com.ironsource.C3669q6;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class C6 implements InterfaceC3753v6, C3669q6.b, C3669q6.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f34484f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f34485g = "Fullscreen ProgressiveOnShown Strategy";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3612n0 f34486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final InterfaceC3685r6 f34487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3719t6 f34488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3736u6 f34489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private I6 f34490e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public C6(@NotNull C3612n0 adTools, @NotNull InterfaceC3685r6 factory, @NotNull InterfaceC3719t6 fullscreenAdUnitListener, @NotNull InterfaceC3736u6 listener) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(fullscreenAdUnitListener, "fullscreenAdUnitListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f34486a = adTools;
        this.f34487b = factory;
        this.f34488c = fullscreenAdUnitListener;
        this.f34489d = listener;
        this.f34490e = new D6(this, null, false, 4, null);
    }

    @NotNull
    public final C3612n0 a() {
        return this.f34486a;
    }

    @NotNull
    public final InterfaceC3685r6 b() {
        return this.f34487b;
    }

    @NotNull
    public final InterfaceC3719t6 c() {
        return this.f34488c;
    }

    @NotNull
    public final InterfaceC3736u6 d() {
        return this.f34489d;
    }

    @Override // com.ironsource.InterfaceC3753v6
    public void loadAd() {
        this.f34490e.loadAd();
    }

    @Override // com.ironsource.InterfaceC3753v6
    public void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f34490e.a(activity);
    }

    @Override // com.ironsource.C3669q6.b
    public void b(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34490e.c(adInfo);
    }

    @Override // com.ironsource.C3669q6.b
    public void c(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34490e.b(adInfo);
    }

    public final void a(@NotNull I6 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f34490e = state;
    }

    @Override // com.ironsource.C3669q6.b
    public void b(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f34490e.a(ironSourceError);
    }

    public final void a(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f34486a.e().h().f("Fullscreen ProgressiveOnShown Strategy - " + message);
    }

    @Override // com.ironsource.C3669q6.a
    public void a(@NotNull C3669q6 adUnit, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.f34490e.a(adInfo);
    }

    @Override // com.ironsource.C3669q6.a
    public void a(@NotNull C3669q6 adUnit, @Nullable IronSourceError ironSourceError) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f34490e.c(ironSourceError);
    }

    @Override // com.ironsource.C3669q6.b
    public void a(@NotNull C3669q6 adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f34490e.a();
    }
}
