package io.didomi.sdk.user.sync.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class ResponseUser {

    @SerializedName("tcfcs")
    @Nullable
    private final String tcfCs;

    @SerializedName("token")
    @Nullable
    private final ResponseToken token;

    /* JADX WARN: Multi-variable type inference failed */
    public ResponseUser() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ResponseUser copy$default(ResponseUser responseUser, String str, ResponseToken responseToken, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = responseUser.tcfCs;
        }
        if ((i10 & 2) != 0) {
            responseToken = responseUser.token;
        }
        return responseUser.copy(str, responseToken);
    }

    @Nullable
    public final String component1() {
        return this.tcfCs;
    }

    @Nullable
    public final ResponseToken component2() {
        return this.token;
    }

    @NotNull
    public final ResponseUser copy(@Nullable String str, @Nullable ResponseToken responseToken) {
        return new ResponseUser(str, responseToken);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResponseUser)) {
            return false;
        }
        ResponseUser responseUser = (ResponseUser) obj;
        return Intrinsics.areEqual(this.tcfCs, responseUser.tcfCs) && Intrinsics.areEqual(this.token, responseUser.token);
    }

    @Nullable
    public final String getTcfCs() {
        return this.tcfCs;
    }

    @Nullable
    public final ResponseToken getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.tcfCs;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ResponseToken responseToken = this.token;
        return iHashCode + (responseToken != null ? responseToken.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ResponseUser(tcfCs=" + this.tcfCs + ", token=" + this.token + ")";
    }

    public ResponseUser(@Nullable String str, @Nullable ResponseToken responseToken) {
        this.tcfCs = str;
        this.token = responseToken;
    }

    public /* synthetic */ ResponseUser(String str, ResponseToken responseToken, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : responseToken);
    }
}
