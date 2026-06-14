package io.didomi.sdk.user.sync.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class ResponseToken {

    @SerializedName("consents")
    @Nullable
    private final ResponseConsents consents;

    @SerializedName("created")
    @Nullable
    private final String created;

    @SerializedName("updated")
    @Nullable
    private final String updated;

    public ResponseToken() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ResponseToken copy$default(ResponseToken responseToken, String str, String str2, ResponseConsents responseConsents, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = responseToken.created;
        }
        if ((i10 & 2) != 0) {
            str2 = responseToken.updated;
        }
        if ((i10 & 4) != 0) {
            responseConsents = responseToken.consents;
        }
        return responseToken.copy(str, str2, responseConsents);
    }

    @Nullable
    public final String component1() {
        return this.created;
    }

    @Nullable
    public final String component2() {
        return this.updated;
    }

    @Nullable
    public final ResponseConsents component3() {
        return this.consents;
    }

    @NotNull
    public final ResponseToken copy(@Nullable String str, @Nullable String str2, @Nullable ResponseConsents responseConsents) {
        return new ResponseToken(str, str2, responseConsents);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResponseToken)) {
            return false;
        }
        ResponseToken responseToken = (ResponseToken) obj;
        return Intrinsics.areEqual(this.created, responseToken.created) && Intrinsics.areEqual(this.updated, responseToken.updated) && Intrinsics.areEqual(this.consents, responseToken.consents);
    }

    @Nullable
    public final ResponseConsents getConsents() {
        return this.consents;
    }

    @Nullable
    public final String getCreated() {
        return this.created;
    }

    @Nullable
    public final String getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        String str = this.created;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.updated;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ResponseConsents responseConsents = this.consents;
        return iHashCode2 + (responseConsents != null ? responseConsents.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ResponseToken(created=" + this.created + ", updated=" + this.updated + ", consents=" + this.consents + ")";
    }

    public ResponseToken(@Nullable String str, @Nullable String str2, @Nullable ResponseConsents responseConsents) {
        this.created = str;
        this.updated = str2;
        this.consents = responseConsents;
    }

    public /* synthetic */ ResponseToken(String str, String str2, ResponseConsents responseConsents, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : responseConsents);
    }
}
