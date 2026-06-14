package io.didomi.sdk;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class yc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("type")
    @NotNull
    private final String f68537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("domain")
    @Nullable
    private final String f68538b;

    public yc(@NotNull String type, @Nullable String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f68537a = type;
        this.f68538b = str;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yc)) {
            return false;
        }
        yc ycVar = (yc) obj;
        return Intrinsics.areEqual(this.f68537a, ycVar.f68537a) && Intrinsics.areEqual(this.f68538b, ycVar.f68538b);
    }

    public int hashCode() {
        int iHashCode = this.f68537a.hashCode() * 31;
        String str = this.f68538b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "QueryStringSource(type=" + this.f68537a + ", domain=" + this.f68538b + ")";
    }
}
