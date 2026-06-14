package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class InvalidEventIdError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidEventIdError(@NotNull String msg) {
        super(Sdk.SDKError.Reason.INVALID_EVENT_ID_ERROR, msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
