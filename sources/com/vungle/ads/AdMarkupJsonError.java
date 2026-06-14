package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class AdMarkupJsonError extends VungleError {
    public AdMarkupJsonError(@Nullable String str) {
        super(Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD, "Unable to decode payload into BidPayload object. Error: " + str, null);
    }
}
