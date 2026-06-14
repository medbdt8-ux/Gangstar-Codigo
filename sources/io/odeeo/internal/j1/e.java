package io.odeeo.internal.j1;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    @SerializedName("gc")
    private final boolean generalConsent;

    @SerializedName("gcp")
    @NotNull
    private final String generalConsentPayload;

    @SerializedName("regulation_type")
    @NotNull
    private final String regulationType;

    public e(boolean z10, @NotNull String generalConsentPayload, @NotNull String regulationType) {
        Intrinsics.checkNotNullParameter(generalConsentPayload, "generalConsentPayload");
        Intrinsics.checkNotNullParameter(regulationType, "regulationType");
        this.generalConsent = z10;
        this.generalConsentPayload = generalConsentPayload;
        this.regulationType = regulationType;
    }

    public static /* synthetic */ e copy$default(e eVar, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = eVar.generalConsent;
        }
        if ((i10 & 2) != 0) {
            str = eVar.generalConsentPayload;
        }
        if ((i10 & 4) != 0) {
            str2 = eVar.regulationType;
        }
        return eVar.copy(z10, str, str2);
    }

    public final boolean component1() {
        return this.generalConsent;
    }

    @NotNull
    public final String component2() {
        return this.generalConsentPayload;
    }

    @NotNull
    public final String component3() {
        return this.regulationType;
    }

    @NotNull
    public final e copy(boolean z10, @NotNull String generalConsentPayload, @NotNull String regulationType) {
        Intrinsics.checkNotNullParameter(generalConsentPayload, "generalConsentPayload");
        Intrinsics.checkNotNullParameter(regulationType, "regulationType");
        return new e(z10, generalConsentPayload, regulationType);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.generalConsent == eVar.generalConsent && Intrinsics.areEqual(this.generalConsentPayload, eVar.generalConsentPayload) && Intrinsics.areEqual(this.regulationType, eVar.regulationType);
    }

    public final boolean getGeneralConsent() {
        return this.generalConsent;
    }

    @NotNull
    public final String getGeneralConsentPayload() {
        return this.generalConsentPayload;
    }

    @NotNull
    public final String getRegulationType() {
        return this.regulationType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z10 = this.generalConsent;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        return (((r02 * 31) + this.generalConsentPayload.hashCode()) * 31) + this.regulationType.hashCode();
    }

    @NotNull
    public String toString() {
        return "GeneralConsentData(generalConsent=" + this.generalConsent + ", generalConsentPayload=" + this.generalConsentPayload + ", regulationType=" + this.regulationType + ')';
    }
}
