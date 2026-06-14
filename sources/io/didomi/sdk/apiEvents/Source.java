package io.didomi.sdk.apiEvents;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class Source {

    @SerializedName("deployment_id")
    @Nullable
    private final String deploymentId;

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

    public Source(@NotNull String type, @NotNull String key, @NotNull String domain, @NotNull String version, @Nullable String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(version, "version");
        this.type = type;
        this.key = key;
        this.domain = domain;
        this.version = version;
        this.deploymentId = str;
    }

    public static /* synthetic */ Source copy$default(Source source, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = source.type;
        }
        if ((i10 & 2) != 0) {
            str2 = source.key;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = source.domain;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = source.version;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = source.deploymentId;
        }
        return source.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.key;
    }

    @NotNull
    public final String component3() {
        return this.domain;
    }

    @NotNull
    public final String component4() {
        return this.version;
    }

    @Nullable
    public final String component5() {
        return this.deploymentId;
    }

    @NotNull
    public final Source copy(@NotNull String type, @NotNull String key, @NotNull String domain, @NotNull String version, @Nullable String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(version, "version");
        return new Source(type, key, domain, version, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Source)) {
            return false;
        }
        Source source = (Source) obj;
        return Intrinsics.areEqual(this.type, source.type) && Intrinsics.areEqual(this.key, source.key) && Intrinsics.areEqual(this.domain, source.domain) && Intrinsics.areEqual(this.version, source.version) && Intrinsics.areEqual(this.deploymentId, source.deploymentId);
    }

    @Nullable
    public final String getDeploymentId() {
        return this.deploymentId;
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
        int iHashCode = ((((((this.type.hashCode() * 31) + this.key.hashCode()) * 31) + this.domain.hashCode()) * 31) + this.version.hashCode()) * 31;
        String str = this.deploymentId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "Source(type=" + this.type + ", key=" + this.key + ", domain=" + this.domain + ", version=" + this.version + ", deploymentId=" + this.deploymentId + ")";
    }
}
