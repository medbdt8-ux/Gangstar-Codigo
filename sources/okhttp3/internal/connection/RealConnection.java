package okhttp3.internal.connection;

import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import okhttp3.CertificatePinner;
import okhttp3.CipherSuite;
import okhttp3.ConnectionSpec;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.k;
import okhttp3.n;
import okio.Okio;
import okio.a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RealConnection extends Http2Connection.b implements okhttp3.f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f80660t = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f80661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f80662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Socket f80663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Socket f80664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handshake f80665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Protocol f80666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Http2Connection f80667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private okio.e f80668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private okio.d f80669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f80670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f80671m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f80672n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f80673o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f80674p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f80675q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f80676r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f80677s;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final RealConnection newTestConnection(@NotNull e connectionPool, @NotNull n route, @NotNull Socket socket, long j10) {
            Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(socket, "socket");
            RealConnection realConnection = new RealConnection(connectionPool, route);
            realConnection.f80664f = socket;
            realConnection.setIdleAtNs$okhttp(j10);
            return realConnection;
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            iArr[Proxy.Type.HTTP.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class c extends RealWebSocket.d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ okio.e f80678e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ okio.d f80679f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ okhttp3.internal.connection.c f80680g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(okio.e eVar, okio.d dVar, okhttp3.internal.connection.c cVar) {
            super(true, eVar, dVar);
            this.f80678e = eVar;
            this.f80679f = dVar;
            this.f80680g = cVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f80680g.bodyComplete(-1L, true, true, null);
        }
    }

    public RealConnection(@NotNull e connectionPool, @NotNull n route) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(route, "route");
        this.f80661c = connectionPool;
        this.f80662d = route;
        this.f80675q = 1;
        this.f80676r = new ArrayList();
        this.f80677s = Long.MAX_VALUE;
    }

    private final boolean a(HttpUrl httpUrl, Handshake handshake) {
        List<Certificate> listPeerCertificates = handshake.peerCertificates();
        return !listPeerCertificates.isEmpty() && pd.d.f81623a.verify(httpUrl.host(), (X509Certificate) listPeerCertificates.get(0));
    }

    private final void b(int i10, int i11, okhttp3.c cVar, k kVar) throws IOException {
        Socket socketCreateSocket;
        Proxy proxy = this.f80662d.proxy();
        okhttp3.a aVarAddress = this.f80662d.address();
        Proxy.Type type = proxy.type();
        int i12 = type == null ? -1 : b.$EnumSwitchMapping$0[type.ordinal()];
        if (i12 == 1 || i12 == 2) {
            socketCreateSocket = aVarAddress.socketFactory().createSocket();
            Intrinsics.checkNotNull(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.f80663e = socketCreateSocket;
        kVar.connectStart(cVar, this.f80662d.socketAddress(), proxy);
        socketCreateSocket.setSoTimeout(i11);
        try {
            Platform.f80935a.get().connectSocket(socketCreateSocket, this.f80662d.socketAddress(), i10);
            try {
                this.f80668j = Okio.buffer(Okio.source(socketCreateSocket));
                this.f80669k = Okio.buffer(Okio.sink(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (Intrinsics.areEqual(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException(Intrinsics.stringPlus("Failed to connect to ", this.f80662d.socketAddress()));
            connectException.initCause(e11);
            throw connectException;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void c(okhttp3.internal.connection.b bVar) throws Throwable {
        final okhttp3.a aVarAddress = this.f80662d.address();
        SSLSocketFactory sslSocketFactory = aVarAddress.sslSocketFactory();
        SSLSocket sSLSocket = null;
        try {
            Intrinsics.checkNotNull(sslSocketFactory);
            Socket socketCreateSocket = sslSocketFactory.createSocket(this.f80663e, aVarAddress.url().host(), aVarAddress.url().port(), true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                ConnectionSpec connectionSpecConfigureSecureSocket = bVar.configureSecureSocket(sSLSocket2);
                if (connectionSpecConfigureSecureSocket.supportsTlsExtensions()) {
                    Platform.f80935a.get().configureTlsExtensions(sSLSocket2, aVarAddress.url().host(), aVarAddress.protocols());
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                Handshake.Companion companion = Handshake.f80292e;
                Intrinsics.checkNotNullExpressionValue(sslSocketSession, "sslSocketSession");
                final Handshake handshake = companion.get(sslSocketSession);
                HostnameVerifier hostnameVerifier = aVarAddress.hostnameVerifier();
                Intrinsics.checkNotNull(hostnameVerifier);
                if (hostnameVerifier.verify(aVarAddress.url().host(), sslSocketSession)) {
                    final CertificatePinner certificatePinner = aVarAddress.certificatePinner();
                    Intrinsics.checkNotNull(certificatePinner);
                    this.f80665g = new Handshake(handshake.tlsVersion(), handshake.cipherSuite(), handshake.localCertificates(), new oc.a() { // from class: okhttp3.internal.connection.RealConnection$connectTls$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // oc.a
                        @NotNull
                        public final List<Certificate> invoke() {
                            pd.c certificateChainCleaner$okhttp = certificatePinner.getCertificateChainCleaner$okhttp();
                            Intrinsics.checkNotNull(certificateChainCleaner$okhttp);
                            return certificateChainCleaner$okhttp.clean(handshake.peerCertificates(), aVarAddress.url().host());
                        }
                    });
                    certificatePinner.check$okhttp(aVarAddress.url().host(), new oc.a() { // from class: okhttp3.internal.connection.RealConnection$connectTls$2
                        {
                            super(0);
                        }

                        @Override // oc.a
                        @NotNull
                        public final List<X509Certificate> invoke() {
                            Handshake handshake2 = this.this$0.f80665g;
                            Intrinsics.checkNotNull(handshake2);
                            List<Certificate> listPeerCertificates = handshake2.peerCertificates();
                            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(listPeerCertificates, 10));
                            Iterator<T> it = listPeerCertificates.iterator();
                            while (it.hasNext()) {
                                arrayList.add((X509Certificate) ((Certificate) it.next()));
                            }
                            return arrayList;
                        }
                    });
                    String selectedProtocol = connectionSpecConfigureSecureSocket.supportsTlsExtensions() ? Platform.f80935a.get().getSelectedProtocol(sSLSocket2) : null;
                    this.f80664f = sSLSocket2;
                    this.f80668j = Okio.buffer(Okio.source(sSLSocket2));
                    this.f80669k = Okio.buffer(Okio.sink(sSLSocket2));
                    this.f80666h = selectedProtocol != null ? Protocol.f80415a.get(selectedProtocol) : Protocol.HTTP_1_1;
                    Platform.f80935a.get().afterHandshake(sSLSocket2);
                    return;
                }
                List<Certificate> listPeerCertificates = handshake.peerCertificates();
                if (listPeerCertificates.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + aVarAddress.url().host() + " not verified (no certificates)");
                }
                X509Certificate x509Certificate = (X509Certificate) listPeerCertificates.get(0);
                throw new SSLPeerUnverifiedException(j.trimMargin$default("\n              |Hostname " + aVarAddress.url().host() + " not verified:\n              |    certificate: " + CertificatePinner.f80183c.pin(x509Certificate) + "\n              |    DN: " + ((Object) x509Certificate.getSubjectDN().getName()) + "\n              |    subjectAltNames: " + pd.d.f81623a.allSubjectAltNames(x509Certificate) + "\n              ", null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    Platform.f80935a.get().afterHandshake(sSLSocket);
                }
                if (sSLSocket != null) {
                    Util.closeQuietly((Socket) sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void d(int i10, int i11, int i12, okhttp3.c cVar, k kVar) throws IOException {
        Request requestF = f();
        HttpUrl httpUrlUrl = requestF.url();
        int i13 = 0;
        while (i13 < 21) {
            i13++;
            b(i10, i11, cVar, kVar);
            requestF = e(i11, i12, requestF, httpUrlUrl);
            if (requestF == null) {
                return;
            }
            Socket socket = this.f80663e;
            if (socket != null) {
                Util.closeQuietly(socket);
            }
            this.f80663e = null;
            this.f80669k = null;
            this.f80668j = null;
            kVar.connectEnd(cVar, this.f80662d.socketAddress(), this.f80662d.proxy(), null);
        }
    }

    private final Request e(int i10, int i11, Request request, HttpUrl httpUrl) throws IOException {
        String str = "CONNECT " + Util.toHostHeader(httpUrl, true) + " HTTP/1.1";
        while (true) {
            okio.e eVar = this.f80668j;
            Intrinsics.checkNotNull(eVar);
            okio.d dVar = this.f80669k;
            Intrinsics.checkNotNull(dVar);
            Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(null, this, eVar, dVar);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            eVar.timeout().timeout(i10, timeUnit);
            dVar.timeout().timeout(i11, timeUnit);
            http1ExchangeCodec.writeRequest(request.headers(), str);
            http1ExchangeCodec.finishRequest();
            Response.a responseHeaders = http1ExchangeCodec.readResponseHeaders(false);
            Intrinsics.checkNotNull(responseHeaders);
            Response responseBuild = responseHeaders.request(request).build();
            http1ExchangeCodec.skipConnectBody(responseBuild);
            int iCode = responseBuild.code();
            if (iCode == 200) {
                if (eVar.getBuffer().exhausted() && dVar.getBuffer().exhausted()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iCode != 407) {
                throw new IOException(Intrinsics.stringPlus("Unexpected response code for CONNECT: ", Integer.valueOf(responseBuild.code())));
            }
            Request requestAuthenticate = this.f80662d.address().proxyAuthenticator().authenticate(this.f80662d, responseBuild);
            if (requestAuthenticate == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (j.equals("close", Response.header$default(responseBuild, "Connection", null, 2, null), true)) {
                return requestAuthenticate;
            }
            request = requestAuthenticate;
        }
    }

    private final Request f() throws IOException {
        Request requestBuild = new Request.Builder().url(this.f80662d.address().url()).method("CONNECT", null).header("Host", Util.toHostHeader(this.f80662d.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header(Command.HTTP_HEADER_USER_AGENT, "okhttp/4.10.0").build();
        Request requestAuthenticate = this.f80662d.address().proxyAuthenticator().authenticate(this.f80662d, new Response.a().request(requestBuild).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").body(Util.f80513c).sentRequestAtMillis(-1L).receivedResponseAtMillis(-1L).header("Proxy-Authenticate", "OkHttp-Preemptive").build());
        return requestAuthenticate == null ? requestBuild : requestAuthenticate;
    }

    private final void g(okhttp3.internal.connection.b bVar, int i10, okhttp3.c cVar, k kVar) throws Throwable {
        if (this.f80662d.address().sslSocketFactory() != null) {
            kVar.secureConnectStart(cVar);
            c(bVar);
            kVar.secureConnectEnd(cVar, this.f80665g);
            if (this.f80666h == Protocol.HTTP_2) {
                i(i10);
                return;
            }
            return;
        }
        List<Protocol> listProtocols = this.f80662d.address().protocols();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        if (!listProtocols.contains(protocol)) {
            this.f80664f = this.f80663e;
            this.f80666h = Protocol.HTTP_1_1;
        } else {
            this.f80664f = this.f80663e;
            this.f80666h = protocol;
            i(i10);
        }
    }

    private final boolean h(List list) {
        List<n> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (n nVar : list2) {
            Proxy.Type type = nVar.proxy().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.f80662d.proxy().type() == type2 && Intrinsics.areEqual(this.f80662d.socketAddress(), nVar.socketAddress())) {
                return true;
            }
        }
        return false;
    }

    private final void i(int i10) throws IOException {
        Socket socket = this.f80664f;
        Intrinsics.checkNotNull(socket);
        okio.e eVar = this.f80668j;
        Intrinsics.checkNotNull(eVar);
        okio.d dVar = this.f80669k;
        Intrinsics.checkNotNull(dVar);
        socket.setSoTimeout(0);
        Http2Connection http2ConnectionBuild = new Http2Connection.Builder(true, TaskRunner.f80626i).socket(socket, this.f80662d.address().url().host(), eVar, dVar).listener(this).pingIntervalMillis(i10).build();
        this.f80667i = http2ConnectionBuild;
        this.f80675q = Http2Connection.E.getDEFAULT_SETTINGS().getMaxConcurrentStreams();
        Http2Connection.start$default(http2ConnectionBuild, false, null, 3, null);
    }

    private final boolean j(HttpUrl httpUrl) {
        Handshake handshake;
        if (Util.f80518h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        HttpUrl httpUrlUrl = this.f80662d.address().url();
        if (httpUrl.port() != httpUrlUrl.port()) {
            return false;
        }
        if (Intrinsics.areEqual(httpUrl.host(), httpUrlUrl.host())) {
            return true;
        }
        if (this.f80671m || (handshake = this.f80665g) == null) {
            return false;
        }
        Intrinsics.checkNotNull(handshake);
        return a(httpUrl, handshake);
    }

    public final void cancel() {
        Socket socket = this.f80663e;
        if (socket == null) {
            return;
        }
        Util.closeQuietly(socket);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void connect(int r17, int r18, int r19, int r20, boolean r21, @org.jetbrains.annotations.NotNull okhttp3.c r22, @org.jetbrains.annotations.NotNull okhttp3.k r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.connect(int, int, int, int, boolean, okhttp3.c, okhttp3.k):void");
    }

    public final void connectFailed$okhttp(@NotNull OkHttpClient client, @NotNull n failedRoute, @NotNull IOException failure) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (failedRoute.proxy().type() != Proxy.Type.DIRECT) {
            okhttp3.a aVarAddress = failedRoute.address();
            aVarAddress.proxySelector().connectFailed(aVarAddress.url().uri(), failedRoute.proxy().address(), failure);
        }
        client.getRouteDatabase().failed(failedRoute);
    }

    @NotNull
    public final List<Reference<RealCall>> getCalls() {
        return this.f80676r;
    }

    @NotNull
    public final e getConnectionPool() {
        return this.f80661c;
    }

    public final long getIdleAtNs$okhttp() {
        return this.f80677s;
    }

    public final boolean getNoNewExchanges() {
        return this.f80670l;
    }

    public final int getRouteFailureCount$okhttp() {
        return this.f80672n;
    }

    @Override // okhttp3.f
    @Nullable
    public Handshake handshake() {
        return this.f80665g;
    }

    public final synchronized void incrementSuccessCount$okhttp() {
        this.f80673o++;
    }

    public final boolean isEligible$okhttp(@NotNull okhttp3.a address, @Nullable List<n> list) {
        Intrinsics.checkNotNullParameter(address, "address");
        if (Util.f80518h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        if (this.f80676r.size() >= this.f80675q || this.f80670l || !this.f80662d.address().equalsNonHost$okhttp(address)) {
            return false;
        }
        if (Intrinsics.areEqual(address.url().host(), route().address().url().host())) {
            return true;
        }
        if (this.f80667i == null || list == null || !h(list) || address.hostnameVerifier() != pd.d.f81623a || !j(address.url())) {
            return false;
        }
        try {
            CertificatePinner certificatePinner = address.certificatePinner();
            Intrinsics.checkNotNull(certificatePinner);
            String strHost = address.url().host();
            Handshake handshake = handshake();
            Intrinsics.checkNotNull(handshake);
            certificatePinner.check(strHost, handshake.peerCertificates());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public final boolean isHealthy(boolean z10) {
        long idleAtNs$okhttp;
        if (Util.f80518h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.f80663e;
        Intrinsics.checkNotNull(socket);
        Socket socket2 = this.f80664f;
        Intrinsics.checkNotNull(socket2);
        okio.e eVar = this.f80668j;
        Intrinsics.checkNotNull(eVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        Http2Connection http2Connection = this.f80667i;
        if (http2Connection != null) {
            return http2Connection.isHealthy(jNanoTime);
        }
        synchronized (this) {
            idleAtNs$okhttp = jNanoTime - getIdleAtNs$okhttp();
        }
        if (idleAtNs$okhttp < com.applovin.shadow.okhttp3.internal.connection.RealConnection.IDLE_CONNECTION_HEALTHY_NS || !z10) {
            return true;
        }
        return Util.isHealthy(socket2, eVar);
    }

    public final boolean isMultiplexed$okhttp() {
        return this.f80667i != null;
    }

    @NotNull
    public final jd.c newCodec$okhttp(@NotNull OkHttpClient client, @NotNull RealInterceptorChain chain) throws SocketException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Socket socket = this.f80664f;
        Intrinsics.checkNotNull(socket);
        okio.e eVar = this.f80668j;
        Intrinsics.checkNotNull(eVar);
        okio.d dVar = this.f80669k;
        Intrinsics.checkNotNull(dVar);
        Http2Connection http2Connection = this.f80667i;
        if (http2Connection != null) {
            return new Http2ExchangeCodec(client, this, chain, http2Connection);
        }
        socket.setSoTimeout(chain.readTimeoutMillis());
        a0 a0VarTimeout = eVar.timeout();
        long readTimeoutMillis$okhttp = chain.getReadTimeoutMillis$okhttp();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        a0VarTimeout.timeout(readTimeoutMillis$okhttp, timeUnit);
        dVar.timeout().timeout(chain.getWriteTimeoutMillis$okhttp(), timeUnit);
        return new Http1ExchangeCodec(client, this, eVar, dVar);
    }

    @NotNull
    public final RealWebSocket.d newWebSocketStreams$okhttp(@NotNull okhttp3.internal.connection.c exchange) throws SocketException {
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        Socket socket = this.f80664f;
        Intrinsics.checkNotNull(socket);
        okio.e eVar = this.f80668j;
        Intrinsics.checkNotNull(eVar);
        okio.d dVar = this.f80669k;
        Intrinsics.checkNotNull(dVar);
        socket.setSoTimeout(0);
        noNewExchanges$okhttp();
        return new c(eVar, dVar, exchange);
    }

    public final synchronized void noCoalescedConnections$okhttp() {
        this.f80671m = true;
    }

    public final synchronized void noNewExchanges$okhttp() {
        this.f80670l = true;
    }

    @Override // okhttp3.internal.http2.Http2Connection.b
    public synchronized void onSettings(@NotNull Http2Connection connection, @NotNull ld.g settings) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.f80675q = settings.getMaxConcurrentStreams();
    }

    @Override // okhttp3.internal.http2.Http2Connection.b
    public void onStream(@NotNull ld.c stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        stream.close(ErrorCode.REFUSED_STREAM, null);
    }

    @Override // okhttp3.f
    @NotNull
    public Protocol protocol() {
        Protocol protocol = this.f80666h;
        Intrinsics.checkNotNull(protocol);
        return protocol;
    }

    @Override // okhttp3.f
    @NotNull
    public n route() {
        return this.f80662d;
    }

    public final void setIdleAtNs$okhttp(long j10) {
        this.f80677s = j10;
    }

    public final void setNoNewExchanges(boolean z10) {
        this.f80670l = z10;
    }

    public final void setRouteFailureCount$okhttp(int i10) {
        this.f80672n = i10;
    }

    @Override // okhttp3.f
    @NotNull
    public Socket socket() {
        Socket socket = this.f80664f;
        Intrinsics.checkNotNull(socket);
        return socket;
    }

    @NotNull
    public String toString() {
        CipherSuite cipherSuite;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connection{");
        sb2.append(this.f80662d.address().url().host());
        sb2.append(':');
        sb2.append(this.f80662d.address().url().port());
        sb2.append(", proxy=");
        sb2.append(this.f80662d.proxy());
        sb2.append(" hostAddress=");
        sb2.append(this.f80662d.socketAddress());
        sb2.append(" cipherSuite=");
        Handshake handshake = this.f80665g;
        Object obj = "none";
        if (handshake != null && (cipherSuite = handshake.cipherSuite()) != null) {
            obj = cipherSuite;
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f80666h);
        sb2.append('}');
        return sb2.toString();
    }

    public final synchronized void trackFailure$okhttp(@NotNull RealCall call, @Nullable IOException iOException) {
        try {
            Intrinsics.checkNotNullParameter(call, "call");
            if (iOException instanceof StreamResetException) {
                if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                    int i10 = this.f80674p + 1;
                    this.f80674p = i10;
                    if (i10 > 1) {
                        this.f80670l = true;
                        this.f80672n++;
                    }
                } else if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !call.isCanceled()) {
                    this.f80670l = true;
                    this.f80672n++;
                }
            } else if (!isMultiplexed$okhttp() || (iOException instanceof ConnectionShutdownException)) {
                this.f80670l = true;
                if (this.f80673o == 0) {
                    if (iOException != null) {
                        connectFailed$okhttp(call.getClient(), this.f80662d, iOException);
                    }
                    this.f80672n++;
                }
            }
        } finally {
        }
    }
}
