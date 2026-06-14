package com.mbridge.msdk.foundation.same.report.crashreport;

import android.annotation.TargetApi;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public class c extends Thread {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile c f42648e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f42649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile b f42650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.report.crashreport.a f42651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42652d;

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f42653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f42654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f42655c;

        private b() {
            this.f42653a = SystemClock.uptimeMillis();
        }

        void b() {
            this.f42654b = false;
            this.f42655c = SystemClock.uptimeMillis();
            c.this.f42649a.postAtFrontOfQueue(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.this) {
                this.f42654b = true;
                this.f42653a = SystemClock.uptimeMillis();
            }
        }

        boolean a() {
            return !this.f42654b || this.f42653a - this.f42655c >= ((long) c.this.f42652d);
        }
    }

    private c() {
        super("AnrMonitor-Thread");
        this.f42649a = new Handler(Looper.getMainLooper());
        this.f42652d = 5000;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    @TargetApi(16)
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            if (isInterrupted() || !(this.f42650b == null || this.f42650b.f42654b)) {
                try {
                    Thread.sleep(this.f42652d);
                } catch (Exception unused) {
                }
            } else {
                synchronized (this) {
                    try {
                        if (this.f42650b == null) {
                            this.f42650b = new b();
                        }
                        this.f42650b.b();
                        long jUptimeMillis = this.f42652d;
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        while (jUptimeMillis > 0) {
                            try {
                                wait(jUptimeMillis);
                            } catch (InterruptedException e10) {
                                Log.w("AnrMonitor", e10.toString());
                            }
                            jUptimeMillis = ((long) this.f42652d) - (SystemClock.uptimeMillis() - jUptimeMillis2);
                        }
                        if (!this.f42650b.a()) {
                            com.mbridge.msdk.foundation.same.report.crashreport.a aVar = this.f42651c;
                            if (aVar != null) {
                                aVar.a();
                            }
                        } else if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.f42651c != null) {
                            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                            this.f42651c.a(d.b(stackTrace), stackTrace);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public static c a() {
        if (f42648e == null) {
            synchronized (c.class) {
                try {
                    if (f42648e == null) {
                        f42648e = new c();
                    }
                } finally {
                }
            }
        }
        return f42648e;
    }

    public c a(int i10, com.mbridge.msdk.foundation.same.report.crashreport.a aVar) {
        this.f42652d = i10;
        this.f42651c = aVar;
        return this;
    }
}
