package com.mbridge.msdk.dycreator.bus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes7.dex */
final class HandlerPoster extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingPostQueue f41925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f41926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventBus f41927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f41928d;

    HandlerPoster(EventBus eventBus, Looper looper, int i10) {
        super(looper);
        this.f41927c = eventBus;
        this.f41926b = i10;
        this.f41925a = new PendingPostQueue();
    }

    void a(Subscription subscription, Object obj) {
        PendingPost pendingPostA = PendingPost.a(subscription, obj);
        synchronized (this) {
            try {
                this.f41925a.a(pendingPostA);
                if (!this.f41928d) {
                    this.f41928d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } finally {
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                PendingPost pendingPostA = this.f41925a.a();
                if (pendingPostA == null) {
                    synchronized (this) {
                        pendingPostA = this.f41925a.a();
                        if (pendingPostA == null) {
                            this.f41928d = false;
                            return;
                        }
                    }
                }
                this.f41927c.a(pendingPostA);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f41926b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f41928d = true;
        } catch (Throwable th) {
            this.f41928d = false;
            throw th;
        }
    }
}
