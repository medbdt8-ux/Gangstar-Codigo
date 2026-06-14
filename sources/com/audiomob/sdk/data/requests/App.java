package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class App {

    @SerializedName("bundle_id")
    @Nullable
    private final String bundleId;

    @SerializedName("package_name")
    @NotNull
    private final String packageName;

    @SerializedName("version")
    @Nullable
    private final String version;

    public App(@Nullable String str, @NotNull String packageName, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.bundleId = str;
        this.packageName = packageName;
        this.version = str2;
    }

    public static /* synthetic */ App copy$default(App app2, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = app2.bundleId;
        }
        if ((i10 & 2) != 0) {
            str2 = app2.packageName;
        }
        if ((i10 & 4) != 0) {
            str3 = app2.version;
        }
        return app2.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        return this.bundleId;
    }

    @NotNull
    public final String component2() {
        return this.packageName;
    }

    @Nullable
    public final String component3() {
        return this.version;
    }

    @NotNull
    public final App copy(@Nullable String str, @NotNull String packageName, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new App(str, packageName, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof App)) {
            return false;
        }
        App app2 = (App) obj;
        return Intrinsics.areEqual(this.bundleId, app2.bundleId) && Intrinsics.areEqual(this.packageName, app2.packageName) && Intrinsics.areEqual(this.version, app2.version);
    }

    @Nullable
    public final String getBundleId() {
        return this.bundleId;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.bundleId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.packageName.hashCode()) * 31;
        String str2 = this.version;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "App(bundleId=" + this.bundleId + ", packageName=" + this.packageName + ", version=" + this.version + ')';
    }
}
