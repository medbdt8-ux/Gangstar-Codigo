package com.google.zxing;

/* JADX INFO: loaded from: classes7.dex */
public final class FormatException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FormatException f30426c;

    static {
        FormatException formatException = new FormatException();
        f30426c = formatException;
        formatException.setStackTrace(ReaderException.f30429b);
    }

    private FormatException() {
    }

    public static FormatException getFormatInstance() {
        return ReaderException.f30428a ? new FormatException() : f30426c;
    }

    private FormatException(Throwable th) {
        super(th);
    }

    public static FormatException getFormatInstance(Throwable th) {
        return ReaderException.f30428a ? new FormatException(th) : f30426c;
    }
}
