package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class AssetFailedToDeleteError extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssetFailedToDeleteError(@NotNull String message) {
        super(Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE, message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
