package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class AdExpiredError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdExpiredError(@NotNull String message) {
        super(Sdk.SDKError.Reason.AD_EXPIRED, "Ad expired: " + message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
