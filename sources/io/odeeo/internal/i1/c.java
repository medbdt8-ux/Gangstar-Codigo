package io.odeeo.internal.i1;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.odeeo.sdk.AdUnit;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f72603c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f72604a;

    @SerializedName("action_button_delay")
    private int actionButtonDelaySec;

    @SerializedName("action_button_position")
    @NotNull
    private String actionButtonPosition;

    @SerializedName("action_button_type")
    @NotNull
    private String actionButtonType;

    @SerializedName("audibility_enforcement_volume")
    private int audibilityEnforcementVolume;

    @SerializedName("audio_only_background_color")
    @NotNull
    private String audioOnlyBackgroundColor;

    @SerializedName("audio_only_wave_color")
    @NotNull
    private String audioOnlyWaveColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public String f72605b;

    @SerializedName("enforce_audibility")
    private boolean enforceAudibility;

    @SerializedName("ad_frequency")
    private int placementAdFrequency;

    @SerializedName("progress_bar_color")
    @NotNull
    private String progressBarColor;

    @SerializedName(CampaignEx.JSON_KEY_REWARD_AMOUNT)
    private double rewardAmount;

    @SerializedName("reward_item")
    @NotNull
    private String rewardItem;

    @SerializedName("reward_type")
    @NotNull
    private String rewardType;

    @SerializedName("rewarded_pop_up_type")
    @Nullable
    private AdUnit.PopUpType rewardedPopUpType;

    @SerializedName("skip_coverage_logic")
    private boolean skipCoverageLogic;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(l lVar) {
            this();
        }
    }

    public c() {
        this(null, null, null, null, 0, null, null, null, 0.0d, null, 0, false, 0, false, 0L, null, 65535, null);
    }

    @NotNull
    public final String component1() {
        return this.audioOnlyBackgroundColor;
    }

    @Nullable
    public final AdUnit.PopUpType component10() {
        return this.rewardedPopUpType;
    }

    public final int component11() {
        return this.placementAdFrequency;
    }

    public final boolean component12() {
        return this.enforceAudibility;
    }

    public final int component13() {
        return this.audibilityEnforcementVolume;
    }

    public final boolean component14() {
        return this.skipCoverageLogic;
    }

    public final long component15() {
        return this.f72604a;
    }

    @NotNull
    public final String component16() {
        return this.f72605b;
    }

    @NotNull
    public final String component2() {
        return this.audioOnlyWaveColor;
    }

    @NotNull
    public final String component3() {
        return this.progressBarColor;
    }

    @NotNull
    public final String component4() {
        return this.actionButtonType;
    }

    public final int component5() {
        return this.actionButtonDelaySec;
    }

    @NotNull
    public final String component6() {
        return this.actionButtonPosition;
    }

    @NotNull
    public final String component7() {
        return this.rewardType;
    }

    @NotNull
    public final String component8() {
        return this.rewardItem;
    }

    public final double component9() {
        return this.rewardAmount;
    }

    @NotNull
    public final c copy(@NotNull String audioOnlyBackgroundColor, @NotNull String audioOnlyWaveColor, @NotNull String progressBarColor, @NotNull String actionButtonType, int i10, @NotNull String actionButtonPosition, @NotNull String rewardType, @NotNull String rewardItem, double d10, @Nullable AdUnit.PopUpType popUpType, int i11, boolean z10, int i12, boolean z11, long j10, @NotNull String transactionId) {
        Intrinsics.checkNotNullParameter(audioOnlyBackgroundColor, "audioOnlyBackgroundColor");
        Intrinsics.checkNotNullParameter(audioOnlyWaveColor, "audioOnlyWaveColor");
        Intrinsics.checkNotNullParameter(progressBarColor, "progressBarColor");
        Intrinsics.checkNotNullParameter(actionButtonType, "actionButtonType");
        Intrinsics.checkNotNullParameter(actionButtonPosition, "actionButtonPosition");
        Intrinsics.checkNotNullParameter(rewardType, "rewardType");
        Intrinsics.checkNotNullParameter(rewardItem, "rewardItem");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        return new c(audioOnlyBackgroundColor, audioOnlyWaveColor, progressBarColor, actionButtonType, i10, actionButtonPosition, rewardType, rewardItem, d10, popUpType, i11, z10, i12, z11, j10, transactionId);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.audioOnlyBackgroundColor, cVar.audioOnlyBackgroundColor) && Intrinsics.areEqual(this.audioOnlyWaveColor, cVar.audioOnlyWaveColor) && Intrinsics.areEqual(this.progressBarColor, cVar.progressBarColor) && Intrinsics.areEqual(this.actionButtonType, cVar.actionButtonType) && this.actionButtonDelaySec == cVar.actionButtonDelaySec && Intrinsics.areEqual(this.actionButtonPosition, cVar.actionButtonPosition) && Intrinsics.areEqual(this.rewardType, cVar.rewardType) && Intrinsics.areEqual(this.rewardItem, cVar.rewardItem) && Intrinsics.areEqual((Object) Double.valueOf(this.rewardAmount), (Object) Double.valueOf(cVar.rewardAmount)) && this.rewardedPopUpType == cVar.rewardedPopUpType && this.placementAdFrequency == cVar.placementAdFrequency && this.enforceAudibility == cVar.enforceAudibility && this.audibilityEnforcementVolume == cVar.audibilityEnforcementVolume && this.skipCoverageLogic == cVar.skipCoverageLogic && this.f72604a == cVar.f72604a && Intrinsics.areEqual(this.f72605b, cVar.f72605b);
    }

    public final int getActionButtonDelaySec() {
        return this.actionButtonDelaySec;
    }

    @NotNull
    public final String getActionButtonPosition() {
        return this.actionButtonPosition;
    }

    @Nullable
    public final AdUnit.ActionButtonPosition getActionButtonPosition$odeeoSdk_release() {
        for (AdUnit.ActionButtonPosition actionButtonPosition : AdUnit.ActionButtonPosition.values()) {
            String value = actionButtonPosition.getValue();
            Locale locale = Locale.ROOT;
            String lowerCase = value.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String lowerCase2 = getActionButtonPosition().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                return actionButtonPosition;
            }
        }
        return null;
    }

    @NotNull
    public final String getActionButtonType() {
        return this.actionButtonType;
    }

    @NotNull
    public final AdUnit.ActionButtonType getActionButtonType$odeeoSdk_release() {
        String lowerCase = this.actionButtonType.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return Intrinsics.areEqual(lowerCase, "close") ? AdUnit.ActionButtonType.Close : Intrinsics.areEqual(lowerCase, CampaignEx.JSON_NATIVE_VIDEO_MUTE) ? AdUnit.ActionButtonType.Mute : AdUnit.ActionButtonType.None;
    }

    public final long getActionDelayMs() {
        return ((long) this.actionButtonDelaySec) * 1000;
    }

    public final int getAudibilityEnforcementVolume() {
        return this.audibilityEnforcementVolume;
    }

    @NotNull
    public final String getAudioOnlyBackgroundColor() {
        return this.audioOnlyBackgroundColor;
    }

    @NotNull
    public final String getAudioOnlyWaveColor() {
        return this.audioOnlyWaveColor;
    }

    public final boolean getEnforceAudibility() {
        return this.enforceAudibility;
    }

    public final int getPlacementAdFrequency() {
        return this.placementAdFrequency;
    }

    public final long getPlacementAdFrequencyMillis() {
        return this.f72604a;
    }

    @NotNull
    public final String getProgressBarColor() {
        return this.progressBarColor;
    }

    public final double getRewardAmount() {
        return this.rewardAmount;
    }

    @NotNull
    public final String getRewardItem() {
        return this.rewardItem;
    }

    public final float getRewardItem$odeeoSdk_release() {
        if (this.rewardItem.length() <= 0 || !TextUtils.isDigitsOnly(this.rewardItem)) {
            return 0.0f;
        }
        return Float.parseFloat(this.rewardItem);
    }

    @NotNull
    public final String getRewardType() {
        return this.rewardType;
    }

    @NotNull
    public final AdUnit.RewardType getRewardType$odeeoSdk_release() {
        String lowerCase = this.rewardType.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return Intrinsics.areEqual(lowerCase, "endlevel") ? AdUnit.RewardType.EndLevel : Intrinsics.areEqual(lowerCase, "inlevel") ? AdUnit.RewardType.InLevel : AdUnit.RewardType.InLevel;
    }

    @Nullable
    public final AdUnit.PopUpType getRewardedPopUpType() {
        return this.rewardedPopUpType;
    }

    public final boolean getSkipCoverageLogic() {
        return this.skipCoverageLogic;
    }

    @NotNull
    public final String getTransactionId() {
        return this.f72605b;
    }

    public final boolean hasAudioOnlyWaveColor$odeeoSdk_release() {
        return this.audioOnlyWaveColor.length() > 0;
    }

    public final boolean hasDefaultBackgroundColor$odeeoSdk_release() {
        return this.audioOnlyBackgroundColor.length() > 0;
    }

    public final boolean hasProgressBarColor$odeeoSdk_release() {
        return this.progressBarColor.length() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22, types: [int] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((((((((((((((this.audioOnlyBackgroundColor.hashCode() * 31) + this.audioOnlyWaveColor.hashCode()) * 31) + this.progressBarColor.hashCode()) * 31) + this.actionButtonType.hashCode()) * 31) + Integer.hashCode(this.actionButtonDelaySec)) * 31) + this.actionButtonPosition.hashCode()) * 31) + this.rewardType.hashCode()) * 31) + this.rewardItem.hashCode()) * 31) + Double.hashCode(this.rewardAmount)) * 31;
        AdUnit.PopUpType popUpType = this.rewardedPopUpType;
        int iHashCode2 = (((iHashCode + (popUpType == null ? 0 : popUpType.hashCode())) * 31) + Integer.hashCode(this.placementAdFrequency)) * 31;
        boolean z10 = this.enforceAudibility;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        int iHashCode3 = (((iHashCode2 + r12) * 31) + Integer.hashCode(this.audibilityEnforcementVolume)) * 31;
        boolean z11 = this.skipCoverageLogic;
        return ((((iHashCode3 + (z11 ? 1 : z11)) * 31) + Long.hashCode(this.f72604a)) * 31) + this.f72605b.hashCode();
    }

    public final void setActionButtonDelaySec(int i10) {
        this.actionButtonDelaySec = i10;
    }

    public final void setActionButtonPosition(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionButtonPosition = str;
    }

    public final void setActionButtonType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionButtonType = str;
    }

    public final void setAudibilityEnforcementVolume(int i10) {
        this.audibilityEnforcementVolume = i10;
    }

    public final void setAudioOnlyBackgroundColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioOnlyBackgroundColor = str;
    }

    public final void setAudioOnlyWaveColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioOnlyWaveColor = str;
    }

    public final void setEnforceAudibility(boolean z10) {
        this.enforceAudibility = z10;
    }

    public final void setPlacementAdFrequency(int i10) {
        this.placementAdFrequency = i10;
    }

    public final void setPlacementAdFrequencyMillis(long j10) {
        this.f72604a = j10;
    }

    public final void setProgressBarColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progressBarColor = str;
    }

    public final void setRewardAmount(double d10) {
        this.rewardAmount = d10;
    }

    public final void setRewardItem(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardItem = str;
    }

    public final void setRewardType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardType = str;
    }

    public final void setRewardedPopUpType(@Nullable AdUnit.PopUpType popUpType) {
        this.rewardedPopUpType = popUpType;
    }

    public final void setSkipCoverageLogic(boolean z10) {
        this.skipCoverageLogic = z10;
    }

    public final void setTransactionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f72605b = str;
    }

    @NotNull
    public String toString() {
        return "PlacementConfig(audioOnlyBackgroundColor=" + this.audioOnlyBackgroundColor + ", audioOnlyWaveColor=" + this.audioOnlyWaveColor + ", progressBarColor=" + this.progressBarColor + ", actionButtonType=" + this.actionButtonType + ", actionButtonDelaySec=" + this.actionButtonDelaySec + ", actionButtonPosition=" + this.actionButtonPosition + ", rewardType=" + this.rewardType + ", rewardItem=" + this.rewardItem + ", rewardAmount=" + this.rewardAmount + ", rewardedPopUpType=" + this.rewardedPopUpType + ", placementAdFrequency=" + this.placementAdFrequency + ", enforceAudibility=" + this.enforceAudibility + ", audibilityEnforcementVolume=" + this.audibilityEnforcementVolume + ", skipCoverageLogic=" + this.skipCoverageLogic + ", placementAdFrequencyMillis=" + this.f72604a + ", transactionId=" + this.f72605b + ')';
    }

    public c(@NotNull String audioOnlyBackgroundColor, @NotNull String audioOnlyWaveColor, @NotNull String progressBarColor, @NotNull String actionButtonType, int i10, @NotNull String actionButtonPosition, @NotNull String rewardType, @NotNull String rewardItem, double d10, @Nullable AdUnit.PopUpType popUpType, int i11, boolean z10, int i12, boolean z11, long j10, @NotNull String transactionId) {
        Intrinsics.checkNotNullParameter(audioOnlyBackgroundColor, "audioOnlyBackgroundColor");
        Intrinsics.checkNotNullParameter(audioOnlyWaveColor, "audioOnlyWaveColor");
        Intrinsics.checkNotNullParameter(progressBarColor, "progressBarColor");
        Intrinsics.checkNotNullParameter(actionButtonType, "actionButtonType");
        Intrinsics.checkNotNullParameter(actionButtonPosition, "actionButtonPosition");
        Intrinsics.checkNotNullParameter(rewardType, "rewardType");
        Intrinsics.checkNotNullParameter(rewardItem, "rewardItem");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        this.audioOnlyBackgroundColor = audioOnlyBackgroundColor;
        this.audioOnlyWaveColor = audioOnlyWaveColor;
        this.progressBarColor = progressBarColor;
        this.actionButtonType = actionButtonType;
        this.actionButtonDelaySec = i10;
        this.actionButtonPosition = actionButtonPosition;
        this.rewardType = rewardType;
        this.rewardItem = rewardItem;
        this.rewardAmount = d10;
        this.rewardedPopUpType = popUpType;
        this.placementAdFrequency = i11;
        this.enforceAudibility = z10;
        this.audibilityEnforcementVolume = i12;
        this.skipCoverageLogic = z11;
        this.f72604a = j10;
        this.f72605b = transactionId;
    }

    public /* synthetic */ c(String str, String str2, String str3, String str4, int i10, String str5, String str6, String str7, double d10, AdUnit.PopUpType popUpType, int i11, boolean z10, int i12, boolean z11, long j10, String str8, int i13, l lVar) {
        this((i13 & 1) != 0 ? "#9E10FD" : str, (i13 & 2) != 0 ? "#FFFFFF" : str2, (i13 & 4) == 0 ? str3 : "#FFFFFF", (i13 & 8) != 0 ? "Mute" : str4, (i13 & 16) != 0 ? 10 : i10, (i13 & 32) != 0 ? "Top_Right" : str5, (i13 & 64) != 0 ? "inlevel" : str6, (i13 & 128) != 0 ? "None" : str7, (i13 & 256) != 0 ? 0.0d : d10, (i13 & 512) != 0 ? null : popUpType, (i13 & 1024) != 0 ? 0 : i11, (i13 & 2048) != 0 ? false : z10, (i13 & 4096) != 0 ? 10 : i12, (i13 & 8192) != 0 ? false : z11, (i13 & 16384) != 0 ? 0L : j10, (i13 & 32768) != 0 ? "" : str8);
    }
}
