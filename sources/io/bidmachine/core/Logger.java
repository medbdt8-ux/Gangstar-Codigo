package io.bidmachine.core;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f56415a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile ha.c f56416b = new ha.a("BidMachineLog");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ha.c f56417c = new ha.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static volatile ha.c f56418d = f56417c;

    public static void d(@NonNull Object obj, @NonNull String str) {
        f56418d.d(obj, str);
    }

    public static void e(@NonNull Object obj, @NonNull String str) {
        f56418d.e(obj, str);
    }

    public static boolean isLoggingEnabled() {
        return f56415a;
    }

    public static void setDisabledInstance(@NonNull ha.c cVar) {
        f56417c = cVar;
        setLoggingEnabled(f56415a);
    }

    public static void setEnabledInstance(@NonNull ha.c cVar) {
        f56416b = cVar;
        setLoggingEnabled(f56415a);
    }

    public static void setLoggingEnabled(boolean z10) {
        f56415a = z10;
        f56418d = z10 ? f56416b : f56417c;
    }

    public static void w(@NonNull Object obj, @NonNull String str) {
        f56418d.w(obj, str);
    }

    public static void d(@NonNull String str) {
        f56418d.d(str);
    }

    public static void e(@NonNull Object obj, @NonNull Throwable th) {
        f56418d.e(obj, th);
    }

    public static void w(@NonNull String str) {
        f56418d.w(str);
    }

    public static void d(@NonNull Object obj, @NonNull ga.b bVar) {
        f56418d.d(obj, bVar);
    }

    public static void e(@NonNull String str) {
        f56418d.e(str);
    }

    public static void w(@NonNull Throwable th) {
        f56418d.w(th);
    }

    public static void d(@NonNull ga.b bVar) {
        f56418d.d(bVar);
    }

    public static void e(@NonNull Throwable th) {
        f56418d.e(th);
    }

    public static void w(@NonNull Object obj, @NonNull ga.b bVar) {
        f56418d.w(obj, bVar);
    }

    public static void e(@NonNull Object obj, @NonNull ga.b bVar) {
        f56418d.e(obj, bVar);
    }

    public static void w(@NonNull Object obj, @NonNull Throwable th) {
        f56418d.w(obj, th);
    }

    public static void e(@NonNull ga.b bVar) {
        f56418d.e(bVar);
    }

    public static void w(@NonNull ga.b bVar) {
        f56418d.w(bVar);
    }
}
