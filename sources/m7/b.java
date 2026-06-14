package m7;

import androidx.annotation.NonNull;
import com.explorestack.protobuf.adcom.Placement;
import io.bidmachine.AdContentType;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.FullScreenAdRequestParameters;
import io.bidmachine.utils.ProtoUtils;

/* JADX INFO: loaded from: classes9.dex */
public class b extends FullScreenAdRequestParameters {
    public b(@NonNull AdPlacementConfig adPlacementConfig) {
        super(adPlacementConfig);
    }

    @Override // io.bidmachine.AdRequestParameters
    public boolean isPlacementObjectValid(@NonNull Placement placement) throws Throwable {
        return ProtoUtils.isInterstitialPlacement(placement);
    }

    @Deprecated(since = "3.5.0")
    public b(@NonNull AdContentType adContentType) {
        this(AdPlacementConfig.interstitialBuilder(adContentType).build());
    }
}
