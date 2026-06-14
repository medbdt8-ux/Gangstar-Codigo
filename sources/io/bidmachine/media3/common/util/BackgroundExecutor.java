package io.bidmachine.media3.common.util;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public final class BackgroundExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Executor f57975a;

    public static synchronized Executor get() {
        try {
            if (f57975a == null) {
                f57975a = Util.newSingleThreadExecutor("ExoPlayer:BackgroundExecutor");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f57975a;
    }

    public static synchronized void set(Executor executor) {
        f57975a = executor;
    }
}
