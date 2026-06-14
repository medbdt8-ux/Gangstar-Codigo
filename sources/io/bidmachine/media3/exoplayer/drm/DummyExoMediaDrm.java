package io.bidmachine.media3.exoplayer.drm;

import android.media.MediaDrmException;
import android.os.PersistableBundle;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.drm.u;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public final class DummyExoMediaDrm implements u {
    public static DummyExoMediaDrm getInstance() {
        return new DummyExoMediaDrm();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void acquire() {
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void closeSession(byte[] bArr) {
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public q7.b createCryptoConfig(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public int getCryptoType() {
        return 1;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public u.a getKeyRequest(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i10, @Nullable HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    @Nullable
    public PersistableBundle getMetrics() {
        return null;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public /* bridge */ /* synthetic */ List getOfflineLicenseKeySetIds() {
        return super.getOfflineLicenseKeySetIds();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public byte[] getPropertyByteArray(String str) {
        return Util.f58031f;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public String getPropertyString(String str) {
        return "";
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public u.g getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public byte[] openSession() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    @Nullable
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void provideProvisionResponse(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public Map<String, String> queryKeyStatus(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void release() {
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public /* bridge */ /* synthetic */ void removeOfflineLicense(byte[] bArr) {
        super.removeOfflineLicense(bArr);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public boolean requiresSecureDecoder(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void setOnEventListener(@Nullable u.c cVar) {
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void setOnExpirationUpdateListener(@Nullable u.d dVar) {
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void setOnKeyStatusChangeListener(@Nullable u.e eVar) {
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public /* bridge */ /* synthetic */ void setPlayerIdForSession(byte[] bArr, b2 b2Var) {
        super.setPlayerIdForSession(bArr, b2Var);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void setPropertyByteArray(String str, byte[] bArr) {
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void setPropertyString(String str, String str2) {
    }
}
