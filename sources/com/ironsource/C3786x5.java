package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.x5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3786x5 implements InterfaceC3826zb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterstitialAdRequest f39830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3790x9 f39831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3647p1 f39832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final IronSourceError f39833d;

    public C3786x5(@NotNull InterstitialAdRequest adRequest, @NotNull C3790x9 adLoadTaskListener, @NotNull InterfaceC3647p1 analytics, @NotNull IronSourceError error) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(adLoadTaskListener, "adLoadTaskListener");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(error, "error");
        this.f39830a = adRequest;
        this.f39831b = adLoadTaskListener;
        this.f39832c = analytics;
        this.f39833d = error;
    }

    @NotNull
    public final IronSourceError a() {
        return this.f39833d;
    }

    @Override // com.ironsource.InterfaceC3826zb
    public void start() {
        C3718t5 c3718t5 = new C3718t5(this.f39832c, this.f39830a.getAdId$mediationsdk_release(), this.f39830a.getProviderName$mediationsdk_release());
        c3718t5.a();
        c3718t5.a(this.f39833d);
        this.f39831b.b(this.f39833d);
    }
}
