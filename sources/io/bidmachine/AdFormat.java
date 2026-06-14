package io.bidmachine;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AdFormat {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final AdsType adsType;

    public static final class Banner extends AdFormat {

        @NotNull
        private final BannerAdSize bannerAdSize;

        @NotNull
        private final Matcher matcher;

        @NotNull
        private final String remoteName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Banner(@NotNull BannerAdSize bannerAdSize) {
            super(AdsType.Banner, null);
            Intrinsics.checkNotNullParameter(bannerAdSize, "bannerAdSize");
            this.bannerAdSize = bannerAdSize;
            final AdsType adsType = getAdsType();
            this.matcher = new Matcher(adsType) { // from class: io.bidmachine.AdFormat$Banner$matcher$1
                @Override // io.bidmachine.AdFormat.Matcher
                public <T extends aa.d> boolean isMatch(@NotNull T adRequestParams, @NotNull AdContentType adContentType) {
                    Intrinsics.checkNotNullParameter(adRequestParams, "adRequestParams");
                    Intrinsics.checkNotNullParameter(adContentType, "adContentType");
                    if (adRequestParams instanceof aa.g) {
                        return Intrinsics.areEqual(this.this$0.getBannerAdSize(), BannerAdSize.Undefined) || Intrinsics.areEqual(this.this$0.getBannerAdSize().toSize(), ((aa.g) adRequestParams).getAdRequestParameters().getBannerAdSize().toSize());
                    }
                    return false;
                }
            };
            this.remoteName = Intrinsics.areEqual(bannerAdSize, BannerAdSize.Leaderboard) ? "banner_728x90" : Intrinsics.areEqual(bannerAdSize, BannerAdSize.MediumRectangle) ? "banner_300x250" : Intrinsics.areEqual(bannerAdSize, BannerAdSize.Banner) ? "banner_320x50" : "banner";
        }

        public static /* synthetic */ Banner copy$default(Banner banner, BannerAdSize bannerAdSize, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bannerAdSize = banner.bannerAdSize;
            }
            return banner.copy(bannerAdSize);
        }

        @NotNull
        public final BannerAdSize component1() {
            return this.bannerAdSize;
        }

        @NotNull
        public final Banner copy(@NotNull BannerAdSize bannerAdSize) {
            Intrinsics.checkNotNullParameter(bannerAdSize, "bannerAdSize");
            return new Banner(bannerAdSize);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Banner) && Intrinsics.areEqual(this.bannerAdSize, ((Banner) obj).bannerAdSize);
        }

        @NotNull
        public final BannerAdSize getBannerAdSize() {
            return this.bannerAdSize;
        }

        @Override // io.bidmachine.AdFormat
        @NotNull
        public Matcher getMatcher$bidmachine_android_sdk_bh_3_5_0() {
            return this.matcher;
        }

        @Override // io.bidmachine.AdFormat
        @NotNull
        public String getRemoteName() {
            return this.remoteName;
        }

        public int hashCode() {
            return this.bannerAdSize.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(bannerAdSize=" + this.bannerAdSize + ')';
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final AdFormat byRemoteName(@NotNull String remoteName) {
            Intrinsics.checkNotNullParameter(remoteName, "remoteName");
            switch (remoteName.hashCode()) {
                case -1396342996:
                    if (remoteName.equals("banner")) {
                        return createBanner(BannerAdSize.Undefined);
                    }
                    return null;
                case -1364000502:
                    if (remoteName.equals("rewarded_video")) {
                        return createRewarded(AdContentType.Video);
                    }
                    return null;
                case -1052618729:
                    if (remoteName.equals("native")) {
                        List<MediaAssetType> DEFAULT = MediaAssetType.DEFAULT;
                        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
                        return createNative(DEFAULT);
                    }
                    return null;
                case -421482955:
                    if (remoteName.equals("banner_320x50")) {
                        return createBanner(BannerAdSize.Banner);
                    }
                    return null;
                case -306727899:
                    if (remoteName.equals("banner_728x90")) {
                        return createBanner(BannerAdSize.Leaderboard);
                    }
                    return null;
                case -239580146:
                    if (remoteName.equals("rewarded")) {
                        return createRewarded(AdContentType.All);
                    }
                    return null;
                case -238330699:
                    if (remoteName.equals("banner_300x250")) {
                        return createBanner(BannerAdSize.MediumRectangle);
                    }
                    return null;
                case 302042536:
                    if (remoteName.equals("interstitial_video")) {
                        return createInterstitial(AdContentType.Video);
                    }
                    return null;
                case 589853631:
                    if (remoteName.equals("rewarded_static")) {
                        return createRewarded(AdContentType.Static);
                    }
                    return null;
                case 604727084:
                    if (remoteName.equals("interstitial")) {
                        return createInterstitial(AdContentType.All);
                    }
                    return null;
                case 697580257:
                    if (remoteName.equals("interstitial_static")) {
                        return createInterstitial(AdContentType.Static);
                    }
                    return null;
                default:
                    return null;
            }
        }

        @NotNull
        public final AdFormat createBanner(@NotNull BannerAdSize bannerAdSize) {
            Intrinsics.checkNotNullParameter(bannerAdSize, "bannerAdSize");
            return new Banner(bannerAdSize);
        }

        @NotNull
        public final AdFormat createInterstitial(@NotNull AdContentType adContentType) {
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            return new Interstitial(adContentType);
        }

        @NotNull
        public final AdFormat createNative(@NotNull List<? extends MediaAssetType> mediaAssetTypes) {
            Intrinsics.checkNotNullParameter(mediaAssetTypes, "mediaAssetTypes");
            return new Native(mediaAssetTypes);
        }

        @NotNull
        public final AdFormat createRewarded(@NotNull AdContentType adContentType) {
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            return new Rewarded(adContentType);
        }

        private Companion() {
        }
    }

    public static final class Interstitial extends AdFormat {

        @NotNull
        private final AdContentType adContentType;

        @NotNull
        private final Matcher matcher;

        @NotNull
        private final String remoteName;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AdContentType.values().length];
                try {
                    iArr[AdContentType.Video.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AdContentType.Static.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Interstitial(@NotNull AdContentType adContentType) {
            super(AdsType.Interstitial, null);
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            this.adContentType = adContentType;
            final AdsType adsType = getAdsType();
            this.matcher = new Matcher(adsType) { // from class: io.bidmachine.AdFormat$Interstitial$matcher$1
                @Override // io.bidmachine.AdFormat.Matcher
                public <T extends aa.d> boolean isMatch(@NotNull T adRequestParams, @NotNull AdContentType adContentType2) {
                    Intrinsics.checkNotNullParameter(adRequestParams, "adRequestParams");
                    Intrinsics.checkNotNullParameter(adContentType2, "adContentType");
                    AdContentType adContentType3 = this.this$0.getAdContentType();
                    return adContentType3 == AdContentType.All || adContentType3 == adContentType2;
                }
            };
            int i10 = WhenMappings.$EnumSwitchMapping$0[adContentType.ordinal()];
            this.remoteName = i10 != 1 ? i10 != 2 ? "interstitial" : "interstitial_static" : "interstitial_video";
        }

        public static /* synthetic */ Interstitial copy$default(Interstitial interstitial, AdContentType adContentType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                adContentType = interstitial.adContentType;
            }
            return interstitial.copy(adContentType);
        }

        @NotNull
        public final AdContentType component1() {
            return this.adContentType;
        }

        @NotNull
        public final Interstitial copy(@NotNull AdContentType adContentType) {
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            return new Interstitial(adContentType);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Interstitial) && this.adContentType == ((Interstitial) obj).adContentType;
        }

        @NotNull
        public final AdContentType getAdContentType() {
            return this.adContentType;
        }

        @Override // io.bidmachine.AdFormat
        @NotNull
        public Matcher getMatcher$bidmachine_android_sdk_bh_3_5_0() {
            return this.matcher;
        }

        @Override // io.bidmachine.AdFormat
        @NotNull
        public String getRemoteName() {
            return this.remoteName;
        }

        public int hashCode() {
            return this.adContentType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Interstitial(adContentType=" + this.adContentType + ')';
        }
    }

    public static abstract class Matcher {

        @NotNull
        private final AdsType adsType;

        public Matcher(@NotNull AdsType adsType) {
            Intrinsics.checkNotNullParameter(adsType, "adsType");
            this.adsType = adsType;
        }

        public abstract <T extends aa.d> boolean isMatch(@NotNull T t10, @NotNull AdContentType adContentType);

        public final <T extends aa.d> boolean isMatch(@NotNull AdsType adsType, @NotNull T adRequestParams, @NotNull AdContentType adContentType) {
            Intrinsics.checkNotNullParameter(adsType, "adsType");
            Intrinsics.checkNotNullParameter(adRequestParams, "adRequestParams");
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            return adsType == this.adsType && isMatch(adRequestParams, adContentType);
        }
    }

    public static final class Native extends AdFormat {

        @NotNull
        private final Matcher matcher;

        @NotNull
        private final List<MediaAssetType> mediaAssetTypes;

        @NotNull
        private final String remoteName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Native(@NotNull List<? extends MediaAssetType> mediaAssetTypes) {
            super(AdsType.Native, null);
            Intrinsics.checkNotNullParameter(mediaAssetTypes, "mediaAssetTypes");
            this.mediaAssetTypes = mediaAssetTypes;
            final AdsType adsType = getAdsType();
            this.matcher = new Matcher(adsType) { // from class: io.bidmachine.AdFormat$Native$matcher$1
                @Override // io.bidmachine.AdFormat.Matcher
                public <T extends aa.d> boolean isMatch(@NotNull T adRequestParams, @NotNull AdContentType adContentType) {
                    Intrinsics.checkNotNullParameter(adRequestParams, "adRequestParams");
                    Intrinsics.checkNotNullParameter(adContentType, "adContentType");
                    return true;
                }
            };
            this.remoteName = "native";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Native copy$default(Native r02, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = r02.mediaAssetTypes;
            }
            return r02.copy(list);
        }

        @NotNull
        public final List<MediaAssetType> component1() {
            return this.mediaAssetTypes;
        }

        @NotNull
        public final Native copy(@NotNull List<? extends MediaAssetType> mediaAssetTypes) {
            Intrinsics.checkNotNullParameter(mediaAssetTypes, "mediaAssetTypes");
            return new Native(mediaAssetTypes);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Native) && Intrinsics.areEqual(this.mediaAssetTypes, ((Native) obj).mediaAssetTypes);
        }

        @Override // io.bidmachine.AdFormat
        @NotNull
        public Matcher getMatcher$bidmachine_android_sdk_bh_3_5_0() {
            return this.matcher;
        }

        @NotNull
        public final List<MediaAssetType> getMediaAssetTypes() {
            return this.mediaAssetTypes;
        }

        @Override // io.bidmachine.AdFormat
        @NotNull
        public String getRemoteName() {
            return this.remoteName;
        }

        public int hashCode() {
            return this.mediaAssetTypes.hashCode();
        }

        @NotNull
        public String toString() {
            return "Native(mediaAssetTypes=" + this.mediaAssetTypes + ')';
        }
    }

    public static final class Rewarded extends AdFormat {

        @NotNull
        private final AdContentType adContentType;

        @NotNull
        private final Matcher matcher;

        @NotNull
        private final String remoteName;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AdContentType.values().length];
                try {
                    iArr[AdContentType.Video.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AdContentType.Static.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rewarded(@NotNull AdContentType adContentType) {
            super(AdsType.Rewarded, null);
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            this.adContentType = adContentType;
            final AdsType adsType = getAdsType();
            this.matcher = new Matcher(adsType) { // from class: io.bidmachine.AdFormat$Rewarded$matcher$1
                @Override // io.bidmachine.AdFormat.Matcher
                public <T extends aa.d> boolean isMatch(@NotNull T adRequestParams, @NotNull AdContentType adContentType2) {
                    Intrinsics.checkNotNullParameter(adRequestParams, "adRequestParams");
                    Intrinsics.checkNotNullParameter(adContentType2, "adContentType");
                    AdContentType adContentType3 = this.this$0.getAdContentType();
                    return adContentType3 == AdContentType.All || adContentType3 == adContentType2;
                }
            };
            int i10 = WhenMappings.$EnumSwitchMapping$0[adContentType.ordinal()];
            this.remoteName = i10 != 1 ? i10 != 2 ? "rewarded" : "rewarded_static" : "rewarded_video";
        }

        public static /* synthetic */ Rewarded copy$default(Rewarded rewarded, AdContentType adContentType, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                adContentType = rewarded.adContentType;
            }
            return rewarded.copy(adContentType);
        }

        @NotNull
        public final AdContentType component1() {
            return this.adContentType;
        }

        @NotNull
        public final Rewarded copy(@NotNull AdContentType adContentType) {
            Intrinsics.checkNotNullParameter(adContentType, "adContentType");
            return new Rewarded(adContentType);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Rewarded) && this.adContentType == ((Rewarded) obj).adContentType;
        }

        @NotNull
        public final AdContentType getAdContentType() {
            return this.adContentType;
        }

        @Override // io.bidmachine.AdFormat
        @NotNull
        public Matcher getMatcher$bidmachine_android_sdk_bh_3_5_0() {
            return this.matcher;
        }

        @Override // io.bidmachine.AdFormat
        @NotNull
        public String getRemoteName() {
            return this.remoteName;
        }

        public int hashCode() {
            return this.adContentType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Rewarded(adContentType=" + this.adContentType + ')';
        }
    }

    public /* synthetic */ AdFormat(AdsType adsType, kotlin.jvm.internal.l lVar) {
        this(adsType);
    }

    @Nullable
    public static final AdFormat byRemoteName(@NotNull String str) {
        return Companion.byRemoteName(str);
    }

    @NotNull
    public static final AdFormat createBanner(@NotNull BannerAdSize bannerAdSize) {
        return Companion.createBanner(bannerAdSize);
    }

    @NotNull
    public static final AdFormat createInterstitial(@NotNull AdContentType adContentType) {
        return Companion.createInterstitial(adContentType);
    }

    @NotNull
    public static final AdFormat createNative(@NotNull List<? extends MediaAssetType> list) {
        return Companion.createNative(list);
    }

    @NotNull
    public static final AdFormat createRewarded(@NotNull AdContentType adContentType) {
        return Companion.createRewarded(adContentType);
    }

    @NotNull
    public final AdsType getAdsType() {
        return this.adsType;
    }

    @NotNull
    public abstract Matcher getMatcher$bidmachine_android_sdk_bh_3_5_0();

    @NotNull
    public abstract String getRemoteName();

    public final <T extends aa.d> boolean isMatch(@NotNull AdsType adsType, @NotNull T adRequestParams, @NotNull AdContentType adContentType) {
        Intrinsics.checkNotNullParameter(adsType, "adsType");
        Intrinsics.checkNotNullParameter(adRequestParams, "adRequestParams");
        Intrinsics.checkNotNullParameter(adContentType, "adContentType");
        return getMatcher$bidmachine_android_sdk_bh_3_5_0().isMatch(adsType, adRequestParams, adContentType);
    }

    private AdFormat(AdsType adsType) {
        this.adsType = adsType;
    }
}
