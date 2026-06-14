package com.unity3d.scar.adapter.common;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f54032a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f54033b;

    private void a() {
        Runnable runnable;
        if (this.f54032a > 0 || (runnable = this.f54033b) == null) {
            return;
        }
        runnable.run();
    }

    public synchronized void enter() {
        this.f54032a++;
    }

    public synchronized void leave() {
        this.f54032a--;
        a();
    }

    public void notify(Runnable runnable) {
        this.f54033b = runnable;
        a();
    }
}
