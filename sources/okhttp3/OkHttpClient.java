package okhttp3;

import j$.time.Duration;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.c;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.k;
import okhttp3.m;
import okhttp3.o;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pd.c;

/* JADX INFO: loaded from: classes10.dex */
public class OkHttpClient implements Cloneable, c.a, o.a {
    public static final b F = new b(null);
    private static final List G = Util.immutableListOf(Protocol.HTTP_2, Protocol.HTTP_1_1);
    private static final List H = Util.immutableListOf(ConnectionSpec.f80266i, ConnectionSpec.f80268k);
    private final int A;
    private final int B;
    private final int C;
    private final long D;
    private final okhttp3.internal.connection.f E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f80362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f80363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f80364c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f80365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k.c f80366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f80367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final okhttp3.b f80368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f80369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f80370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final h f80371k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Cache f80372l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final j f80373m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Proxy f80374n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ProxySelector f80375o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final okhttp3.b f80376p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final SocketFactory f80377q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final SSLSocketFactory f80378r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final X509TrustManager f80379s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List f80380t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List f80381u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final HostnameVerifier f80382v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final CertificatePinner f80383w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final pd.c f80384x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f80385y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f80386z;

    public static final class a {
        private int A;
        private int B;
        private long C;
        private okhttp3.internal.connection.f D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i f80387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g f80388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f80389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f80390d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private k.c f80391e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f80392f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private okhttp3.b f80393g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f80394h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f80395i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private h f80396j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Cache f80397k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private j f80398l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Proxy f80399m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private ProxySelector f80400n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private okhttp3.b f80401o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private SocketFactory f80402p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private SSLSocketFactory f80403q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private X509TrustManager f80404r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f80405s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List f80406t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private HostnameVerifier f80407u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private CertificatePinner f80408v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private pd.c f80409w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f80410x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f80411y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f80412z;

        /* JADX INFO: renamed from: okhttp3.OkHttpClient$a$a, reason: collision with other inner class name */
        public static final class C1098a implements m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ oc.l f80413a;

            public C1098a(oc.l lVar) {
                this.f80413a = lVar;
            }

            @Override // okhttp3.m
            @NotNull
            public final Response intercept(@NotNull m.a chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                return (Response) this.f80413a.invoke(chain);
            }
        }

        public static final class b implements m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ oc.l f80414a;

            public b(oc.l lVar) {
                this.f80414a = lVar;
            }

