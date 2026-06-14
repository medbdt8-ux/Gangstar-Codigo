package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 implements z0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f18965c;

    public p0(v0 v0Var, String str, String str2) {
        this.f18965c = v0Var;
        this.f18963a = str;
        this.f18964b = str2;
    }

    @Override // z0.a
    public final void a() {
        v0 v0Var = this.f18965c;
        v0Var.f18983b.a(v0Var.f18984c, new com.fyber.inneractive.sdk.ignite.g(v0Var.f18987f, v0Var.f18985d, v0Var.f18989h.f15921a));
        this.f18965c.d("onShowInstallStarted();");
    }

    @Override // z0.a
    public final void a(String str) {
        v0 v0Var = this.f18965c;
        v0Var.f18983b.m();
        v0Var.d("onInstallationFailed();");
        v0 v0Var2 = this.f18965c;
        v0Var2.f18989h.a(com.fyber.inneractive.sdk.network.t.IGNITE_FLOW_FAILED_TO_INSTALL_APP, this.f18963a, this.f18964b, v0Var2.f18985d);
    }
}
