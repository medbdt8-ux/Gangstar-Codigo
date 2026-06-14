package io.odeeo.sdk.advertisement.data;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Volume {
    private final double level;

    @SerializedName("silent_mode")
    @Nullable
    private final Boolean silentMode;

    @SerializedName("silent_mode_enforced")
    @Nullable
    private final Boolean silentModeEnforced;

    public Volume(@Nullable Boolean bool, @Nullable Boolean bool2, double d10) {
        this.silentMode = bool;
        this.silentModeEnforced = bool2;
        this.level = d10;
    }

    public static /* synthetic */ Volume copy$default(Volume volume, Boolean bool, Boolean bool2, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = volume.silentMode;
        }
        if ((i10 & 2) != 0) {
            bool2 = volume.silentModeEnforced;
        }
        if ((i10 & 4) != 0) {
            d10 = volume.level;
        }
        return volume.copy(bool, bool2, d10);
    }

    @Nullable
    public final Boolean component1() {
        return this.silentMode;
    }

    @Nullable
    public final Boolean component2() {
        return this.silentModeEnforced;
    }

    public final double component3() {
        return this.level;
    }

    @NotNull
    public final Volume copy(@Nullable Boolean bool, @Nullable Boolean bool2, double d10) {
        return new Volume(bool, bool2, d10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Volume)) {
            return false;
        }
        Volume volume = (Volume) obj;
        return Intrinsics.areEqual(this.silentMode, volume.silentMode) && Intrinsics.areEqual(this.silentModeEnforced, volume.silentModeEnforced) && Intrinsics.areEqual((Object) Double.valueOf(this.level), (Object) Double.valueOf(volume.level));
    }

    public final double getLevel() {
        return this.level;
    }

    @Nullable
    public final Boolean getSilentMode() {
        return this.silentMode;
    }

    @Nullable
    public final Boolean getSilentModeEnforced() {
        return this.silentModeEnforced;
    }

    public int hashCode() {
        Boolean bool = this.silentMode;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.silentModeEnforced;
        return ((iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31) + Double.hashCode(this.level);
    }

    @NotNull
    public String toString() {
        return "Volume(silentMode=" + this.silentMode + ", silentModeEnforced=" + this.silentModeEnforced + ", level=" + this.level + ')';
    }

    public /* synthetic */ Volume(Boolean bool, Boolean bool2, double d10, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2, d10);
    }
}