            @Override // okhttp3.m
            @NotNull
            public final Response intercept(@NotNull m.a chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                return (Response) this.f80414a.invoke(chain);
            }
        }

        public a() {
            this.f80387a = new i();
            this.f80388b = new g();
            this.f80389c = new ArrayList();
            this.f80390d = new ArrayList();
            this.f80391e = Util.asFactory(k.f81025b);
            this.f80392f = true;
            okhttp3.b bVar = okhttp3.b.f80495b;
            this.f80393g = bVar;
            this.f80394h = true;
            this.f80395i = true;
            this.f80396j = h.f80502b;
            this.f80398l = j.f81022b;
            this.f80401o = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "getDefault()");
            this.f80402p = socketFactory;
            b bVar2 = OkHttpClient.F;
            this.f80405s = bVar2.getDEFAULT_CONNECTION_SPECS$okhttp();
            this.f80406t = bVar2.getDEFAULT_PROTOCOLS$okhttp();
            this.f80407u = pd.d.f81623a;
            this.f80408v = CertificatePinner.f80184d;
            this.f80411y = 10000;
            this.f80412z = 10000;
            this.A = 10000;
            this.C = 1024L;
        }

        @NotNull
        /* JADX INFO: renamed from: -addInterceptor, reason: not valid java name */
        public final a m9007addInterceptor(@NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return addInterceptor(new C1098a(block));
        }

        @NotNull
        /* JADX INFO: renamed from: -addNetworkInterceptor, reason: not valid java name */
        public final a m9008addNetworkInterceptor(@NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return addNetworkInterceptor(new b(block));
        }

        @NotNull
        public final a addInterceptor(@NotNull m interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            getInterceptors$okhttp().add(interceptor);
            return this;
        }

        @NotNull
        public final a addNetworkInterceptor(@NotNull m interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            getNetworkInterceptors$okhttp().add(interceptor);
            return this;
        }

        @NotNull
        public final a authenticator(@NotNull okhttp3.b authenticator) {
            Intrinsics.checkNotNullParameter(authenticator, "authenticator");
            setAuthenticator$okhttp(authenticator);
            return this;
        }

        @NotNull
        public final OkHttpClient build() {
            return new OkHttpClient(this);
        }

        @NotNull
        public final a cache(@Nullable Cache cache) {
            setCache$okhttp(cache);
            return this;
        }

        @NotNull
        public final a callTimeout(long j10, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            setCallTimeout$okhttp(Util.checkDuration("timeout", j10, unit));
            return this;
        }

        @NotNull
        public final a certificatePinner(@NotNull CertificatePinner certificatePinner) {
            Intrinsics.checkNotNullParameter(certificatePinner, "certificatePinner");
            if (!Intrinsics.areEqual(certificatePinner, getCertificatePinner$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setCertificatePinner$okhttp(certificatePinner);
            return this;
        }

        @NotNull
        public final a connectTimeout(long j10, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            setConnectTimeout$okhttp(Util.checkDuration("timeout", j10, unit));
            return this;
        }

        @NotNull
        public final a connectionPool(@NotNull g connectionPool) {
            Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
            setConnectionPool$okhttp(connectionPool);
            return this;
        }

        @NotNull
        public final a connectionSpecs(@NotNull List<ConnectionSpec> connectionSpecs) {
            Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
            if (!Intrinsics.areEqual(connectionSpecs, getConnectionSpecs$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setConnectionSpecs$okhttp(Util.toImmutableList(connectionSpecs));
            return this;
        }

        @NotNull
        public final a cookieJar(@NotNull h cookieJar) {
            Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
            setCookieJar$okhttp(cookieJar);
            return this;
        }

        @NotNull
        public final a dispatcher(@NotNull i dispatcher) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            setDispatcher$okhttp(dispatcher);
            return this;
        }

        @NotNull
        public final a dns(@NotNull j dns) {
            Intrinsics.checkNotNullParameter(dns, "dns");
            if (!Intrinsics.areEqual(dns, getDns$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setDns$okhttp(dns);
            return this;
        }

        @NotNull
        public final a eventListener(@NotNull k eventListener) {
            Intrinsics.checkNotNullParameter(eventListener, "eventListener");
            setEventListenerFactory$okhttp(Util.asFactory(eventListener));
            return this;
        }

        @NotNull
        public final a eventListenerFactory(@NotNull k.c eventListenerFactory) {
            Intrinsics.checkNotNullParameter(eventListenerFactory, "eventListenerFactory");
            setEventListenerFactory$okhttp(eventListenerFactory);
            return this;
        }

        @NotNull
        public final a followRedirects(boolean z10) {
            setFollowRedirects$okhttp(z10);
            return this;
        }

        @NotNull
        public final a followSslRedirects(boolean z10) {
            setFollowSslRedirects$okhttp(z10);
            return this;
        }

        @NotNull
        public final okhttp3.b getAuthenticator$okhttp() {
            return this.f80393g;
        }

        @Nullable
        public final Cache getCache$okhttp() {
            return this.f80397k;
        }

        public final int getCallTimeout$okhttp() {
            return this.f80410x;
        }

        @Nullable
        public final pd.c getCertificateChainCleaner$okhttp() {
            return this.f80409w;
        }

        @NotNull
        public final CertificatePinner getCertificatePinner$okhttp() {
            return this.f80408v;
        }

        public final int getConnectTimeout$okhttp() {
            return this.f80411y;
        }

        @NotNull
        public final g getConnectionPool$okhttp() {
            return this.f80388b;
        }

        @NotNull
        public final List<ConnectionSpec> getConnectionSpecs$okhttp() {
            return this.f80405s;
        }

        @NotNull
        public final h getCookieJar$okhttp() {
            return this.f80396j;
        }

        @NotNull
        public final i getDispatcher$okhttp() {
            return this.f80387a;
        }

        @NotNull
        public final j getDns$okhttp() {
            return this.f80398l;
        }

        @NotNull
        public final k.c getEventListenerFactory$okhttp() {
            return this.f80391e;
        }

        public final boolean getFollowRedirects$okhttp() {
            return this.f80394h;
        }

        public final boolean getFollowSslRedirects$okhttp() {
            return this.f80395i;
        }

        @NotNull
        public final HostnameVerifier getHostnameVerifier$okhttp() {
            return this.f80407u;
        }

        @NotNull
        public final List<m> getInterceptors$okhttp() {
            return this.f80389c;
        }

        public final long getMinWebSocketMessageToCompress$okhttp() {
            return this.C;
        }

        @NotNull
        public final List<m> getNetworkInterceptors$okhttp() {
            return this.f80390d;
        }

        public final int getPingInterval$okhttp() {
            return this.B;
        }

        @NotNull
        public final List<Protocol> getProtocols$okhttp() {
            return this.f80406t;
        }

        @Nullable
        public final Proxy getProxy$okhttp() {
            return this.f80399m;
        }

        @NotNull
        public final okhttp3.b getProxyAuthenticator$okhttp() {
            return this.f80401o;
        }

        @Nullable
        public final ProxySelector getProxySelector$okhttp() {
            return this.f80400n;
        }

        public final int getReadTimeout$okhttp() {
            return this.f80412z;
        }

        public final boolean getRetryOnConnectionFailure$okhttp() {
            return this.f80392f;
        }

        @Nullable
        public final okhttp3.internal.connection.f getRouteDatabase$okhttp() {
            return this.D;
        }

        @NotNull
        public final SocketFactory getSocketFactory$okhttp() {
            return this.f80402p;
        }

        @Nullable
        public final SSLSocketFactory getSslSocketFactoryOrNull$okhttp() {
            return this.f80403q;
        }

        public final int getWriteTimeout$okhttp() {
            return this.A;
        }

        @Nullable
        public final X509TrustManager getX509TrustManagerOrNull$okhttp() {
            return this.f80404r;
        }

        @NotNull
        public final a hostnameVerifier(@NotNull HostnameVerifier hostnameVerifier) {
            Intrinsics.checkNotNullParameter(hostnameVerifier, "hostnameVerifier");
            if (!Intrinsics.areEqual(hostnameVerifier, getHostnameVerifier$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setHostnameVerifier$okhttp(hostnameVerifier);
            return this;
        }

        @NotNull
        public final List<m> interceptors() {
            return this.f80389c;
        }

        @NotNull
        public final a minWebSocketMessageToCompress(long j10) {
            if (j10 < 0) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("minWebSocketMessageToCompress must be positive: ", Long.valueOf(j10)).toString());
            }
            setMinWebSocketMessageToCompress$okhttp(j10);
            return this;
        }

        @NotNull
        public final List<m> networkInterceptors() {
            return this.f80390d;
        }

        @NotNull
        public final a pingInterval(long j10, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            setPingInterval$okhttp(Util.checkDuration("interval", j10, unit));
            return this;
        }

        @NotNull
        public final a protocols(@NotNull List<? extends Protocol> protocols) {
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            List mutableList = b0.toMutableList((Collection) protocols);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!mutableList.contains(protocol) && !mutableList.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("protocols must contain h2_prior_knowledge or http/1.1: ", mutableList).toString());
            }
            if (mutableList.contains(protocol) && mutableList.size() > 1) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("protocols containing h2_prior_knowledge cannot use other protocols: ", mutableList).toString());
            }
            if (mutableList.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("protocols must not contain http/1.0: ", mutableList).toString());
            }
            if (mutableList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            mutableList.remove(Protocol.SPDY_3);
            if (!Intrinsics.areEqual(mutableList, getProtocols$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            List<? extends Protocol> listUnmodifiableList = Collections.unmodifiableList(mutableList);
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
            setProtocols$okhttp(listUnmodifiableList);
            return this;
        }

        @NotNull
        public final a proxy(@Nullable Proxy proxy) {
            if (!Intrinsics.areEqual(proxy, getProxy$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setProxy$okhttp(proxy);
            return this;
        }

        @NotNull
        public final a proxyAuthenticator(@NotNull okhttp3.b proxyAuthenticator) {
            Intrinsics.checkNotNullParameter(proxyAuthenticator, "proxyAuthenticator");
            if (!Intrinsics.areEqual(proxyAuthenticator, getProxyAuthenticator$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setProxyAuthenticator$okhttp(proxyAuthenticator);
            return this;
        }

        @NotNull
        public final a proxySelector(@NotNull ProxySelector proxySelector) {
            Intrinsics.checkNotNullParameter(proxySelector, "proxySelector");
            if (!Intrinsics.areEqual(proxySelector, getProxySelector$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setProxySelector$okhttp(proxySelector);
            return this;
        }

        @NotNull
        public final a readTimeout(long j10, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            setReadTimeout$okhttp(Util.checkDuration("timeout", j10, unit));
            return this;
        }

        @NotNull
        public final a retryOnConnectionFailure(boolean z10) {
            setRetryOnConnectionFailure$okhttp(z10);
            return this;
        }

        public final void setAuthenticator$okhttp(@NotNull okhttp3.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<set-?>");
            this.f80393g = bVar;
        }

        public final void setCache$okhttp(@Nullable Cache cache) {
            this.f80397k = cache;
        }

        public final void setCallTimeout$okhttp(int i10) {
            this.f80410x = i10;
        }

        public final void setCertificateChainCleaner$okhttp(@Nullable pd.c cVar) {
            this.f80409w = cVar;
        }

        public final void setCertificatePinner$okhttp(@NotNull CertificatePinner certificatePinner) {
            Intrinsics.checkNotNullParameter(certificatePinner, "<set-?>");
            this.f80408v = certificatePinner;
        }

        public final void setConnectTimeout$okhttp(int i10) {
            this.f80411y = i10;
        }

        public final void setConnectionPool$okhttp(@NotNull g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "<set-?>");
            this.f80388b = gVar;
        }

        public final void setConnectionSpecs$okhttp(@NotNull List<ConnectionSpec> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f80405s = list;
        }

        public final void setCookieJar$okhttp(@NotNull h hVar) {
            Intrinsics.checkNotNullParameter(hVar, "<set-?>");
            this.f80396j = hVar;
        }

        public final void setDispatcher$okhttp(@NotNull i iVar) {
            Intrinsics.checkNotNullParameter(iVar, "<set-?>");
            this.f80387a = iVar;
        }

        public final void setDns$okhttp(@NotNull j jVar) {
            Intrinsics.checkNotNullParameter(jVar, "<set-?>");
            this.f80398l = jVar;
        }

        public final void setEventListenerFactory$okhttp(@NotNull k.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "<set-?>");
            this.f80391e = cVar;
        }

        public final void setFollowRedirects$okhttp(boolean z10) {
            this.f80394h = z10;
        }

        public final void setFollowSslRedirects$okhttp(boolean z10) {
            this.f80395i = z10;
        }

        public final void setHostnameVerifier$okhttp(@NotNull HostnameVerifier hostnameVerifier) {
            Intrinsics.checkNotNullParameter(hostnameVerifier, "<set-?>");
            this.f80407u = hostnameVerifier;
        }

        public final void setMinWebSocketMessageToCompress$okhttp(long j10) {
            this.C = j10;
        }

        public final void setPingInterval$okhttp(int i10) {
            this.B = i10;
        }

        public final void setProtocols$okhttp(@NotNull List<? extends Protocol> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f80406t = list;
        }

        public final void setProxy$okhttp(@Nullable Proxy proxy) {
            this.f80399m = proxy;
        }

        public final void setProxyAuthenticator$okhttp(@NotNull okhttp3.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<set-?>");
            this.f80401o = bVar;
        }

        public final void setProxySelector$okhttp(@Nullable ProxySelector proxySelector) {
            this.f80400n = proxySelector;
        }

        public final void setReadTimeout$okhttp(int i10) {
            this.f80412z = i10;
        }

        public final void setRetryOnConnectionFailure$okhttp(boolean z10) {
            this.f80392f = z10;
        }

        public final void setRouteDatabase$okhttp(@Nullable okhttp3.internal.connection.f fVar) {
            this.D = fVar;
        }

        public final void setSocketFactory$okhttp(@NotNull SocketFactory socketFactory) {
            Intrinsics.checkNotNullParameter(socketFactory, "<set-?>");
            this.f80402p = socketFactory;
        }

        public final void setSslSocketFactoryOrNull$okhttp(@Nullable SSLSocketFactory sSLSocketFactory) {
            this.f80403q = sSLSocketFactory;
        }

        public final void setWriteTimeout$okhttp(int i10) {
            this.A = i10;
        }

        public final void setX509TrustManagerOrNull$okhttp(@Nullable X509TrustManager x509TrustManager) {
            this.f80404r = x509TrustManager;
        }

        @NotNull
        public final a socketFactory(@NotNull SocketFactory socketFactory) {
            Intrinsics.checkNotNullParameter(socketFactory, "socketFactory");
            if (socketFactory instanceof SSLSocketFactory) {
                throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
            }
            if (!Intrinsics.areEqual(socketFactory, getSocketFactory$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setSocketFactory$okhttp(socketFactory);
            return this;
        }

        @NotNull
        public final a sslSocketFactory(@NotNull SSLSocketFactory sslSocketFactory) throws IllegalAccessException {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            if (!Intrinsics.areEqual(sslSocketFactory, getSslSocketFactoryOrNull$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setSslSocketFactoryOrNull$okhttp(sslSocketFactory);
            Platform.Companion companion = Platform.f80935a;
            X509TrustManager x509TrustManagerTrustManager = companion.get().trustManager(sslSocketFactory);
            if (x509TrustManagerTrustManager != null) {
                setX509TrustManagerOrNull$okhttp(x509TrustManagerTrustManager);
                Platform platform = companion.get();
                X509TrustManager x509TrustManagerOrNull$okhttp = getX509TrustManagerOrNull$okhttp();
                Intrinsics.checkNotNull(x509TrustManagerOrNull$okhttp);
                setCertificateChainCleaner$okhttp(platform.buildCertificateChainCleaner(x509TrustManagerOrNull$okhttp));
                return this;
            }
            throw new IllegalStateException("Unable to extract the trust manager on " + companion.get() + ", sslSocketFactory is " + sslSocketFactory.getClass());
        }

        @NotNull
        public final a writeTimeout(long j10, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            setWriteTimeout$okhttp(Util.checkDuration("timeout", j10, unit));
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final a callTimeout(@NotNull Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            callTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final a connectTimeout(@NotNull Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            connectTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final a pingInterval(@NotNull Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            pingInterval(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final a readTimeout(@NotNull Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            readTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @IgnoreJRERequirement
        @NotNull
        public final a writeTimeout(@NotNull Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            writeTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @NotNull
        public final a sslSocketFactory(@NotNull SSLSocketFactory sslSocketFactory, @NotNull X509TrustManager trustManager) {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            if (!Intrinsics.areEqual(sslSocketFactory, getSslSocketFactoryOrNull$okhttp()) || !Intrinsics.areEqual(trustManager, getX509TrustManagerOrNull$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setSslSocketFactoryOrNull$okhttp(sslSocketFactory);
            setCertificateChainCleaner$okhttp(pd.c.f81622a.get(trustManager));
            setX509TrustManagerOrNull$okhttp(trustManager);
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull OkHttpClient okHttpClient) {
            this();
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            this.f80387a = okHttpClient.dispatcher();
            this.f80388b = okHttpClient.connectionPool();
            b0.addAll(this.f80389c, okHttpClient.interceptors());
            b0.addAll(this.f80390d, okHttpClient.networkInterceptors());
            this.f80391e = okHttpClient.eventListenerFactory();
            this.f80392f = okHttpClient.retryOnConnectionFailure();
            this.f80393g = okHttpClient.authenticator();
            this.f80394h = okHttpClient.followRedirects();
            this.f80395i = okHttpClient.followSslRedirects();
            this.f80396j = okHttpClient.cookieJar();
            this.f80397k = okHttpClient.cache();
            this.f80398l = okHttpClient.dns();
            this.f80399m = okHttpClient.proxy();
            this.f80400n = okHttpClient.proxySelector();
            this.f80401o = okHttpClient.proxyAuthenticator();
            this.f80402p = okHttpClient.socketFactory();
            this.f80403q = okHttpClient.f80378r;
            this.f80404r = okHttpClient.x509TrustManager();
            this.f80405s = okHttpClient.connectionSpecs();
            this.f80406t = okHttpClient.protocols();
            this.f80407u = okHttpClient.hostnameVerifier();
            this.f80408v = okHttpClient.certificatePinner();
            this.f80409w = okHttpClient.certificateChainCleaner();
            this.f80410x = okHttpClient.callTimeoutMillis();
            this.f80411y = okHttpClient.connectTimeoutMillis();
            this.f80412z = okHttpClient.readTimeoutMillis();
            this.A = okHttpClient.writeTimeoutMillis();
            this.B = okHttpClient.pingIntervalMillis();
            this.C = okHttpClient.minWebSocketMessageToCompress();
            this.D = okHttpClient.getRouteDatabase();
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final List<ConnectionSpec> getDEFAULT_CONNECTION_SPECS$okhttp() {
            return OkHttpClient.H;
        }

        @NotNull
        public final List<Protocol> getDEFAULT_PROTOCOLS$okhttp() {
            return OkHttpClient.G;
        }

        private b() {
        }
    }

    public OkHttpClient(@NotNull a builder) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector$okhttp;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f80362a = builder.getDispatcher$okhttp();
        this.f80363b = builder.getConnectionPool$okhttp();
        this.f80364c = Util.toImmutableList(builder.getInterceptors$okhttp());
        this.f80365e = Util.toImmutableList(builder.getNetworkInterceptors$okhttp());
        this.f80366f = builder.getEventListenerFactory$okhttp();
        this.f80367g = builder.getRetryOnConnectionFailure$okhttp();
        this.f80368h = builder.getAuthenticator$okhttp();
        this.f80369i = builder.getFollowRedirects$okhttp();
        this.f80370j = builder.getFollowSslRedirects$okhttp();
        this.f80371k = builder.getCookieJar$okhttp();
        this.f80372l = builder.getCache$okhttp();
        this.f80373m = builder.getDns$okhttp();
        this.f80374n = builder.getProxy$okhttp();
        if (builder.getProxy$okhttp() != null) {
            proxySelector$okhttp = od.a.f80121a;
        } else {
            proxySelector$okhttp = builder.getProxySelector$okhttp();
            proxySelector$okhttp = proxySelector$okhttp == null ? ProxySelector.getDefault() : proxySelector$okhttp;
            if (proxySelector$okhttp == null) {
                proxySelector$okhttp = od.a.f80121a;
            }
        }
        this.f80375o = proxySelector$okhttp;
        this.f80376p = builder.getProxyAuthenticator$okhttp();
        this.f80377q = builder.getSocketFactory$okhttp();
        List<ConnectionSpec> connectionSpecs$okhttp = builder.getConnectionSpecs$okhttp();
        this.f80380t = connectionSpecs$okhttp;
        this.f80381u = builder.getProtocols$okhttp();
        this.f80382v = builder.getHostnameVerifier$okhttp();
        this.f80385y = builder.getCallTimeout$okhttp();
        this.f80386z = builder.getConnectTimeout$okhttp();
        this.A = builder.getReadTimeout$okhttp();
        this.B = builder.getWriteTimeout$okhttp();
        this.C = builder.getPingInterval$okhttp();
        this.D = builder.getMinWebSocketMessageToCompress$okhttp();
        okhttp3.internal.connection.f routeDatabase$okhttp = builder.getRouteDatabase$okhttp();
        this.E = routeDatabase$okhttp == null ? new okhttp3.internal.connection.f() : routeDatabase$okhttp;
        List<ConnectionSpec> list = connectionSpecs$okhttp;
        if ((list instanceof Collection) && list.isEmpty()) {
            this.f80378r = null;
            this.f80384x = null;
            this.f80379s = null;
            this.f80383w = CertificatePinner.f80184d;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ConnectionSpec) it.next()).isTls()) {
                    if (builder.getSslSocketFactoryOrNull$okhttp() != null) {
                        this.f80378r = builder.getSslSocketFactoryOrNull$okhttp();
                        pd.c certificateChainCleaner$okhttp = builder.getCertificateChainCleaner$okhttp();
                        Intrinsics.checkNotNull(certificateChainCleaner$okhttp);
                        this.f80384x = certificateChainCleaner$okhttp;
                        X509TrustManager x509TrustManagerOrNull$okhttp = builder.getX509TrustManagerOrNull$okhttp();
                        Intrinsics.checkNotNull(x509TrustManagerOrNull$okhttp);
                        this.f80379s = x509TrustManagerOrNull$okhttp;
                        CertificatePinner certificatePinner$okhttp = builder.getCertificatePinner$okhttp();
                        Intrinsics.checkNotNull(certificateChainCleaner$okhttp);
                        this.f80383w = certificatePinner$okhttp.withCertificateChainCleaner$okhttp(certificateChainCleaner$okhttp);
                    } else {
                        Platform.Companion companion = Platform.f80935a;
                        X509TrustManager x509TrustManagerPlatformTrustManager = companion.get().platformTrustManager();
                        this.f80379s = x509TrustManagerPlatformTrustManager;
                        Platform platform = companion.get();
                        Intrinsics.checkNotNull(x509TrustManagerPlatformTrustManager);
                        this.f80378r = platform.newSslSocketFactory(x509TrustManagerPlatformTrustManager);
                        c.a aVar = pd.c.f81622a;
                        Intrinsics.checkNotNull(x509TrustManagerPlatformTrustManager);
                        pd.c cVar = aVar.get(x509TrustManagerPlatformTrustManager);
                        this.f80384x = cVar;
                        CertificatePinner certificatePinner$okhttp2 = builder.getCertificatePinner$okhttp();
                        Intrinsics.checkNotNull(cVar);
                        this.f80383w = certificatePinner$okhttp2.withCertificateChainCleaner$okhttp(cVar);
                    }
                }
            }
            this.f80378r = null;
            this.f80384x = null;
            this.f80379s = null;
            this.f80383w = CertificatePinner.f80184d;
        }
        a();
    }

    private final void a() {
        if (this.f80364c.contains(null)) {
            throw new IllegalStateException(Intrinsics.stringPlus("Null interceptor: ", interceptors()).toString());
        }
        if (this.f80365e.contains(null)) {
            throw new IllegalStateException(Intrinsics.stringPlus("Null network interceptor: ", networkInterceptors()).toString());
        }
        List list = this.f80380t;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ConnectionSpec) it.next()).isTls()) {
                    if (this.f80378r == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f80384x == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f80379s == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.f80378r != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f80384x != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f80379s != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!Intrinsics.areEqual(this.f80383w, CertificatePinner.f80184d)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_authenticator, reason: not valid java name */
    public final okhttp3.b m8981deprecated_authenticator() {
        return this.f80368h;
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_cache, reason: not valid java name */
    public final Cache m8982deprecated_cache() {
        return this.f80372l;
    }

    /* JADX INFO: renamed from: -deprecated_callTimeoutMillis, reason: not valid java name */
    public final int m8983deprecated_callTimeoutMillis() {
        return this.f80385y;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_certificatePinner, reason: not valid java name */
    public final CertificatePinner m8984deprecated_certificatePinner() {
        return this.f80383w;
    }

    /* JADX INFO: renamed from: -deprecated_connectTimeoutMillis, reason: not valid java name */
    public final int m8985deprecated_connectTimeoutMillis() {
        return this.f80386z;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_connectionPool, reason: not valid java name */
    public final g m8986deprecated_connectionPool() {
        return this.f80363b;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_connectionSpecs, reason: not valid java name */
    public final List<ConnectionSpec> m8987deprecated_connectionSpecs() {
        return this.f80380t;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_cookieJar, reason: not valid java name */
    public final h m8988deprecated_cookieJar() {
        return this.f80371k;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_dispatcher, reason: not valid java name */
    public final i m8989deprecated_dispatcher() {
        return this.f80362a;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_dns, reason: not valid java name */
    public final j m8990deprecated_dns() {
        return this.f80373m;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_eventListenerFactory, reason: not valid java name */
    public final k.c m8991deprecated_eventListenerFactory() {
        return this.f80366f;
    }

    /* JADX INFO: renamed from: -deprecated_followRedirects, reason: not valid java name */
    public final boolean m8992deprecated_followRedirects() {
        return this.f80369i;
    }

    /* JADX INFO: renamed from: -deprecated_followSslRedirects, reason: not valid java name */
    public final boolean m8993deprecated_followSslRedirects() {
        return this.f80370j;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_hostnameVerifier, reason: not valid java name */
    public final HostnameVerifier m8994deprecated_hostnameVerifier() {
        return this.f80382v;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_interceptors, reason: not valid java name */
    public final List<m> m8995deprecated_interceptors() {
        return this.f80364c;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_networkInterceptors, reason: not valid java name */
    public final List<m> m8996deprecated_networkInterceptors() {
        return this.f80365e;
    }

    /* JADX INFO: renamed from: -deprecated_pingIntervalMillis, reason: not valid java name */
    public final int m8997deprecated_pingIntervalMillis() {
        return this.C;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_protocols, reason: not valid java name */
    public final List<Protocol> m8998deprecated_protocols() {
        return this.f80381u;
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_proxy, reason: not valid java name */
    public final Proxy m8999deprecated_proxy() {
        return this.f80374n;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_proxyAuthenticator, reason: not valid java name */
    public final okhttp3.b m9000deprecated_proxyAuthenticator() {
        return this.f80376p;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_proxySelector, reason: not valid java name */
    public final ProxySelector m9001deprecated_proxySelector() {
        return this.f80375o;
    }

    /* JADX INFO: renamed from: -deprecated_readTimeoutMillis, reason: not valid java name */
    public final int m9002deprecated_readTimeoutMillis() {
        return this.A;
    }

    /* JADX INFO: renamed from: -deprecated_retryOnConnectionFailure, reason: not valid java name */
    public final boolean m9003deprecated_retryOnConnectionFailure() {
        return this.f80367g;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_socketFactory, reason: not valid java name */
    public final SocketFactory m9004deprecated_socketFactory() {
        return this.f80377q;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_sslSocketFactory, reason: not valid java name */
    public final SSLSocketFactory m9005deprecated_sslSocketFactory() {
        return sslSocketFactory();
    }

    /* JADX INFO: renamed from: -deprecated_writeTimeoutMillis, reason: not valid java name */
    public final int m9006deprecated_writeTimeoutMillis() {
        return this.B;
    }

    @NotNull
    public final okhttp3.b authenticator() {
        return this.f80368h;
    }

    @Nullable
    public final Cache cache() {
        return this.f80372l;
    }

    public final int callTimeoutMillis() {
        return this.f80385y;
    }

    @Nullable
    public final pd.c certificateChainCleaner() {
        return this.f80384x;
    }

    @NotNull
    public final CertificatePinner certificatePinner() {
        return this.f80383w;
    }

    @NotNull
    public Object clone() {
        return super.clone();
    }

    public final int connectTimeoutMillis() {
        return this.f80386z;
    }

    @NotNull
    public final g connectionPool() {
        return this.f80363b;
    }

    @NotNull
    public final List<ConnectionSpec> connectionSpecs() {
        return this.f80380t;
    }

    @NotNull
    public final h cookieJar() {
        return this.f80371k;
    }

    @NotNull
    public final i dispatcher() {
        return this.f80362a;
    }

    @NotNull
    public final j dns() {
        return this.f80373m;
    }

    @NotNull
    public final k.c eventListenerFactory() {
        return this.f80366f;
    }

    public final boolean followRedirects() {
        return this.f80369i;
    }

    public final boolean followSslRedirects() {
        return this.f80370j;
    }

    @NotNull
    public final okhttp3.internal.connection.f getRouteDatabase() {
        return this.E;
    }

    @NotNull
    public final HostnameVerifier hostnameVerifier() {
        return this.f80382v;
    }

    @NotNull
    public final List<m> interceptors() {
        return this.f80364c;
    }

    public final long minWebSocketMessageToCompress() {
        return this.D;
    }

    @NotNull
    public final List<m> networkInterceptors() {
        return this.f80365e;
    }

    @NotNull
    public a newBuilder() {
        return new a(this);
    }

    @Override // okhttp3.c.a
    @NotNull
    public c newCall(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new RealCall(this, request, false);
    }

    @Override // okhttp3.o.a
    @NotNull
    public o newWebSocket(@NotNull Request request, @NotNull p listener) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        RealWebSocket realWebSocket = new RealWebSocket(TaskRunner.f80626i, request, listener, new Random(), this.C, null, this.D);
        realWebSocket.connect(this);
        return realWebSocket;
    }

    public final int pingIntervalMillis() {
        return this.C;
    }

    @NotNull
    public final List<Protocol> protocols() {
        return this.f80381u;
    }

    @Nullable
    public final Proxy proxy() {
        return this.f80374n;
    }

    @NotNull
    public final okhttp3.b proxyAuthenticator() {
        return this.f80376p;
    }

    @NotNull
    public final ProxySelector proxySelector() {
        return this.f80375o;
    }

    public final int readTimeoutMillis() {
        return this.A;
    }

    public final boolean retryOnConnectionFailure() {
        return this.f80367g;
    }

    @NotNull
    public final SocketFactory socketFactory() {
        return this.f80377q;
    }

    @NotNull
    public final SSLSocketFactory sslSocketFactory() {
        SSLSocketFactory sSLSocketFactory = this.f80378r;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int writeTimeoutMillis() {
        return this.B;
    }

    @Nullable
    public final X509TrustManager x509TrustManager() {
        return this.f80379s;
    }

    public OkHttpClient() {
        this(new a());
    }
}
