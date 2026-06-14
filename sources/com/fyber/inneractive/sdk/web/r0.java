package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f18969a;

    public r0(v0 v0Var) {
        this.f18969a = v0Var;
    }

    public final void a(boolean z10) {
        if (this.f18969a.f19002u.compareAndSet(false, true)) {
            this.f18969a.d("onCancelResult(" + z10 + ");");
            this.f18969a.f19003v.set(false);
        }
    }
}
