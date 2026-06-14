package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdRequestSdk {

    @SerializedName("name")
    @NotNull
    private final SdkName name;

    @SerializedName("settings")
    @NotNull
    private final AdRequestSettings settings;

    @SerializedName("version")
    @NotNull
    private final String version;

    public AdRequestSdk(@NotNull SdkName name, @NotNull String version, @NotNull AdRequestSettings settings) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.name = name;
        this.version = version;
        this.settings = settings;
    }

    public static /* synthetic */ AdRequestSdk copy$default(AdRequestSdk adRequestSdk, SdkName sdkName, String str, AdRequestSettings adRequestSettings, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sdkName = adRequestSdk.name;
        }
        if ((i10 & 2) != 0) {
            str = adRequestSdk.version;
        }
        if ((i10 & 4) != 0) {
            adRequestSettings = adRequestSdk.settings;
        }
        return adRequestSdk.copy(sdkName, str, adRequestSettings);
    }

    @NotNull
    public final SdkName component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.version;
    }

    @NotNull
    public final AdRequestSettings component3() {
        return this.settings;
    }

    @NotNull
    public final AdRequestSdk copy(@NotNull SdkName name, @NotNull String version, @NotNull AdRequestSettings settings) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(settings, "settings");
        return new AdRequestSdk(name, version, settings);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdRequestSdk)) {
            return false;
        }
        AdRequestSdk adRequestSdk = (AdRequestSdk) obj;
        return this.name == adRequestSdk.name && Intrinsics.areEqual(this.version, adRequestSdk.version) && Intrinsics.areEqual(this.settings, adRequestSdk.settings);
    }

    @NotNull
    public final SdkName getName() {
        return this.name;
    }

    @NotNull
    public final AdRequestSettings getSettings() {
        return this.settings;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.version.hashCode()) * 31) + this.settings.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdRequestSdk(name=" + this.name + ", version=" + this.version + ", settings=" + this.settings + ')';
    }
}
