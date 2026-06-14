package io.bidmachine.media3.exoplayer.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableMap;
import com.ironsource.D5;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.exoplayer.drm.u;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public final class e0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.InterfaceC0832a f59276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f59277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f59278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f59279d;

    public e0(@Nullable String str, a.InterfaceC0832a interfaceC0832a) {
        this(str, false, interfaceC0832a);
    }

    public void clearAllKeyRequestProperties() {
        synchronized (this.f59279d) {
            this.f59279d.clear();
        }
    }

    public void clearKeyRequestProperty(String str) {
        Assertions.checkNotNull(str);
        synchronized (this.f59279d) {
            this.f59279d.remove(str);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.drm.f0
    public byte[] executeKeyRequest(UUID uuid, u.a aVar) throws MediaDrmCallbackException {
        String licenseServerUrl = aVar.getLicenseServerUrl();
        if (this.f59278c || TextUtils.isEmpty(licenseServerUrl)) {
            licenseServerUrl = this.f59277b;
        }
        if (TextUtils.isEmpty(licenseServerUrl)) {
            DataSpec.b bVar = new DataSpec.b();
            Uri uri = Uri.EMPTY;
            throw new MediaDrmCallbackException(bVar.setUri(uri).build(), uri, ImmutableMap.of(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C.f57226e;
        map.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : C.f57224c.equals(uuid) ? D5.L : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f59279d) {
            map.putAll(this.f59279d);
        }
        return DrmUtil.executePost(this.f59276a.createDataSource(), licenseServerUrl, aVar.getData(), map);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.f0
    public byte[] executeProvisionRequest(UUID uuid, u.g gVar) throws MediaDrmCallbackException {
        return DrmUtil.executePost(this.f59276a.createDataSource(), gVar.getDefaultUrl() + "&signedRequest=" + Util.fromUtf8Bytes(gVar.getData()), null, Collections.emptyMap());
    }

    public void setKeyRequestProperty(String str, String str2) {
        Assertions.checkNotNull(str);
        Assertions.checkNotNull(str2);
        synchronized (this.f59279d) {
            this.f59279d.put(str, str2);
        }
    }

    public e0(@Nullable String str, boolean z10, a.InterfaceC0832a interfaceC0832a) {
        Assertions.checkArgument((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f59276a = interfaceC0832a;
        this.f59277b = str;
        this.f59278c = z10;
        this.f59279d = new HashMap();
    }
}
