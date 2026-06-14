package com.applovin.impl;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
public class g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f7446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Timer f7447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f7449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f7450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f7452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f7453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f7454i = new Object();

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                g7.this.f7452g.run();
                synchronized (g7.this.f7454i) {
                    try {
                        if (g7.this.f7451f) {
                            g7.this.f7448c = System.currentTimeMillis();
                            g7 g7Var = g7.this;
                            g7Var.f7449d = g7Var.f7450e;
                        } else {
                            g7.this.f7447b = null;
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (g7.this.f7446a != null) {
                        g7.this.f7446a.O();
                        if (com.applovin.impl.sdk.o.a()) {
                            g7.this.f7446a.O().a("Timer", "Encountered error while executing timed task", th);
                        }
                        g7.this.f7446a.D().a("Timer", "executingTimedTask", th);
                    }
                    synchronized (g7.this.f7454i) {
                        try {
                            if (g7.this.f7451f) {
                                g7.this.f7448c = System.currentTimeMillis();
                                g7 g7Var2 = g7.this;
                                g7Var2.f7449d = g7Var2.f7450e;
                            } else {
                                g7.this.f7447b = null;
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th2) {
                    synchronized (g7.this.f7454i) {
                        try {
                            if (g7.this.f7451f) {
                                g7.this.f7448c = System.currentTimeMillis();
                                g7 g7Var3 = g7.this;
                                g7Var3.f7449d = g7Var3.f7450e;
                            } else {
                                g7.this.f7447b = null;
                            }
                            throw th2;
                        } finally {
                        }
                    }
                }
            }
        }
    }

    private g7(com.applovin.impl.sdk.k kVar, Runnable runnable) {
        this.f7446a = kVar;
        this.f7452g = runnable;
    }

    public long c() {
        if (this.f7447b == null) {
            return this.f7449d - this.f7453h;
        }
        return this.f7449d - (System.currentTimeMillis() - this.f7448c);
    }

    public void d() {
        synchronized (this.f7454i) {
            Timer timer = this.f7447b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.f7453h = Math.max(1L, System.currentTimeMillis() - this.f7448c);
                } catch (Throwable th) {
                    try {
                        com.applovin.impl.sdk.k kVar = this.f7446a;
                        if (kVar != null) {
                            kVar.O();
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f7446a.O();
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f7446a.O().a("Timer", "Encountered error while pausing timer", th);
                                }
                            }
                        }
                        this.f7447b = null;
                    } finally {
                        this.f7447b = null;
                    }
                }
            }
        }
    }

    public void e() {
        synchronized (this.f7454i) {
            long j10 = this.f7453h;
            if (j10 > 0) {
                try {
                    long j11 = this.f7449d - j10;
                    this.f7449d = j11;
                    if (j11 < 0) {
                        this.f7449d = 0L;
                    }
                    this.f7447b = new Timer();
                    a(b(), this.f7449d, this.f7451f, this.f7450e);
                    this.f7448c = System.currentTimeMillis();
                } catch (Throwable th) {
                    try {
                        com.applovin.impl.sdk.k kVar = this.f7446a;
                        if (kVar != null) {
                            kVar.O();
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f7446a.O();
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f7446a.O().a("Timer", "Encountered error while resuming timer", th);
                                }
                            }
                        }
                        this.f7453h = 0L;
                    } finally {
                        this.f7453h = 0L;
                    }
                }
            }
        }
    }

    private TimerTask b() {
        return new a();
    }

    public static g7 a(long j10, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        return a(j10, false, kVar, runnable);
    }

    public static g7 a(long j10, boolean z10, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Cannot create a scheduled timer. Invalid fire time passed in: " + j10 + ".");
        }
        if (runnable != null) {
            g7 g7Var = new g7(kVar, runnable);
            g7Var.f7448c = System.currentTimeMillis();
            g7Var.f7449d = j10;
            g7Var.f7451f = z10;
            g7Var.f7450e = j10;
            try {
                g7Var.f7447b = new Timer();
                g7Var.a(g7Var.b(), j10, z10, g7Var.f7450e);
            } catch (OutOfMemoryError e10) {
                kVar.O();
                if (com.applovin.impl.sdk.o.a()) {
                    kVar.O().a("Timer", "Failed to create timer due to OOM error", e10);
                }
            }
            return g7Var;
        }
        throw new IllegalArgumentException("Cannot create a scheduled timer. Runnable is null.");
    }

    public void a() {
        synchronized (this.f7454i) {
            Timer timer = this.f7447b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.f7447b = null;
                } catch (Throwable th) {
                    try {
                        com.applovin.impl.sdk.k kVar = this.f7446a;
                        if (kVar != null) {
                            kVar.O();
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f7446a.O();
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f7446a.O().a("Timer", "Encountered error while cancelling timer", th);
                                }
                            }
                        }
                        this.f7447b = null;
                    } catch (Throwable th2) {
                        this.f7447b = null;
                        this.f7453h = 0L;
                        throw th2;
                    }
                }
                this.f7453h = 0L;
            }
        }
    }

    private void a(TimerTask timerTask, long j10, boolean z10, long j11) {
        if (z10) {
            this.f7447b.schedule(timerTask, j10, j11);
        } else {
            this.f7447b.schedule(timerTask, j10);
        }
    }
}
