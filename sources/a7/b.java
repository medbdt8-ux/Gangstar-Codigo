package a7;

import androidx.annotation.NonNull;
import com.explorestack.protobuf.adcom.Placement;
import io.bidmachine.AdFormat;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.BannerAdSize;
import io.bidmachine.banner.BannerSize;
import io.bidmachine.utils.ProtoUtils;

/* JADX INFO: loaded from: classes9.dex */
public class b extends AdRequestParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BannerAdSize f3324a;

    public b(@NonNull AdPlacementConfig adPlacementConfig) {
        super(adPlacementConfig);
        AdFormat adFormat = adPlacementConfig.getAdFormat();
        if (adFormat instanceof AdFormat.Banner) {
            this.f3324a = ((AdFormat.Banner) adFormat).getBannerAdSize();
        } else {
            this.f3324a = BannerAdSize.Banner;
        }
    }

    private boolean a(b bVar) {
        return this.f3324a.isSuitable(bVar.getBannerAdSize());
    }

    @NonNull
    public BannerAdSize getBannerAdSize() {
        return this.f3324a;
    }

    @NonNull
    @Deprecated(since = "3.5.0")
    public BannerSize getBannerSize() {
        return BannerSize.fromBannerAdSize(this.f3324a);
    }

    @Override // io.bidmachine.AdRequestParameters
    public boolean isParametersMatched(@NonNull AdRequestParameters adRequestParameters) {
        return super.isParametersMatched(adRequestParameters) && (adRequestParameters instanceof b) && a((b) adRequestParameters);
    }

    @Override // io.bidmachine.AdRequestParameters
    public boolean isPlacementObjectValid(@NonNull Placement placement) throws Throwable {
        return ProtoUtils.isBannerPlacement(placement, this.f3324a);
    }

    @Deprecated(since = "3.5.0")
    public b(@NonNull BannerSize bannerSize) {
        this(AdPlacementConfig.bannerBuilder(BannerSize.toBannerAdSize(bannerSize)).build());
    }
}
