package com.audiomob.sdk.data.models;

import android.view.ViewGroup;
import com.audiomob.sdk.data.enums.BannerSize;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class BannerConfiguration {

    @NotNull
    private final ViewGroup bannerContainer;

    @NotNull
    private final BannerSize bannerSize;

    public BannerConfiguration(@NotNull BannerSize bannerSize, @NotNull ViewGroup bannerContainer) {
        Intrinsics.checkNotNullParameter(bannerSize, "bannerSize");
        Intrinsics.checkNotNullParameter(bannerContainer, "bannerContainer");
        this.bannerSize = bannerSize;
        this.bannerContainer = bannerContainer;
    }

    public static /* synthetic */ BannerConfiguration copy$default(BannerConfiguration bannerConfiguration, BannerSize bannerSize, ViewGroup viewGroup, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bannerSize = bannerConfiguration.bannerSize;
        }
        if ((i10 & 2) != 0) {
            viewGroup = bannerConfiguration.bannerContainer;
        }
        return bannerConfiguration.copy(bannerSize, viewGroup);
    }

    @NotNull
    public final BannerSize component1() {
        return this.bannerSize;
    }

    @NotNull
    public final ViewGroup component2() {
        return this.bannerContainer;
    }

    @NotNull
    public final BannerConfiguration copy(@NotNull BannerSize bannerSize, @NotNull ViewGroup bannerContainer) {
        Intrinsics.checkNotNullParameter(bannerSize, "bannerSize");
        Intrinsics.checkNotNullParameter(bannerContainer, "bannerContainer");
        return new BannerConfiguration(bannerSize, bannerContainer);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerConfiguration)) {
            return false;
        }
        BannerConfiguration bannerConfiguration = (BannerConfiguration) obj;
        return this.bannerSize == bannerConfiguration.bannerSize && Intrinsics.areEqual(this.bannerContainer, bannerConfiguration.bannerContainer);
    }

    @NotNull
    public final ViewGroup getBannerContainer() {
        return this.bannerContainer;
    }

    @NotNull
    public final BannerSize getBannerSize() {
        return this.bannerSize;
    }

    public int hashCode() {
        return (this.bannerSize.hashCode() * 31) + this.bannerContainer.hashCode();
    }

    @NotNull
    public String toString() {
        return "BannerConfiguration(bannerSize=" + this.bannerSize + ", bannerContainer=" + this.bannerContainer + ')';
    }
}
