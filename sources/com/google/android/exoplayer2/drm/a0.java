package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.t;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public interface a0 {
    byte[] executeKeyRequest(UUID uuid, t.b bVar) throws MediaDrmCallbackException;

    byte[] executeProvisionRequest(UUID uuid, t.h hVar) throws MediaDrmCallbackException;
}
