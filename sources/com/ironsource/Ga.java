package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ga implements Oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Ea f34987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34988b;

    public Ga(@NotNull Ea strategy, boolean z10) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.f34987a = strategy;
        this.f34988b = z10;
    }

    @Override // com.ironsource.L0
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f34987a.a("Received load success before load");
    }

    @Override // com.ironsource.Oa
    public void b() {
        K2 k2A = this.f34987a.j().a(true);
        k2A.a(this.f34987a.g());
        this.f34987a.a((Oa) new Ja(this.f34987a, k2A, this.f34988b));
    }

    @Override // com.ironsource.Oa
    public void c() {
        Ea ea2 = this.f34987a;
        ea2.a((Oa) new Ha(ea2));
    }

    @Override // com.ironsource.Oa
    public void d() {
        this.f34988b = true;
    }

    @Override // com.ironsource.Oa
    public void f() {
        this.f34988b = false;
    }

    @Override // com.ironsource.L0
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f34987a.a("Received load failed before load");
    }

    public /* synthetic */ Ga(Ea ea2, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
        this(ea2, (i10 & 2) != 0 ? false : z10);
    }
}
