package dagger.hilt.android.internal;

import android.os.Looper;

/* JADX INFO: loaded from: classes8.dex */
public final class ThreadUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Thread f54326a;

    public static void ensureMainThread() {
        if (!isMainThread()) {
            throw new IllegalStateException("Must be called on the Main thread.");
        }
    }

    public static boolean isMainThread() {
        if (f54326a == null) {
            f54326a = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == f54326a;
    }
}
