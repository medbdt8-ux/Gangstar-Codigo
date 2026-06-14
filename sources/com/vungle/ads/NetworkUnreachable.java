package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class NetworkUnreachable extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkUnreachable(@NotNull String message) {
        super(Sdk.SDKError.Reason.API_REQUEST_ERROR, message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
