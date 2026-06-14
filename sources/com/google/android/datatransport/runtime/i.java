package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.logging.Logging;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
class i implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f20881a;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f20882a;

        a(Runnable runnable) {
            this.f20882a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f20882a.run();
            } catch (Exception e10) {
                Logging.e("Executor", "Background execution failure.", e10);
            }
        }
    }

    i(Executor executor) {
        this.f20881a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f20881a.execute(new a(runnable));
    }
}
