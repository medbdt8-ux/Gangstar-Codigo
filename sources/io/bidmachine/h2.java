package io.bidmachine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class h2 extends z9.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x1 f56509c;

    h2(z9.b bVar) {
        super(bVar);
        this.f56509c = new x1();
    }

    @Override // z9.g, z9.f, z9.b
    public void trackEvent(@NonNull z9.k kVar, @NonNull TrackEventType trackEventType, @Nullable z9.j jVar, @Nullable AdsType adsType, @Nullable BMError bMError, @Nullable z9.a aVar) {
        super.trackEvent(kVar, trackEventType, jVar, adsType, bMError, aVar);
        this.f56509c.trackEvent(kVar, trackEventType, jVar, adsType, bMError, aVar);
    }
}
