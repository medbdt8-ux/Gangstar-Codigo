package io.bidmachine;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
class AdRequestExecutor extends ThreadPoolExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile AdRequestExecutor f55360a;

    AdRequestExecutor(int i10) {
        super(i10, i10, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    }

    public static AdRequestExecutor get() {
        if (f55360a == null) {
            synchronized (AdRequestExecutor.class) {
                try {
                    if (f55360a == null) {
                        f55360a = new AdRequestExecutor(Runtime.getRuntime().availableProcessors() * 2);
                    }
                } finally {
                }
            }
        }
        return f55360a;
    }
}
