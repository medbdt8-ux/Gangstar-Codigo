package com.audiomob.sdk.data.models;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class RewardedBannerAdConfiguration extends AdConfiguration {

    @NotNull
    private BannerConfiguration bannerConfiguration;

    @NotNull
    private UnmutePromptConfiguration unmutePrompt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedBannerAdConfiguration(@NotNull BannerConfiguration banner, @NotNull UnmutePromptConfiguration unmutePrompt, @NotNull CountdownConfiguration countdownConfiguration, @NotNull ReportAdConfiguration reportAdConfiguration) {
        super(countdownConfiguration, reportAdConfiguration);
        Intrinsics.checkNotNullParameter(banner, "banner");
        Intrinsics.checkNotNullParameter(unmutePrompt, "unmutePrompt");
        Intrinsics.checkNotNullParameter(countdownConfiguration, "countdownConfiguration");
        Intrinsics.checkNotNullParameter(reportAdConfiguration, "reportAdConfiguration");
        this.unmutePrompt = unmutePrompt;
        this.bannerConfiguration = banner;
    }

    @NotNull
    public final BannerConfiguration getBannerConfiguration() {
        return this.bannerConfiguration;
    }

    @NotNull
    public final UnmutePromptConfiguration getUnmutePrompt() {
        return this.unmutePrompt;
    }

    public final void setBannerConfiguration(@NotNull BannerConfiguration bannerConfiguration) {
        Intrinsics.checkNotNullParameter(bannerConfiguration, "<set-?>");
        this.bannerConfiguration = bannerConfiguration;
    }

    public final void setUnmutePrompt(@NotNull UnmutePromptConfiguration unmutePromptConfiguration) {
        Intrinsics.checkNotNullParameter(unmutePromptConfiguration, "<set-?>");
        this.unmutePrompt = unmutePromptConfiguration;
    }
}
