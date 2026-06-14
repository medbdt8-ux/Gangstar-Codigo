package io.bidmachine.media3.exoplayer.source.ads;

import io.bidmachine.media3.common.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class AdsMediaSource$AdLoadException extends IOException {
    public final int type;

    private AdsMediaSource$AdLoadException(int i10, Exception exc) {
        super(exc);
        this.type = i10;
    }

    public static AdsMediaSource$AdLoadException createForAd(Exception exc) {
        return new AdsMediaSource$AdLoadException(0, exc);
    }

    public static AdsMediaSource$AdLoadException createForAdGroup(Exception exc, int i10) {
        return new AdsMediaSource$AdLoadException(1, new IOException("Failed to load ad group " + i10, exc));
    }

    public static AdsMediaSource$AdLoadException createForAllAds(Exception exc) {
        return new AdsMediaSource$AdLoadException(2, exc);
    }

    public static AdsMediaSource$AdLoadException createForUnexpected(RuntimeException runtimeException) {
        return new AdsMediaSource$AdLoadException(3, runtimeException);
    }

    public RuntimeException getRuntimeExceptionForUnexpected() {
        Assertions.checkState(this.type == 3);
        return (RuntimeException) Assertions.checkNotNull(getCause());
    }
}
