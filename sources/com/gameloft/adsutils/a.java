package com.gameloft.adsutils;

/* JADX INFO: loaded from: classes5.dex */
class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f19131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19132b = false;

    a(Runnable runnable) {
        this.f19131a = runnable;
    }

    public void Wait() {
        while (!this.f19132b) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f19131a.run();
        this.f19132b = true;
    }
}
