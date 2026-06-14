package com.audiomob.sdk.data.responses;

import com.audiomob.sdk.data.models.Ecpm;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdResponse {

    @SerializedName("creative")
    @NotNull
    private final AdCreative creative;

    @SerializedName("ecpm")
    @NotNull
    private final Ecpm ecpm;

    @SerializedName("features")
    @NotNull
    private final Features features;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f10347id;

    @SerializedName("tracking_events")
    @NotNull
    private final TrackingEvents trackingEvents;

    @SerializedName("verification")
    @NotNull
    private final Verification verification;

    public AdResponse(@NotNull String id2, @NotNull Ecpm ecpm, @NotNull AdCreative creative, @NotNull Verification verification, @NotNull TrackingEvents trackingEvents, @NotNull Features features) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(ecpm, "ecpm");
        Intrinsics.checkNotNullParameter(creative, "creative");
        Intrinsics.checkNotNullParameter(verification, "verification");
        Intrinsics.checkNotNullParameter(trackingEvents, "trackingEvents");
        Intrinsics.checkNotNullParameter(features, "features");
        this.f10347id = id2;
        this.ecpm = ecpm;
        this.creative = creative;
        this.verification = verification;
        this.trackingEvents = trackingEvents;
        this.features = features;
    }

    public static /* synthetic */ AdResponse copy$default(AdResponse adResponse, String str, Ecpm ecpm, AdCreative adCreative, Verification verification, TrackingEvents trackingEvents, Features features, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = adResponse.f10347id;
        }
        if ((i10 & 2) != 0) {
            ecpm = adResponse.ecpm;
        }
        Ecpm ecpm2 = ecpm;
        if ((i10 & 4) != 0) {
            adCreative = adResponse.creative;
        }
        AdCreative adCreative2 = adCreative;
        if ((i10 & 8) != 0) {
            verification = adResponse.verification;
        }
        Verification verification2 = verification;
        if ((i10 & 16) != 0) {
            trackingEvents = adResponse.trackingEvents;
        }
        TrackingEvents trackingEvents2 = trackingEvents;
        if ((i10 & 32) != 0) {
            features = adResponse.features;
        }
        return adResponse.copy(str, ecpm2, adCreative2, verification2, trackingEvents2, features);
    }

    @NotNull
    public final String component1() {
        return this.f10347id;
    }

    @NotNull
    public final Ecpm component2() {
        return this.ecpm;
    }

    @NotNull
    public final AdCreative component3() {
        return this.creative;
    }

    @NotNull
    public final Verification component4() {
        return this.verification;
    }

    @NotNull
    public final TrackingEvents component5() {
        return this.trackingEvents;
    }

    @NotNull
    public final Features component6() {
        return this.features;
    }

    @NotNull
    public final AdResponse copy(@NotNull String id2, @NotNull Ecpm ecpm, @NotNull AdCreative creative, @NotNull Verification verification, @NotNull TrackingEvents trackingEvents, @NotNull Features features) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(ecpm, "ecpm");
        Intrinsics.checkNotNullParameter(creative, "creative");
        Intrinsics.checkNotNullParameter(verification, "verification");
        Intrinsics.checkNotNullParameter(trackingEvents, "trackingEvents");
        Intrinsics.checkNotNullParameter(features, "features");
        return new AdResponse(id2, ecpm, creative, verification, trackingEvents, features);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdResponse)) {
            return false;
        }
        AdResponse adResponse = (AdResponse) obj;
        return Intrinsics.areEqual(this.f10347id, adResponse.f10347id) && Intrinsics.areEqual(this.ecpm, adResponse.ecpm) && Intrinsics.areEqual(this.creative, adResponse.creative) && Intrinsics.areEqual(this.verification, adResponse.verification) && Intrinsics.areEqual(this.trackingEvents, adResponse.trackingEvents) && Intrinsics.areEqual(this.features, adResponse.features);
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
        return this.f10347id;
    }

    @NotNull
    public final TrackingEvents getTrackingEvents() {
        return this.trackingEvents;
    }

    @NotNull
    public final Verification getVerification() {
        return this.verification;
    }

    public int hashCode() {
        return (((((((((this.f10347id.hashCode() * 31) + this.ecpm.hashCode()) * 31) + this.creative.hashCode()) * 31) + this.verification.hashCode()) * 31) + this.trackingEvents.hashCode()) * 31) + this.features.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdResponse(id=" + this.f10347id + ", ecpm=" + this.ecpm + ", creative=" + this.creative + ", verification=" + this.verification + ", trackingEvents=" + this.trackingEvents + ", features=" + this.features + ')';
    }
}
