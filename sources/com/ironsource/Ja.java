package com.ironsource;

import com.ironsource.AbstractC3512h3;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ja implements Oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Ea f35187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final K2 f35188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35189c;

    public Ja(@NotNull Ea strategy, @NotNull K2 currentAdUnit, boolean z10) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        this.f35187a = strategy;
        this.f35188b = currentAdUnit;
        this.f35189c = z10;
    }

    @Override // com.ironsource.L0
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f35187a.a(adUnitCallback, this.f35188b, (K2) null, new AbstractC3512h3.a(AbstractC3512h3.b.C0444b.f37255a), this.f35189c, (Long) null);
    }

    @Override // com.ironsource.Oa
    public void b() {
        this.f35187a.a("Loading an ad while loading");
    }

    @Override // com.ironsource.Oa
    public void c() {
        this.f35188b.a(true);
        Ea ea2 = this.f35187a;
        ea2.a((Oa) new Ha(ea2));
    }

    @Override // com.ironsource.Oa
    public void d() {
        this.f35189c = true;
    }

    @Override // com.ironsource.Oa
    public void f() {
        this.f35189c = false;
    }

    @Override // com.ironsource.L0
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f35187a.a(ironSourceError, this.f35188b, (AbstractC3512h3) new AbstractC3512h3.a(AbstractC3512h3.b.a.f37254a), false, this.f35189c, (Long) null);
    }
}
