package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ra implements Va {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Qa f35679a;

    public Ra(@NotNull Qa strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.f35679a = strategy;
    }

    @Override // com.ironsource.Va
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f35679a.a("Received load success before load called");
    }

    @Override // com.ironsource.Va
    public void b() {
        K2 k2A = this.f35679a.i().a(true);
        this.f35679a.a(k2A);
        Qa qa2 = this.f35679a;
        qa2.a(new Ua(qa2, k2A));
        k2A.a(this.f35679a.g());
    }

    @Override // com.ironsource.Va
    public void c() {
        K2 k2K = this.f35679a.k();
        if (k2K != null) {
            k2K.a(false);
        }
        this.f35679a.a((K2) null);
        Qa qa2 = this.f35679a;
        qa2.a(new Sa(qa2));
    }

    @Override // com.ironsource.Va
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f35679a.a("Received load failed before load called");
    }
}
