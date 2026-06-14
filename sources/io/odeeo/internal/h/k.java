package io.odeeo.internal.h;

import android.media.MediaDrmException;
import android.os.PersistableBundle;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.h.e;
import io.odeeo.internal.h.m;
import io.odeeo.internal.s0.g0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi(18)
public final class k implements m {
    public static k getInstance() {
        return new k();
    }

    @Override // io.odeeo.internal.h.m
    public void acquire() {
    }

    @Override // io.odeeo.internal.h.m
    public void closeSession(byte[] bArr) {
    }

    @Override // io.odeeo.internal.h.m
    public io.odeeo.internal.g.b createCryptoConfig(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // io.odeeo.internal.h.m
    public int getCryptoType() {
        return 1;
    }

    @Override // io.odeeo.internal.h.m
    public m.b getKeyRequest(byte[] bArr, @Nullable List<e.b> list, int i10, @Nullable HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // io.odeeo.internal.h.m
    @Nullable
    public PersistableBundle getMetrics() {
        return null;
    }

    @Override // io.odeeo.internal.h.m
    public byte[] getPropertyByteArray(String str) {
        return g0.f74886f;
    }

    @Override // io.odeeo.internal.h.m
    public String getPropertyString(String str) {
        return "";
    }

    @Override // io.odeeo.internal.h.m
    public m.h getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override // io.odeeo.internal.h.m
    public byte[] openSession() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // io.odeeo.internal.h.m
    @Nullable
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // io.odeeo.internal.h.m
    public void provideProvisionResponse(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // io.odeeo.internal.h.m
    public Map<String, String> queryKeyStatus(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // io.odeeo.internal.h.m
    public void release() {
    }

    @Override // io.odeeo.internal.h.m
    public boolean requiresSecureDecoder(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // io.odeeo.internal.h.m
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // io.odeeo.internal.h.m
    public void setOnEventListener(@Nullable m.d dVar) {
    }

    @Override // io.odeeo.internal.h.m
    public void setOnExpirationUpdateListener(@Nullable m.e eVar) {
    }

    @Override // io.odeeo.internal.h.m
    public void setOnKeyStatusChangeListener(@Nullable m.f fVar) {
    }

    @Override // io.odeeo.internal.h.m
    public void setPropertyByteArray(String str, byte[] bArr) {
    }

    @Override // io.odeeo.internal.h.m
    public void setPropertyString(String str, String str2) {
    }
}
