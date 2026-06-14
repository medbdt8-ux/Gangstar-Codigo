package io.odeeo.sdk.displaybanner.listener;

import io.odeeo.sdk.callbackData.AdData;
import io.odeeo.sdk.callbackData.ImpressionData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface DisplayListener {

    public static final class DefaultImpls {
        public static /* synthetic */ void onClose$default(DisplayListener displayListener, DisplayCloseReason displayCloseReason, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onClose");
            }
            if ((i10 & 1) != 0) {
                displayCloseReason = DisplayCloseReason.Other;
            }
            displayListener.onClose(displayCloseReason);
        }

        public static /* synthetic */ void onLoadFailed$default(DisplayListener displayListener, LoadFailReason loadFailReason, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadFailed");
            }
            if ((i10 & 1) != 0) {
                loadFailReason = LoadFailReason.UnknownError;
            }
            displayListener.onLoadFailed(loadFailReason);
        }

        public static /* synthetic */ void onShowFailed$default(DisplayListener displayListener, ShowFailReason showFailReason, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onShowFailed");
            }
            if ((i10 & 1) != 0) {
                showFailReason = ShowFailReason.UnknownError;
            }
            displayListener.onShowFailed(showFailReason);
        }
    }

    void onClick();

    void onClose(@NotNull DisplayCloseReason displayCloseReason);

    void onImpression(@NotNull ImpressionData impressionData);

    void onLoad(@NotNull AdData adData);

    void onLoadFailed(@NotNull LoadFailReason loadFailReason);

    void onShow();

    void onShowFailed(@NotNull ShowFailReason showFailReason);
}
