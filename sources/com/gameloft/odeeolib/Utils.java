package com.gameloft.odeeolib;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes5.dex */
class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AppCompatActivity f20445a;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f20446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f20447b = false;

        a(Runnable runnable) {
            this.f20446a = runnable;
        }

        public void Wait() {
            while (!this.f20447b) {
                try {
                    Thread.sleep(10L);
                } catch (Exception unused) {
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20446a.run();
            this.f20447b = true;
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
        return f20445a;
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
        AppCompatActivity appCompatActivity = f20445a;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(runnable);
        }
    }

    static void SetActivity(AppCompatActivity appCompatActivity) {
        f20445a = appCompatActivity;
    }
}
