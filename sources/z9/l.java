package z9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsType;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.utils.BMError;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public abstract class l implements k {

    @NonNull
    private final Object trackingKey;

    public l() {
        this(UUID.randomUUID());
    }

    @Override // z9.k
    public abstract /* synthetic */ void clear();

    @Override // z9.k
    public abstract /* synthetic */ void clearEvent(@NonNull TrackEventType trackEventType);

    @Override // z9.k
    public abstract /* synthetic */ void eventFinish(@NonNull TrackEventType trackEventType, @Nullable AdsType adsType, @Nullable a aVar, @Nullable BMError bMError);

    @Override // z9.k
    public /* bridge */ /* synthetic */ void eventStart(@NonNull TrackEventType trackEventType) {
        super.eventStart(trackEventType);
    }

    @Override // z9.k
    public abstract /* synthetic */ void eventStart(@NonNull TrackEventType trackEventType, @Nullable j jVar);

    @Override // z9.k
    @Nullable
    public AdExtension.EventConfiguration getEventConfiguration() {
        return null;
    }

    @Override // z9.k
    @NonNull
    public Object getTrackingKey() {
        return this.trackingKey;
    }

    @Override // z9.k
    @Nullable
    public List<String> getTrackingUrls(@NonNull TrackEventType trackEventType) {
        return null;
    }

    public l(@NonNull Object obj) {
        this.trackingKey = obj;
    }
}
