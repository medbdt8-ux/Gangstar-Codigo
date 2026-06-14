package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Platform {

    @SerializedName("name")
    @NotNull
    private final PlatformName name;

    @SerializedName("version")
    @NotNull
    private final String version;

    public Platform(@NotNull PlatformName name, @NotNull String version) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        this.name = name;
        this.version = version;
    }

    public static /* synthetic */ Platform copy$default(Platform platform, PlatformName platformName, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            platformName = platform.name;
        }
        if ((i10 & 2) != 0) {
            str = platform.version;
        }
        return platform.copy(platformName, str);
    }

    @NotNull
    public final PlatformName component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.version;
    }

    @NotNull
    public final Platform copy(@NotNull PlatformName name, @NotNull String version) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        return new Platform(name, version);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Platform)) {
            return false;
        }
        Platform platform = (Platform) obj;
        return this.name == platform.name && Intrinsics.areEqual(this.version, platform.version);
    }

    @NotNull
    public final PlatformName getName() {
        return this.name;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.version.hashCode();
    }

    @NotNull
    public String toString() {
        return "Platform(name=" + this.name + ", version=" + this.version + ')';
    }
}
