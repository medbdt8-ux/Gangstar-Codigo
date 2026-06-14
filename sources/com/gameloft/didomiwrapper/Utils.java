package com.gameloft.didomiwrapper;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes5.dex */
class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Activity f20326a;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f20327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f20328b = false;

        a(Runnable runnable) {
            this.f20327a = runnable;
        }

        public void Wait() {
            while (!this.f20328b) {
                try {
                    Thread.sleep(10L);
                } catch (Exception unused) {
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20327a.run();
            this.f20328b = true;
        }
    }

    static Activity GetActivity() {
        return f20326a;
    }

    public static void RunOnMainThread(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
            return;
        }
        a aVar = new a(runnable);
        new Handler(Looper.getMainLooper()).post(aVar);
        aVar.Wait();
    }

    public static void RunOnMainThreadAsync(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
            return;
        }
        Activity activity = f20326a;
        if (activity != null) {
            activity.runOnUiThread(runnable);
        }
    }

    static void SetActivity(Activity activity) {
        f20326a = activity;
    }
}
