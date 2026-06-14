package com.tapjoy.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile long f53319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile long f53320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile long f53321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f53322d = 0;

    static {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (g2.class) {
            f53319a = jCurrentTimeMillis;
            f53320b = jElapsedRealtime;
            f53321c = f53319a - f53320b;
        }
    }
}
