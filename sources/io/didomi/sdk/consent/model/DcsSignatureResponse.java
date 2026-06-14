package io.didomi.sdk.consent.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DcsSignatureResponse {

    @SerializedName(InAppPurchaseMetaData.KEY_SIGNATURE)
    @Nullable
    private final String signature;

    @SerializedName("dcs")
    @Nullable
    private final String string;

    @SerializedName("dcs_user")
    @Nullable
    private final String user;

    public DcsSignatureResponse(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.string = str;
        this.user = str2;
        this.signature = str3;
    }

    public static /* synthetic */ DcsSignatureResponse copy$default(DcsSignatureResponse dcsSignatureResponse, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dcsSignatureResponse.string;
        }
        if ((i10 & 2) != 0) {
            str2 = dcsSignatureResponse.user;
        }
        if ((i10 & 4) != 0) {
            str3 = dcsSignatureResponse.signature;
        }
        return dcsSignatureResponse.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        return this.string;
    }

    @Nullable
    public final String component2() {
        return this.user;
    }

    @Nullable
    public final String component3() {
        return this.signature;
    }

    @NotNull
    public final DcsSignatureResponse copy(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        return new DcsSignatureResponse(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DcsSignatureResponse)) {
            return false;
        }
        DcsSignatureResponse dcsSignatureResponse = (DcsSignatureResponse) obj;
        return Intrinsics.areEqual(this.string, dcsSignatureResponse.string) && Intrinsics.areEqual(this.user, dcsSignatureResponse.user) && Intrinsics.areEqual(this.signature, dcsSignatureResponse.signature);
    }

    @Nullable
    public final String getSignature() {
        return this.signature;
    }

    @Nullable
    public final String getString() {
        return this.string;
    }

    @Nullable
    public final String getUser() {
        return this.user;
    }

    public int hashCode() {
        String str = this.string;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.user;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.signature;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isValid() {
        String str;
        String str2;
        String str3 = this.string;
        return (str3 == null || j.isBlank(str3) || (str = this.user) == null || j.isBlank(str) || (str2 = this.signature) == null || j.isBlank(str2)) ? false : true;
    }

    @NotNull
    public String toString() {
        return "DcsSignatureResponse(string=" + this.string + ", user=" + this.user + ", signature=" + this.signature + ")";
    }
}
