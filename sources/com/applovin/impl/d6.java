package com.applovin.impl;

import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class d6 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final ExecutorService f7160r = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f7161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f7162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f7163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f7164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f7165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f7166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f7167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f7168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f7169i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ExecutorService f7171k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ExecutorService f7172l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f7175o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7176p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f7177q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f7170j = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f7173m = new ArrayList(5);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f7174n = new Object();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7178a;

        static {
            int[] iArr = new int[b.values().length];
            f7178a = iArr;
            try {
                iArr[b.CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7178a[b.CACHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7178a[b.MEDIATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7178a[b.TIMEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum b {
        CORE,
        CACHING,
        MEDIATION,
        TIMEOUT,
        OTHER
    }

    private static class c extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f7185f;

        public c(com.applovin.impl.sdk.k kVar, i5 i5Var, b bVar, long j10) {
            super(kVar, i5Var, bVar);
            this.f7185f = j10;
        }
    }

    private class d implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7186a;

        class a implements Thread.UncaughtExceptionHandler {
            a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                com.applovin.impl.sdk.o unused = d6.this.f7162b;
                if (com.applovin.impl.sdk.o.a()) {
                    d6.this.f7162b.a("TaskManager", "Caught unhandled exception", th);
                }
            }
        }

        d(String str) {
            this.f7186a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:" + this.f7186a);
            thread.setDaemon(true);
            thread.setPriority(((Integer) d6.this.f7161a.a(x4.Q)).intValue());
            thread.setUncaughtExceptionHandler(new a());
            return thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f7189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f7190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.applovin.impl.sdk.o f7191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final i5 f7192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final b f7193e;

        public e(com.applovin.impl.sdk.k kVar, i5 i5Var, b bVar) {
            this.f7189a = kVar;
            this.f7191c = kVar.O();
            this.f7190b = i5Var.c();
            this.f7192d = i5Var;
            this.f7193e = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                o0.a();
                if (!this.f7189a.E0() || this.f7192d.d()) {
                    ScheduledFuture scheduledFutureB = this.f7192d.b(Thread.currentThread(), ((Long) this.f7189a.a(x4.f9974v)).longValue());
                    this.f7192d.run();
                    if (scheduledFutureB != null) {
                        scheduledFutureB.cancel(false);
                    }
                } else {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7191c.d(this.f7190b, "Task re-scheduled...");
                    }
                    this.f7189a.q0().a(this.f7192d, this.f7193e, 2000L);
                }
            } catch (Throwable th) {
                try {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7191c.a(this.f7190b, "Task failed execution", th);
                    }
                    this.f7192d.a(th);
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7191c.d(this.f7190b, this.f7193e + " queue finished task " + this.f7192d.c());
                    }
                } finally {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7191c.d(this.f7190b, this.f7193e + " queue finished task " + this.f7192d.c());
                    }
                }
            }
        }
    }

    public d6(com.applovin.impl.sdk.k kVar) {
        this.f7161a = kVar;
        this.f7162b = kVar.O();
        this.f7176p = ((Boolean) kVar.a(x4.T)).booleanValue();
        this.f7177q = ((Boolean) kVar.a(x4.S6)).booleanValue();
        this.f7163c = b("auxiliary_operations", ((Integer) kVar.a(x4.O)).intValue());
        this.f7164d = b("shared_thread_pool", ((Integer) kVar.a(x4.N)).intValue());
        this.f7165e = b("core", ((Integer) kVar.a(x4.U)).intValue());
        this.f7167g = b("caching", ((Integer) kVar.a(x4.V)).intValue());
        this.f7168h = b("mediation", ((Integer) kVar.a(x4.W)).intValue());
        this.f7166f = b("timeout", ((Integer) kVar.a(x4.X)).intValue());
        this.f7169i = b("other", ((Integer) kVar.a(x4.Y)).intValue());
        if (((Boolean) kVar.a(x4.I0)).booleanValue() && ((Boolean) kVar.a(x4.J0)).booleanValue()) {
            this.f7171k = Executors.newFixedThreadPool(((Integer) kVar.a(x4.K0)).intValue(), new d("com.applovin.sdk.caching.shared"));
            this.f7172l = Executors.newFixedThreadPool(((Integer) kVar.a(x4.L0)).intValue(), new d("com.applovin.sdk.caching.html.shared"));
        }
    }

    public Executor c() {
        return this.f7176p ? this.f7165e : this.f7164d;
    }

    public ExecutorService d() {
        return this.f7172l;
    }

    public boolean e() {
        return (a() == null || d() == null) ? false : true;
    }

    public boolean f() {
        return this.f7175o;
    }

    public void g() {
        synchronized (this.f7174n) {
            try {
                this.f7175o = true;
                for (e eVar : this.f7173m) {
                    if (this.f7177q) {
                        c cVar = (c) eVar;
                        a(cVar.f7192d, cVar.f7193e, cVar.f7185f);
                    } else {
                        a(eVar.f7192d, eVar.f7193e);
                    }
                }
                this.f7173m.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h() {
        synchronized (this.f7174n) {
            this.f7175o = false;
        }
    }

    public ExecutorService a() {
        return this.f7171k;
    }

    public ScheduledFuture b(i5 i5Var, b bVar, long j10) {
        if (this.f7176p) {
            return a(new e(this.f7161a, i5Var, bVar)).schedule(i5Var, j10, TimeUnit.MILLISECONDS);
        }
        return this.f7163c.schedule(i5Var, j10, TimeUnit.MILLISECONDS);
    }

    public void a(i5 i5Var, b bVar) {
        a(i5Var, bVar, 0L);
    }

    public void a(i5 i5Var, b bVar, long j10) {
        a(i5Var, bVar, j10, false);
    }

    public void a(i5 i5Var, b bVar, long j10, boolean z10) {
        e eVar;
        if (i5Var == null) {
            throw new IllegalArgumentException("No task specified");
        }
        if (j10 >= 0) {
            if (this.f7177q) {
                eVar = new c(this.f7161a, i5Var, bVar, j10);
            } else {
                eVar = new e(this.f7161a, i5Var, bVar);
            }
            if (!b(eVar)) {
                a(eVar, j10, z10);
                return;
            } else {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7162b.d(i5Var.c(), "Task execution delayed until after init");
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Invalid delay (millis) specified: " + j10);
    }

    public ExecutorService b() {
        return this.f7176p ? this.f7167g : f7160r;
    }

    private boolean b(e eVar) {
        if (eVar.f7192d.d()) {
            return false;
        }
        synchronized (this.f7174n) {
            try {
                if (this.f7175o) {
                    return false;
                }
                this.f7173m.add(eVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Runnable runnable, b bVar) {
        if (this.f7176p) {
            com.applovin.impl.sdk.k kVar = this.f7161a;
            e eVar = new e(kVar, new r6(kVar, "auxiliaryOperation", runnable), bVar);
            a(eVar).submit(eVar);
            return;
        }
        this.f7163c.submit(runnable);
    }

    private ScheduledThreadPoolExecutor b(String str, int i10) {
        return new ScheduledThreadPoolExecutor(i10, new d(str));
    }

    public Executor a(final String str) {
        return new Executor() { // from class: com.applovin.impl.q9
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f8775a.a(str, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Runnable runnable) {
        a(new r6(this.f7161a, str, runnable));
    }

    public void a(i5 i5Var) {
        if (i5Var != null) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f7176p ? this.f7165e : this.f7164d;
            try {
                if (n7.i()) {
                    scheduledThreadPoolExecutor.submit(new e(this.f7161a, i5Var, b.CORE));
                    return;
                }
                ScheduledFuture scheduledFutureB = i5Var.b(Thread.currentThread(), ((Long) this.f7161a.a(x4.f9974v)).longValue());
                i5Var.run();
                if (scheduledFutureB != null) {
                    scheduledFutureB.cancel(false);
                    return;
                }
                return;
            } catch (Throwable th) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7162b.a(i5Var.c(), "Task failed execution", th);
                }
                i5Var.a(th);
                return;
            }
        }
        throw new IllegalArgumentException("No task specified");
    }

    public void a(i5 i5Var, k3 k3Var) {
        String strB = k3Var.b();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = (ScheduledThreadPoolExecutor) this.f7170j.get(strB);
        if (scheduledThreadPoolExecutorB == null) {
            scheduledThreadPoolExecutorB = b(strB, 1);
            this.f7170j.put(strB, scheduledThreadPoolExecutorB);
        }
        scheduledThreadPoolExecutorB.submit(new e(this.f7161a, i5Var, b.MEDIATION));
    }

    private void a(final e eVar, long j10, boolean z10) {
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA = this.f7176p ? a(eVar) : this.f7164d;
        if (j10 <= 0) {
            scheduledThreadPoolExecutorA.submit(eVar);
        } else if (z10) {
            g0.a(j10, this.f7161a, new Runnable() { // from class: com.applovin.impl.p9
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledThreadPoolExecutorA.execute(eVar);
                }
            });
        } else {
            scheduledThreadPoolExecutorA.schedule(eVar, j10, TimeUnit.MILLISECONDS);
        }
    }

    private ScheduledThreadPoolExecutor a(e eVar) {
        int i10 = a.f7178a[eVar.f7193e.ordinal()];
        if (i10 == 1) {
            return this.f7165e;
        }
        if (i10 == 2) {
            return this.f7167g;
        }
        if (i10 == 3) {
            return this.f7168h;
        }
        if (i10 != 4) {
            return this.f7169i;
        }
        return this.f7166f;
    }

    public ExecutorService a(String str, int i10) {
        return Executors.newFixedThreadPool(i10, new d(str));
    }

    public List a(List list, ExecutorService executorService) {
        try {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7162b.a("TaskManager", "Awaiting " + list.size() + " tasks...");
            }
            return executorService.invokeAll(list);
        } catch (Throwable th) {
            if (!com.applovin.impl.sdk.o.a()) {
                return null;
            }
            this.f7162b.a("TaskManager", "Awaiting tasks were interrupted", th);
            return null;
        }
    }
}
