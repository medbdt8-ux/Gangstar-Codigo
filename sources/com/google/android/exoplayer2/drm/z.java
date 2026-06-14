package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import com.ironsource.D5;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class z implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c.a f21926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f21928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f21929d;

    public z(@Nullable String str, c.a aVar) {
        this(str, false, aVar);
    }

    private static byte[] a(c.a aVar, String str, byte[] bArr, Map map) throws MediaDrmCallbackException {
        f3.p pVar = new f3.p(aVar.createDataSource());
        DataSpec dataSpecBuild = new DataSpec.b().setUri(str).setHttpRequestHeaders(map).setHttpMethod(2).setHttpBody(bArr).setFlags(1).build();
        int i10 = 0;
        DataSpec dataSpecBuild2 = dataSpecBuild;
        while (true) {
            try {
                f3.g gVar = new f3.g(pVar, dataSpecBuild2);
                try {
                    try {
                        return Util.toByteArray(gVar);
                    } catch (HttpDataSource.InvalidResponseCodeException e10) {
                        String strB = b(e10, i10);
                        if (strB == null) {
                            throw e10;
                        }
                        i10++;
                        dataSpecBuild2 = dataSpecBuild2.buildUpon().setUri(strB).build();
                    }
                } finally {
                    Util.closeQuietly(gVar);
                }
            } catch (Exception e11) {
                throw new MediaDrmCallbackException(dataSpecBuild, (Uri) Assertions.checkNotNull(pVar.getLastOpenedUri()), pVar.getResponseHeaders(), pVar.getBytesRead(), e11);
            }
        }
    }

    private static String b(HttpDataSource.InvalidResponseCodeException invalidResponseCodeException, int i10) {
        Map<String, List<String>> map;
        List<String> list;
        int i11 = invalidResponseCodeException.responseCode;
        if ((i11 != 307 && i11 != 308) || i10 >= 5 || (map = invalidResponseCodeException.headerFields) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public void clearAllKeyRequestProperties() {
        synchronized (this.f21929d) {
            this.f21929d.clear();
        }
    }

    public void clearKeyRequestProperty(String str) {
        Assertions.checkNotNull(str);
        synchronized (this.f21929d) {
            this.f21929d.remove(str);
        }
    }

    @Override // com.google.android.exoplayer2.drm.a0
    public byte[] executeKeyRequest(UUID uuid, t.b bVar) throws MediaDrmCallbackException {
        String licenseServerUrl = bVar.getLicenseServerUrl();
        if (this.f21928c || TextUtils.isEmpty(licenseServerUrl)) {
            licenseServerUrl = this.f21927b;
        }
        if (TextUtils.isEmpty(licenseServerUrl)) {
            DataSpec.b bVar2 = new DataSpec.b();
            Uri uri = Uri.EMPTY;
            throw new MediaDrmCallbackException(bVar2.setUri(uri).build(), uri, ImmutableMap.of(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C.f21026e;
        map.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : C.f21024c.equals(uuid) ? D5.L : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f21929d) {
            map.putAll(this.f21929d);
        }
        return a(this.f21926a, licenseServerUrl, bVar.getData(), map);
    }

    @Override // com.google.android.exoplayer2.drm.a0
    public byte[] executeProvisionRequest(UUID uuid, t.h hVar) throws MediaDrmCallbackException {
        return a(this.f21926a, hVar.getDefaultUrl() + "&signedRequest=" + Util.fromUtf8Bytes(hVar.getData()), null, Collections.emptyMap());
    }

    public void setKeyRequestProperty(String str, String str2) {
        Assertions.checkNotNull(str);
        Assertions.checkNotNull(str2);
        synchronized (this.f21929d) {
            this.f21929d.put(str, str2);
        }
    }

    public z(@Nullable String str, boolean z10, c.a aVar) {
        Assertions.checkArgument((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f21926a = aVar;
        this.f21927b = str;
        this.f21928c = z10;
        this.f21929d = new HashMap();
    }
}
