package net.kidoz.rtb;

import com.kpadplayer.sdk.rtb.KPBid;
import com.kpadplayer.sdk.rtb.KPBidManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class KidozBid extends KPBid {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KidozBid(@NotNull String bidResponseStr) {
        super(bidResponseStr);
        Intrinsics.checkNotNullParameter(bidResponseStr, "bidResponseStr");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KidozBid(@NotNull KPBidManager kpBidManager) {
        super(kpBidManager);
        Intrinsics.checkNotNullParameter(kpBidManager, "kpBidManager");
    }
}
