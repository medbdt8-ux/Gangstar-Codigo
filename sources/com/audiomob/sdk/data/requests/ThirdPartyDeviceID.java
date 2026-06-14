package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ThirdPartyDeviceID {

    @SerializedName("type")
    @NotNull
    private final ThirdPartyDeviceIDType type;

    @SerializedName("value")
    @NotNull
    private final String value;

    public ThirdPartyDeviceID(@NotNull ThirdPartyDeviceIDType type, @NotNull String value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        this.type = type;
        this.value = value;
    }

    public static /* synthetic */ ThirdPartyDeviceID copy$default(ThirdPartyDeviceID thirdPartyDeviceID, ThirdPartyDeviceIDType thirdPartyDeviceIDType, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            thirdPartyDeviceIDType = thirdPartyDeviceID.type;
        }
        if ((i10 & 2) != 0) {
            str = thirdPartyDeviceID.value;
        }
        return thirdPartyDeviceID.copy(thirdPartyDeviceIDType, str);
    }

    @NotNull
    public final ThirdPartyDeviceIDType component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final ThirdPartyDeviceID copy(@NotNull ThirdPartyDeviceIDType type, @NotNull String value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        return new ThirdPartyDeviceID(type, value);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThirdPartyDeviceID)) {
            return false;
        }
        ThirdPartyDeviceID thirdPartyDeviceID = (ThirdPartyDeviceID) obj;
        return this.type == thirdPartyDeviceID.type && Intrinsics.areEqual(this.value, thirdPartyDeviceID.value);
    }

    @NotNull
    public final ThirdPartyDeviceIDType getType() {
        return this.type;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "ThirdPartyDeviceID(type=" + this.type + ", value=" + this.value + ')';
    }
}
