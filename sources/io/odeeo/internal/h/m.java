package io.odeeo.internal.h;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.os.PersistableBundle;
import androidx.annotation.Nullable;
import io.odeeo.internal.h.e;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public interface m {

    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f72290a;

        public a(m mVar) {
            this.f72290a = mVar;
        }

        @Override // io.odeeo.internal.h.m.g
        public m acquireExoMediaDrm(UUID uuid) {
            this.f72290a.acquire();
            return this.f72290a;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f72291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f72292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f72293c;

        public b(byte[] bArr, String str) {
            this(bArr, str, Integer.MIN_VALUE);
        }

        public byte[] getData() {
            return this.f72291a;
        }

        public String getLicenseServerUrl() {
            return this.f72292b;
        }

        public int getRequestType() {
            return this.f72293c;
        }

        public b(byte[] bArr, String str, int i10) {
            this.f72291a = bArr;
            this.f72292b = str;
            this.f72293c = i10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f72295b;

        public c(int i10, byte[] bArr) {
            this.f72294a = i10;
            this.f72295b = bArr;
        }

        public byte[] getKeyId() {
            return this.f72295b;
        }

        public int getStatusCode() {
            return this.f72294a;
        }
    }

    public interface d {
        void onEvent(m mVar, @Nullable byte[] bArr, int i10, int i11, @Nullable byte[] bArr2);
    }

    public interface e {
        void onExpirationUpdate(m mVar, byte[] bArr, long j10);
    }

    public interface f {
        void onKeyStatusChange(m mVar, byte[] bArr, List<c> list, boolean z10);
    }

    public interface g {
        m acquireExoMediaDrm(UUID uuid);
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f72296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f72297b;

        public h(byte[] bArr, String str) {
            this.f72296a = bArr;
            this.f72297b = str;
        }

        public byte[] getData() {
            return this.f72296a;
        }

        public String getDefaultUrl() {
            return this.f72297b;
        }
    }

    void acquire();

    void closeSession(byte[] bArr);

    io.odeeo.internal.g.b createCryptoConfig(byte[] bArr) throws MediaCryptoException;

    int getCryptoType();

    b getKeyRequest(byte[] bArr, @Nullable List<e.b> list, int i10, @Nullable HashMap<String, String> map) throws NotProvisionedException;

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
}
