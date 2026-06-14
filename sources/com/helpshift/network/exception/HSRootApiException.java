package com.helpshift.network.exception;

/* JADX INFO: loaded from: classes7.dex */
public class HSRootApiException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient a f31035a;
    public final String errorMessage;
    public final Exception exception;

    public interface a {
    }

    private HSRootApiException(Exception exc, a aVar, String str) {
        super(str, exc);
        this.exception = exc;
        this.f31035a = aVar;
        this.errorMessage = str;
    }

    public static HSRootApiException wrap(Exception exc) {
        return wrap(exc, null);
    }

    public int getServerStatusCode() {
        a aVar = this.f31035a;
        if (aVar instanceof NetworkException) {
            return ((NetworkException) aVar).serverStatusCode;
        }
        return 0;
    }

    public boolean shouldLog() {
        return this.exception != null;
    }

    public static HSRootApiException wrap(Exception exc, a aVar) {
        return wrap(exc, aVar, null);
    }

    public static HSRootApiException wrap(Exception exc, a aVar, String str) {
        if (exc instanceof HSRootApiException) {
            HSRootApiException hSRootApiException = (HSRootApiException) exc;
            Exception exc2 = hSRootApiException.exception;
            if (aVar == null) {
                aVar = hSRootApiException.f31035a;
            }
            if (str == null) {
                str = hSRootApiException.errorMessage;
            }
            exc = exc2;
        } else if (aVar == null) {
            aVar = UnexpectedException.GENERIC;
        }
        return new HSRootApiException(exc, aVar, str);
    }
}
