package z9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsType;
import io.bidmachine.TrackEventType;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
public interface f extends b {
    void clearTrackingEvent(@NonNull k kVar, @NonNull TrackEventType trackEventType);

    void clearTrackingEvents(@NonNull k kVar);

    @Override // z9.b
    /* synthetic */ void trackEvent(@NonNull k kVar, @NonNull TrackEventType trackEventType, @Nullable j jVar, @Nullable AdsType adsType, @Nullable BMError bMError, @Nullable a aVar);

    void trackEventFinish(@NonNull k kVar, @NonNull TrackEventType trackEventType, @Nullable AdsType adsType, @Nullable BMError bMError, @Nullable a aVar);

    void trackEventStart(@NonNull k kVar, @NonNull TrackEventType trackEventType, @Nullable j jVar);
}
