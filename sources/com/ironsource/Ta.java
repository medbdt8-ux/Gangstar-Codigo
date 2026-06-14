package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ta implements Va {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Qa f35818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final K2 f35819b;

    public Ta(@NotNull Qa strategy, @NotNull K2 adUnit) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f35818a = strategy;
        this.f35819b = adUnit;
    }

    @Override // com.ironsource.Va
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f35818a.a("Ad unit is already loaded");
    }

    @Override // com.ironsource.Va
    public void b() {
        this.f35818a.a("Loading a loaded ad");
    }

    @Override // com.ironsource.Va
    public void c() {
        this.f35819b.a(true);
        this.f35818a.a((K2) null);
        Qa qa2 = this.f35818a;
        qa2.a(new Sa(qa2));
    }

    @Override // com.ironsource.Va
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f35818a.a("Ad unit is already loaded");
    }
}
