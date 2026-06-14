package com.ironsource;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.ironsource.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3474f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f37101a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Timer f37102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f37103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected T f37104d;

    /* JADX INFO: renamed from: com.ironsource.f$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AbstractC3474f.this.b();
        }
    }

    public AbstractC3474f() {
    }

    protected boolean a() {
        return this.f37103c <= 0;
    }

    protected abstract void b();

    protected void c() {
        synchronized (this.f37101a) {
            try {
                Timer timer = this.f37102b;
                if (timer != null) {
                    timer.cancel();
                    this.f37102b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        this.f37104d = null;
    }

    protected void a(T t10) {
        if (a() || t10 == null) {
            return;
        }
        this.f37104d = t10;
        c();
        synchronized (this.f37101a) {
            Timer timer = new Timer();
            this.f37102b = timer;
            timer.schedule(new a(), this.f37103c);
        }
    }

    public AbstractC3474f(long j10) {
        this.f37103c = j10;
    }
}
