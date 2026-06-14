package io.odeeo.internal.h;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ironsource.D5;
import io.odeeo.internal.h.m;
import io.odeeo.internal.r0.a0;
import io.odeeo.internal.r0.m;
import io.odeeo.internal.r0.t;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.w0.j1;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public final class p implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t.b f72306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f72307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, String> f72309d;

    public p(@Nullable String str, t.b bVar) {
        this(str, false, bVar);
    }

    public static byte[] a(t.b bVar, String str, @Nullable byte[] bArr, Map<String, String> map) throws s {
        a0 a0Var = new a0(bVar.createDataSource());
        io.odeeo.internal.r0.m mVarBuild = new m.b().setUri(str).setHttpRequestHeaders(map).setHttpMethod(2).setHttpBody(bArr).setFlags(1).build();
        int i10 = 0;
        io.odeeo.internal.r0.m mVarBuild2 = mVarBuild;
        while (true) {
            try {
                io.odeeo.internal.r0.k kVar = new io.odeeo.internal.r0.k(a0Var, mVarBuild2);
                try {
                    try {
                        return g0.toByteArray(kVar);
                    } catch (t.e e10) {
                        String strA = a(e10, i10);
                        if (strA == null) {
                            throw e10;
                        }
                        i10++;
                        mVarBuild2 = mVarBuild2.buildUpon().setUri(strA).build();
                    }
                } finally {
                    g0.closeQuietly(kVar);
                }
            } catch (Exception e11) {
                throw new s(mVarBuild, (Uri) io.odeeo.internal.s0.a.checkNotNull(a0Var.getLastOpenedUri()), a0Var.getResponseHeaders(), a0Var.getBytesRead(), e11);
            }
        }
    }

    public void clearAllKeyRequestProperties() {
        synchronized (this.f72309d) {
            this.f72309d.clear();
        }
    }

    public void clearKeyRequestProperty(String str) {
        io.odeeo.internal.s0.a.checkNotNull(str);
        synchronized (this.f72309d) {
            this.f72309d.remove(str);
        }
    }

    @Override // io.odeeo.internal.h.r
    public byte[] executeKeyRequest(UUID uuid, m.b bVar) throws s {
        String licenseServerUrl = bVar.getLicenseServerUrl();
        if (this.f72308c || TextUtils.isEmpty(licenseServerUrl)) {
            licenseServerUrl = this.f72307b;
        }
        if (TextUtils.isEmpty(licenseServerUrl)) {
            m.b bVar2 = new m.b();
            Uri uri = Uri.EMPTY;
            throw new s(bVar2.setUri(uri).build(), uri, j1.of(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = io.odeeo.internal.d.h.f70990e;
        map.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : io.odeeo.internal.d.h.f70988c.equals(uuid) ? D5.L : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f72309d) {
            map.putAll(this.f72309d);
        }
        return a(this.f72306a, licenseServerUrl, bVar.getData(), map);
    }

    @Override // io.odeeo.internal.h.r
    public byte[] executeProvisionRequest(UUID uuid, m.h hVar) throws s {
        return a(this.f72306a, hVar.getDefaultUrl() + "&signedRequest=" + g0.fromUtf8Bytes(hVar.getData()), null, Collections.emptyMap());
    }

    public void setKeyRequestProperty(String str, String str2) {
        io.odeeo.internal.s0.a.checkNotNull(str);
        io.odeeo.internal.s0.a.checkNotNull(str2);
        synchronized (this.f72309d) {
            this.f72309d.put(str, str2);
        }
    }

    public p(@Nullable String str, boolean z10, t.b bVar) {
        io.odeeo.internal.s0.a.checkArgument((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f72306a = bVar;
        this.f72307b = str;
        this.f72308c = z10;
        this.f72309d = new HashMap();
    }

    @Nullable
    public static String a(t.e eVar, int i10) {
        Map<String, List<String>> map;
        List<String> list;
        int i11 = eVar.f74742d;
        if ((i11 != 307 && i11 != 308) || i10 >= 5 || (map = eVar.f74744f) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
