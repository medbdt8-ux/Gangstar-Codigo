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
public final class DcsBatchSignatureResponseItem {

    @SerializedName("request_user_id")
    @Nullable
    private final String requestUserId;

    @SerializedName(InAppPurchaseMetaData.KEY_SIGNATURE)
    @Nullable
    private final String signature;

    @SerializedName("dcs")
    @Nullable
    private final String string;

    @SerializedName("dcs_user")
    @Nullable
    private final String user;

    public DcsBatchSignatureResponseItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.requestUserId = str;
        this.string = str2;
        this.user = str3;
        this.signature = str4;
    }

    public static /* synthetic */ DcsBatchSignatureResponseItem copy$default(DcsBatchSignatureResponseItem dcsBatchSignatureResponseItem, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dcsBatchSignatureResponseItem.requestUserId;
        }
        if ((i10 & 2) != 0) {
            str2 = dcsBatchSignatureResponseItem.string;
        }
        if ((i10 & 4) != 0) {
            str3 = dcsBatchSignatureResponseItem.user;
        }
        if ((i10 & 8) != 0) {
            str4 = dcsBatchSignatureResponseItem.signature;
        }
        return dcsBatchSignatureResponseItem.copy(str, str2, str3, str4);
    }

    @Nullable
    public final String component1() {
        return this.requestUserId;
    }

    @Nullable
    public final String component2() {
        return this.string;
    }

    @Nullable
    public final String component3() {
        return this.user;
    }

    @Nullable
    public final String component4() {
        return this.signature;
    }

    @NotNull
    public final DcsBatchSignatureResponseItem copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return new DcsBatchSignatureResponseItem(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DcsBatchSignatureResponseItem)) {
            return false;
        }
        DcsBatchSignatureResponseItem dcsBatchSignatureResponseItem = (DcsBatchSignatureResponseItem) obj;
        return Intrinsics.areEqual(this.requestUserId, dcsBatchSignatureResponseItem.requestUserId) && Intrinsics.areEqual(this.string, dcsBatchSignatureResponseItem.string) && Intrinsics.areEqual(this.user, dcsBatchSignatureResponseItem.user) && Intrinsics.areEqual(this.signature, dcsBatchSignatureResponseItem.signature);
    }

    @Nullable
    public final String getRequestUserId() {
        return this.requestUserId;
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
        String str = this.requestUserId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.string;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.user;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.signature;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isValid() {
        String str;
        String str2;
        String str3;
        String str4 = this.requestUserId;
        return (str4 == null || j.isBlank(str4) || (str = this.string) == null || j.isBlank(str) || (str2 = this.user) == null || j.isBlank(str2) || (str3 = this.signature) == null || j.isBlank(str3)) ? false : true;
    }

    @NotNull
    public String toString() {
        return "DcsBatchSignatureResponseItem(requestUserId=" + this.requestUserId + ", string=" + this.string + ", user=" + this.user + ", signature=" + this.signature + ")";
    }
}
