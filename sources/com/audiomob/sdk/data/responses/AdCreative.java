package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdCreative {

    @SerializedName("companion_banner")
    @Nullable
    private final AdCompanionBanner companionBanner;

    @SerializedName("duration")
    private final long duration;

    @SerializedName("mime_type")
    @NotNull
    private final String mimeType;

    @SerializedName("tracking_events")
    @NotNull
    private final AudioTrackingEvents trackingEvents;

    @SerializedName("url")
    @NotNull
    private final String url;

    public AdCreative(@NotNull String url, @NotNull String mimeType, long j10, @NotNull AudioTrackingEvents trackingEvents, @Nullable AdCompanionBanner adCompanionBanner) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(trackingEvents, "trackingEvents");
        this.url = url;
        this.mimeType = mimeType;
        this.duration = j10;
        this.trackingEvents = trackingEvents;
        this.companionBanner = adCompanionBanner;
    }

    public static /* synthetic */ AdCreative copy$default(AdCreative adCreative, String str, String str2, long j10, AudioTrackingEvents audioTrackingEvents, AdCompanionBanner adCompanionBanner, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = adCreative.url;
        }
        if ((i10 & 2) != 0) {
            str2 = adCreative.mimeType;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            j10 = adCreative.duration;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            audioTrackingEvents = adCreative.trackingEvents;
        }
        AudioTrackingEvents audioTrackingEvents2 = audioTrackingEvents;
        if ((i10 & 16) != 0) {
            adCompanionBanner = adCreative.companionBanner;
        }
        return adCreative.copy(str, str3, j11, audioTrackingEvents2, adCompanionBanner);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final String component2() {
        return this.mimeType;
    }

    public final long component3() {
        return this.duration;
    }

    @NotNull
    public final AudioTrackingEvents component4() {
        return this.trackingEvents;
    }

    @Nullable
    public final AdCompanionBanner component5() {
        return this.companionBanner;
    }

    @NotNull
    public final AdCreative copy(@NotNull String url, @NotNull String mimeType, long j10, @NotNull AudioTrackingEvents trackingEvents, @Nullable AdCompanionBanner adCompanionBanner) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(trackingEvents, "trackingEvents");
        return new AdCreative(url, mimeType, j10, trackingEvents, adCompanionBanner);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdCreative)) {
            return false;
        }
        AdCreative adCreative = (AdCreative) obj;
        return Intrinsics.areEqual(this.url, adCreative.url) && Intrinsics.areEqual(this.mimeType, adCreative.mimeType) && this.duration == adCreative.duration && Intrinsics.areEqual(this.trackingEvents, adCreative.trackingEvents) && Intrinsics.areEqual(this.companionBanner, adCreative.companionBanner);
    }

    @Nullable
    public final AdCompanionBanner getCompanionBanner() {
        return this.companionBanner;
    }

    public final long getDuration() {
        return this.duration;
    }

    @NotNull
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    public final AudioTrackingEvents getTrackingEvents() {
        return this.trackingEvents;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((((this.url.hashCode() * 31) + this.mimeType.hashCode()) * 31) + Long.hashCode(this.duration)) * 31) + this.trackingEvents.hashCode()) * 31;
        AdCompanionBanner adCompanionBanner = this.companionBanner;
        return iHashCode + (adCompanionBanner == null ? 0 : adCompanionBanner.hashCode());
    }

    @NotNull
    public String toString() {
        return "AdCreative(url=" + this.url + ", mimeType=" + this.mimeType + ", duration=" + this.duration + ", trackingEvents=" + this.trackingEvents + ", companionBanner=" + this.companionBanner + ')';
    }

    public /* synthetic */ AdCreative(String str, String str2, long j10, AudioTrackingEvents audioTrackingEvents, AdCompanionBanner adCompanionBanner, int i10, l lVar) {
        this(str, str2, j10, audioTrackingEvents, (i10 & 16) != 0 ? null : adCompanionBanner);
    }
}
