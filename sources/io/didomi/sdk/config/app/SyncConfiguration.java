package io.didomi.sdk.config.app;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class SyncConfiguration {

    @NotNull
    public static final a Companion = new a(null);
    public static final int DEFAULT_FREQUENCY = 86400;
    public static final int DEFAULT_TIMEOUT = 3000;
    public static final int MINIMUM_FREQUENCY = 21600;

    @SerializedName("enabled")
    private final boolean enabled;

    @SerializedName("frequency")
    private final int internalFrequency;

    @SerializedName("timeout")
    private final int timeout;

    @SerializedName("useSyncedTcfcs")
    private final boolean useSyncedTcfCs;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public SyncConfiguration() {
        this(false, 0, false, 0, 15, null);
    }

    private final int component4() {
        return this.internalFrequency;
    }

    public static /* synthetic */ SyncConfiguration copy$default(SyncConfiguration syncConfiguration, boolean z10, int i10, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = syncConfiguration.enabled;
        }
        if ((i12 & 2) != 0) {
            i10 = syncConfiguration.timeout;
        }
        if ((i12 & 4) != 0) {
            z11 = syncConfiguration.useSyncedTcfCs;
        }
        if ((i12 & 8) != 0) {
            i11 = syncConfiguration.internalFrequency;
        }
        return syncConfiguration.copy(z10, i10, z11, i11);
    }

    public final boolean component1() {
        return this.enabled;
    }

    public final int component2() {
        return this.timeout;
    }

    public final boolean component3() {
        return this.useSyncedTcfCs;
    }

    @NotNull
    public final SyncConfiguration copy(boolean z10, int i10, boolean z11, int i11) {
        return new SyncConfiguration(z10, i10, z11, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SyncConfiguration)) {
            return false;
        }
        SyncConfiguration syncConfiguration = (SyncConfiguration) obj;
        return this.enabled == syncConfiguration.enabled && this.timeout == syncConfiguration.timeout && this.useSyncedTcfCs == syncConfiguration.useSyncedTcfCs && this.internalFrequency == syncConfiguration.internalFrequency;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int getFrequency() {
        return Math.max(MINIMUM_FREQUENCY, this.internalFrequency);
    }

    public final int getTimeout() {
        return this.timeout;
    }

    public final boolean getUseSyncedTcfCs() {
        return this.useSyncedTcfCs;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.enabled) * 31) + Integer.hashCode(this.timeout)) * 31) + Boolean.hashCode(this.useSyncedTcfCs)) * 31) + Integer.hashCode(this.internalFrequency);
    }

    @NotNull
    public String toString() {
        return "SyncConfiguration(enabled=" + this.enabled + ", timeout=" + this.timeout + ", useSyncedTcfCs=" + this.useSyncedTcfCs + ", internalFrequency=" + this.internalFrequency + ")";
    }

    public SyncConfiguration(boolean z10, int i10, boolean z11, int i11) {
        this.enabled = z10;
        this.timeout = i10;
        this.useSyncedTcfCs = z11;
        this.internalFrequency = i11;
    }

    public /* synthetic */ SyncConfiguration(boolean z10, int i10, boolean z11, int i11, int i12, l lVar) {
        this((i12 & 1) != 0 ? false : z10, (i12 & 2) != 0 ? 3000 : i10, (i12 & 4) != 0 ? false : z11, (i12 & 8) != 0 ? DEFAULT_FREQUENCY : i11);
    }
}
