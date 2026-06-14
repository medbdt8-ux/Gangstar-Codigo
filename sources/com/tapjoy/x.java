package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJCloseButton f53539a;

    public x(TJCloseButton tJCloseButton) {
        this.f53539a = tJCloseButton;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f53539a.animate().alpha(1.0f).setDuration(500L).setListener(new w(this));
    }
}
