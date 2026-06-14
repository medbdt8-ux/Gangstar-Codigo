package com.google.zxing;

/* JADX INFO: loaded from: classes7.dex */
public final class NotFoundException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final NotFoundException f30427c;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f30427c = notFoundException;
        notFoundException.setStackTrace(ReaderException.f30429b);
    }

    private NotFoundException() {
    }

    public static NotFoundException getNotFoundInstance() {
        return ReaderException.f30428a ? new NotFoundException() : f30427c;
    }
}
