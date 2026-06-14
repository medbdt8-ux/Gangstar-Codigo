package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public class e0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f42849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f42850b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f42851a;

        a(Runnable runnable) {
            this.f42851a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f42851a.run();
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("LimitExecutor", e10.getMessage());
                }
            } finally {
                e0.this.a();
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        try {
            if (this.f42849a == null) {
                this.f42849a = a(runnable);
                c0.a().execute(this.f42849a);
            } else if (this.f42850b == null) {
                this.f42850b = a(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private Runnable a(Runnable runnable) {
        return new a(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        Runnable runnable = this.f42850b;
        this.f42849a = runnable;
        this.f42850b = null;
        if (runnable != null) {
            c0.a().execute(this.f42849a);
        }
    }
}
