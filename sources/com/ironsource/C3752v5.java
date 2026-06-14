package com.ironsource;

import com.ironsource.C3577l1;
import com.ironsource.InterfaceC3527i1;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.v5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3752v5 implements InterfaceC3826zb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final IronSourceError f39639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3444d3 f39640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3647p1 f39641c;

    public C3752v5(@NotNull IronSourceError error, @NotNull C3444d3 adLoadTaskListener, @NotNull InterfaceC3647p1 analytics) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(adLoadTaskListener, "adLoadTaskListener");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f39639a = error;
        this.f39640b = adLoadTaskListener;
        this.f39641c = analytics;
    }

    @NotNull
    public final IronSourceError a() {
        return this.f39639a;
    }

    @Override // com.ironsource.InterfaceC3826zb
    public void start() {
        InterfaceC3527i1.c.a aVar = InterfaceC3527i1.c.f37355a;
        aVar.a().a(this.f39641c);
        aVar.a(new C3577l1.j(this.f39639a.getErrorCode()), new C3577l1.k(this.f39639a.getErrorMessage()), new C3577l1.f(0L)).a(this.f39641c);
        this.f39640b.b(this.f39639a);
    }
}
