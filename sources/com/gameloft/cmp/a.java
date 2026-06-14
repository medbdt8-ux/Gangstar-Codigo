package com.gameloft.cmp;

/* JADX INFO: loaded from: classes5.dex */
class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f20314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20315b = false;

    a(Runnable runnable) {
        this.f20314a = runnable;
    }

    public void Wait() {
        while (!this.f20315b) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f20314a.run();
        this.f20315b = true;
    }
}
