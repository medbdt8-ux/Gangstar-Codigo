package io.bidmachine.media3.exoplayer.drm;

import io.bidmachine.media3.exoplayer.drm.u;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public interface f0 {
    byte[] executeKeyRequest(UUID uuid, u.a aVar) throws MediaDrmCallbackException;

    byte[] executeProvisionRequest(UUID uuid, u.g gVar) throws MediaDrmCallbackException;
}
