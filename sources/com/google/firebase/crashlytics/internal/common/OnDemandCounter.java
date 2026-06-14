package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class OnDemandCounter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f28895a = new AtomicInteger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f28896b = new AtomicInteger();

    public int getDroppedOnDemandExceptions() {
        return this.f28896b.get();
    }

    public int getRecordedOnDemandExceptions() {
        return this.f28895a.get();
    }

    public void incrementDroppedOnDemandExceptions() {
        this.f28896b.getAndIncrement();
    }

    public void incrementRecordedOnDemandExceptions() {
        this.f28895a.getAndIncrement();
    }

    public void resetDroppedOnDemandExceptions() {
        this.f28896b.set(0);
    }
}
