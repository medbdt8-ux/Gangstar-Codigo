package io.odeeo.internal.h;

import androidx.annotation.Nullable;
import io.odeeo.internal.h.g;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public interface f {

    public static class a extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72280a;

        public a(Throwable th, int i10) {
            super(th);
            this.f72280a = i10;
        }
    }

    static void replaceSession(@Nullable f fVar, @Nullable f fVar2) {
        if (fVar == fVar2) {
            return;
        }
        if (fVar2 != null) {
            fVar2.acquire(null);
        }
        if (fVar != null) {
            fVar.release(null);
        }
    }

    void acquire(@Nullable g.a aVar);

    @Nullable
    io.odeeo.internal.g.b getCryptoConfig();

    @Nullable
    a getError();

    @Nullable
    byte[] getOfflineLicenseKeySetId();

    UUID getSchemeUuid();

    int getState();

    default boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Nullable
    Map<String, String> queryKeyStatus();

    void release(@Nullable g.a aVar);

    boolean requiresSecureDecoder(String str);
}
