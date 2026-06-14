package org.greenrobot.eventbus;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes10.dex */
final class b implements Runnable, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f81377a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventBus f81378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f81379c;

    b(EventBus eventBus) {
        this.f81378b = eventBus;
    }

    @Override // org.greenrobot.eventbus.g
    public void enqueue(j jVar, Object obj) {
        e eVarA = e.a(jVar, obj);
        synchronized (this) {
            try {
                this.f81377a.a(eVarA);
                if (!this.f81379c) {
                    this.f81379c = true;
                    this.f81378b.c().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVarC;
        while (true) {
            try {
                try {
                    eVarC = this.f81377a.c(1000);
                } catch (InterruptedException e10) {
                    this.f81378b.getLogger().log(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e10);
                    this.f81379c = false;
                    return;
                }
            } catch (Throwable th) {
                this.f81379c = false;
                throw th;
            }
            if (eVarC == null) {
                synchronized (this) {
                    eVarC = this.f81377a.b();
                    if (eVarC == null) {
                        this.f81379c = false;
                        this.f81379c = false;
                        return;
                    }
                    this.f81379c = false;
                    throw th;
                }
            }
            this.f81378b.e(eVarC);
        }
    }
}
