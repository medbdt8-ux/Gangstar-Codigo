package io.odeeo.sdk.advertisement.data;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Placement {

    @SerializedName("custom_tag")
    @NotNull
    private final String customTag;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f76685id;

    public Placement(int i10, @NotNull String customTag) {
        Intrinsics.checkNotNullParameter(customTag, "customTag");
        this.f76685id = i10;
        this.customTag = customTag;
    }

    public static /* synthetic */ Placement copy$default(Placement placement, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = placement.f76685id;
        }
        if ((i11 & 2) != 0) {
            str = placement.customTag;
        }
        return placement.copy(i10, str);
    }

    public final int component1() {
        return this.f76685id;
    }

    @NotNull
    public final String component2() {
        return this.customTag;
    }

    @NotNull
    public final Placement copy(int i10, @NotNull String customTag) {
        Intrinsics.checkNotNullParameter(customTag, "customTag");
        return new Placement(i10, customTag);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Placement)) {
            return false;
        }
        Placement placement = (Placement) obj;
        return this.f76685id == placement.f76685id && Intrinsics.areEqual(this.customTag, placement.customTag);
    }

    @NotNull
    public final String getCustomTag() {
        return this.customTag;
    }

    public final int getId() {
        return this.f76685id;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f76685id) * 31) + this.customTag.hashCode();
    }

    @NotNull
    public String toString() {
        return "Placement(id=" + this.f76685id + ", customTag=" + this.customTag + ')';
    }
}
