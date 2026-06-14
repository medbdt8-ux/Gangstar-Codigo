package com.mbridge.msdk.tracker.network;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public class f implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f45735a;

    class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f45736a;

        a(Handler handler) {
            this.f45736a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f45736a.post(runnable);
        }
    }

    private static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t f45738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v f45739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f45740c;

        public b(t tVar, v vVar, Runnable runnable) {
            this.f45738a = tVar;
            this.f45739b = vVar;
            this.f45740c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f45738a.v()) {
                this.f45738a.c("canceled-at-delivery");
                return;
            }
            if (this.f45739b.a()) {
                this.f45738a.a(this.f45739b.f45856a);
            } else {
                this.f45738a.b(this.f45739b.f45858c);
            }
            if (this.f45739b.f45859d) {
                this.f45738a.a("intermediate-response");
            } else {
                this.f45738a.c("done");
            }
            Runnable runnable = this.f45740c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public f(Handler handler) {
        this.f45735a = new a(handler);
    }

    @Override // com.mbridge.msdk.tracker.network.w
    public void a(t<?> tVar, v<?> vVar) {
        a(tVar, vVar, null);
    }

    public void a(t<?> tVar, v<?> vVar, Runnable runnable) {
        tVar.w();
        tVar.a("post-response");
        this.f45735a.execute(new b(tVar, vVar, runnable));
    }

    public f(Executor executor) {
        this.f45735a = executor;
    }

    @Override // com.mbridge.msdk.tracker.network.w
    public void a(t<?> tVar, b0 b0Var) {
        tVar.a("post-error");
        this.f45735a.execute(new b(tVar, v.a(b0Var), null));
    }
}
