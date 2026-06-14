package com.mbridge.msdk.dycreator.bus;

import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
final class BackgroundPoster implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingPostQueue f41902a = new PendingPostQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f41903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventBus f41904c;

    BackgroundPoster(EventBus eventBus) {
        this.f41904c = eventBus;
    }

    public void enqueue(Subscription subscription, Object obj) {
        PendingPost pendingPostA = PendingPost.a(subscription, obj);
        synchronized (this) {
            try {
                this.f41902a.a(pendingPostA);
                if (!this.f41903b) {
                    this.f41903b = true;
                    EventBus.f41905n.execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostA;
        while (true) {
            try {
                try {
                    pendingPostA = this.f41902a.a(1000);
                } catch (InterruptedException e10) {
                    Log.w("Event", Thread.currentThread().getName() + " was interruppted", e10);
                    this.f41903b = false;
                    return;
                }
            } catch (Throwable th) {
                this.f41903b = false;
                throw th;
            }
            if (pendingPostA == null) {
                synchronized (this) {
                    pendingPostA = this.f41902a.a();
                    if (pendingPostA == null) {
                        this.f41903b = false;
                        this.f41903b = false;
                        return;
                    }
                    this.f41903b = false;
                    throw th;
                }
            }
            this.f41904c.a(pendingPostA);
        }
    }
}
