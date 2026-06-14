package io.bidmachine;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AdPlacementConfig {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final AdFormat adFormat;

    @Nullable
    private final CustomParams customParams;

    @Nullable
    private final String placementId;

    public static final class Builder {

        @NotNull
        private final AdFormat adFormat;

        @Nullable
        private CustomParams customParams;

        @Nullable
        private String placementId;

        public Builder(@NotNull AdFormat adFormat) {
            Intrinsics.checkNotNullParameter(adFormat, "adFormat");
            this.adFormat = adFormat;
        }

        @NotNull
        public final AdPlacementConfig build() {
            return new AdPlacementConfig(this.adFormat, this.placementId, this.customParams);
        }

        @NotNull
        public final Builder withCustomParams(@Nullable CustomParams customParams) {
            this.customParams = customParams;
            return this;
        }

        @NotNull
        public final Builder withPlacementId(@Nullable String str) {
            this.placementId = str;
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Builder(@NotNull AdsFormat adsFormat) {
            Intrinsics.checkNotNullParameter(adsFormat, "adsFormat");
            AdFormat adFormat = adsFormat.toAdFormat();
            Intrinsics.checkNotNullExpressionValue(adFormat, "adsFormat.toAdFormat()");
            this(adFormat);
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        public static /* synthetic */ Builder bannerBuilder$default(Companion companion, BannerAdSize bannerAdSize, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bannerAdSize = BannerAdSize.Banner;
            }
            return companion.bannerBuilder(bannerAdSize);
        }

        public static /* synthetic */ Builder interstitialBuilder$default(Companion companion, AdContentType adContentType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                adContentType = AdContentType.All;
            }
            return companion.interstitialBuilder(adContentType);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder nativeBuilder$default(Companion companion, List DEFAULT, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                DEFAULT = MediaAssetType.DEFAULT;
                Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            }
            return companion.nativeBuilder(DEFAULT);
        }

        public static /* synthetic */ Builder rewardedBuilder$default(Companion companion, AdContentType adContentType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                adContentType = AdContentType.All;
            }
            return companion.rewardedBuilder(adContentType);
        }

        @NotNull
        public final Builder bannerBuilder() {
            return bannerBuilder$default(this, null, 1, null);
        }

        @NotNull
        public final Builder interstitialBuilder() {
            return interstitialBuilder$default(this, null, 1, null);
        }

        @NotNull
        public final Builder nativeBuilder() {
            return nativeBuilder$default(this, null, 1, null);
        }

        @NotNull
        public final Builder rewardedBuilder() {
            return rewardedBuilder$default(this, null, 1, null);
        }

        private Companion() {
        }

        @NotNull
        public final Builder bannerBuilder(@NotNull BannerAdSize bannerAdSize) {
            Intrinsics.checkNotNullParameter(bannerAdSize, "bannerAdSize");
            return new Builder(AdFormat.Companion.createBanner(bannerAdSize));
        }

        @NotNull
        public final Builder interstitialBuilder(@NotNull AdContentType adContentType) {
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            return new Builder(AdFormat.Companion.createInterstitial(adContentType));
        }

        @NotNull
        public final Builder nativeBuilder(@NotNull List<? extends MediaAssetType> mediaAssetTypes) {
            Intrinsics.checkNotNullParameter(mediaAssetTypes, "mediaAssetTypes");
            return new Builder(AdFormat.Companion.createNative(mediaAssetTypes));
        }

        @NotNull
        public final Builder rewardedBuilder(@NotNull AdContentType adContentType) {
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            return new Builder(AdFormat.Companion.createRewarded(adContentType));
        }
    }

    public AdPlacementConfig(@NotNull AdFormat adFormat, @Nullable String str, @Nullable CustomParams customParams) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        this.adFormat = adFormat;
        this.placementId = str;
        this.customParams = customParams;
    }

    @NotNull
    public static final Builder bannerBuilder() {
        return Companion.bannerBuilder();
    }

    public static /* synthetic */ AdPlacementConfig copy$default(AdPlacementConfig adPlacementConfig, AdFormat adFormat, String str, CustomParams customParams, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            adFormat = adPlacementConfig.adFormat;
        }
        if ((i10 & 2) != 0) {
            str = adPlacementConfig.placementId;
        }
        if ((i10 & 4) != 0) {
            customParams = adPlacementConfig.customParams;
        }
        return adPlacementConfig.copy(adFormat, str, customParams);
    }

    @NotNull
    public static final Builder interstitialBuilder() {
        return Companion.interstitialBuilder();
    }

    @NotNull
    public static final Builder nativeBuilder() {
        return Companion.nativeBuilder();
    }

    public static /* synthetic */ Builder newBuilder$default(AdPlacementConfig adPlacementConfig, AdFormat adFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            adFormat = adPlacementConfig.adFormat;
        }
        return adPlacementConfig.newBuilder(adFormat);
    }

    @NotNull
    public static final Builder rewardedBuilder() {
        return Companion.rewardedBuilder();
    }

    @NotNull
    public final AdFormat component1() {
        return this.adFormat;
    }

    @Nullable
    public final String component2() {
        return this.placementId;
    }

    @Nullable
    public final CustomParams component3() {
        return this.customParams;
    }

    @NotNull
    public final AdPlacementConfig copy(@NotNull AdFormat adFormat, @Nullable String str, @Nullable CustomParams customParams) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        return new AdPlacementConfig(adFormat, str, customParams);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdPlacementConfig)) {
            return false;
        }
        AdPlacementConfig adPlacementConfig = (AdPlacementConfig) obj;
        return Intrinsics.areEqual(this.adFormat, adPlacementConfig.adFormat) && Intrinsics.areEqual(this.placementId, adPlacementConfig.placementId) && Intrinsics.areEqual(this.customParams, adPlacementConfig.customParams);
    }

    @NotNull
    public final AdFormat getAdFormat() {
        return this.adFormat;
    }

    @Nullable
    public final CustomParams getCustomParams() {
        return this.customParams;
    }

    @Nullable
    public final String getPlacementId() {
        return this.placementId;
    }

    public int hashCode() {
        int iHashCode = this.adFormat.hashCode() * 31;
        String str = this.placementId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CustomParams customParams = this.customParams;
        return iHashCode2 + (customParams != null ? customParams.hashCode() : 0);
    }

    @NotNull
    public final Builder newBuilder() {
        return newBuilder$default(this, null, 1, null);
    }

    @NotNull
    public String toString() {
        return "AdPlacementConfig(adFormat=" + this.adFormat + ", placementId=" + this.placementId + ", customParams=" + this.customParams + ')';
    }

    @NotNull
    public static final Builder bannerBuilder(@NotNull BannerAdSize bannerAdSize) {
        return Companion.bannerBuilder(bannerAdSize);
    }

    @NotNull
    public static final Builder interstitialBuilder(@NotNull AdContentType adContentType) {
        return Companion.interstitialBuilder(adContentType);
    }

    @NotNull
    public static final Builder nativeBuilder(@NotNull List<? extends MediaAssetType> list) {
        return Companion.nativeBuilder(list);
    }

    @NotNull
    public static final Builder rewardedBuilder(@NotNull AdContentType adContentType) {
        return Companion.rewardedBuilder(adContentType);
    }

    @NotNull
    public final Builder newBuilder(@NotNull AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        return new Builder(adFormat).withPlacementId(this.placementId).withCustomParams(this.customParams);
    }

    public /* synthetic */ AdPlacementConfig(AdFormat adFormat, String str, CustomParams customParams, int i10, kotlin.jvm.internal.l lVar) {
        this(adFormat, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : customParams);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdPlacementConfig(@NotNull AdsFormat adsFormat, @Nullable String str, @Nullable CustomParams customParams) {
        Intrinsics.checkNotNullParameter(adsFormat, "adsFormat");
        AdFormat adFormat = adsFormat.toAdFormat();
        Intrinsics.checkNotNullExpressionValue(adFormat, "adsFormat.toAdFormat()");
        this(adFormat, str, customParams);
    }
}
