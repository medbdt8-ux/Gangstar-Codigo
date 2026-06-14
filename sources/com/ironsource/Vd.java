package com.ironsource;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes7.dex */
public class Vd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C3631o2 f35921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Wd f35922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Timer f35923c = null;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Vd.this.f35922b.b();
        }
    }

    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Vd.this.f35922b.b();
        }
    }

    public Vd(C3631o2 c3631o2, Wd wd2) {
        this.f35921a = c3631o2;
        this.f35922b = wd2;
    }

    private void d() {
        Timer timer = this.f35923c;
        if (timer != null) {
            timer.cancel();
            this.f35923c = null;
        }
    }

    public void b() {
        synchronized (this) {
            d();
        }
        this.f35922b.b();
    }

    public synchronized void c() {
        d();
        Timer timer = new Timer();
        this.f35923c = timer;
        timer.schedule(new a(), this.f35921a.j());
    }

    public synchronized void a() {
        d();
        Timer timer = new Timer();
        this.f35923c = timer;
        timer.schedule(new b(), this.f35921a.b());
    }
}
