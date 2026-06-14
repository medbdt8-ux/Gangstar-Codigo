package com.audiomob.sdk.data.responses;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class OMVerification {

    @SerializedName(DynamicLink.Builder.KEY_DYNAMIC_LINK_PARAMETERS)
    @Nullable
    private final String parameters;

    @SerializedName("resource")
    @NotNull
    private final String resource;

    @SerializedName("vendor")
    @NotNull
    private final String vendor;

    public OMVerification(@NotNull String vendor, @NotNull String resource, @Nullable String str) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.vendor = vendor;
        this.resource = resource;
        this.parameters = str;
    }

    public static /* synthetic */ OMVerification copy$default(OMVerification oMVerification, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = oMVerification.vendor;
        }
        if ((i10 & 2) != 0) {
            str2 = oMVerification.resource;
        }
        if ((i10 & 4) != 0) {
            str3 = oMVerification.parameters;
        }
        return oMVerification.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.vendor;
    }

    @NotNull
    public final String component2() {
        return this.resource;
    }

    @Nullable
    public final String component3() {
        return this.parameters;
    }

    @NotNull
    public final OMVerification copy(@NotNull String vendor, @NotNull String resource, @Nullable String str) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(resource, "resource");
        return new OMVerification(vendor, resource, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OMVerification)) {
            return false;
        }
        OMVerification oMVerification = (OMVerification) obj;
        return Intrinsics.areEqual(this.vendor, oMVerification.vendor) && Intrinsics.areEqual(this.resource, oMVerification.resource) && Intrinsics.areEqual(this.parameters, oMVerification.parameters);
    }

    @Nullable
    public final String getParameters() {
        return this.parameters;
    }

    @NotNull
    public final String getResource() {
        return this.resource;
    }

    @NotNull
    public final String getVendor() {
        return this.vendor;
    }

    public int hashCode() {
        int iHashCode = ((this.vendor.hashCode() * 31) + this.resource.hashCode()) * 31;
        String str = this.parameters;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OMVerification(vendor=" + this.vendor + ", resource=" + this.resource + ", parameters=" + this.parameters + ')';
    }
}
