package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.o;
import com.mbridge.msdk.thrid.okhttp.r;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes8.dex */
public class v implements Cloneable {
    static final List<w> A = com.mbridge.msdk.thrid.okhttp.internal.c.a(w.HTTP_2, w.HTTP_1_1);
    static final List<j> B = com.mbridge.msdk.thrid.okhttp.internal.c.a(j.f45426h, j.f45428j);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final m f45497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Proxy f45498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<w> f45499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List<j> f45500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<t> f45501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List<t> f45502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final o.c f45503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final ProxySelector f45504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final l f45505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final SocketFactory f45506j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final SSLSocketFactory f45507k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.tls.c f45508l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final HostnameVerifier f45509m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final f f45510n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.b f45511o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.b f45512p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final i f45513q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final n f45514r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final boolean f45515s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final boolean f45516t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final boolean f45517u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int f45518v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final int f45519w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f45520x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final int f45521y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final int f45522z;

    static class a extends com.mbridge.msdk.thrid.okhttp.internal.a {
        a() {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void a(r.a aVar, String str) {
            aVar.a(str);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void b(i iVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar) {
            iVar.b(cVar);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void a(r.a aVar, String str, String str2) {
            aVar.b(str, str2);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public boolean a(i iVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar) {
            return iVar.a(cVar);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public com.mbridge.msdk.thrid.okhttp.internal.connection.c a(i iVar, com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, c0 c0Var) {
            return iVar.a(aVar, gVar, c0Var);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public boolean a(com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.a aVar2) {
            return aVar.a(aVar2);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public Socket a(i iVar, com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar) {
            return iVar.a(aVar, gVar);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public com.mbridge.msdk.thrid.okhttp.internal.connection.d a(i iVar) {
            return iVar.f45060e;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public int a(a0.a aVar) {
            return aVar.f44929c;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public void a(j jVar, SSLSocket sSLSocket, boolean z10) {
            jVar.a(sSLSocket, z10);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.a
        public IOException a(d dVar, IOException iOException) {
            return ((x) dVar).a(iOException);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        m f45523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Proxy f45524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<w> f45525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        List<j> f45526d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final List<t> f45527e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List<t> f45528f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        o.c f45529g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ProxySelector f45530h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        l f45531i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        SocketFactory f45532j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        SSLSocketFactory f45533k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        com.mbridge.msdk.thrid.okhttp.internal.tls.c f45534l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        HostnameVerifier f45535m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        f f45536n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        com.mbridge.msdk.thrid.okhttp.b f45537o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        com.mbridge.msdk.thrid.okhttp.b f45538p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        i f45539q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        n f45540r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f45541s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f45542t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f45543u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45544v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f45545w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f45546x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f45547y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f45548z;

        public b() {
            this.f45527e = new ArrayList();
            this.f45528f = new ArrayList();
            this.f45523a = new m();
            this.f45525c = v.A;
            this.f45526d = v.B;
            this.f45529g = o.factory(o.NONE);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f45530h = proxySelector;
            if (proxySelector == null) {
                this.f45530h = new com.mbridge.msdk.thrid.okhttp.internal.proxy.a();
            }
            this.f45531i = l.f45450a;
            this.f45532j = SocketFactory.getDefault();
            this.f45535m = com.mbridge.msdk.thrid.okhttp.internal.tls.d.f45422a;
            this.f45536n = f.f44976c;
            com.mbridge.msdk.thrid.okhttp.b bVar = com.mbridge.msdk.thrid.okhttp.b.f44939a;
            this.f45537o = bVar;
            this.f45538p = bVar;
            this.f45539q = new i();
            this.f45540r = n.f45459a;
            this.f45541s = true;
            this.f45542t = true;
            this.f45543u = true;
            this.f45544v = 0;
            this.f45545w = 10000;
            this.f45546x = 10000;
            this.f45547y = 10000;
            this.f45548z = 0;
        }

        public b a(long j10, TimeUnit timeUnit) {
            this.f45544v = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j10, timeUnit);
            return this;
        }

        public b b(long j10, TimeUnit timeUnit) {
            this.f45545w = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j10, timeUnit);
            return this;
        }

        public b c(long j10, TimeUnit timeUnit) {
            this.f45548z = com.mbridge.msdk.thrid.okhttp.internal.c.a("interval", j10, timeUnit);
            return this;
        }

        public b d(long j10, TimeUnit timeUnit) {
            this.f45546x = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j10, timeUnit);
            return this;
        }

        public b e(long j10, TimeUnit timeUnit) {
            this.f45547y = com.mbridge.msdk.thrid.okhttp.internal.c.a("timeout", j10, timeUnit);
            return this;
        }

        public b a(n nVar) {
            if (nVar == null) {
                throw new NullPointerException("dns == null");
            }
            this.f45540r = nVar;
            return this;
        }

        public b b(boolean z10) {
            this.f45543u = z10;
            return this;
        }

        public b a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.f45535m = hostnameVerifier;
                return this;
            }
            throw new NullPointerException("hostnameVerifier == null");
        }

        public b a(i iVar) {
            if (iVar != null) {
                this.f45539q = iVar;
                return this;
            }
            throw new NullPointerException("connectionPool == null");
        }

        public b a(boolean z10) {
            this.f45542t = z10;
            return this;
        }

        public b a(m mVar) {
            if (mVar != null) {
                this.f45523a = mVar;
                return this;
            }
            throw new IllegalArgumentException("dispatcher == null");
        }

        public b a(List<w> list) {
            ArrayList arrayList = new ArrayList(list);
            w wVar = w.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(wVar) && !arrayList.contains(w.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            }
            if (arrayList.contains(wVar) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            }
            if (!arrayList.contains(w.HTTP_1_0)) {
                if (!arrayList.contains(null)) {
                    arrayList.remove(w.SPDY_3);
                    this.f45525c = Collections.unmodifiableList(arrayList);
                    return this;
                }
                throw new IllegalArgumentException("protocols must not contain null");
            }
            throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
        }

        public b a(o oVar) {
            if (oVar != null) {
                this.f45529g = o.factory(oVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        public v a() {
            return new v(this);
        }

        b(v vVar) {
            ArrayList arrayList = new ArrayList();
            this.f45527e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f45528f = arrayList2;
            this.f45523a = vVar.f45497a;
            this.f45524b = vVar.f45498b;
            this.f45525c = vVar.f45499c;
            this.f45526d = vVar.f45500d;
            arrayList.addAll(vVar.f45501e);
            arrayList2.addAll(vVar.f45502f);
            this.f45529g = vVar.f45503g;
            this.f45530h = vVar.f45504h;
            this.f45531i = vVar.f45505i;
            this.f45532j = vVar.f45506j;
            this.f45533k = vVar.f45507k;
            this.f45534l = vVar.f45508l;
            this.f45535m = vVar.f45509m;
            this.f45536n = vVar.f45510n;
            this.f45537o = vVar.f45511o;
            this.f45538p = vVar.f45512p;
            this.f45539q = vVar.f45513q;
            this.f45540r = vVar.f45514r;
            this.f45541s = vVar.f45515s;
            this.f45542t = vVar.f45516t;
            this.f45543u = vVar.f45517u;
            this.f45544v = vVar.f45518v;
            this.f45545w = vVar.f45519w;
            this.f45546x = vVar.f45520x;
            this.f45547y = vVar.f45521y;
            this.f45548z = vVar.f45522z;
        }
    }

    static {
        com.mbridge.msdk.thrid.okhttp.internal.a.f45063a = new a();
    }

    public v() {
        this(new b());
    }

    private static SSLSocketFactory a(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextE = com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().e();
            sSLContextE.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextE.getSocketFactory();
        } catch (GeneralSecurityException e10) {
            throw com.mbridge.msdk.thrid.okhttp.internal.c.a("No System TLS", (Exception) e10);
        }
    }

    public SocketFactory A() {
        return this.f45506j;
    }

    public SSLSocketFactory B() {
        return this.f45507k;
    }

    public int C() {
        return this.f45521y;
    }

    public int b() {
        return this.f45518v;
    }

    public f c() {
        return this.f45510n;
    }

    public int e() {
        return this.f45519w;
    }

    public i f() {
        return this.f45513q;
    }

    public List<j> g() {
        return this.f45500d;
    }

    public l i() {
        return this.f45505i;
    }

    public m j() {
        return this.f45497a;
    }

    public n k() {
        return this.f45514r;
    }

    public o.c l() {
        return this.f45503g;
    }

    public boolean m() {
        return this.f45516t;
    }

    public boolean n() {
        return this.f45515s;
    }

    public HostnameVerifier o() {
        return this.f45509m;
    }

    public List<t> p() {
        return this.f45501e;
    }

    com.mbridge.msdk.thrid.okhttp.internal.cache.c q() {
        return null;
    }

    public List<t> r() {
        return this.f45502f;
    }

    public b s() {
        return new b(this);
    }

    public int t() {
        return this.f45522z;
    }

    public List<w> u() {
        return this.f45499c;
    }

    public Proxy v() {
        return this.f45498b;
    }

    public com.mbridge.msdk.thrid.okhttp.b w() {
        return this.f45511o;
    }

    public ProxySelector x() {
        return this.f45504h;
    }

    public int y() {
        return this.f45520x;
    }

    public boolean z() {
        return this.f45517u;
    }

    v(b bVar) {
        boolean z10;
        this.f45497a = bVar.f45523a;
        this.f45498b = bVar.f45524b;
        this.f45499c = bVar.f45525c;
        List<j> list = bVar.f45526d;
        this.f45500d = list;
        this.f45501e = com.mbridge.msdk.thrid.okhttp.internal.c.a(bVar.f45527e);
        this.f45502f = com.mbridge.msdk.thrid.okhttp.internal.c.a(bVar.f45528f);
        this.f45503g = bVar.f45529g;
        this.f45504h = bVar.f45530h;
        this.f45505i = bVar.f45531i;
        this.f45506j = bVar.f45532j;
        Iterator<j> it = list.iterator();
        loop0: while (true) {
            z10 = false;
            while (it.hasNext()) {
                z10 = (z10 || it.next().b()) ? true : z10;
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.f45533k;
        if (sSLSocketFactory == null && z10) {
            X509TrustManager x509TrustManagerA = com.mbridge.msdk.thrid.okhttp.internal.c.a();
            this.f45507k = a(x509TrustManagerA);
            this.f45508l = com.mbridge.msdk.thrid.okhttp.internal.tls.c.a(x509TrustManagerA);
        } else {
            this.f45507k = sSLSocketFactory;
            this.f45508l = bVar.f45534l;
        }
        if (this.f45507k != null) {
            com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(this.f45507k);
        }
        this.f45509m = bVar.f45535m;
        this.f45510n = bVar.f45536n.a(this.f45508l);
        this.f45511o = bVar.f45537o;
        this.f45512p = bVar.f45538p;
        this.f45513q = bVar.f45539q;
        this.f45514r = bVar.f45540r;
        this.f45515s = bVar.f45541s;
        this.f45516t = bVar.f45542t;
        this.f45517u = bVar.f45543u;
        this.f45518v = bVar.f45544v;
        this.f45519w = bVar.f45545w;
        this.f45520x = bVar.f45546x;
        this.f45521y = bVar.f45547y;
        this.f45522z = bVar.f45548z;
        if (this.f45501e.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f45501e);
        }
        if (this.f45502f.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f45502f);
        }
    }

    public com.mbridge.msdk.thrid.okhttp.b a() {
        return this.f45512p;
    }

    public d a(y yVar) {
        return x.a(this, yVar, false);
    }
}
