package b7;

import android.text.TextUtils;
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
public class b extends o implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4913c;

    public b(boolean z10) {
        super(AdContentType.Static);
        this.f4913c = z10;
    }

    @Override // b7.o
    @Nullable
    public b9.b createAdObjectParams(@NonNull Ad ad2) {
        if (!ad2.hasDisplay()) {
            return null;
        }
        Ad.Display display = ad2.getDisplay();
        b9.b bVarB = b(ad2);
        b9.b bVar = bVarB;
        if (bVarB == null) {
            if (TextUtils.isEmpty(display.getAdm())) {
                return null;
            }
            a aVar = new a(ad2);
            aVar.e(display.getAdm());
            bVar = aVar;
        }
        bVar.setWidth(display.getW());
        bVar.setHeight(display.getH());
        return bVar;
    }

    @Override // b7.o
    @NonNull
    public Message.Builder createPlacement(@NonNull ContextProvider contextProvider, @NonNull aa.d dVar, @NonNull AdsType adsType, @NonNull Collection<NetworkConfig> collection, @NonNull List<NetworkAdUnit> list, @Nullable AdPlacementConfig adPlacementConfig, int i10) throws Exception {
        Size size = getSize(contextProvider, dVar);
        Placement.DisplayPlacement.Builder h10 = Placement.DisplayPlacement.newBuilder().addApi(ApiFramework.API_FRAMEWORK_MRAID_2_0).addApi(ApiFramework.API_FRAMEWORK_OMID_1_0).setUnit(SizeUnit.SIZE_UNIT_DIPS).addAllMime(Arrays.asList(Constants.IMAGE_MIME_TYPES)).setW(size.getWidth()).setH(size.getHeight());
        if (this.f4913c) {
            h10.setInstl(true);
            h10.setPos(PlacementPosition.PLACEMENT_POSITION_FULLSCREEN);
        }
        HeaderBiddingPlacement.Builder builderC = c(contextProvider, dVar, adsType, collection, list, i10);
        if (adPlacementConfig == null && builderC != null) {
            h10.addExtProto(Any.pack(builderC.build()));
        } else if (adPlacementConfig != null) {
            h10.addExtProto(Any.pack(d(adPlacementConfig, builderC)));
        }
        return h10;
    }

    @Override // b7.h
    public Size getSize(@NonNull ContextProvider contextProvider, @NonNull aa.d dVar) {
        return Utils.getScreenSize(contextProvider.getContext());
    }
}
