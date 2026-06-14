package io.didomi.sdk.consent.model;

import androidx.annotation.Keep;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class ConsentToken {

    @NotNull
    private final Date created;

    @NotNull
    private final Map<String, InternalPurpose> disabledLegitimatePurposes;

    @NotNull
    private final Map<String, InternalVendor> disabledLegitimateVendors;

    @NotNull
    private final Map<String, InternalPurpose> disabledPurposes;

    @NotNull
    private final Map<String, InternalVendor> disabledVendors;

    @NotNull
    private final Map<String, InternalPurpose> enabledLegitimatePurposes;

    @NotNull
    private final Map<String, InternalVendor> enabledLegitimateVendors;

    @NotNull
    private final Map<String, InternalPurpose> enabledPurposes;

    @NotNull
    private final Map<String, InternalVendor> enabledVendors;

    @Nullable
    private UserAuthParams lastSignedDcsUserAuth;

    @Nullable
    private String lastSignedDcsUserId;

    @Nullable
    private Date lastSyncDate;

    @Nullable
    private String lastSyncedUserId;

    @Nullable
    private UserAuth lastUserAuth;
    private int tcfVersion;

    @NotNull
    private Date updated;

    public ConsentToken(@NotNull Date created, @NotNull Date updated, @Nullable Date date, @Nullable String str, @Nullable String str2, @Nullable UserAuthParams userAuthParams, @Nullable UserAuth userAuth, int i10, @NotNull Map<String, InternalPurpose> enabledPurposes, @NotNull Map<String, InternalPurpose> disabledPurposes, @NotNull Map<String, InternalPurpose> enabledLegitimatePurposes, @NotNull Map<String, InternalPurpose> disabledLegitimatePurposes, @NotNull Map<String, InternalVendor> enabledVendors, @NotNull Map<String, InternalVendor> disabledVendors, @NotNull Map<String, InternalVendor> enabledLegitimateVendors, @NotNull Map<String, InternalVendor> disabledLegitimateVendors) {
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(enabledPurposes, "enabledPurposes");
        Intrinsics.checkNotNullParameter(disabledPurposes, "disabledPurposes");
        Intrinsics.checkNotNullParameter(enabledLegitimatePurposes, "enabledLegitimatePurposes");
        Intrinsics.checkNotNullParameter(disabledLegitimatePurposes, "disabledLegitimatePurposes");
        Intrinsics.checkNotNullParameter(enabledVendors, "enabledVendors");
        Intrinsics.checkNotNullParameter(disabledVendors, "disabledVendors");
        Intrinsics.checkNotNullParameter(enabledLegitimateVendors, "enabledLegitimateVendors");
        Intrinsics.checkNotNullParameter(disabledLegitimateVendors, "disabledLegitimateVendors");
        this.created = created;
        this.updated = updated;
        this.lastSyncDate = date;
        this.lastSyncedUserId = str;
        this.lastSignedDcsUserId = str2;
        this.lastSignedDcsUserAuth = userAuthParams;
        this.lastUserAuth = userAuth;
        this.tcfVersion = i10;
        this.enabledPurposes = enabledPurposes;
        this.disabledPurposes = disabledPurposes;
        this.enabledLegitimatePurposes = enabledLegitimatePurposes;
        this.disabledLegitimatePurposes = disabledLegitimatePurposes;
        this.enabledVendors = enabledVendors;
        this.disabledVendors = disabledVendors;
        this.enabledLegitimateVendors = enabledLegitimateVendors;
        this.disabledLegitimateVendors = disabledLegitimateVendors;
    }

    public static /* synthetic */ void getLastSignedDcsUserId$annotations() {
    }

    public static /* synthetic */ void getLastSyncedUserId$annotations() {
    }

    @NotNull
    public final Date component1() {
        return this.created;
    }

    @NotNull
    public final Map<String, InternalPurpose> component10() {
        return this.disabledPurposes;
    }

    @NotNull
    public final Map<String, InternalPurpose> component11() {
        return this.enabledLegitimatePurposes;
    }

    @NotNull
    public final Map<String, InternalPurpose> component12() {
        return this.disabledLegitimatePurposes;
    }

    @NotNull
    public final Map<String, InternalVendor> component13() {
        return this.enabledVendors;
    }

    @NotNull
    public final Map<String, InternalVendor> component14() {
        return this.disabledVendors;
    }

    @NotNull
    public final Map<String, InternalVendor> component15() {
        return this.enabledLegitimateVendors;
    }

    @NotNull
    public final Map<String, InternalVendor> component16() {
        return this.disabledLegitimateVendors;
    }

    @NotNull
    public final Date component2() {
        return this.updated;
    }

    @Nullable
    public final Date component3() {
        return this.lastSyncDate;
    }

    @Nullable
    public final String component4() {
        return this.lastSyncedUserId;
    }

    @Nullable
    public final String component5() {
        return this.lastSignedDcsUserId;
    }

    @Nullable
    public final UserAuthParams component6() {
        return this.lastSignedDcsUserAuth;
    }

    @Nullable
    public final UserAuth component7() {
        return this.lastUserAuth;
    }

    public final int component8() {
        return this.tcfVersion;
    }

    @NotNull
    public final Map<String, InternalPurpose> component9() {
        return this.enabledPurposes;
    }

    @NotNull
    public final ConsentToken copy(@NotNull Date created, @NotNull Date updated, @Nullable Date date, @Nullable String str, @Nullable String str2, @Nullable UserAuthParams userAuthParams, @Nullable UserAuth userAuth, int i10, @NotNull Map<String, InternalPurpose> enabledPurposes, @NotNull Map<String, InternalPurpose> disabledPurposes, @NotNull Map<String, InternalPurpose> enabledLegitimatePurposes, @NotNull Map<String, InternalPurpose> disabledLegitimatePurposes, @NotNull Map<String, InternalVendor> enabledVendors, @NotNull Map<String, InternalVendor> disabledVendors, @NotNull Map<String, InternalVendor> enabledLegitimateVendors, @NotNull Map<String, InternalVendor> disabledLegitimateVendors) {
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(enabledPurposes, "enabledPurposes");
        Intrinsics.checkNotNullParameter(disabledPurposes, "disabledPurposes");
        Intrinsics.checkNotNullParameter(enabledLegitimatePurposes, "enabledLegitimatePurposes");
        Intrinsics.checkNotNullParameter(disabledLegitimatePurposes, "disabledLegitimatePurposes");
        Intrinsics.checkNotNullParameter(enabledVendors, "enabledVendors");
        Intrinsics.checkNotNullParameter(disabledVendors, "disabledVendors");
        Intrinsics.checkNotNullParameter(enabledLegitimateVendors, "enabledLegitimateVendors");
        Intrinsics.checkNotNullParameter(disabledLegitimateVendors, "disabledLegitimateVendors");
        return new ConsentToken(created, updated, date, str, str2, userAuthParams, userAuth, i10, enabledPurposes, disabledPurposes, enabledLegitimatePurposes, disabledLegitimatePurposes, enabledVendors, disabledVendors, enabledLegitimateVendors, disabledLegitimateVendors);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsentToken)) {
            return false;
        }
        ConsentToken consentToken = (ConsentToken) obj;
        return Intrinsics.areEqual(this.created, consentToken.created) && Intrinsics.areEqual(this.updated, consentToken.updated) && Intrinsics.areEqual(this.lastSyncDate, consentToken.lastSyncDate) && Intrinsics.areEqual(this.lastSyncedUserId, consentToken.lastSyncedUserId) && Intrinsics.areEqual(this.lastSignedDcsUserId, consentToken.lastSignedDcsUserId) && Intrinsics.areEqual(this.lastSignedDcsUserAuth, consentToken.lastSignedDcsUserAuth) && Intrinsics.areEqual(this.lastUserAuth, consentToken.lastUserAuth) && this.tcfVersion == consentToken.tcfVersion && Intrinsics.areEqual(this.enabledPurposes, consentToken.enabledPurposes) && Intrinsics.areEqual(this.disabledPurposes, consentToken.disabledPurposes) && Intrinsics.areEqual(this.enabledLegitimatePurposes, consentToken.enabledLegitimatePurposes) && Intrinsics.areEqual(this.disabledLegitimatePurposes, consentToken.disabledLegitimatePurposes) && Intrinsics.areEqual(this.enabledVendors, consentToken.enabledVendors) && Intrinsics.areEqual(this.disabledVendors, consentToken.disabledVendors) && Intrinsics.areEqual(this.enabledLegitimateVendors, consentToken.enabledLegitimateVendors) && Intrinsics.areEqual(this.disabledLegitimateVendors, consentToken.disabledLegitimateVendors);
    }

    @NotNull
    public final Date getCreated() {
        return this.created;
    }

    @NotNull
    public final Map<String, InternalPurpose> getDisabledLegitimatePurposes() {
        return this.disabledLegitimatePurposes;
    }

    @NotNull
    public final Map<String, InternalVendor> getDisabledLegitimateVendors() {
        return this.disabledLegitimateVendors;
    }

    @NotNull
    public final Map<String, InternalPurpose> getDisabledPurposes() {
        return this.disabledPurposes;
    }

    @NotNull
    public final Map<String, InternalVendor> getDisabledVendors() {
        return this.disabledVendors;
    }

    @NotNull
    public final Map<String, InternalPurpose> getEnabledLegitimatePurposes() {
        return this.enabledLegitimatePurposes;
    }

    @NotNull
    public final Map<String, InternalVendor> getEnabledLegitimateVendors() {
        return this.enabledLegitimateVendors;
    }

    @NotNull
    public final Map<String, InternalPurpose> getEnabledPurposes() {
        return this.enabledPurposes;
    }

    @NotNull
    public final Map<String, InternalVendor> getEnabledVendors() {
        return this.enabledVendors;
    }

    @Nullable
    public final UserAuthParams getLastSignedDcsUserAuth() {
        return this.lastSignedDcsUserAuth;
    }

    @Nullable
    public final String getLastSignedDcsUserId() {
        return this.lastSignedDcsUserId;
    }

    @Nullable
    public final Date getLastSyncDate() {
        return this.lastSyncDate;
    }

    @Nullable
    public final String getLastSyncedUserId() {
        return this.lastSyncedUserId;
    }

    @Nullable
    public final UserAuth getLastUserAuth() {
        return this.lastUserAuth;
    }

    public final int getTcfVersion() {
        return this.tcfVersion;
    }

    @NotNull
    public final Date getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        int iHashCode = ((this.created.hashCode() * 31) + this.updated.hashCode()) * 31;
        Date date = this.lastSyncDate;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        String str = this.lastSyncedUserId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastSignedDcsUserId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UserAuthParams userAuthParams = this.lastSignedDcsUserAuth;
        int iHashCode5 = (iHashCode4 + (userAuthParams == null ? 0 : userAuthParams.hashCode())) * 31;
        UserAuth userAuth = this.lastUserAuth;
        return ((((((((((((((((((iHashCode5 + (userAuth != null ? userAuth.hashCode() : 0)) * 31) + Integer.hashCode(this.tcfVersion)) * 31) + this.enabledPurposes.hashCode()) * 31) + this.disabledPurposes.hashCode()) * 31) + this.enabledLegitimatePurposes.hashCode()) * 31) + this.disabledLegitimatePurposes.hashCode()) * 31) + this.enabledVendors.hashCode()) * 31) + this.disabledVendors.hashCode()) * 31) + this.enabledLegitimateVendors.hashCode()) * 31) + this.disabledLegitimateVendors.hashCode();
    }

    public final void setLastSignedDcsUserAuth(@Nullable UserAuthParams userAuthParams) {
        this.lastSignedDcsUserAuth = userAuthParams;
    }

    public final void setLastSignedDcsUserId(@Nullable String str) {
        this.lastSignedDcsUserId = str;
    }

    public final void setLastSyncDate(@Nullable Date date) {
        this.lastSyncDate = date;
    }

    public final void setLastSyncedUserId(@Nullable String str) {
        this.lastSyncedUserId = str;
    }

    public final void setLastUserAuth(@Nullable UserAuth userAuth) {
        this.lastUserAuth = userAuth;
    }

    public final void setTcfVersion(int i10) {
        this.tcfVersion = i10;
    }

    public final void setUpdated(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.updated = date;
    }

    @NotNull
    public String toString() {
        return "ConsentToken(created=" + this.created + ", updated=" + this.updated + ", lastSyncDate=" + this.lastSyncDate + ", lastSyncedUserId=" + this.lastSyncedUserId + ", lastSignedDcsUserId=" + this.lastSignedDcsUserId + ", lastSignedDcsUserAuth=" + this.lastSignedDcsUserAuth + ", lastUserAuth=" + this.lastUserAuth + ", tcfVersion=" + this.tcfVersion + ", enabledPurposes=" + this.enabledPurposes + ", disabledPurposes=" + this.disabledPurposes + ", enabledLegitimatePurposes=" + this.enabledLegitimatePurposes + ", disabledLegitimatePurposes=" + this.disabledLegitimatePurposes + ", enabledVendors=" + this.enabledVendors + ", disabledVendors=" + this.disabledVendors + ", enabledLegitimateVendors=" + this.enabledLegitimateVendors + ", disabledLegitimateVendors=" + this.disabledLegitimateVendors + ")";
    }

    public /* synthetic */ ConsentToken(Date date, Date date2, Date date3, String str, String str2, UserAuthParams userAuthParams, UserAuth userAuth, int i10, Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, Map map8, int i11, l lVar) {
        this(date, date2, (i11 & 4) != 0 ? null : date3, (i11 & 8) != 0 ? null : str, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : userAuthParams, (i11 & 64) != 0 ? null : userAuth, (i11 & 128) != 0 ? 1 : i10, (i11 & 256) != 0 ? new LinkedHashMap() : map, (i11 & 512) != 0 ? new LinkedHashMap() : map2, (i11 & 1024) != 0 ? new LinkedHashMap() : map3, (i11 & 2048) != 0 ? new LinkedHashMap() : map4, (i11 & 4096) != 0 ? new LinkedHashMap() : map5, (i11 & 8192) != 0 ? new LinkedHashMap() : map6, (i11 & 16384) != 0 ? new LinkedHashMap() : map7, (i11 & 32768) != 0 ? new LinkedHashMap() : map8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConsentToken(@NotNull Date date) {
        this(date, date, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, 65532, null);
        Intrinsics.checkNotNullParameter(date, "date");
    }
}
