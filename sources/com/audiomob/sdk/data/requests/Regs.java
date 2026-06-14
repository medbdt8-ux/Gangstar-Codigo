package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import com.tapjoy.TapjoyConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Regs {

    @SerializedName("coppa_applies")
    @Nullable
    private final Boolean coppaApplies;

    @SerializedName("gdpr_applies")
    @Nullable
    private final Boolean gdprApplies;

    @SerializedName("gpp")
    @Nullable
    private final String gpp;

    @SerializedName("gpp_sid")
    @Nullable
    private final String gppSid;

    /* JADX INFO: renamed from: tc, reason: collision with root package name */
    @SerializedName("tc")
    @Nullable
    private final String f10345tc;

    @SerializedName(TapjoyConstants.PREF_US_PRIVACY)
    @Nullable
    private final String usPrivacy;

    public Regs(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.gdprApplies = bool;
        this.coppaApplies = bool2;
        this.gpp = str;
        this.gppSid = str2;
        this.f10345tc = str3;
        this.usPrivacy = str4;
    }

    public static /* synthetic */ Regs copy$default(Regs regs, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = regs.gdprApplies;
        }
        if ((i10 & 2) != 0) {
            bool2 = regs.coppaApplies;
        }
        Boolean bool3 = bool2;
        if ((i10 & 4) != 0) {
            str = regs.gpp;
        }
        String str5 = str;
        if ((i10 & 8) != 0) {
            str2 = regs.gppSid;
        }
        String str6 = str2;
        if ((i10 & 16) != 0) {
            str3 = regs.f10345tc;
        }
        String str7 = str3;
        if ((i10 & 32) != 0) {
            str4 = regs.usPrivacy;
        }
        return regs.copy(bool, bool3, str5, str6, str7, str4);
    }

    @Nullable
    public final Boolean component1() {
        return this.gdprApplies;
    }

    @Nullable
    public final Boolean component2() {
        return this.coppaApplies;
    }

    @Nullable
    public final String component3() {
        return this.gpp;
    }

    @Nullable
    public final String component4() {
        return this.gppSid;
    }

    @Nullable
    public final String component5() {
        return this.f10345tc;
    }

    @Nullable
    public final String component6() {
        return this.usPrivacy;
    }

    @NotNull
    public final Regs copy(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return new Regs(bool, bool2, str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Regs)) {
            return false;
        }
        Regs regs = (Regs) obj;
        return Intrinsics.areEqual(this.gdprApplies, regs.gdprApplies) && Intrinsics.areEqual(this.coppaApplies, regs.coppaApplies) && Intrinsics.areEqual(this.gpp, regs.gpp) && Intrinsics.areEqual(this.gppSid, regs.gppSid) && Intrinsics.areEqual(this.f10345tc, regs.f10345tc) && Intrinsics.areEqual(this.usPrivacy, regs.usPrivacy);
    }

    @Nullable
    public final Boolean getCoppaApplies() {
        return this.coppaApplies;
    }

    @Nullable
    public final Boolean getGdprApplies() {
        return this.gdprApplies;
    }

    @Nullable
    public final String getGpp() {
        return this.gpp;
    }

    @Nullable
    public final String getGppSid() {
        return this.gppSid;
    }

    @Nullable
    public final String getTc() {
        return this.f10345tc;
    }

    @Nullable
    public final String getUsPrivacy() {
        return this.usPrivacy;
    }

    public int hashCode() {
        Boolean bool = this.gdprApplies;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.coppaApplies;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.gpp;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gppSid;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f10345tc;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.usPrivacy;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Regs(gdprApplies=" + this.gdprApplies + ", coppaApplies=" + this.coppaApplies + ", gpp=" + this.gpp + ", gppSid=" + this.gppSid + ", tc=" + this.f10345tc + ", usPrivacy=" + this.usPrivacy + ')';
    }
}
