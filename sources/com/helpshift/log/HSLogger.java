package com.helpshift.log;

/* JADX INFO: loaded from: classes7.dex */
public class HSLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ILogger f30997a;

    public static void d(String str, String str2) {
        d(str, str2, null);
    }

    public static void e(String str, String str2) {
        e(str, str2, null);
    }

    public static void initLogger(ILogger iLogger) {
        f30997a = iLogger;
    }

    public static void w(String str, String str2) {
        w(str, str2, null);
    }

    public static void d(String str, String str2, Throwable th) {
        ILogger iLogger = f30997a;
        if (iLogger == null) {
            return;
        }
        iLogger.d(str, str2, th);
    }

    public static void e(String str, String str2, Throwable th) {
        ILogger iLogger = f30997a;
        if (iLogger == null) {
            return;
        }
        iLogger.e(str, str2, th);
    }

    public static void w(String str, String str2, Throwable th) {
        ILogger iLogger = f30997a;
        if (iLogger == null) {
            return;
        }
        iLogger.w(str, str2, th);
    }
}
