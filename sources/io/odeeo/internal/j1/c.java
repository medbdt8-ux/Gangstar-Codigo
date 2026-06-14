package io.odeeo.internal.j1;

import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.gson.annotations.SerializedName;
import com.tapjoy.TapjoyConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    @SerializedName("adid_permission")
    @Nullable
    private final Boolean adidPermission;

    @SerializedName(com.ironsource.mediationsdk.metadata.a.f38139a)
    @Nullable
    private final Boolean doNotSell;

    @SerializedName("engine_name")
    @NotNull
    private final String engineName;

    @SerializedName("forced_regulation_type")
    @Nullable
    private final String forcedRegulationType;

    @SerializedName(com.ironsource.mediationsdk.metadata.a.f38140b)
    private final boolean isChildDirected;

    @SerializedName("limited_ad_tracking")
    private final boolean limitedAdTracking;

    @SerializedName("odeeo_id")
    @NotNull
    private final String odeeoId;

    @SerializedName("sdk_version")
    @NotNull
    private final String sdkVersion;

    @SerializedName(SDKAnalyticsEvents.PARAMETER_SESSION_ID)
    @NotNull
    private final String sessionId;

    @SerializedName("tcf_cmp_sdk_id")
    @Nullable
    private final String tcfCmpSdkId;

    @SerializedName("tcf_cmp_sdk_version")
    @Nullable
    private final String tcfCmpSdkVersion;

    @SerializedName("tcf_gdpr_applies")
    @Nullable
    private final Boolean tcfGdprApplies;

    @SerializedName("tcf_tcstring")
    @Nullable
    private final String tcfTcstring;

    @SerializedName(TapjoyConstants.PREF_US_PRIVACY)
    @Nullable
    private final String usPrivacy;

    @SerializedName("us_privacy_source")
    @Nullable
    private final String usPrivacySource;

    public c(@NotNull String odeeoId, @NotNull String sdkVersion, @NotNull String engineName, @NotNull String sessionId, @Nullable String str, boolean z10, boolean z11, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        Intrinsics.checkNotNullParameter(odeeoId, "odeeoId");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.odeeoId = odeeoId;
        this.sdkVersion = sdkVersion;
        this.engineName = engineName;
        this.sessionId = sessionId;
        this.forcedRegulationType = str;
        this.limitedAdTracking = z10;
        this.isChildDirected = z11;
        this.tcfCmpSdkId = str2;
        this.tcfCmpSdkVersion = str3;
        this.tcfGdprApplies = bool;
        this.tcfTcstring = str4;
        this.usPrivacy = str5;
        this.usPrivacySource = str6;
        this.doNotSell = bool2;
        this.adidPermission = bool3;
    }

    @NotNull
    public final String component1() {
        return this.odeeoId;
    }

    @Nullable
    public final Boolean component10() {
        return this.tcfGdprApplies;
    }

    @Nullable
    public final String component11() {
        return this.tcfTcstring;
    }

    @Nullable
    public final String component12() {
        return this.usPrivacy;
    }

    @Nullable
    public final String component13() {
        return this.usPrivacySource;
    }

    @Nullable
    public final Boolean component14() {
        return this.doNotSell;
    }

    @Nullable
    public final Boolean component15() {
        return this.adidPermission;
    }

    @NotNull
    public final String component2() {
        return this.sdkVersion;
    }

    @NotNull
    public final String component3() {
        return this.engineName;
    }

    @NotNull
    public final String component4() {
        return this.sessionId;
    }

    @Nullable
    public final String component5() {
        return this.forcedRegulationType;
    }

    public final boolean component6() {
        return this.limitedAdTracking;
    }

    public final boolean component7() {
        return this.isChildDirected;
    }

    @Nullable
    public final String component8() {
        return this.tcfCmpSdkId;
    }

    @Nullable
    public final String component9() {
        return this.tcfCmpSdkVersion;
    }

    @NotNull
    public final c copy(@NotNull String odeeoId, @NotNull String sdkVersion, @NotNull String engineName, @NotNull String sessionId, @Nullable String str, boolean z10, boolean z11, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        Intrinsics.checkNotNullParameter(odeeoId, "odeeoId");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new c(odeeoId, sdkVersion, engineName, sessionId, str, z10, z11, str2, str3, bool, str4, str5, str6, bool2, bool3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.odeeoId, cVar.odeeoId) && Intrinsics.areEqual(this.sdkVersion, cVar.sdkVersion) && Intrinsics.areEqual(this.engineName, cVar.engineName) && Intrinsics.areEqual(this.sessionId, cVar.sessionId) && Intrinsics.areEqual(this.forcedRegulationType, cVar.forcedRegulationType) && this.limitedAdTracking == cVar.limitedAdTracking && this.isChildDirected == cVar.isChildDirected && Intrinsics.areEqual(this.tcfCmpSdkId, cVar.tcfCmpSdkId) && Intrinsics.areEqual(this.tcfCmpSdkVersion, cVar.tcfCmpSdkVersion) && Intrinsics.areEqual(this.tcfGdprApplies, cVar.tcfGdprApplies) && Intrinsics.areEqual(this.tcfTcstring, cVar.tcfTcstring) && Intrinsics.areEqual(this.usPrivacy, cVar.usPrivacy) && Intrinsics.areEqual(this.usPrivacySource, cVar.usPrivacySource) && Intrinsics.areEqual(this.doNotSell, cVar.doNotSell) && Intrinsics.areEqual(this.adidPermission, cVar.adidPermission);
    }

    @Nullable
    public final Boolean getAdidPermission() {
        return this.adidPermission;
    }

    @Nullable
    public final Boolean getDoNotSell() {
        return this.doNotSell;
    }

    @NotNull
    public final String getEngineName() {
        return this.engineName;
    }

    @Nullable
    public final String getForcedRegulationType() {
        return this.forcedRegulationType;
    }

    public final boolean getLimitedAdTracking() {
        return this.limitedAdTracking;
    }

    @NotNull
    public final String getOdeeoId() {
        return this.odeeoId;
    }

    @NotNull
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    public final String getTcfCmpSdkId() {
        return this.tcfCmpSdkId;
    }

    @Nullable
    public final String getTcfCmpSdkVersion() {
        return this.tcfCmpSdkVersion;
    }

    @Nullable
    public final Boolean getTcfGdprApplies() {
        return this.tcfGdprApplies;
    }

    @Nullable
    public final String getTcfTcstring() {
        return this.tcfTcstring;
    }

    @Nullable
    public final String getUsPrivacy() {
        return this.usPrivacy;
    }

    @Nullable
    public final String getUsPrivacySource() {
        return this.usPrivacySource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iHashCode = ((((((this.odeeoId.hashCode() * 31) + this.sdkVersion.hashCode()) * 31) + this.engineName.hashCode()) * 31) + this.sessionId.hashCode()) * 31;
        String str = this.forcedRegulationType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z10 = this.limitedAdTracking;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        int i10 = (iHashCode2 + r12) * 31;
        boolean z11 = this.isChildDirected;
        int i11 = (i10 + (z11 ? 1 : z11)) * 31;
        String str2 = this.tcfCmpSdkId;
        int iHashCode3 = (i11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tcfCmpSdkVersion;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.tcfGdprApplies;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.tcfTcstring;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.usPrivacy;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.usPrivacySource;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool2 = this.doNotSell;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.adidPermission;
        return iHashCode9 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final boolean isChildDirected() {
        return this.isChildDirected;
    }

    @NotNull
    public String toString() {
        return "ConsentRequest(odeeoId=" + this.odeeoId + ", sdkVersion=" + this.sdkVersion + ", engineName=" + this.engineName + ", sessionId=" + this.sessionId + ", forcedRegulationType=" + ((Object) this.forcedRegulationType) + ", limitedAdTracking=" + this.limitedAdTracking + ", isChildDirected=" + this.isChildDirected + ", tcfCmpSdkId=" + ((Object) this.tcfCmpSdkId) + ", tcfCmpSdkVersion=" + ((Object) this.tcfCmpSdkVersion) + ", tcfGdprApplies=" + this.tcfGdprApplies + ", tcfTcstring=" + ((Object) this.tcfTcstring) + ", usPrivacy=" + ((Object) this.usPrivacy) + ", usPrivacySource=" + ((Object) this.usPrivacySource) + ", doNotSell=" + this.doNotSell + ", adidPermission=" + this.adidPermission + ')';
    }
}
