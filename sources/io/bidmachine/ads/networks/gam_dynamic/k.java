package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsFormat;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class k extends z9.e implements j {
    k(AdExtension.EventConfiguration eventConfiguration) {
        super(eventConfiguration);
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.j
    public void trackEvent(@NonNull TrackEventType trackEventType, @NonNull AdsFormat adsFormat, @NonNull z9.a aVar, @Nullable BMError bMError) {
        trackEvent(new z9.i(), trackEventType, null, adsFormat.getAdsType(), bMError, aVar);
    }
}
