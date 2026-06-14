package io.odeeo.internal.h;

import androidx.annotation.Nullable;
import io.odeeo.internal.h.f;
import io.odeeo.internal.h.g;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public final class l implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f.a f72289a;

    public l(f.a aVar) {
        this.f72289a = (f.a) io.odeeo.internal.s0.a.checkNotNull(aVar);
    }

    @Override // io.odeeo.internal.h.f
    public void acquire(@Nullable g.a aVar) {
    }

    @Override // io.odeeo.internal.h.f
    @Nullable
    public io.odeeo.internal.g.b getCryptoConfig() {
        return null;
    }

    @Override // io.odeeo.internal.h.f
    @Nullable
    public f.a getError() {
        return this.f72289a;
    }

    @Override // io.odeeo.internal.h.f
    @Nullable
    public byte[] getOfflineLicenseKeySetId() {
        return null;
    }

    @Override // io.odeeo.internal.h.f
    public final UUID getSchemeUuid() {
        return io.odeeo.internal.d.h.f70986a;
    }

    @Override // io.odeeo.internal.h.f
    public int getState() {
        return 1;
    }

    @Override // io.odeeo.internal.h.f
    public boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override // io.odeeo.internal.h.f
    @Nullable
    public Map<String, String> queryKeyStatus() {
        return null;
    }

    @Override // io.odeeo.internal.h.f
    public void release(@Nullable g.a aVar) {
    }

    @Override // io.odeeo.internal.h.f
    public boolean requiresSecureDecoder(String str) {
        return false;
    }
}
