package com.ironsource;

import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.ironsource.vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3758vb implements InterfaceC3552ja {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Timer f39670b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f39673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f39674f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f39669a = "INTERNAL";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39671c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f39672d = null;

    /* JADX INFO: renamed from: com.ironsource.vb$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C3758vb.this.f39674f.run();
        }
    }

    public C3758vb(long j10, Runnable runnable, boolean z10) {
        this.f39673e = j10;
        this.f39674f = runnable;
        if (z10) {
            g();
        }
    }

    private synchronized void f() {
        Timer timer = this.f39670b;
        if (timer != null) {
            timer.cancel();
            this.f39670b = null;
        }
    }

    private synchronized void h() {
        if (this.f39670b == null) {
            Timer timer = new Timer();
            this.f39670b = timer;
            timer.schedule(new a(), this.f39673e);
            Calendar.getInstance().setTimeInMillis(this.f39672d.longValue());
        }
    }

    @Override // com.ironsource.InterfaceC3552ja
    public void b() {
        Long l10;
        if (this.f39670b == null && (l10 = this.f39672d) != null) {
            long jLongValue = l10.longValue() - System.currentTimeMillis();
            this.f39673e = jLongValue;
            if (jLongValue > 0) {
                h();
            } else {
                e();
                this.f39674f.run();
            }
        }
    }

    @Override // com.ironsource.InterfaceC3552ja
    public void c() {
    }

    @Override // com.ironsource.InterfaceC3552ja
    public void d() {
    }

    public void e() {
        f();
        this.f39671c = false;
        this.f39672d = null;
        com.ironsource.lifecycle.b.d().b(this);
    }

    public void g() {
        if (this.f39671c) {
            return;
        }
        this.f39671c = true;
        com.ironsource.lifecycle.b.d().a(this);
        this.f39672d = Long.valueOf(System.currentTimeMillis() + this.f39673e);
        if (com.ironsource.lifecycle.b.d().e()) {
            return;
        }
        h();
    }

    @Override // com.ironsource.InterfaceC3552ja
    public void a() {
        if (this.f39670b != null) {
            f();
        }
    }
}
