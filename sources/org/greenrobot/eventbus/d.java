package org.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes10.dex */
public class d extends Handler implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f81394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f81395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventBus f81396c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81397e;

    public d(EventBus eventBus, Looper looper, int i10) {
        super(looper);
        this.f81396c = eventBus;
        this.f81395b = i10;
        this.f81394a = new f();
    }

    @Override // org.greenrobot.eventbus.g
    public void enqueue(j jVar, Object obj) {
        e eVarA = e.a(jVar, obj);
        synchronized (this) {
            try {
                this.f81394a.a(eVarA);
                if (!this.f81397e) {
                    this.f81397e = true;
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
                e eVarB = this.f81394a.b();
                if (eVarB == null) {
                    synchronized (this) {
                        eVarB = this.f81394a.b();
                        if (eVarB == null) {
                            this.f81397e = false;
                            return;
                        }
                    }
                }
                this.f81396c.e(eVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f81395b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f81397e = true;
        } catch (Throwable th) {
            this.f81397e = false;
            throw th;
        }
    }
}
