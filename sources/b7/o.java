package b7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.AdContentType;
import io.bidmachine.AdFormat;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdsType;
import io.bidmachine.ContextProvider;
import io.bidmachine.CustomParams;
import io.bidmachine.Executable;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkConfig;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingAd;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import io.bidmachine.protobuf.sdk.Placement;
import io.bidmachine.utils.ProtoUtils;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdContentType f4941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f4942b = new g();

    o(AdContentType adContentType) {
        this.f4941a = adContentType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(Placement.Builder builder, CustomParams customParams) {
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        customParams.fillStructBuilder(builderNewBuilder);
        if (builderNewBuilder.getFieldsCount() > 0) {
            builder.setCustomData(builderNewBuilder);
        }
    }

    b9.b b(Ad ad2) {
        return this.f4942b.a(ad2);
    }

    HeaderBiddingPlacement.Builder c(ContextProvider contextProvider, aa.d dVar, AdsType adsType, Collection collection, List list, int i10) {
        return this.f4942b.b(contextProvider, dVar, adsType, getAdContentType(), collection, list, i10);
    }

    @Nullable
    public abstract b9.b createAdObjectParams(@NonNull Ad ad2);

    @NonNull
    @Deprecated
    public Message.Builder createPlacement(@NonNull ContextProvider contextProvider, @NonNull aa.d dVar, @NonNull AdsType adsType, @NonNull Collection<NetworkConfig> collection, @NonNull List<NetworkAdUnit> list, int i10) throws Exception {
        return createPlacement(contextProvider, dVar, adsType, collection, list, null, i10);
    }

    @NonNull
    public abstract Message.Builder createPlacement(@NonNull ContextProvider contextProvider, @NonNull aa.d dVar, @NonNull AdsType adsType, @NonNull Collection<NetworkConfig> collection, @NonNull List<NetworkAdUnit> list, @Nullable AdPlacementConfig adPlacementConfig, int i10) throws Exception;

    Placement d(AdPlacementConfig adPlacementConfig, HeaderBiddingPlacement.Builder builder) {
        final Placement.Builder builderNewBuilder = Placement.newBuilder();
        AdFormat adFormat = adPlacementConfig.getAdFormat();
        builderNewBuilder.setAdFormat(ProtoUtils.createAdFormatBuilder(adFormat));
        builderNewBuilder.setAdType(adFormat.getAdsType().getName());
        String placementId = adPlacementConfig.getPlacementId();
        if (!TextUtils.isEmpty(placementId)) {
            builderNewBuilder.setPlacementId(StringValue.of(placementId));
        }
        Utils.ifNotNull(adPlacementConfig.getCustomParams(), new Executable() { // from class: b7.n
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                o.e(builderNewBuilder, (CustomParams) obj);
            }
        });
        if (builder != null) {
            builderNewBuilder.setHbPlacement(builder);
        }
        return builderNewBuilder.build();
    }

    public AdContentType getAdContentType() {
        return this.f4941a;
    }

    @Nullable
    public HeaderBiddingAd obtainHeaderBiddingAd(@NonNull Ad ad2) {
        return this.f4942b.c(ad2);
    }
}
