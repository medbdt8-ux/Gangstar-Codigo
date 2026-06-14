package com.audiomob.sdk.data.models;

import android.widget.ProgressBar;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class CountdownConfiguration {

    @NotNull
    private TextView countdownText;

    @NotNull
    private ProgressBar timerFill;

    public CountdownConfiguration(@NotNull TextView countdownText, @NotNull ProgressBar timerFill) {
        Intrinsics.checkNotNullParameter(countdownText, "countdownText");
        Intrinsics.checkNotNullParameter(timerFill, "timerFill");
        this.countdownText = countdownText;
        this.timerFill = timerFill;
    }

    @NotNull
    public final TextView getCountdownText() {
        return this.countdownText;
    }

    @NotNull
    public final ProgressBar getTimerFill() {
        return this.timerFill;
    }

    public final void setCountdownText(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.countdownText = textView;
    }

    public final void setTimerFill(@NotNull ProgressBar progressBar) {
        Intrinsics.checkNotNullParameter(progressBar, "<set-?>");
        this.timerFill = progressBar;
    }
}
