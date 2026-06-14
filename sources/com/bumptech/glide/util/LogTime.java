package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class LogTime {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f11263a = 1.0d / Math.pow(10.0d, 6.0d);

    public static double getElapsedMillis(long j10) {
        return (getLogTime() - j10) * f11263a;
    }

    @TargetApi(17)
    public static long getLogTime() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
