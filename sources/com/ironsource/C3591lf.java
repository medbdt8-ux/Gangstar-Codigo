package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: renamed from: com.ironsource.lf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3591lf extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C3591lf f37605b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f37606a;

    /* JADX INFO: renamed from: com.ironsource.lf$a */
    private class a extends HandlerThread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f37607a;

        a(String str) {
            super(str);
            setUncaughtExceptionHandler(new com.ironsource.mediationsdk.logger.c());
        }

        Handler a() {
            return this.f37607a;
        }

        void b() {
            this.f37607a = new Handler(getLooper());
        }
    }

    private C3591lf() {
        a aVar = new a(getClass().getSimpleName());
        this.f37606a = aVar;
        aVar.start();
        this.f37606a.b();
    }

    public static synchronized C3591lf a() {
        try {
            if (f37605b == null) {
                f37605b = new C3591lf();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f37605b;
    }

    public synchronized void a(Runnable runnable) {
        a aVar = this.f37606a;
        if (aVar == null) {
            return;
        }
        Handler handlerA = aVar.a();
        if (handlerA != null) {
            handlerA.post(runnable);
        }
    }
}
