package com.google.zxing;

/* JADX INFO: loaded from: classes7.dex */
public final class ChecksumException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ChecksumException f30392c;

    static {
        ChecksumException checksumException = new ChecksumException();
        f30392c = checksumException;
        checksumException.setStackTrace(ReaderException.f30429b);
    }

    private ChecksumException() {
    }

    public static ChecksumException getChecksumInstance() {
        return ReaderException.f30428a ? new ChecksumException() : f30392c;
    }

    private ChecksumException(Throwable th) {
        super(th);
    }

    public static ChecksumException getChecksumInstance(Throwable th) {
        return ReaderException.f30428a ? new ChecksumException(th) : f30392c;
    }
}
