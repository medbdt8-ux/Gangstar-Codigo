package io.odeeo.internal.z1;

import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    @SerializedName("api_framework")
    @NotNull
    private final String apiFramework;

    @SerializedName(ShareConstants.MEDIA_URI)
    @NotNull
    private final String uri;

    /* JADX WARN: Multi-variable type inference failed */
    public b() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ b copy$default(b bVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.apiFramework;
        }
        if ((i10 & 2) != 0) {
            str2 = bVar.uri;
        }
        return bVar.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.apiFramework;
    }

    @NotNull
    public final String component2() {
        return this.uri;
    }

    @NotNull
    public final b copy(@NotNull String apiFramework, @NotNull String uri) {
        Intrinsics.checkNotNullParameter(apiFramework, "apiFramework");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new b(apiFramework, uri);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.apiFramework, bVar.apiFramework) && Intrinsics.areEqual(this.uri, bVar.uri);
    }

    @NotNull
    public final String getApiFramework() {
        return this.apiFramework;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return (this.apiFramework.hashCode() * 31) + this.uri.hashCode();
    }

    @NotNull
    public String toString() {
        return "JavascriptResource(apiFramework=" + this.apiFramework + ", uri=" + this.uri + ')';
    }

    public b(@NotNull String apiFramework, @NotNull String uri) {
        Intrinsics.checkNotNullParameter(apiFramework, "apiFramework");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.apiFramework = apiFramework;
        this.uri = uri;
    }

    public /* synthetic */ b(String str, String str2, int i10, l lVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2);
    }
}
