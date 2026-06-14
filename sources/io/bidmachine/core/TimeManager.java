package io.bidmachine.core;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class TimeManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ja.b f56429a = new ja.a();

    public static long currentTimeMillis() {
        return f56429a.currentTimeMillis();
    }

    @Nullable
    public static String getTimezoneId() {
        return f56429a.getTimeZoneId();
    }
}
