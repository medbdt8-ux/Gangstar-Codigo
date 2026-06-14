package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j0 f28414c = new j0(s.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f28415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f28416b;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f28417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f28418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f28419c;

        a(Runnable runnable, Executor executor, a aVar) {
            this.f28417a = runnable;
            this.f28418b = executor;
            this.f28419c = aVar;
        }
    }

    private static void a(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f28414c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public void add(Runnable runnable, Executor executor) {
        Preconditions.checkNotNull(runnable, "Runnable was null.");
        Preconditions.checkNotNull(executor, "Executor was null.");
        synchronized (this) {
            try {
                if (this.f28416b) {
                    a(runnable, executor);
                } else {
                    this.f28415a = new a(runnable, executor, this.f28415a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void execute() {
        synchronized (this) {
            try {
                if (this.f28416b) {
                    return;
                }
                this.f28416b = true;
                a aVar = this.f28415a;
                a aVar2 = null;
                this.f28415a = null;
                while (aVar != null) {
                    a aVar3 = aVar.f28419c;
                    aVar.f28419c = aVar2;
                    aVar2 = aVar;
                    aVar = aVar3;
                }
                while (aVar2 != null) {
                    a(aVar2.f28417a, aVar2.f28418b);
                    aVar2 = aVar2.f28419c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
