package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.os.PersistableBundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import i2.u1;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public interface t {

    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t f21910a;

        public a(t tVar) {
            this.f21910a = tVar;
        }

        @Override // com.google.android.exoplayer2.drm.t.g
        public t acquireExoMediaDrm(UUID uuid) {
            this.f21910a.acquire();
            return this.f21910a;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f21911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f21912b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21913c;

        public b(byte[] bArr, String str) {
            this(bArr, str, Integer.MIN_VALUE);
        }

        public byte[] getData() {
            return this.f21911a;
        }

        public String getLicenseServerUrl() {
            return this.f21912b;
        }

        public int getRequestType() {
            return this.f21913c;
        }

        public b(byte[] bArr, String str, int i10) {
            this.f21911a = bArr;
            this.f21912b = str;
            this.f21913c = i10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f21915b;

        public c(int i10, byte[] bArr) {
            this.f21914a = i10;
            this.f21915b = bArr;
        }

        public byte[] getKeyId() {
            return this.f21915b;
        }

        public int getStatusCode() {
            return this.f21914a;
        }
    }

    public interface d {
        void onEvent(t tVar, @Nullable byte[] bArr, int i10, int i11, @Nullable byte[] bArr2);
    }

    public interface e {
        void a(t tVar, byte[] bArr, long j10);
    }

    public interface f {
        void a(t tVar, byte[] bArr, List list, boolean z10);
    }

    public interface g {
        t acquireExoMediaDrm(UUID uuid);
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f21916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f21917b;

        public h(byte[] bArr, String str) {
            this.f21916a = bArr;
            this.f21917b = str;
        }

        public byte[] getData() {
            return this.f21916a;
        }

        public String getDefaultUrl() {
            return this.f21917b;
        }
    }

    void acquire();

    void closeSession(byte[] bArr);

    k2.b createCryptoConfig(byte[] bArr) throws MediaCryptoException;

    int getCryptoType();

    b getKeyRequest(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i10, @Nullable HashMap<String, String> map) throws NotProvisionedException;

    @Nullable
    PersistableBundle getMetrics();

    byte[] getPropertyByteArray(String str);

    String getPropertyString(String str);

    h getProvisionRequest();

    byte[] openSession() throws MediaDrmException;

    @Nullable
    byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    void provideProvisionResponse(byte[] bArr) throws DeniedByServerException;

    Map<String, String> queryKeyStatus(byte[] bArr);

    void release();

    boolean requiresSecureDecoder(byte[] bArr, String str);

    void restoreKeys(byte[] bArr, byte[] bArr2);

    void setOnEventListener(@Nullable d dVar);

    void setOnExpirationUpdateListener(@Nullable e eVar);

    void setOnKeyStatusChangeListener(@Nullable f fVar);

    void setPropertyByteArray(String str, byte[] bArr);

    void setPropertyString(String str, String str2);

    default void setPlayerIdForSession(byte[] bArr, u1 u1Var) {
    }
}
