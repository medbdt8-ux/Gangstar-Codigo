package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DeveloperData {

    @NotNull
    private final List<String> attributes;

    @SerializedName("custom_user")
    @Nullable
    private final CustomUser customUser;

    public DeveloperData(@Nullable CustomUser customUser, @NotNull List<String> attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.customUser = customUser;
        this.attributes = attributes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeveloperData copy$default(DeveloperData developerData, CustomUser customUser, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            customUser = developerData.customUser;
        }
        if ((i10 & 2) != 0) {
            list = developerData.attributes;
        }
        return developerData.copy(customUser, list);
    }

    @Nullable
    public final CustomUser component1() {
        return this.customUser;
    }

    @NotNull
    public final List<String> component2() {
        return this.attributes;
    }

    @NotNull
    public final DeveloperData copy(@Nullable CustomUser customUser, @NotNull List<String> attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return new DeveloperData(customUser, attributes);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeveloperData)) {
            return false;
        }
        DeveloperData developerData = (DeveloperData) obj;
        return Intrinsics.areEqual(this.customUser, developerData.customUser) && Intrinsics.areEqual(this.attributes, developerData.attributes);
    }

    @NotNull
    public final List<String> getAttributes() {
        return this.attributes;
    }

    @Nullable
    public final CustomUser getCustomUser() {
        return this.customUser;
    }

    public int hashCode() {
        CustomUser customUser = this.customUser;
        return ((customUser == null ? 0 : customUser.hashCode()) * 31) + this.attributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeveloperData(customUser=" + this.customUser + ", attributes=" + this.attributes + ')';
    }
}
