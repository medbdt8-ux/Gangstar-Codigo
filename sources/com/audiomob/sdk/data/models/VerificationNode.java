package com.audiomob.sdk.data.models;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class VerificationNode {

    @Nullable
    private final String parameters;

    @NotNull
    private final String resource;

    @NotNull
    private final String vendor;

    public VerificationNode(@NotNull String vendor, @NotNull String resource, @Nullable String str) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.vendor = vendor;
        this.resource = resource;
        this.parameters = str;
    }

    public static /* synthetic */ VerificationNode copy$default(VerificationNode verificationNode, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = verificationNode.vendor;
        }
        if ((i10 & 2) != 0) {
            str2 = verificationNode.resource;
        }
        if ((i10 & 4) != 0) {
            str3 = verificationNode.parameters;
        }
        return verificationNode.copy(str, str2, str3);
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
    public final VerificationNode copy(@NotNull String vendor, @NotNull String resource, @Nullable String str) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(resource, "resource");
        return new VerificationNode(vendor, resource, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerificationNode)) {
            return false;
        }
        VerificationNode verificationNode = (VerificationNode) obj;
        return Intrinsics.areEqual(this.vendor, verificationNode.vendor) && Intrinsics.areEqual(this.resource, verificationNode.resource) && Intrinsics.areEqual(this.parameters, verificationNode.parameters);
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
        return "VerificationNode(vendor=" + this.vendor + ", resource=" + this.resource + ", parameters=" + this.parameters + ')';
    }
}
