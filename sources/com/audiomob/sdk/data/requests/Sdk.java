package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Sdk {

    @SerializedName("name")
    @NotNull
    private final SdkName name;

    @SerializedName("settings")
    @NotNull
    private final Settings settings;

    @SerializedName("version")
    @NotNull
    private final String version;

    public Sdk(@NotNull SdkName name, @NotNull String version, @NotNull Settings settings) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.name = name;
        this.version = version;
        this.settings = settings;
    }

    public static /* synthetic */ Sdk copy$default(Sdk sdk, SdkName sdkName, String str, Settings settings, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sdkName = sdk.name;
        }
        if ((i10 & 2) != 0) {
            str = sdk.version;
        }
        if ((i10 & 4) != 0) {
            settings = sdk.settings;
        }
        return sdk.copy(sdkName, str, settings);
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
    public final Settings component3() {
        return this.settings;
    }

    @NotNull
    public final Sdk copy(@NotNull SdkName name, @NotNull String version, @NotNull Settings settings) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(settings, "settings");
        return new Sdk(name, version, settings);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Sdk)) {
            return false;
        }
        Sdk sdk = (Sdk) obj;
        return this.name == sdk.name && Intrinsics.areEqual(this.version, sdk.version) && Intrinsics.areEqual(this.settings, sdk.settings);
    }

    @NotNull
    public final SdkName getName() {
        return this.name;
    }

    @NotNull
    public final Settings getSettings() {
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
        return "Sdk(name=" + this.name + ", version=" + this.version + ", settings=" + this.settings + ')';
    }
}
