package com.audiomob.sdk.data.models;

import com.audiomob.sdk.data.enums.BannerSize;
import com.audiomob.sdk.data.enums.Placement;
import com.audiomob.sdk.data.responses.AdCreative;
import com.audiomob.sdk.data.responses.Features;
import com.audiomob.sdk.data.responses.TrackingEvents;
import com.audiomob.sdk.data.responses.Verification;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class InternalAudioAd {

    @NotNull
    private final String adUnitId;

    @NotNull
    private final BannerSize bannerSize;

    @NotNull
    private final AdCreative creative;

    @NotNull
    private final Ecpm ecpm;

    @NotNull
    private final Features features;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f10334id;
    private final boolean isCached;

    @NotNull
    private final Placement placement;

    @NotNull
    private final TrackingEvents trackingEvents;

    @NotNull
    private final Verification verification;

    public InternalAudioAd(@NotNull String id2, @NotNull Ecpm ecpm, @NotNull AdCreative creative, @NotNull Verification verification, @NotNull TrackingEvents trackingEvents, @NotNull Features features, @NotNull String adUnitId, @NotNull Placement placement, @NotNull BannerSize bannerSize, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(ecpm, "ecpm");
        Intrinsics.checkNotNullParameter(creative, "creative");
        Intrinsics.checkNotNullParameter(verification, "verification");
        Intrinsics.checkNotNullParameter(trackingEvents, "trackingEvents");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(bannerSize, "bannerSize");
        this.f10334id = id2;
        this.ecpm = ecpm;
        this.creative = creative;
        this.verification = verification;
        this.trackingEvents = trackingEvents;
        this.features = features;
        this.adUnitId = adUnitId;
        this.placement = placement;
        this.bannerSize = bannerSize;
        this.isCached = z10;
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final BannerSize getBannerSize() {
        return this.bannerSize;
    }

    @NotNull
    public final AdCreative getCreative() {
        return this.creative;
    }

    @NotNull
    public final Ecpm getEcpm() {
        return this.ecpm;
    }

    @NotNull
    public final Features getFeatures() {
        return this.features;
    }

    @NotNull
    public final String getId() {
        return this.f10334id;
    }

    @NotNull
    public final Placement getPlacement() {
        return this.placement;
    }

    @NotNull
    public final TrackingEvents getTrackingEvents() {
        return this.trackingEvents;
    }

    @NotNull
    public final Verification getVerification() {
        return this.verification;
    }

    public final boolean isBackground() {
        return this.placement == Placement.BACKGROUND;
    }

    public final boolean isCached() {
        return this.isCached;
    }

    public final boolean isMutable() {
        return this.features.getMute().getDelay() <= this.creative.getDuration();
    }

    public final boolean isRewarded() {
        return (isMutable() || isSkippable()) ? false : true;
    }

    public final boolean isSkippable() {
        return this.features.getSkip().getDelay() <= this.creative.getDuration() && !isMutable();
    }

    public final boolean isStandard() {
        return isMutable() || isSkippable();
    }
}
