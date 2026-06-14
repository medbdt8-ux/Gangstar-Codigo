package io.odeeo.internal.z1;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    @SerializedName("javascript_resource")
    @NotNull
    private final b javascriptResource;

    @SerializedName("vendor")
    @NotNull
    private final String vendor;

    @SerializedName("verification_parameters")
    @NotNull
    private final String verificationParameters;

    public a() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ a copy$default(a aVar, b bVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = aVar.javascriptResource;
        }
        if ((i10 & 2) != 0) {
            str = aVar.vendor;
        }
        if ((i10 & 4) != 0) {
            str2 = aVar.verificationParameters;
        }
        return aVar.copy(bVar, str, str2);
    }

    @NotNull
    public final b component1() {
        return this.javascriptResource;
    }

    @NotNull
    public final String component2() {
        return this.vendor;
    }

    @NotNull
    public final String component3() {
        return this.verificationParameters;
    }

    @NotNull
    public final a copy(@NotNull b javascriptResource, @NotNull String vendor, @NotNull String verificationParameters) {
        Intrinsics.checkNotNullParameter(javascriptResource, "javascriptResource");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(verificationParameters, "verificationParameters");
        return new a(javascriptResource, vendor, verificationParameters);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.javascriptResource, aVar.javascriptResource) && Intrinsics.areEqual(this.vendor, aVar.vendor) && Intrinsics.areEqual(this.verificationParameters, aVar.verificationParameters);
    }

    @NotNull
    public final b getJavascriptResource() {
        return this.javascriptResource;
    }

    @NotNull
    public final String getVendor() {
        return this.vendor;
    }

    @NotNull
    public final String getVerificationParameters() {
        return this.verificationParameters;
    }

    public int hashCode() {
        return (((this.javascriptResource.hashCode() * 31) + this.vendor.hashCode()) * 31) + this.verificationParameters.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdVerification(javascriptResource=" + this.javascriptResource + ", vendor=" + this.vendor + ", verificationParameters=" + this.verificationParameters + ')';
    }

    public a(@NotNull b javascriptResource, @NotNull String vendor, @NotNull String verificationParameters) {
        Intrinsics.checkNotNullParameter(javascriptResource, "javascriptResource");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(verificationParameters, "verificationParameters");
        this.javascriptResource = javascriptResource;
        this.vendor = vendor;
        this.verificationParameters = verificationParameters;
    }

    public /* synthetic */ a(b bVar, String str, String str2, int i10, l lVar) {
        this((i10 & 1) != 0 ? new b(null, null, 3, null) : bVar, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2);
    }
}
