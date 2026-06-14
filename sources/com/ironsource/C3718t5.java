package com.ironsource;

import com.ironsource.C3577l1;
import com.ironsource.InterfaceC3527i1;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.t5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3718t5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC3647p1 f39509a;

    public C3718t5(@NotNull InterfaceC3647p1 analytics, @NotNull String adRequestAdId, @NotNull InterfaceC3692rd adRequestProviderName) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(adRequestAdId, "adRequestAdId");
        Intrinsics.checkNotNullParameter(adRequestProviderName, "adRequestProviderName");
        this.f39509a = analytics;
        analytics.a(new C3577l1.s(adRequestProviderName.value()), new C3577l1.b(adRequestAdId));
    }

    public final void a() {
        InterfaceC3527i1.c.f37355a.a().a(this.f39509a);
    }

    public final void a(@NotNull IronSourceError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC3527i1.c.f37355a.a(new C3577l1.j(error.getErrorCode()), new C3577l1.k(error.getErrorMessage()), new C3577l1.f(0L)).a(this.f39509a);
    }
}
