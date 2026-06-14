package com.applovin.impl;

import androidx.core.util.Consumer;
import com.applovin.impl.b4;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u4;
import com.applovin.sdk.AppLovinErrorCodes;
import com.ironsource.Ee;
import io.didomi.sdk.user.model.UserAuth;
import java.net.MalformedURLException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class q0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List f8730e = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f8731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f8732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b4 f8733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f8734d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f8735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f8736b;

        public long a() {
            return this.f8735a;
        }

        public long b() {
            return this.f8736b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j10) {
            this.f8735a = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(long j10) {
            this.f8736b = j10;
        }
    }

    private class c implements Consumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.applovin.impl.sdk.network.a f8738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f8739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f8740d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f8741e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final b f8742f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final e f8743g;

        @Override // androidx.core.util.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(b4.d dVar) {
            int i10;
            int iC;
            long jE = dVar.e();
            Object objA = null;
            try {
                try {
                    iC = dVar.c();
                } catch (MalformedURLException e10) {
                    e = e10;
                    i10 = 0;
                }
                try {
                    if (iC <= 0) {
                        q0.this.a(this.f8739c, this.f8737a, iC, jE, (Throwable) null);
                        this.f8743g.a(this.f8737a, iC, null, null);
                        return;
                    }
                    if (iC < 200 || iC >= 400) {
                        this.f8743g.a(this.f8737a, iC, null, null);
                        return;
                    }
                    b bVar = this.f8742f;
                    if (bVar != null) {
                        bVar.a(jE);
                    }
                    q0.this.a(this.f8739c, this.f8737a, iC, jE);
                    byte[] bArrD = dVar.d();
                    if (n7.h(com.applovin.impl.sdk.k.o()) && (!this.f8741e || u4.b(bArrD) != u4.a.V2)) {
                        q0.this.f8731a.t().a(bArrD != null ? new String(dVar.d(), Charset.forName("UTF-8")) : "", this.f8737a, this.f8738b.b() != null ? this.f8738b.b().toString() : "");
                    }
                    if (bArrD == null) {
                        this.f8743g.a(this.f8737a, this.f8740d, iC);
                        return;
                    }
                    String str = new String(dVar.d(), Charset.forName("UTF-8"));
                    b bVar2 = this.f8742f;
                    if (bVar2 != null) {
                        bVar2.b(bArrD.length);
                        if (this.f8738b.r()) {
                            q0.this.f8734d = new d(this.f8738b.f(), bArrD.length, jE);
                        }
                    }
                    if (this.f8741e) {
                        String strB = u4.b(bArrD, q0.this.f8731a.i0(), q0.this.f8731a);
                        if (strB == null) {
                            HashMap map = new HashMap(2);
                            map.put("request", StringUtils.getHostAndPath(this.f8737a));
                            map.put(Ee.f34789n, str);
                            q0.this.f8731a.F().trackEvent("rdf", map);
                        }
                        str = strB;
                    }
                    try {
                        this.f8743g.a(this.f8737a, q0.this.a(str, this.f8740d), iC);
                    } catch (Throwable th) {
                        String str2 = "Unable to parse response from " + StringUtils.getHostAndPath(this.f8737a) + " because of " + th.getClass().getName() + " : " + th.getMessage();
                        com.applovin.impl.sdk.o unused = q0.this.f8732b;
                        if (com.applovin.impl.sdk.o.a()) {
                            q0.this.f8732b.a("ConnectionManager", str2, th);
                        }
                        q0.this.f8731a.D().a("ConnectionManager", "failedToParseResponse", th, CollectionUtils.hashMap("url", StringUtils.getHostAndPath(this.f8737a)));
                        this.f8743g.a(this.f8737a, AppLovinErrorCodes.INVALID_RESPONSE, str2, null);
                    }
                } catch (MalformedURLException e11) {
                    e = e11;
                    i10 = iC;
                    if (this.f8740d != null) {
                        q0.this.a(this.f8739c, this.f8737a, i10, jE, e);
                        this.f8743g.a(this.f8737a, -901, e.getMessage(), null);
                    } else {
                        q0.this.a(this.f8739c, this.f8737a, i10, jE);
                        this.f8743g.a(this.f8737a, this.f8740d, -901);
                    }
                }
            } catch (Throwable th2) {
                int iB = dVar.b();
                try {
                    byte[] bArrF = dVar.f();
                    String str3 = new String(bArrF);
                    if (bArrF != null) {
                        if (this.f8741e) {
                            str3 = u4.b(bArrF, q0.this.f8731a.i0(), q0.this.f8731a);
                        }
                        objA = q0.this.a(str3, this.f8740d);
                    }
                } catch (Throwable unused2) {
                }
                q0.this.a(this.f8739c, this.f8737a, iB, jE, th2);
                this.f8743g.a(this.f8737a, iB, th2.getMessage(), objA);
            }
        }

        private c(String str, com.applovin.impl.sdk.network.a aVar, String str2, Object obj, boolean z10, b bVar, e eVar) {
            this.f8737a = str;
            this.f8738b = aVar;
            this.f8739c = str2;
            this.f8740d = obj;
            this.f8741e = z10;
            this.f8742f = bVar;
            this.f8743g = eVar;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f8745a = System.currentTimeMillis();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f8746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f8747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f8748d;

        public d(String str, long j10, long j11) {
            this.f8746b = str;
            this.f8747c = j10;
            this.f8748d = j11;
        }

        protected boolean a(Object obj) {
            return obj instanceof d;
        }

        public long b() {
            return this.f8747c;
        }

        public long c() {
            return this.f8745a;
        }

        public String d() {
            return this.f8746b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!dVar.a(this) || c() != dVar.c() || b() != dVar.b() || a() != dVar.a()) {
                return false;
            }
            String strD = d();
            String strD2 = dVar.d();
            return strD != null ? strD.equals(strD2) : strD2 == null;
        }

        public int hashCode() {
            long jC = c();
            long jB = b();
            int i10 = ((((int) (jC ^ (jC >>> 32))) + 59) * 59) + ((int) (jB ^ (jB >>> 32)));
            long jA = a();
            String strD = d();
            return (((i10 * 59) + ((int) ((jA >>> 32) ^ jA))) * 59) + (strD == null ? 43 : strD.hashCode());
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + c() + ", urlHostAndPathString=" + d() + ", responseSizeBytes=" + b() + ", connectionTimeMillis=" + a() + ")";
        }

        public long a() {
            return this.f8748d;
        }
    }

    public interface e {
        void a(String str, int i10, String str2, Object obj);

        void a(String str, Object obj, int i10);
    }

    public q0(com.applovin.impl.sdk.k kVar) {
        this.f8731a = kVar;
        this.f8732b = kVar.O();
        b4 b4Var = new b4(kVar);
        this.f8733c = b4Var;
        b4Var.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021f A[Catch: all -> 0x0145, TryCatch #1 {all -> 0x0145, blocks: (B:37:0x00f9, B:39:0x0109, B:43:0x0135, B:42:0x0131, B:46:0x014a, B:49:0x016f, B:51:0x018b, B:57:0x01ad, B:73:0x0205, B:76:0x0214, B:78:0x021f, B:59:0x01b1, B:62:0x01b9, B:68:0x01d1, B:70:0x01d7, B:71:0x01f1, B:53:0x019a, B:79:0x0222, B:81:0x0228, B:82:0x023c, B:64:0x01ca), top: B:99:0x00f9, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.applovin.impl.sdk.network.a r24, com.applovin.impl.q0.b r25, com.applovin.impl.q0.e r26) {
        /*
            Method dump skipped, instruction units count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.q0.a(com.applovin.impl.sdk.network.a, com.applovin.impl.q0$b, com.applovin.impl.q0$e):void");
    }

    public d a() {
        return this.f8734d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(String str, Object obj) {
        if (obj == null) {
            return str;
        }
        if (str != null && str.length() >= 3) {
            if (obj instanceof JSONObject) {
                return new JSONObject(str);
            }
            if (obj instanceof p8) {
                return q8.a(str, this.f8731a);
            }
            if (obj instanceof String) {
                return str;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f8732b.b("ConnectionManager", "Failed to process response of type '" + obj.getClass().getName() + "'");
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i10, long j10) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f8732b.d("ConnectionManager", "Successful " + str + " returned " + i10 + " in " + (j10 / 1000.0f) + " s over " + r0.g(this.f8731a) + " to " + a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i10, long j10, Throwable th) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f8732b.a("ConnectionManager", "Failed " + str + " returned " + i10 + " in " + (j10 / 1000.0f) + " s over " + r0.g(this.f8731a) + " to " + a(str2), th);
        }
    }

    private String a(String str) {
        return UserAuth.SUFFIX_SEPARATOR + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }
}
