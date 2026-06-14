package io.bidmachine;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.adcom.NativeDataAssetType;
import com.explorestack.protobuf.adcom.NativeImageAssetType;
import com.explorestack.protobuf.adcom.Placement;
import com.explorestack.protobuf.adcom.SizeUnit;
import com.explorestack.protobuf.adcom.VideoCreativeType;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.AdContentType;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdsType;
import io.bidmachine.ApiRequest;
import io.bidmachine.Constants;
import io.bidmachine.ContextProvider;
import io.bidmachine.MediaAssetType;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkConfig;
import io.bidmachine.core.Logger;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingAd;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes9.dex */
public enum AdsType {
    Banner("banner", new ApiRequest.ApiAuctionDataBinder(), new b7.o[]{new b7.b(false) { // from class: io.bidmachine.AdsType.a
        @Override // b7.b, b7.h
        public Size getSize(@NonNull ContextProvider contextProvider, @NonNull aa.g gVar) {
            return gVar.getAdRequestParameters().getBannerAdSize().toSize();
        }
    }}),
    Interstitial("interstitial", new ApiRequest.ApiAuctionDataBinder(), new b7.o[]{new b7.b(true), new b7.q(true)}),
    Rewarded("rewarded", new ApiRequest.ApiAuctionDataBinder(), new b7.o[]{new b7.b(true), new b7.q(false)}),
    Native("native", new ApiRequest.ApiAuctionDataBinder(), new b7.o[]{new b7.o() { // from class: b7.m

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder f4934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder f4935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder f4936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder f4937f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder f4938g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder f4939h;

        static {
            Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder builderNewBuilder = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder();
            f4934c = builderNewBuilder;
            builderNewBuilder.setId(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
            builderNewBuilder.setReq(true);
            builderNewBuilder.setTitle(Placement.DisplayPlacement.NativeFormat.AssetFormat.TitleAssetFormat.newBuilder().setLen(104).build());
            Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder builderNewBuilder2 = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder();
            f4935d = builderNewBuilder2;
            builderNewBuilder2.setId(127);
            builderNewBuilder2.setReq(true);
            builderNewBuilder2.setData(Placement.DisplayPlacement.NativeFormat.AssetFormat.DataAssetFormat.newBuilder().setType(NativeDataAssetType.NATIVE_DATA_ASSET_TYPE_DESC).build());
            Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder builderNewBuilder3 = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder();
            f4936e = builderNewBuilder3;
            builderNewBuilder3.setId(8);
            builderNewBuilder3.setReq(true);
            builderNewBuilder3.setData(Placement.DisplayPlacement.NativeFormat.AssetFormat.DataAssetFormat.newBuilder().setType(NativeDataAssetType.NATIVE_DATA_ASSET_TYPE_CTA_TEXT).build());
            Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder builderNewBuilder4 = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder();
            f4937f = builderNewBuilder4;
            builderNewBuilder4.setId(7);
            builderNewBuilder4.setReq(false);
            builderNewBuilder4.setData(Placement.DisplayPlacement.NativeFormat.AssetFormat.DataAssetFormat.newBuilder().setType(NativeDataAssetType.NATIVE_DATA_ASSET_TYPE_RATING).build());
            Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder builderNewBuilder5 = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder();
            f4938g = builderNewBuilder5;
            builderNewBuilder5.setId(101);
            builderNewBuilder5.setReq(false);
            Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder builderNewBuilder6 = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder();
            f4939h = builderNewBuilder6;
            builderNewBuilder6.setId(102);
            builderNewBuilder6.setReq(false);
        }

        {
            AdContentType adContentType = AdContentType.All;
        }

        static Placement.DisplayPlacement.NativeFormat.AssetFormat f(aa.n nVar) {
            Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder builderNewBuilder = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder();
            builderNewBuilder.setId(124);
            builderNewBuilder.setReq(nVar.getAdRequestParameters().containsAssetType(MediaAssetType.Icon));
            builderNewBuilder.setImg(Placement.DisplayPlacement.NativeFormat.AssetFormat.ImageAssetFormat.newBuilder().setType(NativeImageAssetType.NATIVE_IMAGE_ASSET_TYPE_ICON_IMAGE).addAllMime(Arrays.asList(Constants.IMAGE_MIME_TYPES)).build());
            return builderNewBuilder.build();
        }

        static Placement.DisplayPlacement.NativeFormat.AssetFormat g(aa.n nVar) {
            Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder builderNewBuilder = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder();
            builderNewBuilder.setId(128);
            builderNewBuilder.setReq(nVar.getAdRequestParameters().containsAssetType(MediaAssetType.Image));
            builderNewBuilder.setImg(Placement.DisplayPlacement.NativeFormat.AssetFormat.ImageAssetFormat.newBuilder().setType(NativeImageAssetType.NATIVE_IMAGE_ASSET_TYPE_MAIN_IMAGE).addAllMime(Arrays.asList(Constants.IMAGE_MIME_TYPES)).build());
            return builderNewBuilder.build();
        }

        static Placement.DisplayPlacement.NativeFormat.AssetFormat h(aa.n nVar) {
            Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder builderNewBuilder = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder();
            builderNewBuilder.setId(4);
            builderNewBuilder.setReq(nVar.getAdRequestParameters().containsAssetType(MediaAssetType.Video));
            builderNewBuilder.setVideo(Placement.VideoPlacement.newBuilder().setSkip(false).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_2_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_3_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_WRAPPER_2_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_WRAPPER_3_0).addAllMime(Arrays.asList(Constants.VIDEO_MIME_TYPES)).setMinbitr(56).setMaxbitr(4096).setMindur(5).setMaxdur(30).setLinearValue(1).build());
            return builderNewBuilder.build();
        }

        @Override // b7.o
        @Nullable
        public b9.b createAdObjectParams(@NonNull Ad ad2) {
            b9.b bVarB = b(ad2);
            return (bVarB == null && ad2.hasDisplay() && ad2.getDisplay().hasNative()) ? new l(ad2) : bVarB;
        }

        @Override // b7.o
        @NonNull
        public /* bridge */ /* synthetic */ Message.Builder createPlacement(@NonNull ContextProvider contextProvider, @NonNull aa.d dVar, @NonNull AdsType adsType, @NonNull Collection collection, @NonNull List list, @Nullable AdPlacementConfig adPlacementConfig, int i10) throws Exception {
            return createPlacement(contextProvider, (aa.n) dVar, adsType, (Collection<NetworkConfig>) collection, (List<NetworkAdUnit>) list, adPlacementConfig, i10);
        }

        @NonNull
        public Message.Builder createPlacement(@NonNull ContextProvider contextProvider, @NonNull aa.n nVar, @NonNull AdsType adsType, @NonNull Collection<NetworkConfig> collection, @NonNull List<NetworkAdUnit> list, @Nullable AdPlacementConfig adPlacementConfig, int i10) throws Exception {
            Placement.DisplayPlacement.Builder builderAddAllMime = Placement.DisplayPlacement.newBuilder().setInstl(false).setUnit(SizeUnit.SIZE_UNIT_DIPS).addAllMime(Arrays.asList(Constants.IMAGE_MIME_TYPES)).addAllMime(Arrays.asList(Constants.VIDEO_MIME_TYPES));
            Placement.DisplayPlacement.NativeFormat.Builder builderNewBuilder = Placement.DisplayPlacement.NativeFormat.newBuilder();
            builderNewBuilder.addAsset(f4934c);
            builderNewBuilder.addAsset(f4935d);
            builderNewBuilder.addAsset(f4936e);
            builderNewBuilder.addAsset(f4937f);
            builderNewBuilder.addAsset(f(nVar));
            builderNewBuilder.addAsset(g(nVar));
            builderNewBuilder.addAsset(h(nVar));
            builderNewBuilder.addAsset(f4938g);
            builderNewBuilder.addAsset(f4939h);
            builderAddAllMime.setNativefmt(builderNewBuilder);
            HeaderBiddingPlacement.Builder builderC = c(contextProvider, nVar, adsType, collection, list, i10);
            if (adPlacementConfig == null && builderC != null) {
                builderAddAllMime.addExtProto(Any.pack(builderC.build()));
            } else if (adPlacementConfig != null) {
                builderAddAllMime.addExtProto(Any.pack(d(adPlacementConfig, builderC)));
            }
            return builderAddAllMime;
        }
    }});


