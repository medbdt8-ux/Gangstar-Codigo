package com.mbridge.msdk.thrid.okhttp;

import androidx.webkit.ProxyConfig;
import com.facebook.internal.security.CertificateUtil;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.thrid.okhttp.s;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final s f44903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n f44904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final SocketFactory f44905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b f44906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<w> f44907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List<j> f44908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final ProxySelector f44909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Proxy f44910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final SSLSocketFactory f44911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final HostnameVerifier f44912j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final f f44913k;

    public a(String str, int i10, n nVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, f fVar, b bVar, Proxy proxy, List<w> list, List<j> list2, ProxySelector proxySelector) {
        this.f44903a = new s.a().f(sSLSocketFactory != null ? "https" : ProxyConfig.MATCH_HTTP).b(str).a(i10).a();
        if (nVar == null) {
            throw new NullPointerException("dns == null");
        }
        this.f44904b = nVar;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.f44905c = socketFactory;
        if (bVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.f44906d = bVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.f44907e = com.mbridge.msdk.thrid.okhttp.internal.c.a(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.f44908f = com.mbridge.msdk.thrid.okhttp.internal.c.a(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.f44909g = proxySelector;
        this.f44910h = proxy;
        this.f44911i = sSLSocketFactory;
        this.f44912j = hostnameVerifier;
        this.f44913k = fVar;
    }

    public f a() {
        return this.f44913k;
    }

    public List<j> b() {
        return this.f44908f;
    }

    public n c() {
        return this.f44904b;
    }

    public HostnameVerifier d() {
        return this.f44912j;
    }

    public List<w> e() {
        return this.f44907e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f44903a.equals(aVar.f44903a) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public Proxy f() {
        return this.f44910h;
    }

    public b g() {
        return this.f44906d;
    }

    public ProxySelector h() {
        return this.f44909g;
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.f44903a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f44904b.hashCode()) * 31) + this.f44906d.hashCode()) * 31) + this.f44907e.hashCode()) * 31) + this.f44908f.hashCode()) * 31) + this.f44909g.hashCode()) * 31;
        Proxy proxy = this.f44910h;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f44911i;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f44912j;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        f fVar = this.f44913k;
        return iHashCode4 + (fVar != null ? fVar.hashCode() : 0);
    }

    public SocketFactory i() {
        return this.f44905c;
    }

    public SSLSocketFactory j() {
        return this.f44911i;
    }

    public s k() {
        return this.f44903a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f44903a.g());
        sb2.append(CertificateUtil.DELIMITER);
        sb2.append(this.f44903a.j());
        if (this.f44910h != null) {
            sb2.append(", proxy=");
            sb2.append(this.f44910h);
        } else {
            sb2.append(", proxySelector=");
            sb2.append(this.f44909g);
        }
        sb2.append("}");
        return sb2.toString();
    }

    boolean a(a aVar) {
        return this.f44904b.equals(aVar.f44904b) && this.f44906d.equals(aVar.f44906d) && this.f44907e.equals(aVar.f44907e) && this.f44908f.equals(aVar.f44908f) && this.f44909g.equals(aVar.f44909g) && com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f44910h, aVar.f44910h) && com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f44911i, aVar.f44911i) && com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f44912j, aVar.f44912j) && com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f44913k, aVar.f44913k) && k().j() == aVar.k().j();
    }
}
