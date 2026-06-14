package io.odeeo.internal.z1;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@JsonAdapter(e.class)
public final class d {

    @SerializedName("ad_verifications")
    @NotNull
    private final List<a> adVerifications;

    @SerializedName("adm")
    @NotNull
    private final String adm;

    @SerializedName("click_through")
    @NotNull
    private final String clickThrough;

    @SerializedName("click_tracking")
    @NotNull
    private final List<c> clickTracking;

    @SerializedName("companion_html_resource")
    @NotNull
    private final String companionHtmlResource;

    @SerializedName("companion_static_resource")
    @NotNull
    private final String companionStaticResource;

    @SerializedName("cpm")
    private final double cpm;

    @SerializedName("impression_tracking")
    @NotNull
    private final List<c> impressionTracking;

    @SerializedName("media_file")
    @NotNull
    private final String mediaFile;

    @SerializedName("media_file_speed")
    private final float mediaFileSpeed;

    @SerializedName("payload")
    @NotNull
    private final String payload;

    @SerializedName("reward_granted_callback_url")
    @Nullable
    private final String rewardGrantedCallbackUrl;

    @SerializedName("reward_rejected_callback_url")
    @Nullable
    private final String rewardRejectedCallbackUrl;

    @SerializedName("tracking_events")
    @NotNull
    private final List<c> trackingEvents;

    public d() {
        this(null, 0.0d, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 16383, null);
    }

    @NotNull
    public final String component1() {
        return this.payload;
    }

    @NotNull
    public final List<a> component10() {
        return this.adVerifications;
    }

    @NotNull
    public final String component11() {
        return this.clickThrough;
    }

    @Nullable
    public final String component12() {
        return this.rewardGrantedCallbackUrl;
    }

    @Nullable
    public final String component13() {
        return this.rewardRejectedCallbackUrl;
    }

    public final float component14() {
        return this.mediaFileSpeed;
    }

    public final double component2() {
        return this.cpm;
    }

    @NotNull
    public final String component3() {
        return this.adm;
    }

    @NotNull
    public final String component4() {
        return this.mediaFile;
    }

    @NotNull
    public final String component5() {
        return this.companionHtmlResource;
    }

    @NotNull
    public final String component6() {
        return this.companionStaticResource;
    }

    @NotNull
    public final List<c> component7() {
        return this.impressionTracking;
    }

    @NotNull
    public final List<c> component8() {
        return this.clickTracking;
    }

    @NotNull
    public final List<c> component9() {
        return this.trackingEvents;
    }

