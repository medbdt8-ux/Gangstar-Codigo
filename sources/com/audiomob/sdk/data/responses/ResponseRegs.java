package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ResponseRegs {

    @SerializedName("coppa_applies")
    private final boolean coppaApplies;

    @SerializedName("gdpr_applies")
    private final boolean gdprApplies;

    public ResponseRegs(boolean z10, boolean z11) {
        this.gdprApplies = z10;
        this.coppaApplies = z11;
    }

    public static /* synthetic */ ResponseRegs copy$default(ResponseRegs responseRegs, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = responseRegs.gdprApplies;
        }
        if ((i10 & 2) != 0) {
            z11 = responseRegs.coppaApplies;
        }
        return responseRegs.copy(z10, z11);
    }

    public final boolean component1() {
        return this.gdprApplies;
    }

    public final boolean component2() {
        return this.coppaApplies;
    }

    @NotNull
    public final ResponseRegs copy(boolean z10, boolean z11) {
        return new ResponseRegs(z10, z11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResponseRegs)) {
            return false;
        }
        ResponseRegs responseRegs = (ResponseRegs) obj;
        return this.gdprApplies == responseRegs.gdprApplies && this.coppaApplies == responseRegs.coppaApplies;
    }

    public final boolean getCoppaApplies() {
        return this.coppaApplies;
    }

    public final boolean getGdprApplies() {
        return this.gdprApplies;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z10 = this.gdprApplies;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        boolean z11 = this.coppaApplies;
        return i10 + (z11 ? 1 : z11);
    }

    @NotNull
    public String toString() {
        return "ResponseRegs(gdprApplies=" + this.gdprApplies + ", coppaApplies=" + this.coppaApplies + ')';
    }
}
