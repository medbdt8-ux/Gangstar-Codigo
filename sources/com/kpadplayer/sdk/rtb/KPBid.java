package com.kpadplayer.sdk.rtb;

import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.AdType;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class KPBid {

    @Nullable
    private KPBidManager bidManager;

    @Nullable
    private KPBidResponse bidResponse;

    @Nullable
    private Double expirationTimestamp;
    private boolean s2sBidMode;

    public enum LostReason {
        IMPRESSION_OPPORTUNITY_EXPIRED(2, "Impression Opportunity Expired"),
        MISSING_BID_PRICE(9, "Missing Bid Price"),
        MISSING_MINIMUM_CREATIVE_APPROVAL_DATA(10, "Missing Minimum Creative Approval Data"),
        BID_BELOW_AUCTION_FLOOR(100, "Bid was Below Auction Floor"),
        BID_BELOW_DEAL_FLOOR(101, "Bid was Below Deal Floor"),
        LOST_TO_HIGHER_BID(102, "Lost to Higher Bid"),
        LOST_TO_PMP_BID(103, "Lost to a Bid for a PMP Deal"),
        BUYER_SEAT_BLOCKED(104, "Buyer Seat Blocked");


        @NotNull
        public static final Companion Companion = new Companion(null);
        private final int code;

        @NotNull
        private final String description;

        public static final class Companion {
            public /* synthetic */ Companion(l lVar) {
                this();
            }

            @Nullable
            public final LostReason fromCode(int i10) {
                for (LostReason lostReason : LostReason.values()) {
                    if (lostReason.getCode() == i10) {
                        return lostReason;
                    }
                }
                return null;
            }

            private Companion() {
            }
        }

        LostReason(int i10, String str) {
            this.code = i10;
            this.description = str;
        }

        public final int getCode() {
            return this.code;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }
    }

    public KPBid() {
    }

    private final boolean isClosed() {
        KPBidManager kPBidManager = this.bidManager;
        if (kPBidManager != null) {
            return kPBidManager.isClosed();
        }
        return false;
    }

    public final void close$kpadplayer_sdk_androidNativeRelease() {
        KPBidManager kPBidManager = this.bidManager;
        if (kPBidManager != null) {
            kPBidManager.close();
        }
    }

    public final void confirmLoss(double d10, int i10) {
        KPBidManager kPBidManager = this.bidManager;
        if (kPBidManager != null) {
            kPBidManager.confirmLoss(d10, i10);
        }
    }

    public final void confirmWin(double d10) {
        KPBidManager kPBidManager = this.bidManager;
        if (kPBidManager != null) {
            kPBidManager.confirmWin(d10);
        }
    }

    @Nullable
    public final Date expirationDate$kpadplayer_sdk_androidNativeRelease() {
        Double d10 = this.expirationTimestamp;
        if (d10 != null) {
            return new Date((long) (d10.doubleValue() * ((double) 1000)));
        }
        return null;
    }

    @NotNull
    public final String expirationDateStr$kpadplayer_sdk_androidNativeRelease() {
        Date dateExpirationDate$kpadplayer_sdk_androidNativeRelease = expirationDate$kpadplayer_sdk_androidNativeRelease();
        if (dateExpirationDate$kpadplayer_sdk_androidNativeRelease == null) {
            return "---";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM dd, yyyy, hh:mm:ss a", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str = simpleDateFormat.format(dateExpirationDate$kpadplayer_sdk_androidNativeRelease);
        Intrinsics.checkNotNullExpressionValue(str, "formatter.format(date)");
        return str;
    }

    @NotNull
    public final String getAdType() {
        AdType adType$kpadplayer_sdk_androidNativeRelease;
        String strName;
        KPBidManager kPBidManager = this.bidManager;
        return (kPBidManager == null || (adType$kpadplayer_sdk_androidNativeRelease = kPBidManager.getAdType$kpadplayer_sdk_androidNativeRelease()) == null || (strName = adType$kpadplayer_sdk_androidNativeRelease.name()) == null) ? "" : strName;
    }

    public final int getContextId$kpadplayer_sdk_androidNativeRelease() {
        KPBidManager kPBidManager = this.bidManager;
        if (kPBidManager != null) {
            return kPBidManager.getContextId$kpadplayer_sdk_androidNativeRelease();
        }
        return 0;
    }

    @NotNull
    public final String getCurrency() {
        String cur;
        KPBidResponse kPBidResponse = this.bidResponse;
        return (kPBidResponse == null || (cur = kPBidResponse.getCur()) == null) ? "" : cur;
    }

    @NotNull
    public final String getId() {
        String bidid;
        KPBidResponse kPBidResponse = this.bidResponse;
        return (kPBidResponse == null || (bidid = kPBidResponse.getBidid()) == null) ? "" : bidid;
    }

    public final double getPrice() {
        KPBidResponse kPBidResponse = this.bidResponse;
        if (kPBidResponse != null) {
            return kPBidResponse.getPrice();
        }
        return 0.0d;
    }

    @NotNull
    public final String getRtbResponse() {
        String jsonStr;
        KPBidResponse kPBidResponse = this.bidResponse;
        return (kPBidResponse == null || (jsonStr = kPBidResponse.getJsonStr()) == null) ? "" : jsonStr;
    }

    public final boolean isExpired() {
        Double d10 = this.expirationTimestamp;
        if (d10 != null) {
            return ((double) System.currentTimeMillis()) / 1000.0d >= d10.doubleValue();
        }
        return false;
    }

    public final boolean isLoaded$kpadplayer_sdk_androidNativeRelease() {
        KPBidManager kPBidManager = this.bidManager;
        if (kPBidManager != null) {
            return kPBidManager.isLoaded();
        }
        return false;
    }

    public final boolean isLost$kpadplayer_sdk_androidNativeRelease() {
        KPBidManager kPBidManager = this.bidManager;
        if (kPBidManager != null) {
            return kPBidManager.isLost();
        }
        return false;
    }

    public final boolean isS2SBidMode$kpadplayer_sdk_androidNativeRelease() {
        return this.s2sBidMode;
    }

    public final boolean isWon$kpadplayer_sdk_androidNativeRelease() {
        KPBidManager kPBidManager = this.bidManager;
        return (kPBidManager != null ? kPBidManager.isWon() : false) && !isExpired();
    }

    @NotNull
    /* JADX INFO: renamed from: processLoadFromBid-d1pmJ48, reason: not valid java name */
    public final Object m7740processLoadFromBidd1pmJ48() {
        if (isWon$kpadplayer_sdk_androidNativeRelease() || isS2SBidMode$kpadplayer_sdk_androidNativeRelease()) {
            close$kpadplayer_sdk_androidNativeRelease();
            Result.a aVar = Result.f77513a;
            return Result.m8231constructorimpl(getRtbResponse());
        }
        Pair pair = isExpired() ? TuplesKt.to(Integer.valueOf(KPError.BID_EXPIRED), "Bid expired") : isLoaded$kpadplayer_sdk_androidNativeRelease() ? TuplesKt.to(10415, "Bid win not confirmed") : isClosed() ? TuplesKt.to(Integer.valueOf(KPError.BID_CLOSED), "Bid session closed. Ad was either loaded already or bid was lost.") : TuplesKt.to(Integer.valueOf(KPError.LOAD_ERROR), "Bid load error");
        int iIntValue = ((Number) pair.component1()).intValue();
        String str = (String) pair.component2();
        Result.a aVar2 = Result.f77513a;
        return Result.m8231constructorimpl(ResultKt.createFailure(new KPError(iIntValue, str)));
    }

    public final void requestBid$kpadplayer_sdk_androidNativeRelease() {
        KPBidManager kPBidManager = this.bidManager;
        if (kPBidManager != null) {
            kPBidManager.load();
        }
    }

    public final void setBidResponse$kpadplayer_sdk_androidNativeRelease(@NotNull KPBidResponse bidResponse) {
        Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
        this.bidResponse = bidResponse;
        this.expirationTimestamp = Double.valueOf((System.currentTimeMillis() / 1000.0d) + ((double) bidResponse.getExp()));
    }

    @NotNull
    public String toString() {
        return "\nid: " + getId() + ",\nprice: " + getPrice() + ",\ncurrency: " + getCurrency() + ",\nexpiration: " + expirationDateStr$kpadplayer_sdk_androidNativeRelease();
    }

    protected KPBid(@NotNull KPBidManager bidManager) {
        Intrinsics.checkNotNullParameter(bidManager, "bidManager");
        this.bidManager = bidManager;
    }

    public KPBid(@NotNull String bidResponseStr) {
        Intrinsics.checkNotNullParameter(bidResponseStr, "bidResponseStr");
        this.bidResponse = KPBidResponse.Companion.decode(bidResponseStr);
        this.s2sBidMode = true;
    }
}
