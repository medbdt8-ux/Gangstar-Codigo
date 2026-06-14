package io.bidmachine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdResponseCacheParamsCollector;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.utils.BMError;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class BidMachineTrackingObject extends z9.h {

    @Nullable
    private t adResponse;

    @NonNull
    private final AdResponseCacheParamsCollector cacheParamsCollector;

    public BidMachineTrackingObject() {
        super(g2.e().s());
        this.cacheParamsCollector = new AdResponseCacheParamsCollector();
        this.adResponse = null;
    }

    public void eventFinish(@NonNull TrackEventType trackEventType, @Nullable AdsType adsType, @Nullable t tVar, @Nullable BMError bMError) {
        eventFinish(trackEventType, adsType, tVar, bMError, null);
    }

    @Override // z9.h, z9.l, z9.k
    public /* bridge */ /* synthetic */ void eventStart(@NonNull TrackEventType trackEventType) {
        super.eventStart(trackEventType);
    }

    @Override // z9.l, z9.k
    @Nullable
    public AdExtension.EventConfiguration getEventConfiguration() {
        t tVar = this.adResponse;
        return tVar != null ? tVar.getEventConfiguration() : super.getEventConfiguration();
    }

    @Override // z9.l, z9.k
    @Nullable
    public List<String> getTrackingUrls(@NonNull TrackEventType trackEventType) {
        t tVar = this.adResponse;
        return tVar != null ? tVar.getTrackUrlListByEvent(trackEventType) : super.getTrackingUrls(trackEventType);
    }

    public void setAdResponse(@Nullable t tVar) {
        this.adResponse = tVar;
    }

    public void eventFinish(@NonNull final TrackEventType trackEventType, @Nullable final AdsType adsType, @Nullable final t tVar, @Nullable final BMError bMError, @Nullable final Map<String, Object> map) {
        this.cacheParamsCollector.collect(trackEventType, tVar, new AdResponseCacheParamsCollector.Callback() { // from class: io.bidmachine.l2
            @Override // io.bidmachine.AdResponseCacheParamsCollector.Callback
            public final void onCollected(Map map2) {
                this.f57118a.lambda$eventFinish$0(trackEventType, adsType, tVar, bMError, map, map2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eventFinish, reason: merged with bridge method [inline-methods] */
    public void lambda$eventFinish$0(@NonNull TrackEventType trackEventType, @Nullable AdsType adsType, @Nullable t tVar, @Nullable BMError bMError, @Nullable Map<String, Object> map, @Nullable Map<String, ?> map2) {
        z9.a price;
        if (tVar != null) {
            price = new z9.a().setNetworkName(tVar.getAuctionResult().getNetworkKey()).setPrice(Double.valueOf(tVar.getPrice()));
            if (map != null && !map.isEmpty()) {
                price.addCustomParams(map);
            }
            if (map2 != null && !map2.isEmpty()) {
                price.addCustomParams(map2);
            }
            b9.a adObject = tVar.getAdObject();
            if (adObject != null) {
                price.addCustomParams(adObject.getCustomParams());
            }
        } else {
            price = null;
        }
        eventFinish(trackEventType, adsType, price, bMError);
    }

    public BidMachineTrackingObject(@NonNull Object obj) {
        super(obj, g2.e().s());
        this.cacheParamsCollector = new AdResponseCacheParamsCollector();
        this.adResponse = null;
    }
}
