package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class EmptyBidPayloadError extends VungleError {
    public EmptyBidPayloadError(@Nullable String str) {
        super(Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD, str + " header bidding status does not match with loadAd parameters", null);
    }
}
