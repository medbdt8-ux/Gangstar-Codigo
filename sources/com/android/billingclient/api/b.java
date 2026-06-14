package com.android.billingclient.api;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
final class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadFactory f6041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f6042b;

    b(BillingClientImpl billingClientImpl) {
        Objects.requireNonNull(billingClientImpl);
        this.f6041a = Executors.defaultThreadFactory();
        this.f6042b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AtomicInteger atomicInteger = this.f6042b;
        Thread threadNewThread = this.f6041a.newThread(runnable);
        threadNewThread.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
        return threadNewThread;
    }
}
