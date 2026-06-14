package com.google.zxing;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ReaderException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static boolean f30428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final StackTraceElement[] f30429b;

    static {
        f30428a = System.getProperty("surefire.test.class.path") != null;
        f30429b = new StackTraceElement[0];
    }

    ReaderException() {
    }

    public static void setStackTrace(boolean z10) {
        f30428a = z10;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }

    ReaderException(Throwable th) {
        super(th);
    }
}
