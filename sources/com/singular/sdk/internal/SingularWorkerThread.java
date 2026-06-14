package com.singular.sdk.internal;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes8.dex */
public class SingularWorkerThread extends HandlerThread {
    private Handler handler;

    public SingularWorkerThread(String str) {
        super(str);
    }

    private synchronized void ensureInit() {
        if (this.handler == null) {
            this.handler = new Handler(getLooper());
        }
    }

    Handler getHandler() {
        ensureInit();
        return this.handler;
    }

    public void post(Runnable runnable) {
        getHandler().post(runnable);
    }

    public void postAtFront(Runnable runnable) {
        getHandler().postAtFrontOfQueue(runnable);
    }

    public void postDelayed(Runnable runnable, int i10) {
        getHandler().postDelayed(runnable, i10);
    }
}
