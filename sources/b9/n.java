package b9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdRequest;
import io.bidmachine.CustomParams;
import io.bidmachine.NetworkConfig;
import io.bidmachine.PriceFloorParams;
import io.bidmachine.SessionAdParams;
import io.bidmachine.TargetingParams;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface n {
    @NonNull
    AdRequest build();

    @NonNull
    n setBidPayload(@Nullable String str);

    @NonNull
    @Deprecated(since = "3.5.0")
    n setCustomParams(@Nullable CustomParams customParams);

    @NonNull
    n setListener(@Nullable AdRequest.AdRequestListener<AdRequest> adRequestListener);

    @NonNull
    n setLoadingTimeOut(@Nullable Integer num);

    @NonNull
    n setNetworks(@Nullable String str);

    @NonNull
    n setNetworks(@Nullable List<NetworkConfig> list);

    @NonNull
    @Deprecated(since = "3.5.0")
    n setPlacementId(@Nullable String str);

    @NonNull
    n setPriceFloorParams(@Nullable PriceFloorParams priceFloorParams);

    @NonNull
    @Deprecated
    n setSessionAdParams(@Nullable SessionAdParams sessionAdParams);

    @NonNull
    n setTargetingParams(@Nullable TargetingParams targetingParams);
}
