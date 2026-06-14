package io.didomi.sdk;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("url")
    @Nullable
    private final String f65194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("tagName")
    @Nullable
    private final String f65195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("errorMessage")
    @Nullable
    private final String f65196c;

    @Nullable
    public final String a() {
        return this.f65196c;
    }

    @Nullable
    public final String b() {
        return this.f65194a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a7)) {
            return false;
        }
        a7 a7Var = (a7) obj;
        return Intrinsics.areEqual(this.f65194a, a7Var.f65194a) && Intrinsics.areEqual(this.f65195b, a7Var.f65195b) && Intrinsics.areEqual(this.f65196c, a7Var.f65196c);
    }

    public int hashCode() {
        String str = this.f65194a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f65195b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65196c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorLoadingResource(url=" + this.f65194a + ", tagName=" + this.f65195b + ", errorMessage=" + this.f65196c + ")";
    }
}
