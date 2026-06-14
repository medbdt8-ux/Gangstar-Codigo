package z9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsType;
import io.bidmachine.TrackEventType;
import io.bidmachine.utils.BMError;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public class h extends l {

    @NonNull
    private final f sessionTracker;

    public h(@NonNull f fVar) {
        this(UUID.randomUUID(), fVar);
    }

    @Override // z9.l, z9.k
    public void clear() {
        this.sessionTracker.clearTrackingEvents(this);
    }

    @Override // z9.l, z9.k
    public void clearEvent(@NonNull TrackEventType trackEventType) {
        this.sessionTracker.clearTrackingEvent(this, trackEventType);
    }

    @Override // z9.l, z9.k
    public void eventFinish(@NonNull TrackEventType trackEventType, @Nullable AdsType adsType, @Nullable a aVar, @Nullable BMError bMError) {
        this.sessionTracker.trackEventFinish(this, trackEventType, adsType, bMError, aVar);
    }

    @Override // z9.l, z9.k
    public /* bridge */ /* synthetic */ void eventStart(@NonNull TrackEventType trackEventType) {
        super.eventStart(trackEventType);
    }

    public h(@NonNull Object obj, @NonNull f fVar) {
        super(obj);
        this.sessionTracker = fVar;
    }

    @Override // z9.l, z9.k
    public void eventStart(@NonNull TrackEventType trackEventType, @Nullable j jVar) {
        this.sessionTracker.trackEventStart(this, trackEventType, jVar);
    }
}
