package com.tiktok.util;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes8.dex */
public class TTHandlerUtil {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TTHandlerUtil f53844b = new TTHandlerUtil();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f53845a;

    private TTHandlerUtil() {
        this.f53845a = null;
        try {
            HandlerThread handlerThread = new HandlerThread("tiktok");
            handlerThread.start();
            this.f53845a = new Handler(handlerThread.getLooper());
        } catch (Throwable unused) {
        }
    }

    public static TTHandlerUtil getInstance() {
        return f53844b;
    }

    public void post(Runnable runnable) {
        if (runnable != null) {
            try {
                Handler handler = this.f53845a;
                if (handler == null) {
                    return;
                }
                handler.post(runnable);
            } catch (Throwable unused) {
            }
        }
    }

    public void postDelayed(Runnable runnable, long j10) {
        if (runnable != null) {
            try {
                Handler handler = this.f53845a;
                if (handler == null) {
                    return;
                }
                handler.postDelayed(runnable, j10);
            } catch (Throwable unused) {
            }
        }
    }

    public void removeCallbacks(Runnable runnable) {
        if (runnable != null) {
            try {
                Handler handler = this.f53845a;
                if (handler == null) {
                    return;
                }
                handler.removeCallbacks(runnable);
            } catch (Throwable unused) {
            }
        }
    }
}
