package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import java.util.Date;

/* JADX INFO: renamed from: com.ironsource.wb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3775wb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f39752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f39753b;

    /* JADX INFO: renamed from: com.ironsource.wb$a */
    private class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f39754a;

        public Handler a() {
            return this.f39754a;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f39754a = new Handler();
            Looper.loop();
        }

        private a() {
        }
    }

    public C3775wb() {
        a aVar = new a();
        this.f39752a = aVar;
        aVar.start();
        this.f39753b = new Date().getTime();
    }

    protected boolean a(Object obj) {
        return (obj == null || this.f39752a == null) ? false : true;
    }

    protected void a(Runnable runnable) {
        Handler handlerA;
        a aVar = this.f39752a;
        if (aVar == null || (handlerA = aVar.a()) == null) {
            return;
        }
        handlerA.post(runnable);
    }
}
