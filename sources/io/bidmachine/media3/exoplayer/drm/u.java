package io.bidmachine.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.os.PersistableBundle;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.DrmInitData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public interface u {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f59328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f59329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f59330c;

        public a(byte[] bArr, String str) {
            this(bArr, str, Integer.MIN_VALUE);
        }

        public byte[] getData() {
            return this.f59328a;
        }

        public String getLicenseServerUrl() {
            return this.f59329b;
        }

        public int getRequestType() {
            return this.f59330c;
        }

        public a(byte[] bArr, String str, int i10) {
            this.f59328a = bArr;
            this.f59329b = str;
            this.f59330c = i10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f59331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f59332b;

        public b(int i10, byte[] bArr) {
            this.f59331a = i10;
            this.f59332b = bArr;
        }

        public byte[] getKeyId() {
            return this.f59332b;
        }

        public int getStatusCode() {
            return this.f59331a;
        }
    }

    public interface c {
        void onEvent(u uVar, @Nullable byte[] bArr, int i10, int i11, @Nullable byte[] bArr2);
    }

    public interface d {
        void a(u uVar, byte[] bArr, long j10);
    }

    public interface e {
        void a(u uVar, byte[] bArr, List list, boolean z10);
    }

    public interface f {
        u acquireExoMediaDrm(UUID uuid);
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f59333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f59334b;

        public g(byte[] bArr, String str) {
            this.f59333a = bArr;
            this.f59334b = str;
        }

        public byte[] getData() {
            return this.f59333a;
        }

        public String getDefaultUrl() {
            return this.f59334b;
        }
    }

    void acquire();

    void closeSession(byte[] bArr);

    q7.b createCryptoConfig(byte[] bArr) throws MediaCryptoException;

    int getCryptoType();

    a getKeyRequest(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i10, @Nullable HashMap<String, String> map) throws NotProvisionedException;

    @Nullable
    PersistableBundle getMetrics();

    default List<byte[]> getOfflineLicenseKeySetIds() {
        throw new UnsupportedOperationException();
    }

    byte[] getPropertyByteArray(String str);

    String getPropertyString(String str);

    g getProvisionRequest();

    byte[] openSession() throws MediaDrmException;

    @Nullable
    byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    void provideProvisionResponse(byte[] bArr) throws DeniedByServerException;

    Map<String, String> queryKeyStatus(byte[] bArr);

    void release();

    default void removeOfflineLicense(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    boolean requiresSecureDecoder(byte[] bArr, String str);

    void restoreKeys(byte[] bArr, byte[] bArr2);

    void setOnEventListener(@Nullable c cVar);

    void setOnExpirationUpdateListener(@Nullable d dVar);

    void setOnKeyStatusChangeListener(@Nullable e eVar);

    void setPropertyByteArray(String str, byte[] bArr);

    void setPropertyString(String str, String str2);

    default void setPlayerIdForSession(byte[] bArr, b2 b2Var) {
    }
}
