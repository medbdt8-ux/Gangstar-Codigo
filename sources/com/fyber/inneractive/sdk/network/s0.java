package com.fyber.inneractive.sdk.network;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f16302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Exception f16303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f16304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f16305d;

    public s0(t0 t0Var, Object obj, Exception exc, boolean z10) {
        this.f16305d = t0Var;
        this.f16302a = obj;
        this.f16303b = exc;
        this.f16304c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16305d.f16307b.a(this.f16302a, this.f16303b, this.f16304c);
    }
}
