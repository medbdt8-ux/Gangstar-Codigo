package io.bidmachine.nativead.utils;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class NativeNetworkExecutor implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static NativeNetworkExecutor f63438b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadPoolExecutor f63439a;

    private NativeNetworkExecutor() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors() * 2;
        this.f63439a = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 0L, TimeUnit.MICROSECONDS, new LinkedBlockingQueue());
    }

    public static NativeNetworkExecutor getInstance() {
        if (f63438b == null) {
            f63438b = new NativeNetworkExecutor();
        }
        return f63438b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f63439a.execute(runnable);
    }
}
