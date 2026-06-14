package com.hyprmx.android.sdk.utility;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.hyprmx.android.sdk.consent.ConsentStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public final class HyprMXInternalHelper {

    @NotNull
    public static final HyprMXInternalHelper INSTANCE = new HyprMXInternalHelper();

    private HyprMXInternalHelper() {
    }

    @VisibleForTesting
    @NotNull
    public final ConsentStatus getConsentStatus() {
        return com.hyprmx.android.sdk.core.n0.f31712a.f31661h;
    }

    @VisibleForTesting
    @Nullable
    public final Integer getSharedJSVersion() {
        com.hyprmx.android.sdk.core.x xVar = com.hyprmx.android.sdk.core.n0.f31712a.f31662i;
        if (xVar != null) {
            return xVar.f31758f;
        }
        return null;
    }
}
