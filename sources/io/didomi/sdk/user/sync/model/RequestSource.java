package io.didomi.sdk.user.sync.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class RequestSource {

    @SerializedName("billable")
    @Nullable
    private final Boolean billable;

    @SerializedName("domain")
    @NotNull
    private final String domain;

    @SerializedName("key")
    @NotNull
    private final String key;

    @SerializedName("type")
    @NotNull
    private final String type;

    @SerializedName("version")
    @NotNull
    private final String version;

    public RequestSource(@NotNull String domain, @NotNull String key, @NotNull String version, @NotNull String type, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(type, "type");
        this.domain = domain;
        this.key = key;
        this.version = version;
        this.type = type;
        this.billable = bool;
    }

    public static /* synthetic */ RequestSource copy$default(RequestSource requestSource, String str, String str2, String str3, String str4, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = requestSource.domain;
        }
        if ((i10 & 2) != 0) {
            str2 = requestSource.key;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = requestSource.version;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = requestSource.type;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            bool = requestSource.billable;
        }
        return requestSource.copy(str, str5, str6, str7, bool);
    }

    @NotNull
    public final String component1() {
        return this.domain;
    }

    @NotNull
    public final String component2() {
        return this.key;
    }

    @NotNull
    public final String component3() {
        return this.version;
    }

    @NotNull
    public final String component4() {
        return this.type;
    }

    @Nullable
    public final Boolean component5() {
        return this.billable;
    }

    @NotNull
    public final RequestSource copy(@NotNull String domain, @NotNull String key, @NotNull String version, @NotNull String type, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(type, "type");
        return new RequestSource(domain, key, version, type, bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestSource)) {
            return false;
        }
        RequestSource requestSource = (RequestSource) obj;
        return Intrinsics.areEqual(this.domain, requestSource.domain) && Intrinsics.areEqual(this.key, requestSource.key) && Intrinsics.areEqual(this.version, requestSource.version) && Intrinsics.areEqual(this.type, requestSource.type) && Intrinsics.areEqual(this.billable, requestSource.billable);
    }

    @Nullable
    public final Boolean getBillable() {
        return this.billable;
    }

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((((((this.domain.hashCode() * 31) + this.key.hashCode()) * 31) + this.version.hashCode()) * 31) + this.type.hashCode()) * 31;
        Boolean bool = this.billable;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    @NotNull
    public String toString() {
        return "RequestSource(domain=" + this.domain + ", key=" + this.key + ", version=" + this.version + ", type=" + this.type + ", billable=" + this.billable + ")";
    }
}
