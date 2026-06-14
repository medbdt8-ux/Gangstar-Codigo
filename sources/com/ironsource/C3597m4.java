package com.ironsource;

import java.lang.Thread;

/* JADX INFO: renamed from: com.ironsource.m4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3597m4 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f37721a;

    C3597m4(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f37721a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C3616n4 c3616n4 = new C3616n4(th);
        if (c3616n4.d()) {
            new M5(c3616n4.b(), "" + System.currentTimeMillis(), "Crash").a();
        }
        this.f37721a.uncaughtException(thread, th);
    }
}
