package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionEndpoints {

    @SerializedName("ad_report")
    @NotNull
    private final String adReport;

    @SerializedName("ad_tracking_disabled")
    @NotNull
    private final String adTrackingDisabled;

    @SerializedName("ad_tracking_enabled")
    @NotNull
    private final String adTrackingEnabled;

    @SerializedName("error")
    @NotNull
    private final String error;

    public SessionEndpoints(@NotNull String adTrackingEnabled, @NotNull String adTrackingDisabled, @NotNull String error, @NotNull String adReport) {
        Intrinsics.checkNotNullParameter(adTrackingEnabled, "adTrackingEnabled");
        Intrinsics.checkNotNullParameter(adTrackingDisabled, "adTrackingDisabled");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(adReport, "adReport");
        this.adTrackingEnabled = adTrackingEnabled;
        this.adTrackingDisabled = adTrackingDisabled;
        this.error = error;
        this.adReport = adReport;
    }

    public static /* synthetic */ SessionEndpoints copy$default(SessionEndpoints sessionEndpoints, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sessionEndpoints.adTrackingEnabled;
        }
        if ((i10 & 2) != 0) {
            str2 = sessionEndpoints.adTrackingDisabled;
        }
        if ((i10 & 4) != 0) {
            str3 = sessionEndpoints.error;
        }
        if ((i10 & 8) != 0) {
            str4 = sessionEndpoints.adReport;
        }
        return sessionEndpoints.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.adTrackingEnabled;
    }

    @NotNull
    public final String component2() {
        return this.adTrackingDisabled;
    }

    @NotNull
    public final String component3() {
        return this.error;
    }

    @NotNull
    public final String component4() {
        return this.adReport;
    }

    @NotNull
    public final SessionEndpoints copy(@NotNull String adTrackingEnabled, @NotNull String adTrackingDisabled, @NotNull String error, @NotNull String adReport) {
        Intrinsics.checkNotNullParameter(adTrackingEnabled, "adTrackingEnabled");
        Intrinsics.checkNotNullParameter(adTrackingDisabled, "adTrackingDisabled");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(adReport, "adReport");
        return new SessionEndpoints(adTrackingEnabled, adTrackingDisabled, error, adReport);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionEndpoints)) {
            return false;
        }
        SessionEndpoints sessionEndpoints = (SessionEndpoints) obj;
        return Intrinsics.areEqual(this.adTrackingEnabled, sessionEndpoints.adTrackingEnabled) && Intrinsics.areEqual(this.adTrackingDisabled, sessionEndpoints.adTrackingDisabled) && Intrinsics.areEqual(this.error, sessionEndpoints.error) && Intrinsics.areEqual(this.adReport, sessionEndpoints.adReport);
    }

    @NotNull
    public final String getAdReport() {
        return this.adReport;
    }

    @NotNull
    public final String getAdTrackingDisabled() {
        return this.adTrackingDisabled;
    }

    @NotNull
    public final String getAdTrackingEnabled() {
        return this.adTrackingEnabled;
    }

    @NotNull
    public final String getError() {
        return this.error;
    }

    public int hashCode() {
        return (((((this.adTrackingEnabled.hashCode() * 31) + this.adTrackingDisabled.hashCode()) * 31) + this.error.hashCode()) * 31) + this.adReport.hashCode();
    }

    @NotNull
    public String toString() {
        return "SessionEndpoints(adTrackingEnabled=" + this.adTrackingEnabled + ", adTrackingDisabled=" + this.adTrackingDisabled + ", error=" + this.error + ", adReport=" + this.adReport + ')';
    }
}