    @NotNull
    public final d copy(@NotNull String payload, double d10, @NotNull String adm, @NotNull String mediaFile, @NotNull String companionHtmlResource, @NotNull String companionStaticResource, @NotNull List<c> impressionTracking, @NotNull List<c> clickTracking, @NotNull List<c> trackingEvents, @NotNull List<a> adVerifications, @NotNull String clickThrough, @Nullable String str, @Nullable String str2, float f10) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Intrinsics.checkNotNullParameter(companionHtmlResource, "companionHtmlResource");
        Intrinsics.checkNotNullParameter(companionStaticResource, "companionStaticResource");
        Intrinsics.checkNotNullParameter(impressionTracking, "impressionTracking");
        Intrinsics.checkNotNullParameter(clickTracking, "clickTracking");
        Intrinsics.checkNotNullParameter(trackingEvents, "trackingEvents");
        Intrinsics.checkNotNullParameter(adVerifications, "adVerifications");
        Intrinsics.checkNotNullParameter(clickThrough, "clickThrough");
        return new d(payload, d10, adm, mediaFile, companionHtmlResource, companionStaticResource, impressionTracking, clickTracking, trackingEvents, adVerifications, clickThrough, str, str2, f10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.payload, dVar.payload) && Intrinsics.areEqual((Object) Double.valueOf(this.cpm), (Object) Double.valueOf(dVar.cpm)) && Intrinsics.areEqual(this.adm, dVar.adm) && Intrinsics.areEqual(this.mediaFile, dVar.mediaFile) && Intrinsics.areEqual(this.companionHtmlResource, dVar.companionHtmlResource) && Intrinsics.areEqual(this.companionStaticResource, dVar.companionStaticResource) && Intrinsics.areEqual(this.impressionTracking, dVar.impressionTracking) && Intrinsics.areEqual(this.clickTracking, dVar.clickTracking) && Intrinsics.areEqual(this.trackingEvents, dVar.trackingEvents) && Intrinsics.areEqual(this.adVerifications, dVar.adVerifications) && Intrinsics.areEqual(this.clickThrough, dVar.clickThrough) && Intrinsics.areEqual(this.rewardGrantedCallbackUrl, dVar.rewardGrantedCallbackUrl) && Intrinsics.areEqual(this.rewardRejectedCallbackUrl, dVar.rewardRejectedCallbackUrl) && Intrinsics.areEqual((Object) Float.valueOf(this.mediaFileSpeed), (Object) Float.valueOf(dVar.mediaFileSpeed));
    }

    @NotNull
    public final List<a> getAdVerifications() {
        return this.adVerifications;
    }

    @NotNull
    public final String getAdm() {
        return this.adm;
    }

    @NotNull
    public final String getClickThrough() {
        return this.clickThrough;
    }

    @NotNull
    public final List<c> getClickTracking() {
        return this.clickTracking;
    }

    @NotNull
    public final String getCompanionHtmlResource() {
        return this.companionHtmlResource;
    }

    @NotNull
    public final String getCompanionStaticResource() {
        return this.companionStaticResource;
    }

    public final double getCpm() {
        return this.cpm;
    }

    @NotNull
    public final List<c> getImpressionTracking() {
        return this.impressionTracking;
    }

    @NotNull
    public final String getMediaFile() {
        return this.mediaFile;
    }

    public final float getMediaFileSpeed() {
        return this.mediaFileSpeed;
    }

    @NotNull
    public final String getPayload() {
        return this.payload;
    }

    @Nullable
    public final String getRewardGrantedCallbackUrl() {
        return this.rewardGrantedCallbackUrl;
    }

    @Nullable
    public final String getRewardRejectedCallbackUrl() {
        return this.rewardRejectedCallbackUrl;
    }

    @NotNull
    public final List<c> getTrackingEvents() {
        return this.trackingEvents;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.payload.hashCode() * 31) + Double.hashCode(this.cpm)) * 31) + this.adm.hashCode()) * 31) + this.mediaFile.hashCode()) * 31) + this.companionHtmlResource.hashCode()) * 31) + this.companionStaticResource.hashCode()) * 31) + this.impressionTracking.hashCode()) * 31) + this.clickTracking.hashCode()) * 31) + this.trackingEvents.hashCode()) * 31) + this.adVerifications.hashCode()) * 31) + this.clickThrough.hashCode()) * 31;
        String str = this.rewardGrantedCallbackUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rewardRejectedCallbackUrl;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Float.hashCode(this.mediaFileSpeed);
    }

    @NotNull
    public String toString() {
        return "VastJson(payload=" + this.payload + ", cpm=" + this.cpm + ", adm=" + this.adm + ", mediaFile=" + this.mediaFile + ", companionHtmlResource=" + this.companionHtmlResource + ", companionStaticResource=" + this.companionStaticResource + ", impressionTracking=" + this.impressionTracking + ", clickTracking=" + this.clickTracking + ", trackingEvents=" + this.trackingEvents + ", adVerifications=" + this.adVerifications + ", clickThrough=" + this.clickThrough + ", rewardGrantedCallbackUrl=" + ((Object) this.rewardGrantedCallbackUrl) + ", rewardRejectedCallbackUrl=" + ((Object) this.rewardRejectedCallbackUrl) + ", mediaFileSpeed=" + this.mediaFileSpeed + ')';
    }

    public d(@NotNull String payload, double d10, @NotNull String adm, @NotNull String mediaFile, @NotNull String companionHtmlResource, @NotNull String companionStaticResource, @NotNull List<c> impressionTracking, @NotNull List<c> clickTracking, @NotNull List<c> trackingEvents, @NotNull List<a> adVerifications, @NotNull String clickThrough, @Nullable String str, @Nullable String str2, float f10) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Intrinsics.checkNotNullParameter(companionHtmlResource, "companionHtmlResource");
        Intrinsics.checkNotNullParameter(companionStaticResource, "companionStaticResource");
        Intrinsics.checkNotNullParameter(impressionTracking, "impressionTracking");
        Intrinsics.checkNotNullParameter(clickTracking, "clickTracking");
        Intrinsics.checkNotNullParameter(trackingEvents, "trackingEvents");
        Intrinsics.checkNotNullParameter(adVerifications, "adVerifications");
        Intrinsics.checkNotNullParameter(clickThrough, "clickThrough");
        this.payload = payload;
        this.cpm = d10;
        this.adm = adm;
        this.mediaFile = mediaFile;
        this.companionHtmlResource = companionHtmlResource;
        this.companionStaticResource = companionStaticResource;
        this.impressionTracking = impressionTracking;
        this.clickTracking = clickTracking;
        this.trackingEvents = trackingEvents;
        this.adVerifications = adVerifications;
        this.clickThrough = clickThrough;
        this.rewardGrantedCallbackUrl = str;
        this.rewardRejectedCallbackUrl = str2;
        this.mediaFileSpeed = f10;
    }

    public /* synthetic */ d(String str, double d10, String str2, String str3, String str4, String str5, List list, List list2, List list3, List list4, String str6, String str7, String str8, float f10, int i10, l lVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0.0d : d10, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? "" : str5, (i10 & 64) != 0 ? new ArrayList() : list, (i10 & 128) != 0 ? new ArrayList() : list2, (i10 & 256) != 0 ? new ArrayList() : list3, (i10 & 512) != 0 ? new ArrayList() : list4, (i10 & 1024) == 0 ? str6 : "", (i10 & 2048) != 0 ? null : str7, (i10 & 4096) == 0 ? str8 : null, (i10 & 8192) != 0 ? 1.0f : f10);
    }
}
