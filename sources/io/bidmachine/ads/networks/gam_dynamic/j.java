package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsFormat;
import io.bidmachine.AdsType;
import io.bidmachine.TrackEventType;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
interface j extends z9.b {
    void trackEvent(@NonNull TrackEventType trackEventType, @NonNull AdsFormat adsFormat, @NonNull z9.a aVar, @Nullable BMError bMError);

    @Override // z9.b
    /* synthetic */ void trackEvent(@NonNull z9.k kVar, @NonNull TrackEventType trackEventType, @Nullable z9.j jVar, @Nullable AdsType adsType, @Nullable BMError bMError, @Nullable z9.a aVar);
}
