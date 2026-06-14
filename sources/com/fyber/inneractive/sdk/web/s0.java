package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f18977a;

    public s0(v0 v0Var) {
        this.f18977a = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18977a.f19002u.compareAndSet(false, true)) {
            this.f18977a.d("onCancelResult(true);");
            this.f18977a.f19003v.set(false);
        }
    }
}
