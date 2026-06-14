package io.odeeo.internal.c2;

import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.gson.annotations.SerializedName;
import com.ironsource.N6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    @SerializedName("device_timestamp")
    @Nullable
    private Long deviceTimestamp;

    @SerializedName("device_volume")
    @Nullable
    private Float deviceVolume;

    @SerializedName("engine_name")
    @Nullable
    private String engineName;

    @SerializedName("event_id")
    @Nullable
    private String eventId;

    @SerializedName("headphones_status")
    @Nullable
    private Integer headphonesStatus;

    @SerializedName("odeeo_id")
    @Nullable
    private String odeeoId;

    @SerializedName("package_id")
    @Nullable
    private String packageId;

    @SerializedName(N6.H)
    @Nullable
    private String platform;

    @SerializedName("sdk_version")
    @Nullable
    private String sdkVersion;

    @SerializedName(SDKAnalyticsEvents.PARAMETER_SESSION_ID)
    @Nullable
    private String sessionID;

    @SerializedName("session_length")
    @Nullable
    private Integer sessionLength;

    public h() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    @Nullable
    public final String component1() {
        return this.eventId;
    }

    @Nullable
    public final Float component10() {
        return this.deviceVolume;
    }

    @Nullable
    public final Integer component11() {
        return this.headphonesStatus;
    }

    @Nullable
    public final String component2() {
        return this.sessionID;
    }

    @Nullable
    public final String component3() {
        return this.odeeoId;
    }

    @Nullable
    public final String component4() {
        return this.packageId;
    }

    @Nullable
    public final String component5() {
        return this.sdkVersion;
    }

    @Nullable
    public final String component6() {
        return this.engineName;
    }

    @Nullable
    public final String component7() {
        return this.platform;
    }

    @Nullable
    public final Long component8() {
        return this.deviceTimestamp;
    }

    @Nullable
    public final Integer component9() {
        return this.sessionLength;
    }

    @NotNull
    public final h copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Long l10, @Nullable Integer num, @Nullable Float f10, @Nullable Integer num2) {
        return new h(str, str2, str3, str4, str5, str6, str7, l10, num, f10, num2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.eventId, hVar.eventId) && Intrinsics.areEqual(this.sessionID, hVar.sessionID) && Intrinsics.areEqual(this.odeeoId, hVar.odeeoId) && Intrinsics.areEqual(this.packageId, hVar.packageId) && Intrinsics.areEqual(this.sdkVersion, hVar.sdkVersion) && Intrinsics.areEqual(this.engineName, hVar.engineName) && Intrinsics.areEqual(this.platform, hVar.platform) && Intrinsics.areEqual(this.deviceTimestamp, hVar.deviceTimestamp) && Intrinsics.areEqual(this.sessionLength, hVar.sessionLength) && Intrinsics.areEqual((Object) this.deviceVolume, (Object) hVar.deviceVolume) && Intrinsics.areEqual(this.headphonesStatus, hVar.headphonesStatus);
    }

    @Nullable
    public final Long getDeviceTimestamp() {
        return this.deviceTimestamp;
    }

    @Nullable
    public final Float getDeviceVolume() {
        return this.deviceVolume;
    }

    @Nullable
    public final String getEngineName() {
        return this.engineName;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    public final Integer getHeadphonesStatus() {
        return this.headphonesStatus;
    }

    @Nullable
    public final String getOdeeoId() {
        return this.odeeoId;
    }

    @Nullable
    public final String getPackageId() {
        return this.packageId;
    }

    @Nullable
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @Nullable
    public final String getSessionID() {
        return this.sessionID;
    }

    @Nullable
    public final Integer getSessionLength() {
        return this.sessionLength;
    }

    public int hashCode() {
        String str = this.eventId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sessionID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.odeeoId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.packageId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sdkVersion;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.engineName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.platform;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l10 = this.deviceTimestamp;
        int iHashCode8 = (iHashCode7 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num = this.sessionLength;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Float f10 = this.deviceVolume;
        int iHashCode10 = (iHashCode9 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Integer num2 = this.headphonesStatus;
        return iHashCode10 + (num2 != null ? num2.hashCode() : 0);
    }

    public final void setDeviceTimestamp(@Nullable Long l10) {
        this.deviceTimestamp = l10;
    }

    public final void setDeviceVolume(@Nullable Float f10) {
        this.deviceVolume = f10;
    }

    public final void setEngineName(@Nullable String str) {
        this.engineName = str;
    }

    public final void setEventId(@Nullable String str) {
        this.eventId = str;
    }

    public final void setHeadphonesStatus(@Nullable Integer num) {
        this.headphonesStatus = num;
    }

    public final void setOdeeoId(@Nullable String str) {
        this.odeeoId = str;
    }

    public final void setPackageId(@Nullable String str) {
        this.packageId = str;
    }

    public final void setPlatform(@Nullable String str) {
        this.platform = str;
    }

    public final void setSdkVersion(@Nullable String str) {
        this.sdkVersion = str;
    }

    public final void setSessionID(@Nullable String str) {
        this.sessionID = str;
    }

    public final void setSessionLength(@Nullable Integer num) {
        this.sessionLength = num;
    }

    @NotNull
    public String toString() {
        return "SessionEvent(eventId=" + ((Object) this.eventId) + ", sessionID=" + ((Object) this.sessionID) + ", odeeoId=" + ((Object) this.odeeoId) + ", packageId=" + ((Object) this.packageId) + ", sdkVersion=" + ((Object) this.sdkVersion) + ", engineName=" + ((Object) this.engineName) + ", platform=" + ((Object) this.platform) + ", deviceTimestamp=" + this.deviceTimestamp + ", sessionLength=" + this.sessionLength + ", deviceVolume=" + this.deviceVolume + ", headphonesStatus=" + this.headphonesStatus + ')';
    }

    public h(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Long l10, @Nullable Integer num, @Nullable Float f10, @Nullable Integer num2) {
        this.eventId = str;
        this.sessionID = str2;
        this.odeeoId = str3;
        this.packageId = str4;
        this.sdkVersion = str5;
        this.engineName = str6;
        this.platform = str7;
        this.deviceTimestamp = l10;
        this.sessionLength = num;
        this.deviceVolume = f10;
        this.headphonesStatus = num2;
    }

    public /* synthetic */ h(String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l10, Integer num, Float f10, Integer num2, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : l10, (i10 & 256) != 0 ? null : num, (i10 & 512) != 0 ? null : f10, (i10 & 1024) == 0 ? num2 : null);
    }
}
