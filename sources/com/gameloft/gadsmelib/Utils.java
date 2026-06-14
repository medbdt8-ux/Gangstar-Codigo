package com.gameloft.gadsmelib;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes5.dex */
class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AppCompatActivity f20331a;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f20332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f20333b = false;

        a(Runnable runnable) {
            this.f20332a = runnable;
        }

        public void Wait() {
            while (!this.f20333b) {
                try {
                    Thread.sleep(10L);
                } catch (Exception unused) {
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20332a.run();
            this.f20333b = true;
        }
    }

    static boolean ClassExists(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    static AppCompatActivity GetActivity() {
        return f20331a;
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
        AppCompatActivity appCompatActivity = f20331a;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(runnable);
        }
    }

    static void SetActivity(AppCompatActivity appCompatActivity) {
        f20331a = appCompatActivity;
    }
}
