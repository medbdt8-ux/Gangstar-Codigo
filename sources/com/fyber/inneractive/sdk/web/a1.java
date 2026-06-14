package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f18861a;

    public a1(b1 b1Var) {
        this.f18861a = b1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f18861a.f18864a.evictAll();
        } catch (Throwable unused) {
        }
    }
}
