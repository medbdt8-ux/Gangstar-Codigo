package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class PrivacyIconFallbackError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyIconFallbackError(@NotNull String errorMessage) {
        super(Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR, errorMessage, null);
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
    }
}
