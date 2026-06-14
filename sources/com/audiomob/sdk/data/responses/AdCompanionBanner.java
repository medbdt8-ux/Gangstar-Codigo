package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import com.tapjoy.TJAdUnitConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdCompanionBanner {

    @SerializedName("clickthrough_url")
    @Nullable
    private final String clickthroughUrl;

    @SerializedName("markup")
    @Nullable
    private final String markup;

    @SerializedName("mime_type")
    @Nullable
    private final String mimeType;

    @SerializedName(TJAdUnitConstants.String.SIZE)
    @NotNull
    private final Size size;

    @SerializedName("tracking_events")
    @NotNull
    private final BannerTrackingEvents trackingEvents;

    @SerializedName("url")
    @Nullable
    private final String url;

    public AdCompanionBanner(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Size size, @NotNull BannerTrackingEvents trackingEvents) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(trackingEvents, "trackingEvents");
        this.markup = str;
        this.url = str2;
        this.clickthroughUrl = str3;
        this.mimeType = str4;
        this.size = size;
        this.trackingEvents = trackingEvents;
    }

    public static /* synthetic */ AdCompanionBanner copy$default(AdCompanionBanner adCompanionBanner, String str, String str2, String str3, String str4, Size size, BannerTrackingEvents bannerTrackingEvents, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = adCompanionBanner.markup;
        }
        if ((i10 & 2) != 0) {
            str2 = adCompanionBanner.url;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = adCompanionBanner.clickthroughUrl;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = adCompanionBanner.mimeType;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            size = adCompanionBanner.size;
        }
        Size size2 = size;
        if ((i10 & 32) != 0) {
            bannerTrackingEvents = adCompanionBanner.trackingEvents;
        }
        return adCompanionBanner.copy(str, str5, str6, str7, size2, bannerTrackingEvents);
    }

    @Nullable
    public final String component1() {
        return this.markup;
    }

    @Nullable
    public final String component2() {
        return this.url;
    }

    @Nullable
    public final String component3() {
        return this.clickthroughUrl;
    }

    @Nullable
    public final String component4() {
        return this.mimeType;
    }

    @NotNull
    public final Size component5() {
        return this.size;
    }

    @NotNull
    public final BannerTrackingEvents component6() {
        return this.trackingEvents;
    }

    @NotNull
    public final AdCompanionBanner copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Size size, @NotNull BannerTrackingEvents trackingEvents) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(trackingEvents, "trackingEvents");
        return new AdCompanionBanner(str, str2, str3, str4, size, trackingEvents);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdCompanionBanner)) {
            return false;
        }
        AdCompanionBanner adCompanionBanner = (AdCompanionBanner) obj;
        return Intrinsics.areEqual(this.markup, adCompanionBanner.markup) && Intrinsics.areEqual(this.url, adCompanionBanner.url) && Intrinsics.areEqual(this.clickthroughUrl, adCompanionBanner.clickthroughUrl) && Intrinsics.areEqual(this.mimeType, adCompanionBanner.mimeType) && Intrinsics.areEqual(this.size, adCompanionBanner.size) && Intrinsics.areEqual(this.trackingEvents, adCompanionBanner.trackingEvents);
    }

    @Nullable
    public final String getClickthroughUrl() {
        return this.clickthroughUrl;
    }

    @Nullable
    public final String getMarkup() {
        return this.markup;
    }

    @Nullable
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    public final Size getSize() {
        return this.size;
    }

    @NotNull
    public final BannerTrackingEvents getTrackingEvents() {
        return this.trackingEvents;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.markup;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clickthroughUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mimeType;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.size.hashCode()) * 31) + this.trackingEvents.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdCompanionBanner(markup=" + this.markup + ", url=" + this.url + ", clickthroughUrl=" + this.clickthroughUrl + ", mimeType=" + this.mimeType + ", size=" + this.size + ", trackingEvents=" + this.trackingEvents + ')';
    }
}
