package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ConcurrentPlaybackUnsupported extends VungleError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentPlaybackUnsupported(@NotNull String message) {
        super(Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED, message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
