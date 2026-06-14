package com.fyber.inneractive.sdk.network;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f16222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f16223c;

    public c(f fVar, int i10, long j10) {
        this.f16223c = fVar;
        this.f16221a = i10;
        this.f16222b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16223c.f16240d.sendEmptyMessageDelayed(this.f16221a, this.f16222b);
    }
}
