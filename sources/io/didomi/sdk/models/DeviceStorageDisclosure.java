package io.didomi.sdk.models;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DeviceStorageDisclosure {

    @SerializedName("didomiPurposes")
    @Nullable
    private final List<String> didomiPurposes;

    @SerializedName("domain")
    @Nullable
    private final String domain;

    @SerializedName("identifier")
    @Nullable
    private final String identifier;

    @SerializedName("maxAgeSeconds")
    @Nullable
    private final Long maxAgeSeconds;

    @SerializedName("purposes")
    @Nullable
    private final List<String> purposes;

    @SerializedName("type")
    @Nullable
    private final String type;

    public DeviceStorageDisclosure(@Nullable String str, @Nullable String str2, @Nullable Long l10, @Nullable String str3, @Nullable List<String> list, @Nullable List<String> list2) {
        this.identifier = str;
        this.type = str2;
        this.maxAgeSeconds = l10;
        this.domain = str3;
        this.purposes = list;
        this.didomiPurposes = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceStorageDisclosure copy$default(DeviceStorageDisclosure deviceStorageDisclosure, String str, String str2, Long l10, String str3, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deviceStorageDisclosure.identifier;
        }
        if ((i10 & 2) != 0) {
            str2 = deviceStorageDisclosure.type;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            l10 = deviceStorageDisclosure.maxAgeSeconds;
        }
        Long l11 = l10;
        if ((i10 & 8) != 0) {
            str3 = deviceStorageDisclosure.domain;
        }
        String str5 = str3;
        if ((i10 & 16) != 0) {
            list = deviceStorageDisclosure.purposes;
        }
        List list3 = list;
        if ((i10 & 32) != 0) {
            list2 = deviceStorageDisclosure.didomiPurposes;
        }
        return deviceStorageDisclosure.copy(str, str4, l11, str5, list3, list2);
    }

    @Nullable
    public final String component1() {
        return this.identifier;
    }

    @Nullable
    public final String component2() {
        return this.type;
    }

    @Nullable
    public final Long component3() {
        return this.maxAgeSeconds;
    }

    @Nullable
    public final String component4() {
        return this.domain;
    }

    @Nullable
    public final List<String> component5() {
        return this.purposes;
    }

    @Nullable
    public final List<String> component6() {
        return this.didomiPurposes;
    }

    @NotNull
    public final DeviceStorageDisclosure copy(@Nullable String str, @Nullable String str2, @Nullable Long l10, @Nullable String str3, @Nullable List<String> list, @Nullable List<String> list2) {
        return new DeviceStorageDisclosure(str, str2, l10, str3, list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceStorageDisclosure)) {
            return false;
        }
        DeviceStorageDisclosure deviceStorageDisclosure = (DeviceStorageDisclosure) obj;
        return Intrinsics.areEqual(this.identifier, deviceStorageDisclosure.identifier) && Intrinsics.areEqual(this.type, deviceStorageDisclosure.type) && Intrinsics.areEqual(this.maxAgeSeconds, deviceStorageDisclosure.maxAgeSeconds) && Intrinsics.areEqual(this.domain, deviceStorageDisclosure.domain) && Intrinsics.areEqual(this.purposes, deviceStorageDisclosure.purposes) && Intrinsics.areEqual(this.didomiPurposes, deviceStorageDisclosure.didomiPurposes);
    }

    @Nullable
    public final List<String> getDidomiPurposes() {
        return this.didomiPurposes;
    }

    @Nullable
    public final String getDomain() {
        return this.domain;
    }

    @Nullable
    public final String getIdentifier() {
        return this.identifier;
    }

    @Nullable
    public final Long getMaxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @Nullable
    public final List<String> getPurposes() {
        return this.purposes;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.identifier;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.maxAgeSeconds;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.domain;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.purposes;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.didomiPurposes;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    public final boolean isValid() {
        return (this.identifier == null || this.type == null) ? false : true;
    }

    @NotNull
    public String toString() {
        return "DeviceStorageDisclosure(identifier=" + this.identifier + ", type=" + this.type + ", maxAgeSeconds=" + this.maxAgeSeconds + ", domain=" + this.domain + ", purposes=" + this.purposes + ", didomiPurposes=" + this.didomiPurposes + ")";
    }
}
