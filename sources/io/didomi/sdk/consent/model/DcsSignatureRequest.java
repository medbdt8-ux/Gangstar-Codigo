package io.didomi.sdk.consent.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DcsSignatureRequest {

    @SerializedName("source")
    @NotNull
    private a source;

    @SerializedName("dcs")
    @NotNull
    private String string;

    @SerializedName("dcs_user")
    @NotNull
    private DcsUser user;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("domain")
        @NotNull
        private String f65498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("key")
        @NotNull
        private String f65499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("type")
        @NotNull
        private String f65500c;

        public a(@NotNull String domain, @NotNull String key, @NotNull String type) {
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(type, "type");
            this.f65498a = domain;
            this.f65499b = key;
            this.f65500c = type;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f65498a, aVar.f65498a) && Intrinsics.areEqual(this.f65499b, aVar.f65499b) && Intrinsics.areEqual(this.f65500c, aVar.f65500c);
        }

        public int hashCode() {
            return (((this.f65498a.hashCode() * 31) + this.f65499b.hashCode()) * 31) + this.f65500c.hashCode();
        }

        @NotNull
        public String toString() {
            return "Source(domain=" + this.f65498a + ", key=" + this.f65499b + ", type=" + this.f65500c + ")";
        }
    }

    public DcsSignatureRequest(@NotNull String string, @NotNull DcsUser user, @NotNull a source) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        this.string = string;
        this.user = user;
        this.source = source;
    }

    public static /* synthetic */ DcsSignatureRequest copy$default(DcsSignatureRequest dcsSignatureRequest, String str, DcsUser dcsUser, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dcsSignatureRequest.string;
        }
        if ((i10 & 2) != 0) {
            dcsUser = dcsSignatureRequest.user;
        }
        if ((i10 & 4) != 0) {
            aVar = dcsSignatureRequest.source;
        }
        return dcsSignatureRequest.copy(str, dcsUser, aVar);
    }

    @NotNull
    public final String component1() {
        return this.string;
    }

    @NotNull
    public final DcsUser component2() {
        return this.user;
    }

    @NotNull
    public final a component3() {
        return this.source;
    }

    @NotNull
    public final DcsSignatureRequest copy(@NotNull String string, @NotNull DcsUser user, @NotNull a source) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        return new DcsSignatureRequest(string, user, source);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DcsSignatureRequest)) {
            return false;
        }
        DcsSignatureRequest dcsSignatureRequest = (DcsSignatureRequest) obj;
        return Intrinsics.areEqual(this.string, dcsSignatureRequest.string) && Intrinsics.areEqual(this.user, dcsSignatureRequest.user) && Intrinsics.areEqual(this.source, dcsSignatureRequest.source);
    }

    @NotNull
    public final a getSource() {
        return this.source;
    }

    @NotNull
    public final String getString() {
        return this.string;
    }

    @NotNull
    public final DcsUser getUser() {
        return this.user;
    }

    public int hashCode() {
        return (((this.string.hashCode() * 31) + this.user.hashCode()) * 31) + this.source.hashCode();
    }

    public final void setSource(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.source = aVar;
    }

    public final void setString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.string = str;
    }

    public final void setUser(@NotNull DcsUser dcsUser) {
        Intrinsics.checkNotNullParameter(dcsUser, "<set-?>");
        this.user = dcsUser;
    }

    @NotNull
    public String toString() {
        return "DcsSignatureRequest(string=" + this.string + ", user=" + this.user + ", source=" + this.source + ")";
    }
}
