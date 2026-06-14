package com.gameloft.glads;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Activity f20390a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static ViewGroup f20391b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static int f20392c = -1;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20393a;

        a(int i10) {
            this.f20393a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Utils.f20392c == -1) {
                Utils.f20392c = Utils.GetActivity().getRequestedOrientation();
            }
            int i10 = this.f20393a;
            if (i10 == 2) {
                Utils.GetActivity().setRequestedOrientation(6);
            } else if (i10 == 1) {
                Utils.GetActivity().setRequestedOrientation(7);
            } else if (i10 == 0) {
                Utils.GetActivity().setRequestedOrientation(10);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Utils.GetActivity().setRequestedOrientation(Utils.f20392c);
        }
    }

    static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f20394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f20395b = false;

        c(Runnable runnable) {
            this.f20394a = runnable;
        }

        public void Wait() {
            while (!this.f20395b) {
                try {
                    Thread.sleep(10L);
                } catch (Exception unused) {
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20394a.run();
            this.f20395b = true;
        }
    }

    public static boolean ClassExists(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    static Activity GetActivity() {
        return f20390a;
    }

    static Context GetContext() {
        ViewGroup viewGroup = f20391b;
        if (viewGroup != null) {
            return viewGroup.getContext();
        }
        return null;
    }

    static ViewGroup GetParentView() {
        return f20391b;
    }

    public static long GetTime() {
        return nativeGetTime();
    }

    public static boolean IsUnityMode() {
        try {
            return nativeIsUnityMode();
        } catch (Exception | UnsatisfiedLinkError unused) {
            return false;
        }
    }

    public static void PostOnMainThread(Runnable runnable) {
        GetParentView().post(runnable);
    }

    public static void PostOnMainThreadDelayed(Runnable runnable, long j10) {
        ViewGroup viewGroup = f20391b;
        if (viewGroup != null) {
            viewGroup.postDelayed(runnable, j10);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(runnable, j10);
        }
    }

    public static void RestoreOrientation() {
        if (!IsUnityMode()) {
            RunOnMainThread(new b());
        } else {
            try {
                nativeRestoreOrientation();
            } catch (Exception | UnsatisfiedLinkError unused) {
            }
        }
    }

    public static void RunOnMainThread(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
            return;
        }
        c cVar = new c(runnable);
        new Handler(Looper.getMainLooper()).post(cVar);
        cVar.Wait();
    }

    public static void RunOnMainThreadAsync(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            GetParentView().post(runnable);
        }
    }

    public static void SetActivity(Activity activity) {
        f20390a = activity;
        activity.setVolumeControlStream(3);
    }

    public static void SetOrientation(int i10) {
        if (!IsUnityMode()) {
            RunOnMainThread(new a(i10));
        } else {
            try {
                nativeSetOrientation(i10);
            } catch (Exception | UnsatisfiedLinkError unused) {
            }
        }
    }

    public static void SetParentView(ViewGroup viewGroup) {
        f20391b = viewGroup;
    }

    public static native long nativeGetTime();

    public static native boolean nativeIsUnityMode();

    public static native void nativeRestoreOrientation();

    public static native void nativeSetOrientation(int i10);
}
