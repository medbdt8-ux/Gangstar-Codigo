package com.audiomob.sdk.data.responses;

import com.audiomob.sdk.data.models.Ecpm;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionAdUnitConfig {

    @SerializedName("available")
    private final boolean available;

    @SerializedName("caching_enabled")
    private final boolean cachingEnabled;

    @SerializedName("ecpm")
    @NotNull
    private final Ecpm ecpm;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f10352id;

    public SessionAdUnitConfig(@NotNull String id2, boolean z10, boolean z11, @NotNull Ecpm ecpm) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(ecpm, "ecpm");
        this.f10352id = id2;
        this.available = z10;
        this.cachingEnabled = z11;
        this.ecpm = ecpm;
    }

    public static /* synthetic */ SessionAdUnitConfig copy$default(SessionAdUnitConfig sessionAdUnitConfig, String str, boolean z10, boolean z11, Ecpm ecpm, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sessionAdUnitConfig.f10352id;
        }
        if ((i10 & 2) != 0) {
            z10 = sessionAdUnitConfig.available;
        }
        if ((i10 & 4) != 0) {
            z11 = sessionAdUnitConfig.cachingEnabled;
        }
        if ((i10 & 8) != 0) {
            ecpm = sessionAdUnitConfig.ecpm;
        }
        return sessionAdUnitConfig.copy(str, z10, z11, ecpm);
    }

    @NotNull
    public final String component1() {
        return this.f10352id;
    }

    public final boolean component2() {
        return this.available;
    }

    public final boolean component3() {
        return this.cachingEnabled;
    }

    @NotNull
    public final Ecpm component4() {
        return this.ecpm;
    }

    @NotNull
    public final SessionAdUnitConfig copy(@NotNull String id2, boolean z10, boolean z11, @NotNull Ecpm ecpm) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(ecpm, "ecpm");
        return new SessionAdUnitConfig(id2, z10, z11, ecpm);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionAdUnitConfig)) {
            return false;
        }
        SessionAdUnitConfig sessionAdUnitConfig = (SessionAdUnitConfig) obj;
        return Intrinsics.areEqual(this.f10352id, sessionAdUnitConfig.f10352id) && this.available == sessionAdUnitConfig.available && this.cachingEnabled == sessionAdUnitConfig.cachingEnabled && Intrinsics.areEqual(this.ecpm, sessionAdUnitConfig.ecpm);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getCachingEnabled() {
        return this.cachingEnabled;
    }

    @NotNull
    public final Ecpm getEcpm() {
        return this.ecpm;
    }

    @NotNull
    public final String getId() {
        return this.f10352id;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = this.f10352id.hashCode() * 31;
        boolean z10 = this.available;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        int i10 = (iHashCode + r12) * 31;
        boolean z11 = this.cachingEnabled;
        return ((i10 + (z11 ? 1 : z11)) * 31) + this.ecpm.hashCode();
    }

    @NotNull
    public String toString() {
        return "SessionAdUnitConfig(id=" + this.f10352id + ", available=" + this.available + ", cachingEnabled=" + this.cachingEnabled + ", ecpm=" + this.ecpm + ')';
    }
}
