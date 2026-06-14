package io.didomi.sdk.exceptions;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DidomiNotReadyException extends Exception {
    public DidomiNotReadyException() {
        super("Didomi SDK is not ready. Use the onReady callback to access this method.");
    }
}
