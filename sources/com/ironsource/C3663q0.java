package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3663q0 implements InterfaceC3494g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3475f0 f38694a;

    public C3663q0(@NotNull C3475f0 adProperties) {
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        this.f38694a = adProperties;
    }

    @Override // com.ironsource.InterfaceC3494g2
    public void a(@NotNull com.ironsource.mediationsdk.i auctionRequestParams) {
        Intrinsics.checkNotNullParameter(auctionRequestParams, "auctionRequestParams");
        auctionRequestParams.b(this.f38694a.c());
        auctionRequestParams.a(this.f38694a.a().toString());
        auctionRequestParams.a(Boolean.TRUE);
    }
}
