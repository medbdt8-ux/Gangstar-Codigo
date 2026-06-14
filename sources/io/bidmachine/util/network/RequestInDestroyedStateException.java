package io.bidmachine.util.network;

/* JADX INFO: loaded from: classes9.dex */
public final class RequestInDestroyedStateException extends IllegalStateException {
    public RequestInDestroyedStateException() {
        super("Request has already been destroyed");
    }
}
