package com.google.firebase.crashlytics.internal;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class Logger {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Logger f28729c = new Logger("FirebaseCrashlytics");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28731b = 4;

    public Logger(String str) {
        this.f28730a = str;
    }

    private boolean a(int i10) {
        return this.f28731b <= i10 || Log.isLoggable(this.f28730a, i10);
    }

    public static Logger getLogger() {
        return f28729c;
    }

    public void d(String str, Throwable th) {
        if (a(3)) {
            Log.d(this.f28730a, str, th);
        }
    }

    public void e(String str, Throwable th) {
        if (a(6)) {
            Log.e(this.f28730a, str, th);
        }
    }

    public void i(String str, Throwable th) {
        if (a(4)) {
            Log.i(this.f28730a, str, th);
        }
    }

    public void log(int i10, String str) {
        log(i10, str, false);
    }

    public void v(String str, Throwable th) {
        if (a(2)) {
            Log.v(this.f28730a, str, th);
        }
    }

    public void w(String str, Throwable th) {
        if (a(5)) {
            Log.w(this.f28730a, str, th);
        }
    }

    public void log(int i10, String str, boolean z10) {
        if (z10 || a(i10)) {
            Log.println(i10, this.f28730a, str);
        }
    }

    public void d(String str) {
        d(str, null);
    }

    public void e(String str) {
        e(str, null);
    }

    public void i(String str) {
        i(str, null);
    }

    public void v(String str) {
        v(str, null);
    }

    public void w(String str) {
        w(str, null);
    }
}
