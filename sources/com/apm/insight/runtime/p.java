package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HandlerThread f6671a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Handler f6674d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Queue<c> f6672b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue<Message> f6673c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f6675e = new Object();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            while (!p.this.f6673c.isEmpty()) {
                if (p.this.f6674d != null) {
                    try {
                        p.this.f6674d.sendMessageAtFrontOfQueue((Message) p.this.f6673c.poll());
                    } catch (Throwable unused) {
                    }
                }
            }
            while (!p.this.f6672b.isEmpty()) {
                c cVar = (c) p.this.f6672b.poll();
                if (p.this.f6674d != null) {
                    try {
                        p.this.f6674d.sendMessageAtTime(cVar.f6680a, cVar.f6681b);
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    class b extends HandlerThread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile int f6677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f6678b;

        b(String str) {
            super(str);
            this.f6677a = 0;
            this.f6678b = false;
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (p.this.f6675e) {
                p.this.f6674d = new Handler();
            }
            p.this.f6674d.post(p.this.new a());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th) {
                    try {
                        com.apm.insight.b.f.a(com.apm.insight.e.g()).a().c();
                        if (this.f6677a < 5) {
                            com.apm.insight.c.a();
                            j.a(th, "NPTH_CATCH");
                        } else if (!this.f6678b) {
                            this.f6678b = true;
                            com.apm.insight.c.a();
                            j.a(new RuntimeException(), "NPTH_ERR_MAX");
                        }
                        this.f6677a++;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Message f6680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f6681b;

        c(Message message, long j10) {
            this.f6680a = message;
            this.f6681b = j10;
        }
    }

    static {
        new Object() { // from class: com.apm.insight.runtime.p.1
        };
        new Object() { // from class: com.apm.insight.runtime.p.2
        };
    }

    public p(String str) {
        this.f6671a = new b(str);
    }

    public final void b() {
        this.f6671a.start();
    }

    public final HandlerThread c() {
        return this.f6671a;
    }

    private Message b(Runnable runnable) {
        return Message.obtain(this.f6674d, runnable);
    }

    @Nullable
    public final Handler a() {
        return this.f6674d;
    }

    private boolean b(Message message, long j10) {
        if (this.f6674d == null) {
            synchronized (this.f6675e) {
                try {
                    if (this.f6674d == null) {
                        this.f6672b.add(new c(message, j10));
                        return true;
                    }
                } finally {
                }
            }
        }
        try {
            return this.f6674d.sendMessageAtTime(message, j10);
        } catch (Throwable unused) {
            return true;
        }
    }

    public final boolean a(Runnable runnable) {
        return a(b(runnable), 0L);
    }

    public final boolean a(Runnable runnable, long j10) {
        return a(b(runnable), j10);
    }

    private boolean a(Message message, long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        return b(message, SystemClock.uptimeMillis() + j10);
    }
}
