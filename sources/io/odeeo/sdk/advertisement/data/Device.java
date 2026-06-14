package io.odeeo.sdk.advertisement.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Device {

    @SerializedName("audio_input")
    @NotNull
    private final List<String> audioInput;

    @SerializedName("audio_output")
    @NotNull
    private final List<String> audioOutput;

    @SerializedName("battery_level")
    @NotNull
    private final String batteryLevel;

    @SerializedName("battery_state")
    @NotNull
    private final String batteryState;

    @SerializedName("headphones_status")
    private final int headphonesStatus;

    @SerializedName("input_language")
    @NotNull
    private final List<String> inputLanguage;

    @NotNull
    private final String language;

    @NotNull
    private final String manufacturer;

    @NotNull
    private final String model;

    @SerializedName("network_type")
    @NotNull
    private final String networkType;

    @SerializedName("operator_name")
    @Nullable
    private final String operatorName;

    @NotNull
    private final String orientation;

    @SerializedName("os_version")
    @NotNull
    private final String osVersion;

    @SerializedName("screen_dpr")
    @Nullable
    private final Float screenDpr;

    @SerializedName("screen_height")
    @Nullable
    private final Integer screenHeight;

    @SerializedName("screen_width")
    @Nullable
    private final Integer screenWidth;
    private final long timestamp;

    public Device(@NotNull String language, @NotNull String manufacturer, @NotNull String model, @NotNull String osVersion, @NotNull String networkType, @Nullable String str, @NotNull List<String> audioInput, @NotNull List<String> audioOutput, @NotNull List<String> inputLanguage, @NotNull String orientation, @NotNull String batteryLevel, @NotNull String batteryState, @Nullable Integer num, @Nullable Integer num2, @Nullable Float f10, long j10, int i10) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        Intrinsics.checkNotNullParameter(audioInput, "audioInput");
        Intrinsics.checkNotNullParameter(audioOutput, "audioOutput");
        Intrinsics.checkNotNullParameter(inputLanguage, "inputLanguage");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(batteryLevel, "batteryLevel");
        Intrinsics.checkNotNullParameter(batteryState, "batteryState");
        this.language = language;
        this.manufacturer = manufacturer;
        this.model = model;
        this.osVersion = osVersion;
        this.networkType = networkType;
        this.operatorName = str;
        this.audioInput = audioInput;
        this.audioOutput = audioOutput;
        this.inputLanguage = inputLanguage;
        this.orientation = orientation;
        this.batteryLevel = batteryLevel;
        this.batteryState = batteryState;
        this.screenWidth = num;
        this.screenHeight = num2;
        this.screenDpr = f10;
        this.timestamp = j10;
        this.headphonesStatus = i10;
    }

    @NotNull
    public final String component1() {
        return this.language;
    }

    @NotNull
    public final String component10() {
        return this.orientation;
    }

    @NotNull
    public final String component11() {
        return this.batteryLevel;
    }

    @NotNull
    public final String component12() {
        return this.batteryState;
    }

    @Nullable
    public final Integer component13() {
        return this.screenWidth;
    }

    @Nullable
    public final Integer component14() {
        return this.screenHeight;
    }

    @Nullable
    public final Float component15() {
        return this.screenDpr;
    }

    public final long component16() {
        return this.timestamp;
    }

    public final int component17() {
        return this.headphonesStatus;
    }

    @NotNull
    public final String component2() {
        return this.manufacturer;
    }

    @NotNull
    public final String component3() {
        return this.model;
    }

    @NotNull
    public final String component4() {
        return this.osVersion;
    }

    @NotNull
    public final String component5() {
        return this.networkType;
    }

    @Nullable
    public final String component6() {
        return this.operatorName;
    }

    @NotNull
    public final List<String> component7() {
        return this.audioInput;
    }

    @NotNull
    public final List<String> component8() {
        return this.audioOutput;
    }

    @NotNull
    public final List<String> component9() {
        return this.inputLanguage;
    }

    @NotNull
    public final Device copy(@NotNull String language, @NotNull String manufacturer, @NotNull String model, @NotNull String osVersion, @NotNull String networkType, @Nullable String str, @NotNull List<String> audioInput, @NotNull List<String> audioOutput, @NotNull List<String> inputLanguage, @NotNull String orientation, @NotNull String batteryLevel, @NotNull String batteryState, @Nullable Integer num, @Nullable Integer num2, @Nullable Float f10, long j10, int i10) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        Intrinsics.checkNotNullParameter(audioInput, "audioInput");
        Intrinsics.checkNotNullParameter(audioOutput, "audioOutput");
        Intrinsics.checkNotNullParameter(inputLanguage, "inputLanguage");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(batteryLevel, "batteryLevel");
        Intrinsics.checkNotNullParameter(batteryState, "batteryState");
        return new Device(language, manufacturer, model, osVersion, networkType, str, audioInput, audioOutput, inputLanguage, orientation, batteryLevel, batteryState, num, num2, f10, j10, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Device)) {
            return false;
        }
        Device device = (Device) obj;
        return Intrinsics.areEqual(this.language, device.language) && Intrinsics.areEqual(this.manufacturer, device.manufacturer) && Intrinsics.areEqual(this.model, device.model) && Intrinsics.areEqual(this.osVersion, device.osVersion) && Intrinsics.areEqual(this.networkType, device.networkType) && Intrinsics.areEqual(this.operatorName, device.operatorName) && Intrinsics.areEqual(this.audioInput, device.audioInput) && Intrinsics.areEqual(this.audioOutput, device.audioOutput) && Intrinsics.areEqual(this.inputLanguage, device.inputLanguage) && Intrinsics.areEqual(this.orientation, device.orientation) && Intrinsics.areEqual(this.batteryLevel, device.batteryLevel) && Intrinsics.areEqual(this.batteryState, device.batteryState) && Intrinsics.areEqual(this.screenWidth, device.screenWidth) && Intrinsics.areEqual(this.screenHeight, device.screenHeight) && Intrinsics.areEqual((Object) this.screenDpr, (Object) device.screenDpr) && this.timestamp == device.timestamp && this.headphonesStatus == device.headphonesStatus;
    }

    @NotNull
    public final List<String> getAudioInput() {
        return this.audioInput;
    }

    @NotNull
    public final List<String> getAudioOutput() {
        return this.audioOutput;
    }

    @NotNull
    public final String getBatteryLevel() {
        return this.batteryLevel;
    }

    @NotNull
    public final String getBatteryState() {
        return this.batteryState;
    }

    public final int getHeadphonesStatus() {
        return this.headphonesStatus;
    }

    @NotNull
    public final List<String> getInputLanguage() {
        return this.inputLanguage;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final String getManufacturer() {
        return this.manufacturer;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @NotNull
    public final String getNetworkType() {
        return this.networkType;
    }

    @Nullable
    public final String getOperatorName() {
        return this.operatorName;
    }

    @NotNull
    public final String getOrientation() {
        return this.orientation;
    }

    @NotNull
    public final String getOsVersion() {
        return this.osVersion;
    }

    @Nullable
    public final Float getScreenDpr() {
        return this.screenDpr;
    }

    @Nullable
    public final Integer getScreenHeight() {
        return this.screenHeight;
    }

    @Nullable
    public final Integer getScreenWidth() {
        return this.screenWidth;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.language.hashCode() * 31) + this.manufacturer.hashCode()) * 31) + this.model.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.networkType.hashCode()) * 31;
        String str = this.operatorName;
        int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.audioInput.hashCode()) * 31) + this.audioOutput.hashCode()) * 31) + this.inputLanguage.hashCode()) * 31) + this.orientation.hashCode()) * 31) + this.batteryLevel.hashCode()) * 31) + this.batteryState.hashCode()) * 31;
        Integer num = this.screenWidth;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.screenHeight;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f10 = this.screenDpr;
        return ((((iHashCode4 + (f10 != null ? f10.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp)) * 31) + Integer.hashCode(this.headphonesStatus);
    }

    @NotNull
    public String toString() {
        return "Device(language=" + this.language + ", manufacturer=" + this.manufacturer + ", model=" + this.model + ", osVersion=" + this.osVersion + ", networkType=" + this.networkType + ", operatorName=" + ((Object) this.operatorName) + ", audioInput=" + this.audioInput + ", audioOutput=" + this.audioOutput + ", inputLanguage=" + this.inputLanguage + ", orientation=" + this.orientation + ", batteryLevel=" + this.batteryLevel + ", batteryState=" + this.batteryState + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", screenDpr=" + this.screenDpr + ", timestamp=" + this.timestamp + ", headphonesStatus=" + this.headphonesStatus + ')';
    }

    public /* synthetic */ Device(String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, List list3, String str7, String str8, String str9, Integer num, Integer num2, Float f10, long j10, int i10, int i11, l lVar) {
        this(str, str2, str3, str4, str5, str6, list, list2, list3, str7, str8, str9, (i11 & 4096) != 0 ? null : num, (i11 & 8192) != 0 ? null : num2, (i11 & 16384) != 0 ? null : f10, j10, i10);
    }
}
