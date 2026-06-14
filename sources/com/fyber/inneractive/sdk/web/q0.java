package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 implements z0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f18967a;

    public q0(v0 v0Var) {
        this.f18967a = v0Var;
    }

    @Override // z0.a
    public final void a() {
        IAlog.a("InternalStoreWebpageController: onCancelError: onReconnectSuccess", new Object[0]);
        v0 v0Var = this.f18967a;
        v0Var.f18983b.a(v0Var.f18984c, new com.fyber.inneractive.sdk.ignite.g(v0Var.f18987f, v0Var.f18985d, v0Var.f18989h.f15921a));
        this.f18967a.d("onShowInstallStarted();");
    }

    @Override // z0.a
    public final void a(String str) {
        IAlog.a("InternalStoreWebpageController: onCancelError: onReconnectFailed: error: %s", str);
    }
}
