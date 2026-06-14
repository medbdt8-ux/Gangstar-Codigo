package com.audiomob.sdk.data.models;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AdConfiguration {

    @NotNull
    private CountdownConfiguration countdownConfiguration;

    @NotNull
    private ReportAdConfiguration reportAdConfiguration;

    public AdConfiguration(@NotNull CountdownConfiguration countdownConfiguration, @NotNull ReportAdConfiguration reportAdConfiguration) {
        Intrinsics.checkNotNullParameter(countdownConfiguration, "countdownConfiguration");
        Intrinsics.checkNotNullParameter(reportAdConfiguration, "reportAdConfiguration");
        this.countdownConfiguration = countdownConfiguration;
        this.reportAdConfiguration = reportAdConfiguration;
    }

    @NotNull
    public final CountdownConfiguration getCountdownConfiguration() {
        return this.countdownConfiguration;
    }

    @NotNull
    public final ReportAdConfiguration getReportAdConfiguration() {
        return this.reportAdConfiguration;
    }

    public final void setCountdownConfiguration(@NotNull CountdownConfiguration countdownConfiguration) {
        Intrinsics.checkNotNullParameter(countdownConfiguration, "<set-?>");
        this.countdownConfiguration = countdownConfiguration;
    }

    public final void setReportAdConfiguration(@NotNull ReportAdConfiguration reportAdConfiguration) {
        Intrinsics.checkNotNullParameter(reportAdConfiguration, "<set-?>");
        this.reportAdConfiguration = reportAdConfiguration;
    }
}
