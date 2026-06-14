package z9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsType;
import io.bidmachine.TrackEventType;
import io.bidmachine.utils.BMError;
import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f83567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f83568b = new ConcurrentHashMap();

    public g(@NonNull b bVar) {
        this.f83567a = bVar;
    }

    @Override // z9.f
    public void clearTrackingEvent(@NonNull k kVar, @NonNull TrackEventType trackEventType) {
        Map map = (Map) this.f83568b.get(kVar.getTrackingKey());
        if (map != null) {
            map.remove(trackEventType);
        }
    }

    @Override // z9.f
    public void clearTrackingEvents(@NonNull k kVar) {
        this.f83568b.remove(kVar.getTrackingKey());
    }

    @Override // z9.f, z9.b
    public void trackEvent(@NonNull k kVar, @NonNull TrackEventType trackEventType, @Nullable j jVar, @Nullable AdsType adsType, @Nullable BMError bMError, @Nullable a aVar) {
        this.f83567a.trackEvent(kVar, trackEventType, jVar, adsType, bMError, aVar);
    }

    @Override // z9.f
    public void trackEventFinish(@NonNull k kVar, @NonNull TrackEventType trackEventType, @Nullable AdsType adsType, @Nullable BMError bMError, @Nullable a aVar) {
        j jVar;
        Map map = (Map) this.f83568b.get(kVar.getTrackingKey());
        if (map == null || !map.containsKey(trackEventType)) {
            jVar = null;
        } else {
            jVar = (j) map.get(trackEventType);
            if (jVar != null) {
                jVar.setFinishTimeMs(System.currentTimeMillis());
            }
            map.remove(trackEventType);
            if (map.isEmpty()) {
                clearTrackingEvents(kVar);
            }
        }
        trackEvent(kVar, trackEventType, jVar, adsType, bMError, aVar);
    }

    @Override // z9.f
    public void trackEventStart(@NonNull k kVar, @NonNull TrackEventType trackEventType, @Nullable j jVar) {
        Object trackingKey = kVar.getTrackingKey();
        Map enumMap = (Map) this.f83568b.get(trackingKey);
        if (enumMap == null) {
            enumMap = new EnumMap(TrackEventType.class);
            this.f83568b.put(trackingKey, enumMap);
        }
        if (enumMap.containsKey(trackEventType)) {
            return;
        }
        if (jVar == null) {
            jVar = new j();
        }
        enumMap.put(trackEventType, jVar);
    }
}
