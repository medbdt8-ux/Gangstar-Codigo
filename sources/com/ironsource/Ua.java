package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ua implements Va {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Qa f35856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final K2 f35857b;

    public Ua(@NotNull Qa strategy, @NotNull K2 adUnit) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f35856a = strategy;
        this.f35857b = adUnit;
    }

    @Override // com.ironsource.Va
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f35856a.a(adUnitCallback, this.f35857b);
        Qa qa2 = this.f35856a;
        qa2.a(new Ta(qa2, this.f35857b));
    }

    @Override // com.ironsource.Va
    public void b() {
        this.f35856a.a("Loading an ad while loading");
    }

    @Override // com.ironsource.Va
    public void c() {
        this.f35857b.a(true);
        this.f35856a.a((K2) null);
        Qa qa2 = this.f35856a;
        qa2.a(new Sa(qa2));
    }

    @Override // com.ironsource.Va
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f35856a.a(ironSourceError);
        this.f35857b.a(false);
        this.f35856a.a((K2) null);
        Qa qa2 = this.f35856a;
        qa2.a(new Sa(qa2));
    }
}
