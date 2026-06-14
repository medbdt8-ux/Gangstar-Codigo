package io.odeeo.internal.i1;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    @SerializedName("ad_availability_data_callback_enabled")
    private boolean adAvailabilityDataCallbackEnabled;

    @SerializedName("ad_frequency")
    private final int adFrequency;

    @SerializedName("allow_unsafe_zone")
    private final boolean allowUnsafeZone;

    @SerializedName("block_ads_during_external_audio_sessions")
    private final boolean blockAdsDuringExternalAudioSessions;

    @SerializedName("omsdk_enabled")
    private final boolean moatEnabled;

    public a() {
        this(false, 0, false, false, false, 31, null);
    }

    public static /* synthetic */ a copy$default(a aVar, boolean z10, int i10, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = aVar.moatEnabled;
        }
        if ((i11 & 2) != 0) {
            i10 = aVar.adFrequency;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            z11 = aVar.adAvailabilityDataCallbackEnabled;
        }
        boolean z14 = z11;
        if ((i11 & 8) != 0) {
            z12 = aVar.blockAdsDuringExternalAudioSessions;
        }
        boolean z15 = z12;
        if ((i11 & 16) != 0) {
            z13 = aVar.allowUnsafeZone;
        }
        return aVar.copy(z10, i12, z14, z15, z13);
    }

    public final boolean component1() {
        return this.moatEnabled;
    }

    public final int component2() {
        return this.adFrequency;
    }

    public final boolean component3() {
        return this.adAvailabilityDataCallbackEnabled;
    }

    public final boolean component4() {
        return this.blockAdsDuringExternalAudioSessions;
    }

    public final boolean component5() {
        return this.allowUnsafeZone;
    }

    @NotNull
    public final a copy(boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
        return new a(z10, i10, z11, z12, z13);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.moatEnabled == aVar.moatEnabled && this.adFrequency == aVar.adFrequency && this.adAvailabilityDataCallbackEnabled == aVar.adAvailabilityDataCallbackEnabled && this.blockAdsDuringExternalAudioSessions == aVar.blockAdsDuringExternalAudioSessions && this.allowUnsafeZone == aVar.allowUnsafeZone;
    }

    public final boolean getAdAvailabilityDataCallbackEnabled() {
        return this.adAvailabilityDataCallbackEnabled;
    }

    public final int getAdFrequency() {
        return this.adFrequency;
    }

    public final boolean getAllowUnsafeZone() {
        return this.allowUnsafeZone;
    }

    public final boolean getBlockAdsDuringExternalAudioSessions() {
        return this.blockAdsDuringExternalAudioSessions;
    }

    public final boolean getMoatEnabled() {
        return this.moatEnabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean z10 = this.moatEnabled;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int iHashCode = ((r02 * 31) + Integer.hashCode(this.adFrequency)) * 31;
        boolean z11 = this.adAvailabilityDataCallbackEnabled;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int i10 = (iHashCode + r22) * 31;
        boolean z12 = this.blockAdsDuringExternalAudioSessions;
        ?? r23 = z12;
        if (z12) {
            r23 = 1;
        }
        int i11 = (i10 + r23) * 31;
        boolean z13 = this.allowUnsafeZone;
        return i11 + (z13 ? 1 : z13);
    }

    public final void setAdAvailabilityDataCallbackEnabled(boolean z10) {
        this.adAvailabilityDataCallbackEnabled = z10;
    }

    @NotNull
    public String toString() {
        return "AppConfig(moatEnabled=" + this.moatEnabled + ", adFrequency=" + this.adFrequency + ", adAvailabilityDataCallbackEnabled=" + this.adAvailabilityDataCallbackEnabled + ", blockAdsDuringExternalAudioSessions=" + this.blockAdsDuringExternalAudioSessions + ", allowUnsafeZone=" + this.allowUnsafeZone + ')';
    }

    public a(boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
        this.moatEnabled = z10;
        this.adFrequency = i10;
        this.adAvailabilityDataCallbackEnabled = z11;
        this.blockAdsDuringExternalAudioSessions = z12;
        this.allowUnsafeZone = z13;
    }

    public /* synthetic */ a(boolean z10, int i10, boolean z11, boolean z12, boolean z13, int i11, l lVar) {
        this((i11 & 1) != 0 ? true : z10, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? false : z12, (i11 & 16) == 0 ? z13 : false);
    }
}
