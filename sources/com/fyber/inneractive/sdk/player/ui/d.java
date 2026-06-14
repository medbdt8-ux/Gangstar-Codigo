package com.fyber.inneractive.sdk.player.ui;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f18286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f18287b;

    public d(e eVar, boolean z10) {
        this.f18287b = eVar;
        this.f18286a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18286a == this.f18287b.hasWindowFocus()) {
            this.f18287b.e();
        }
    }
}
