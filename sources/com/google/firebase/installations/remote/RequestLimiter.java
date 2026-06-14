package com.google.firebase.installations.remote;

import com.google.firebase.installations.Utils;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
class RequestLimiter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f29807d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f29808e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Utils f29809a = Utils.getInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f29810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29811c;

    RequestLimiter() {
    }

    private synchronized long a(int i10) {
        if (b(i10)) {
            return (long) Math.min(Math.pow(2.0d, this.f29811c) + this.f29809a.getRandomDelayForSyncPrevention(), f29808e);
        }
        return f29807d;
    }

    private static boolean b(int i10) {
        return i10 == 429 || (i10 >= 500 && i10 < 600);
    }

    private static boolean c(int i10) {
        return (i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404;
    }

    private synchronized void d() {
        this.f29811c = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isRequestAllowed() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f29811c     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L16
            com.google.firebase.installations.Utils r0 = r4.f29809a     // Catch: java.lang.Throwable -> L14
            long r0 = r0.currentTimeInMillis()     // Catch: java.lang.Throwable -> L14
            long r2 = r4.f29810b     // Catch: java.lang.Throwable -> L14
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L12
            goto L16
        L12:
            r0 = 0
            goto L17
        L14:
            r0 = move-exception
            goto L19
        L16:
            r0 = 1
        L17:
            monitor-exit(r4)
            return r0
        L19:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.remote.RequestLimiter.isRequestAllowed():boolean");
    }

    public synchronized void setNextRequestTime(int i10) {
        if (c(i10)) {
            d();
            return;
        }
        this.f29811c++;
        this.f29810b = this.f29809a.currentTimeInMillis() + a(i10);
    }
}
