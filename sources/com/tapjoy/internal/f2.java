package com.tapjoy.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes8.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f53303b;

    static {
        new f2(-1L);
    }

    public f2(long j10) {
        this.f53302a = j10;
        this.f53303b = SystemClock.elapsedRealtime();
    }

    public f2() {
        this.f53302a = 3600000L;
        try {
            this.f53303b = SystemClock.elapsedRealtime() - 3600000;
        } catch (NullPointerException unused) {
            this.f53303b = -1L;
        }
    }
}
