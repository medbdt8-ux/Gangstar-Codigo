package com.google.firebase.installations.time;

/* JADX INFO: loaded from: classes5.dex */
public class SystemClock implements Clock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SystemClock f29816a;

    private SystemClock() {
    }

    public static SystemClock getInstance() {
        if (f29816a == null) {
            f29816a = new SystemClock();
        }
        return f29816a;
    }

    @Override // com.google.firebase.installations.time.Clock
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
