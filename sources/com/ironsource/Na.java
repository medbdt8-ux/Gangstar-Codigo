package com.ironsource;

import com.ironsource.AbstractC3512h3;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Na implements Oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Ea f35462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final K2 f35463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final K2 f35464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f35465d;

    public Na(@NotNull Ea strategy, @NotNull K2 currentAdUnit, @NotNull K2 reloadingAdUnit, long j10) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(currentAdUnit, "currentAdUnit");
        Intrinsics.checkNotNullParameter(reloadingAdUnit, "reloadingAdUnit");
        this.f35462a = strategy;
        this.f35463b = currentAdUnit;
        this.f35464c = reloadingAdUnit;
        this.f35465d = j10;
    }

    @Override // com.ironsource.L0
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f35462a.a(adUnitCallback, this.f35464c, this.f35463b, (AbstractC3512h3) new AbstractC3512h3.c(this.f35462a.p().a() - this.f35465d, AbstractC3512h3.d.C0445d.f37262a), false, Long.valueOf(this.f35465d));
    }

    @Override // com.ironsource.Oa
    public void b() {
        this.f35462a.a("Loading an ad while reloading after timer finished");
    }

    @Override // com.ironsource.Oa
    public void c() {
        this.f35463b.a(true);
        this.f35464c.a(true);
        Ea ea2 = this.f35462a;
        ea2.a((Oa) new Ha(ea2));
    }

    @Override // com.ironsource.Oa
    public void d() {
        Ea ea2 = this.f35462a;
        ea2.a((Oa) new Ka(ea2, this.f35463b));
    }

    @Override // com.ironsource.Oa
    public void f() {
    }

    @Override // com.ironsource.L0
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f35462a.a(ironSourceError, this.f35463b, (AbstractC3512h3) new AbstractC3512h3.c(this.f35462a.p().a() - this.f35465d, AbstractC3512h3.d.c.f37261a), true, false, Long.valueOf(this.f35465d));
    }
}
