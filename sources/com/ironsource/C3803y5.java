package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.rewarded.RewardedAdRequest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.y5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3803y5 implements InterfaceC3826zb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final RewardedAdRequest f39886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Jd f39887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3647p1 f39888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final IronSourceError f39889d;

    public C3803y5(@NotNull RewardedAdRequest adRequest, @NotNull Jd adLoadTaskListener, @NotNull InterfaceC3647p1 analytics, @NotNull IronSourceError error) {
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        Intrinsics.checkNotNullParameter(adLoadTaskListener, "adLoadTaskListener");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(error, "error");
        this.f39886a = adRequest;
        this.f39887b = adLoadTaskListener;
        this.f39888c = analytics;
        this.f39889d = error;
    }

    @NotNull
    public final IronSourceError a() {
        return this.f39889d;
    }

    @Override // com.ironsource.InterfaceC3826zb
    public void start() {
        C3718t5 c3718t5 = new C3718t5(this.f39888c, this.f39886a.getAdId$mediationsdk_release(), this.f39886a.getProviderName$mediationsdk_release());
        c3718t5.a();
        c3718t5.a(this.f39889d);
        this.f39887b.b(this.f39889d);
    }
}
