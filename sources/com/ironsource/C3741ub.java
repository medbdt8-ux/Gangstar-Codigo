package com.ironsource;

import android.util.Log;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.ironsource.ub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3741ub {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f39575g = "ub";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.ironsource.lifecycle.b f39576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f39577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Mf f39578c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Timer f39580e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f39579d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC3552ja f39581f = new a();

    /* JADX INFO: renamed from: com.ironsource.ub$a */
    class a implements InterfaceC3552ja {
        a() {
        }

        @Override // com.ironsource.InterfaceC3552ja
        public void a() {
            C3741ub.this.f39578c.c(System.currentTimeMillis());
            C3741ub.this.c();
        }

        @Override // com.ironsource.InterfaceC3552ja
        public void b() {
            C3741ub.this.f39578c.b(System.currentTimeMillis());
            C3741ub c3741ub = C3741ub.this;
            c3741ub.b(c3741ub.f39578c.a());
        }

        @Override // com.ironsource.InterfaceC3552ja
        public void c() {
        }

        @Override // com.ironsource.InterfaceC3552ja
        public void d() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ub$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C3741ub c3741ub = C3741ub.this;
            c3741ub.f39576a.b(c3741ub.f39581f);
            C3741ub.this.f39578c.b();
            C3741ub.this.f39577b.run();
        }
    }

    public C3741ub(Runnable runnable, com.ironsource.lifecycle.b bVar, Mf mf) {
        this.f39577b = runnable;
        this.f39576a = bVar;
        this.f39578c = mf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        synchronized (this.f39579d) {
            try {
                Timer timer = this.f39580e;
                if (timer != null) {
                    timer.cancel();
                    this.f39580e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        a(0L);
    }

    public void b() {
        c();
        this.f39576a.b(this.f39581f);
        this.f39578c.b();
    }

    public void a(long j10) {
        if (j10 < 0) {
            Log.d(f39575g, "cannot start timer with delay < 0");
            return;
        }
        this.f39576a.a(this.f39581f);
        this.f39578c.a(j10);
        if (this.f39576a.e()) {
            this.f39578c.c(System.currentTimeMillis());
        } else {
            b(j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j10) {
        synchronized (this.f39579d) {
            c();
            Timer timer = new Timer();
            this.f39580e = timer;
            timer.schedule(new b(), j10);
        }
    }
}
