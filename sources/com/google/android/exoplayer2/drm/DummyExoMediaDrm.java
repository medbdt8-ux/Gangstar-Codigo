package com.google.android.exoplayer2.drm;

import android.media.MediaDrmException;
import android.os.PersistableBundle;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.util.Util;
import i2.u1;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(18)
public final class DummyExoMediaDrm implements t {
    public static DummyExoMediaDrm getInstance() {
        return new DummyExoMediaDrm();
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void acquire() {
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void closeSession(byte[] bArr) {
    }

    @Override // com.google.android.exoplayer2.drm.t
    public k2.b createCryptoConfig(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.t
    public int getCryptoType() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.t
    public t.b getKeyRequest(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i10, @Nullable HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.t
    @Nullable
    public PersistableBundle getMetrics() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.t
    public byte[] getPropertyByteArray(String str) {
        return Util.f25292f;
    }

    @Override // com.google.android.exoplayer2.drm.t
    public String getPropertyString(String str) {
        return "";
    }

    @Override // com.google.android.exoplayer2.drm.t
    public t.h getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.t
    public byte[] openSession() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // com.google.android.exoplayer2.drm.t
    @Nullable
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void provideProvisionResponse(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.t
    public Map<String, String> queryKeyStatus(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void release() {
    }

    @Override // com.google.android.exoplayer2.drm.t
    public boolean requiresSecureDecoder(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void setOnEventListener(@Nullable t.d dVar) {
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void setOnExpirationUpdateListener(@Nullable t.e eVar) {
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void setOnKeyStatusChangeListener(@Nullable t.f fVar) {
    }

    @Override // com.google.android.exoplayer2.drm.t
    public /* bridge */ /* synthetic */ void setPlayerIdForSession(byte[] bArr, u1 u1Var) {
        super.setPlayerIdForSession(bArr, u1Var);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void setPropertyByteArray(String str, byte[] bArr) {
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void setPropertyString(String str, String str2) {
    }
}
