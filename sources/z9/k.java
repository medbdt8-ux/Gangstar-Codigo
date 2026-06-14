package z9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsType;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.utils.BMError;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface k {
    void clear();

    void clearEvent(@NonNull TrackEventType trackEventType);

    void eventFinish(@NonNull TrackEventType trackEventType, @Nullable AdsType adsType, @Nullable a aVar, @Nullable BMError bMError);

    default void eventStart(@NonNull TrackEventType trackEventType) {
        eventStart(trackEventType, null);
    }

    void eventStart(@NonNull TrackEventType trackEventType, @Nullable j jVar);

    @Nullable
    AdExtension.EventConfiguration getEventConfiguration();

    @NonNull
    Object getTrackingKey();

    @Nullable
    List<String> getTrackingUrls(@NonNull TrackEventType trackEventType);
}
