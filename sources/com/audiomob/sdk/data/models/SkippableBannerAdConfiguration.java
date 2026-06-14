package com.audiomob.sdk.data.models;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SkippableBannerAdConfiguration extends AdConfiguration {

    @NotNull
    private BannerConfiguration bannerConfiguration;

    @NotNull
    private View muteButton;

    @NotNull
    private View skipButton;

    @NotNull
    private View unmuteButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkippableBannerAdConfiguration(@NotNull BannerConfiguration banner, @NotNull CountdownConfiguration countdownConfiguration, @NotNull ReportAdConfiguration reportAdConfiguration, @NotNull View skipButton, @NotNull View muteButton, @NotNull View unmuteButton) {
        super(countdownConfiguration, reportAdConfiguration);
        Intrinsics.checkNotNullParameter(banner, "banner");
        Intrinsics.checkNotNullParameter(countdownConfiguration, "countdownConfiguration");
        Intrinsics.checkNotNullParameter(reportAdConfiguration, "reportAdConfiguration");
        Intrinsics.checkNotNullParameter(skipButton, "skipButton");
        Intrinsics.checkNotNullParameter(muteButton, "muteButton");
        Intrinsics.checkNotNullParameter(unmuteButton, "unmuteButton");
        this.skipButton = skipButton;
        this.muteButton = muteButton;
        this.unmuteButton = unmuteButton;
        this.bannerConfiguration = banner;
    }

    @NotNull
    public final BannerConfiguration getBannerConfiguration() {
        return this.bannerConfiguration;
    }

    @NotNull
    public final View getMuteButton() {
        return this.muteButton;
    }

    @NotNull
    public final View getSkipButton() {
        return this.skipButton;
    }

    @NotNull
    public final View getUnmuteButton() {
        return this.unmuteButton;
    }

    public final void setBannerConfiguration(@NotNull BannerConfiguration bannerConfiguration) {
        Intrinsics.checkNotNullParameter(bannerConfiguration, "<set-?>");
        this.bannerConfiguration = bannerConfiguration;
    }

    public final void setMuteButton(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.muteButton = view;
    }

    public final void setSkipButton(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.skipButton = view;
    }

    public final void setUnmuteButton(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.unmuteButton = view;
    }
}
