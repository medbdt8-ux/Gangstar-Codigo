package com.tiktok.appevents;

import androidx.annotation.NonNull;
import com.tiktok.TikTokBusinessSdk;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes8.dex */
public class x implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f53818a = w.class.getCanonicalName();

    class a implements Thread.UncaughtExceptionHandler {
        a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
            TTCrashHandler.handleCrash(x.f53818a, th, 3);
            TikTokBusinessSdk.getCrashListener();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setUncaughtExceptionHandler(new a());
        return thread;
    }
}
