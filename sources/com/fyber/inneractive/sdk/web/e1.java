package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: classes5.dex */
public final class e1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f18893a;

    public e1(i1 i1Var) {
        this.f18893a = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f18893a.f18903b;
        if (mVar != null) {
            mVar.getViewTreeObserver().addOnPreDrawListener(this.f18893a.K);
        }
    }
}
