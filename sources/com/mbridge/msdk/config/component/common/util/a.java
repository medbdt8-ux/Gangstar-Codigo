package com.mbridge.msdk.config.component.common.util;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f40710a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<T> f40711b = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f40712c = new AtomicBoolean(false);

    public T a(long j10) throws InterruptedException {
        if (this.f40710a.await(j10, TimeUnit.MILLISECONDS)) {
            return this.f40711b.get();
        }
        return null;
    }

    public boolean a(T t10) {
        if (!this.f40712c.compareAndSet(false, true)) {
            return false;
        }
        this.f40711b.set(t10);
        this.f40710a.countDown();
        return true;
    }
}
