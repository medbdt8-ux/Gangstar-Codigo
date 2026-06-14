package com.ironsource;

import com.ironsource.N0;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Timer;
import java.util.TimerTask;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0 f35541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Db f35542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C3741ub f35543c = c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Timer f35544d;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            P0.this.f35542b.b();
        }
    }

    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            P0.this.f35542b.b();
        }
    }

    public P0(N0 n02, @NotNull Db db2) {
        this.f35541a = n02;
        this.f35542b = db2;
    }

    private synchronized void b(long j10) {
        j();
        Timer timer = new Timer();
        this.f35544d = timer;
        timer.schedule(new b(), j10);
    }

    private C3741ub c() {
        return new C3741ub(new a(), com.ironsource.lifecycle.b.d(), new Mf());
    }

    private synchronized void j() {
        Timer timer = this.f35544d;
        if (timer != null) {
            timer.cancel();
            this.f35544d = null;
        }
    }

    protected boolean d() {
        return this.f35541a.c() > 0;
    }

    public void e() {
        if (this.f35541a.e()) {
            IronLog.INTERNAL.verbose();
            b(this.f35541a.c());
        }
    }

    public void f() {
        if (this.f35541a.a() == N0.a.AUTOMATIC_LOAD_AFTER_CLOSE) {
            IronLog.INTERNAL.verbose();
            b(this.f35541a.d());
        }
    }

    public void g() {
        if (this.f35541a.e()) {
            IronLog.INTERNAL.verbose();
            b(0L);
        }
    }

    public void h() {
        if (this.f35541a.a() != N0.a.AUTOMATIC_LOAD_WHILE_SHOW || this.f35541a.d() < 0) {
            return;
        }
        IronLog.INTERNAL.verbose();
        b(this.f35541a.d());
    }

    protected void i() {
        C3741ub c3741ub = this.f35543c;
        if (c3741ub != null) {
            c3741ub.b();
        }
    }

    public void k() {
        if (this.f35541a.a() != N0.a.MANUAL_WITH_AUTOMATIC_RELOAD || this.f35541a.b() <= 0) {
            return;
        }
        IronLog.INTERNAL.verbose();
        a(this.f35541a.b());
    }

    public void a() {
        if (this.f35541a.a() == N0.a.MANUAL_WITH_AUTOMATIC_RELOAD) {
            IronLog.INTERNAL.verbose();
            i();
        }
    }

    protected N0 b() {
        return this.f35541a;
    }

    protected void a(long j10) {
        C3741ub c3741ub = this.f35543c;
        if (c3741ub != null) {
            c3741ub.a(j10);
        }
    }
}
