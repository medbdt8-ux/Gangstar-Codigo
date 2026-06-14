package com.apm.insight.runtime;

import com.apm.insight.MonitorCrash;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static MonitorCrash f6637a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f6638b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f6639c;

    public static MonitorCrash a() {
        if (f6637a == null) {
            MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(com.apm.insight.e.g(), "239017", 20089L, "2008-20250701130429", "com.apm.insight");
            f6637a = monitorCrashInitSDK;
            monitorCrashInitSDK.config().setChannel("release");
        }
        return f6637a;
    }

    public static void a(Throwable th, String str) {
        if (com.apm.insight.e.g() == null) {
            return;
        }
        if (f6638b == -1) {
            f6638b = 5;
        }
        int i10 = f6639c;
        if (i10 < f6638b) {
            f6639c = i10 + 1;
            a().reportCustomErr(str, "INNER", th);
        }
    }
}
