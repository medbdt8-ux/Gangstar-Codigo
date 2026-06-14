package com.helpshift.exception;

import android.util.Log;
import com.helpshift.Helpshift;
import com.helpshift.exception.HSUncaughtExceptionHandler;
import com.helpshift.log.HSLogger;
import java.lang.Thread;

/* JADX INFO: loaded from: classes7.dex */
public class HSUncaughtExceptionHandler {
    static boolean b(Throwable th) {
        if (th == null) {
            return false;
        }
        try {
            return Log.getStackTraceString(th).contains(Helpshift.class.getPackage().getName());
        } catch (Exception e10) {
            HSLogger.e("UncghtExptnHndlr", "Error determining crash from Helpshift", e10);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        if (b(th)) {
            HSLogger.e("UncghtExptnHndlr", "UNCAUGHT EXCEPTION ", th);
        }
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public static void init() {
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: h4.a
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                HSUncaughtExceptionHandler.c(defaultUncaughtExceptionHandler, thread, th);
            }
        });
    }
}
