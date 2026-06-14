package com.fyber.inneractive.sdk.flow.endcard;

import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;

/* JADX INFO: loaded from: classes5.dex */
public final class t implements com.fyber.inneractive.sdk.web.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.flow.endcard.loaders.listeners.a f15647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f15648b;

    public t(u uVar, com.fyber.inneractive.sdk.flow.endcard.loaders.listeners.a aVar) {
        this.f15648b = uVar;
        this.f15647a = aVar;
    }

    @Override // com.fyber.inneractive.sdk.web.g
    public final void a(com.fyber.inneractive.sdk.web.i iVar) {
        this.f15648b.f15654h.set(false);
        this.f15648b.f15655i.a(iVar);
        this.f15647a.a();
    }

    @Override // com.fyber.inneractive.sdk.web.g
    public final void a(com.fyber.inneractive.sdk.web.i iVar, InneractiveInfrastructureError inneractiveInfrastructureError) {
        this.f15648b.f15654h.set(false);
        this.f15648b.f15655i.a(iVar, inneractiveInfrastructureError);
        this.f15647a.a(inneractiveInfrastructureError.description());
    }
}
