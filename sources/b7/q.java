package b7;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.adcom.ApiFramework;
import com.explorestack.protobuf.adcom.Placement;
import com.explorestack.protobuf.adcom.PlacementPosition;
import com.explorestack.protobuf.adcom.SizeUnit;
import com.explorestack.protobuf.adcom.VideoCreativeType;
import com.explorestack.protobuf.adcom.VideoPlacementType;
import io.bidmachine.AdContentType;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdsType;
import io.bidmachine.Constants;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkConfig;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class q extends o implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4943c;

    public q(boolean z10) {
        super(AdContentType.Video);
        this.f4943c = z10;
    }

    @Override // b7.o
    @Nullable
    public b9.b createAdObjectParams(@NonNull Ad ad2) {
        if (!ad2.hasVideo()) {
            return null;
        }
        b9.b bVarB = b(ad2);
        if (bVarB != null) {
            return bVarB;
        }
        Ad.Video video = ad2.getVideo();
        p pVar = new p(ad2);
        pVar.e(video.getAdm());
        return pVar;
    }

    @Override // b7.o
    @NonNull
    public Message.Builder createPlacement(@NonNull ContextProvider contextProvider, @NonNull aa.d dVar, @NonNull AdsType adsType, @NonNull Collection<NetworkConfig> collection, @NonNull List<NetworkAdUnit> list, @Nullable AdPlacementConfig adPlacementConfig, int i10) throws Exception {
        Size size = getSize(contextProvider, dVar);
        Placement.VideoPlacement.Builder linearValue = Placement.VideoPlacement.newBuilder().addApi(ApiFramework.API_FRAMEWORK_OMID_1_0).setSkip(this.f4943c).setUnit(SizeUnit.SIZE_UNIT_DIPS).setPos(PlacementPosition.PLACEMENT_POSITION_FULLSCREEN).setW(size.getWidth()).setH(size.getHeight()).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_2_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_3_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_WRAPPER_2_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_WRAPPER_3_0).addAllMime(Arrays.asList(Constants.VIDEO_MIME_TYPES)).setMinbitr(56).setMaxbitr(4096).setMindur(5).setMaxdur(30).setPtype(VideoPlacementType.VIDEO_PLACEMENT_TYPE_INTERSTITIAL).setLinearValue(1);
        HeaderBiddingPlacement.Builder builderC = c(contextProvider, dVar, adsType, collection, list, i10);
        if (adPlacementConfig == null && builderC != null) {
            linearValue.addExtProto(Any.pack(builderC.build()));
        } else if (adPlacementConfig != null) {
            linearValue.addExtProto(Any.pack(d(adPlacementConfig, builderC)));
        }
        return linearValue;
    }

    @Override // b7.h
    public Size getSize(@NonNull ContextProvider contextProvider, @NonNull aa.d dVar) {
        return Utils.getScreenSize(contextProvider.getContext());
    }
}
