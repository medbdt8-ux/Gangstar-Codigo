package io.odeeo.internal.c2;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    @SerializedName("action_button_position")
    @Nullable
    private String actionButtonPosition;

    @SerializedName("ad_unit_size")
    @Nullable
    private String adUnitSize;

    @SerializedName("audibility_enforced")
    @Nullable
    private Boolean audibilityEnforced;

    @SerializedName("reward_callback_url")
    @Nullable
    private String callbackUrl;

    @SerializedName("device_timestamp")
    private long deviceTimestamp;

    @SerializedName("device_volume")
    @Nullable
    private Float deviceVolume;

    @SerializedName("event_code")
    @Nullable
    private Integer eventCode;

    @SerializedName("event_id")
    @Nullable
    private String eventId;

    @SerializedName("headphones_status")
    @Nullable
    private Integer headphonesStatus;

    @SerializedName("payload")
    @Nullable
    private String payload;

    @SerializedName(CampaignEx.JSON_KEY_REWARD_AMOUNT)
    @Nullable
    private Float rewardAmount;

    @SerializedName("reward_type")
    @Nullable
    private String rewardType;

    @SerializedName("time_to_reward")
    @Nullable
    private Integer timeToReward;

    public c() {
        this(null, null, null, null, null, null, null, null, null, 0L, null, null, null, 8191, null);
    }

    @Nullable
    public final String component1() {
        return this.eventId;
    }

    public final long component10() {
        return this.deviceTimestamp;
    }

    @Nullable
    public final Boolean component11() {
        return this.audibilityEnforced;
    }

    @Nullable
    public final Integer component12() {
        return this.headphonesStatus;
    }

    @Nullable
    public final String component13() {
        return this.actionButtonPosition;
    }

    @Nullable
    public final String component2() {
        return this.payload;
    }

    @Nullable
    public final Integer component3() {
        return this.eventCode;
    }

    @Nullable
    public final String component4() {
        return this.rewardType;
    }

    @Nullable
    public final Float component5() {
        return this.rewardAmount;
    }

    @Nullable
    public final String component6() {
        return this.callbackUrl;
    }

    @Nullable
    public final Float component7() {
        return this.deviceVolume;
    }

    @Nullable
    public final Integer component8() {
        return this.timeToReward;
    }

    @Nullable
    public final String component9() {
        return this.adUnitSize;
    }

    @NotNull
    public final c copy(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable Float f10, @Nullable String str4, @Nullable Float f11, @Nullable Integer num2, @Nullable String str5, long j10, @Nullable Boolean bool, @Nullable Integer num3, @Nullable String str6) {
        return new c(str, str2, num, str3, f10, str4, f11, num2, str5, j10, bool, num3, str6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.eventId, cVar.eventId) && Intrinsics.areEqual(this.payload, cVar.payload) && Intrinsics.areEqual(this.eventCode, cVar.eventCode) && Intrinsics.areEqual(this.rewardType, cVar.rewardType) && Intrinsics.areEqual((Object) this.rewardAmount, (Object) cVar.rewardAmount) && Intrinsics.areEqual(this.callbackUrl, cVar.callbackUrl) && Intrinsics.areEqual((Object) this.deviceVolume, (Object) cVar.deviceVolume) && Intrinsics.areEqual(this.timeToReward, cVar.timeToReward) && Intrinsics.areEqual(this.adUnitSize, cVar.adUnitSize) && this.deviceTimestamp == cVar.deviceTimestamp && Intrinsics.areEqual(this.audibilityEnforced, cVar.audibilityEnforced) && Intrinsics.areEqual(this.headphonesStatus, cVar.headphonesStatus) && Intrinsics.areEqual(this.actionButtonPosition, cVar.actionButtonPosition);
    }

    @Nullable
    public final String getActionButtonPosition() {
        return this.actionButtonPosition;
    }

    @Nullable
    public final String getAdUnitSize() {
        return this.adUnitSize;
    }

    @Nullable
    public final Boolean getAudibilityEnforced() {
        return this.audibilityEnforced;
    }

    @Nullable
    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    public final long getDeviceTimestamp() {
        return this.deviceTimestamp;
    }

    @Nullable
    public final Float getDeviceVolume() {
        return this.deviceVolume;
    }

    @Nullable
    public final Integer getEventCode() {
        return this.eventCode;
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
    public final String getPayload() {
        return this.payload;
    }

    @Nullable
    public final Float getRewardAmount() {
        return this.rewardAmount;
    }

    @Nullable
    public final String getRewardType() {
        return this.rewardType;
    }

    @Nullable
    public final Integer getTimeToReward() {
        return this.timeToReward;
    }

    public int hashCode() {
        String str = this.eventId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.payload;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.eventCode;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.rewardType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f10 = this.rewardAmount;
        int iHashCode5 = (iHashCode4 + (f10 == null ? 0 : f10.hashCode())) * 31;
        String str4 = this.callbackUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f11 = this.deviceVolume;
        int iHashCode7 = (iHashCode6 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Integer num2 = this.timeToReward;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.adUnitSize;
        int iHashCode9 = (((iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31) + Long.hashCode(this.deviceTimestamp)) * 31;
        Boolean bool = this.audibilityEnforced;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num3 = this.headphonesStatus;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.actionButtonPosition;
        return iHashCode11 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setActionButtonPosition(@Nullable String str) {
        this.actionButtonPosition = str;
    }

    public final void setAdUnitSize(@Nullable String str) {
        this.adUnitSize = str;
    }

    public final void setAudibilityEnforced(@Nullable Boolean bool) {
        this.audibilityEnforced = bool;
    }

    public final void setCallbackUrl(@Nullable String str) {
        this.callbackUrl = str;
    }

    public final void setDeviceTimestamp(long j10) {
        this.deviceTimestamp = j10;
    }

    public final void setDeviceVolume(@Nullable Float f10) {
        this.deviceVolume = f10;
    }

    public final void setEventCode(@Nullable Integer num) {
        this.eventCode = num;
    }

    public final void setEventId(@Nullable String str) {
        this.eventId = str;
    }

    public final void setHeadphonesStatus(@Nullable Integer num) {
        this.headphonesStatus = num;
    }

    public final void setPayload(@Nullable String str) {
        this.payload = str;
    }

    public final void setRewardAmount(@Nullable Float f10) {
        this.rewardAmount = f10;
    }

    public final void setRewardType(@Nullable String str) {
        this.rewardType = str;
    }

    public final void setTimeToReward(@Nullable Integer num) {
        this.timeToReward = num;
    }

    @NotNull
    public String toString() {
        return "CustomEventRequestParameters(eventId=" + ((Object) this.eventId) + ", payload=" + ((Object) this.payload) + ", eventCode=" + this.eventCode + ", rewardType=" + ((Object) this.rewardType) + ", rewardAmount=" + this.rewardAmount + ", callbackUrl=" + ((Object) this.callbackUrl) + ", deviceVolume=" + this.deviceVolume + ", timeToReward=" + this.timeToReward + ", adUnitSize=" + ((Object) this.adUnitSize) + ", deviceTimestamp=" + this.deviceTimestamp + ", audibilityEnforced=" + this.audibilityEnforced + ", headphonesStatus=" + this.headphonesStatus + ", actionButtonPosition=" + ((Object) this.actionButtonPosition) + ')';
    }

    public c(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable Float f10, @Nullable String str4, @Nullable Float f11, @Nullable Integer num2, @Nullable String str5, long j10, @Nullable Boolean bool, @Nullable Integer num3, @Nullable String str6) {
        this.eventId = str;
        this.payload = str2;
        this.eventCode = num;
        this.rewardType = str3;
        this.rewardAmount = f10;
        this.callbackUrl = str4;
        this.deviceVolume = f11;
        this.timeToReward = num2;
        this.adUnitSize = str5;
        this.deviceTimestamp = j10;
        this.audibilityEnforced = bool;
        this.headphonesStatus = num3;
        this.actionButtonPosition = str6;
    }

    public /* synthetic */ c(String str, String str2, Integer num, String str3, Float f10, String str4, Float f11, Integer num2, String str5, long j10, Boolean bool, Integer num3, String str6, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : f10, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : f11, (i10 & 128) != 0 ? null : num2, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? io.odeeo.internal.k2.e.f72877a.getDeviceTime() : j10, (i10 & 1024) != 0 ? null : bool, (i10 & 2048) != 0 ? null : num3, (i10 & 4096) == 0 ? str6 : null);
    }
}
