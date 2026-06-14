package com.audiomob.sdk.data.models;

import android.widget.Button;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ReportAdConfiguration {

    @NotNull
    private ImageView infoIcon;

    @NotNull
    private Button reportAdButton;

    public ReportAdConfiguration(@NotNull ImageView infoIcon, @NotNull Button reportAdButton) {
        Intrinsics.checkNotNullParameter(infoIcon, "infoIcon");
        Intrinsics.checkNotNullParameter(reportAdButton, "reportAdButton");
        this.infoIcon = infoIcon;
        this.reportAdButton = reportAdButton;
    }

    @NotNull
    public final ImageView getInfoIcon() {
        return this.infoIcon;
    }

    @NotNull
    public final Button getReportAdButton() {
        return this.reportAdButton;
    }

    public final void setInfoIcon(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.infoIcon = imageView;
    }

    public final void setReportAdButton(@NotNull Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.reportAdButton = button;
    }
}
