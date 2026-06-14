package io.bidmachine.media3.exoplayer.drm;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.drm.DrmSession;
import io.bidmachine.media3.exoplayer.drm.p;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public final class t implements DrmSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DrmSession.DrmSessionException f59327a;

    public t(DrmSession.DrmSessionException drmSessionException) {
        this.f59327a = (DrmSession.DrmSessionException) Assertions.checkNotNull(drmSessionException);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public void acquire(@Nullable p.a aVar) {
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    @Nullable
    public q7.b getCryptoConfig() {
        return null;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    @Nullable
    public DrmSession.DrmSessionException getError() {
        return this.f59327a;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    @Nullable
    public byte[] getOfflineLicenseKeySetId() {
        return null;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public final UUID getSchemeUuid() {
        return C.f57222a;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public int getState() {
        return 1;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    @Nullable
    public Map<String, String> queryKeyStatus() {
        return null;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public void release(@Nullable p.a aVar) {
    }

    @Override // io.bidmachine.media3.exoplayer.drm.DrmSession
    public boolean requiresSecureDecoder(String str) {
        return false;
    }
}