    @NonNull
    private final ApiRequest.ApiAuctionDataBinder binder;

    @NonNull
    private final String name;

    @NonNull
    private final b7.o[] placementBuilders;

    @NonNull
    private final Executor placementCreateExecutor = Executors.newFixedThreadPool(Math.max(8, Runtime.getRuntime().availableProcessors() * 4));

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b7.o f55375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContextProvider f55376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ aa.d f55377c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Collection f55378e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List f55379f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ AdPlacementConfig f55380g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f55381h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f55382i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f55383j;

        b(b7.o oVar, ContextProvider contextProvider, aa.d dVar, Collection collection, List list, AdPlacementConfig adPlacementConfig, int i10, List list2, CountDownLatch countDownLatch) {
            this.f55375a = oVar;
            this.f55376b = contextProvider;
            this.f55377c = dVar;
            this.f55378e = collection;
            this.f55379f = list;
            this.f55380g = adPlacementConfig;
            this.f55381h = i10;
            this.f55382i = list2;
            this.f55383j = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Message.Builder builderCreatePlacement = this.f55375a.createPlacement(this.f55376b, this.f55377c, AdsType.this, this.f55378e, this.f55379f, this.f55380g, this.f55381h);
                synchronized (this.f55382i) {
                    this.f55382i.add(builderCreatePlacement);
                }
                this.f55383j.countDown();
            } catch (Exception e10) {
                Logger.w(e10);
                this.f55383j.countDown();
            }
        }
    }

    AdsType(@NonNull String str, @NonNull ApiRequest.ApiAuctionDataBinder apiAuctionDataBinder, @NonNull b7.o[] oVarArr) {
        this.name = str;
        this.binder = apiAuctionDataBinder;
        this.placementBuilders = oVarArr;
    }

    void collectPlacements(@NonNull ContextProvider contextProvider, @NonNull AdRequest adRequest, @NonNull aa.d dVar, @NonNull Collection<NetworkConfig> collection, @NonNull List<Message.Builder> list, @NonNull List<NetworkAdUnit> list2, @Nullable AdPlacementConfig adPlacementConfig, int i10) {
        b7.o[] oVarArr;
        AdsType adsType = this;
        CountDownLatch countDownLatch = new CountDownLatch(adsType.placementBuilders.length);
        b7.o[] oVarArr2 = adsType.placementBuilders;
        int length = oVarArr2.length;
        int i11 = 0;
        while (i11 < length) {
            b7.o oVar = oVarArr2[i11];
            if (adRequest.isPlacementBuilderMatch(oVar)) {
                oVarArr = oVarArr2;
                adsType.placementCreateExecutor.execute(new b(oVar, contextProvider, dVar, collection, list2, adPlacementConfig, i10, list, countDownLatch));
            } else {
                oVarArr = oVarArr2;
                countDownLatch.countDown();
            }
            i11++;
            adsType = this;
            oVarArr2 = oVarArr;
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e10) {
            Logger.w(e10);
        }
    }

    @Nullable
    b9.b createAdObjectParams(@NonNull Ad ad2) {
        for (b7.o oVar : this.placementBuilders) {
            b9.b bVarCreateAdObjectParams = oVar.createAdObjectParams(ad2);
            if (bVarCreateAdObjectParams != null) {
                return bVarCreateAdObjectParams;
            }
        }
        return null;
    }

    @Nullable
    NetworkAdapter findNetworkAdapter(@NonNull Ad ad2) {
        HeaderBiddingAd headerBiddingAdObtainHeaderBiddingAd = obtainHeaderBiddingAd(ad2);
        NetworkAdapter adapter = headerBiddingAdObtainHeaderBiddingAd != null ? NetworkRegistry.getAdapter(headerBiddingAdObtainHeaderBiddingAd.getBidder()) : null;
        return adapter == null ? this == Native ? NetworkRegistry.getAdapter("nast") : ad2.hasDisplay() ? NetworkRegistry.getAdapter(CampaignEx.JSON_KEY_MRAID) : ad2.hasVideo() ? NetworkRegistry.getAdapter("vast") : adapter : adapter;
    }

    @NonNull
    ApiRequest.ApiAuctionDataBinder getBinder() {
        return this.binder;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public boolean isFullscreen() {
        return this == Interstitial || this == Rewarded;
    }

    @Nullable
    HeaderBiddingAd obtainHeaderBiddingAd(@NonNull Ad ad2) {
        for (b7.o oVar : this.placementBuilders) {
            HeaderBiddingAd headerBiddingAdObtainHeaderBiddingAd = oVar.obtainHeaderBiddingAd(ad2);
            if (headerBiddingAdObtainHeaderBiddingAd != null) {
                return headerBiddingAdObtainHeaderBiddingAd;
            }
        }
        return null;
    }
}
