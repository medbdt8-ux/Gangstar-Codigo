package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import com.ironsource.N6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Device {

    @SerializedName("audio")
    @NotNull
    private final Audio audio;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Nullable
    private final String f10339id;

    @SerializedName("languages")
    @NotNull
    private final Languages languages;

    @SerializedName("location")
    @Nullable
    private final Location location;

    @SerializedName("model")
    @Nullable
    private final String model;

    @SerializedName("network")
    @Nullable
    private final Network network;

    @SerializedName("orientation")
    @Nullable
    private final Orientation orientation;

    @SerializedName(N6.H)
    @NotNull
    private final Platform platform;

    @SerializedName("third_party_device_id")
    @Nullable
    private final ThirdPartyDeviceID thirdPartyDeviceId;

    @SerializedName("type")
    @NotNull
    private final DeviceType type;

    public Device(@Nullable String str, @Nullable ThirdPartyDeviceID thirdPartyDeviceID, @NotNull Platform platform, @NotNull DeviceType type, @Nullable String str2, @Nullable Orientation orientation, @NotNull Languages languages, @Nullable Location location, @NotNull Audio audio, @Nullable Network network) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(languages, "languages");
        Intrinsics.checkNotNullParameter(audio, "audio");
        this.f10339id = str;
        this.thirdPartyDeviceId = thirdPartyDeviceID;
        this.platform = platform;
        this.type = type;
        this.model = str2;
        this.orientation = orientation;
        this.languages = languages;
        this.location = location;
        this.audio = audio;
        this.network = network;
    }

    @Nullable
    public final String component1() {
        return this.f10339id;
    }

    @Nullable
    public final Network component10() {
        return this.network;
    }

    @Nullable
    public final ThirdPartyDeviceID component2() {
        return this.thirdPartyDeviceId;
    }

    @NotNull
    public final Platform component3() {
        return this.platform;
    }

    @NotNull
    public final DeviceType component4() {
        return this.type;
    }

    @Nullable
    public final String component5() {
        return this.model;
    }

    @Nullable
    public final Orientation component6() {
        return this.orientation;
    }

    @NotNull
    public final Languages component7() {
        return this.languages;
    }

    @Nullable
    public final Location component8() {
        return this.location;
    }

    @NotNull
    public final Audio component9() {
        return this.audio;
    }

    @NotNull
    public final Device copy(@Nullable String str, @Nullable ThirdPartyDeviceID thirdPartyDeviceID, @NotNull Platform platform, @NotNull DeviceType type, @Nullable String str2, @Nullable Orientation orientation, @NotNull Languages languages, @Nullable Location location, @NotNull Audio audio, @Nullable Network network) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(languages, "languages");
        Intrinsics.checkNotNullParameter(audio, "audio");
        return new Device(str, thirdPartyDeviceID, platform, type, str2, orientation, languages, location, audio, network);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Device)) {
            return false;
        }
        Device device = (Device) obj;
        return Intrinsics.areEqual(this.f10339id, device.f10339id) && Intrinsics.areEqual(this.thirdPartyDeviceId, device.thirdPartyDeviceId) && Intrinsics.areEqual(this.platform, device.platform) && this.type == device.type && Intrinsics.areEqual(this.model, device.model) && this.orientation == device.orientation && Intrinsics.areEqual(this.languages, device.languages) && Intrinsics.areEqual(this.location, device.location) && Intrinsics.areEqual(this.audio, device.audio) && Intrinsics.areEqual(this.network, device.network);
    }

    @NotNull
    public final Audio getAudio() {
        return this.audio;
    }

    @Nullable
    public final String getId() {
        return this.f10339id;
    }

    @NotNull
    public final Languages getLanguages() {
        return this.languages;
    }

    @Nullable
    public final Location getLocation() {
        return this.location;
    }

    @Nullable
    public final String getModel() {
        return this.model;
    }

    @Nullable
    public final Network getNetwork() {
        return this.network;
    }

    @Nullable
    public final Orientation getOrientation() {
        return this.orientation;
    }

    @NotNull
    public final Platform getPlatform() {
        return this.platform;
    }

    @Nullable
    public final ThirdPartyDeviceID getThirdPartyDeviceId() {
        return this.thirdPartyDeviceId;
    }

    @NotNull
    public final DeviceType getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.f10339id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ThirdPartyDeviceID thirdPartyDeviceID = this.thirdPartyDeviceId;
        int iHashCode2 = (((((iHashCode + (thirdPartyDeviceID == null ? 0 : thirdPartyDeviceID.hashCode())) * 31) + this.platform.hashCode()) * 31) + this.type.hashCode()) * 31;
        String str2 = this.model;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Orientation orientation = this.orientation;
        int iHashCode4 = (((iHashCode3 + (orientation == null ? 0 : orientation.hashCode())) * 31) + this.languages.hashCode()) * 31;
        Location location = this.location;
        int iHashCode5 = (((iHashCode4 + (location == null ? 0 : location.hashCode())) * 31) + this.audio.hashCode()) * 31;
        Network network = this.network;
        return iHashCode5 + (network != null ? network.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Device(id=" + this.f10339id + ", thirdPartyDeviceId=" + this.thirdPartyDeviceId + ", platform=" + this.platform + ", type=" + this.type + ", model=" + this.model + ", orientation=" + this.orientation + ", languages=" + this.languages + ", location=" + this.location + ", audio=" + this.audio + ", network=" + this.network + ')';
    }
}
