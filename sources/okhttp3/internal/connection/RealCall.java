package okhttp3.internal.connection;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import okhttp3.CertificatePinner;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.i;
import okhttp3.internal.Util;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.platform.Platform;
import okhttp3.k;
import okio.AsyncTimeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RealCall implements okhttp3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OkHttpClient f80637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Request f80638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f80639c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f80640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f80641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f80642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f80643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f80644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f80645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RealConnection f80646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f80647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private okhttp3.internal.connection.c f80648m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f80649n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f80650o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f80651p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f80652q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile okhttp3.internal.connection.c f80653r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile RealConnection f80654s;

    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okhttp3.d f80655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile AtomicInteger f80656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ RealCall f80657c;

        public a(@NotNull RealCall this$0, okhttp3.d responseCallback) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
            this.f80657c = this$0;
            this.f80655a = responseCallback;
            this.f80656b = new AtomicInteger(0);
        }

        public final void executeOn(@NotNull ExecutorService executorService) {
            Intrinsics.checkNotNullParameter(executorService, "executorService");
            i iVarDispatcher = this.f80657c.getClient().dispatcher();
            if (Util.f80518h && Thread.holdsLock(iVarDispatcher)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + iVarDispatcher);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e10);
                    this.f80657c.noMoreExchanges$okhttp(interruptedIOException);
                    this.f80655a.onFailure(this.f80657c, interruptedIOException);
                    this.f80657c.getClient().dispatcher().finished$okhttp(this);
                }
            } catch (Throwable th) {
                this.f80657c.getClient().dispatcher().finished$okhttp(this);
                throw th;
            }
        }

        @NotNull
        public final RealCall getCall() {
            return this.f80657c;
        }

        @NotNull
        public final AtomicInteger getCallsPerHost() {
            return this.f80656b;
        }

        @NotNull
        public final String getHost() {
            return this.f80657c.getOriginalRequest().url().host();
        }

        @NotNull
        public final Request getRequest() {
            return this.f80657c.getOriginalRequest();
        }

        public final void reuseCallsPerHostFrom(@NotNull a other) {
            Intrinsics.checkNotNullParameter(other, "other");
            this.f80656b = other.f80656b;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            Throwable th;
            IOException e10;
            i iVarDispatcher;
            String strStringPlus = Intrinsics.stringPlus("OkHttp ", this.f80657c.redactedUrl$okhttp());
            RealCall realCall = this.f80657c;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(strStringPlus);
            try {
                realCall.f80642g.enter();
                try {
                    try {
                        z10 = true;
                        try {
                            this.f80655a.onResponse(realCall, realCall.getResponseWithInterceptorChain$okhttp());
                            iVarDispatcher = realCall.getClient().dispatcher();
                        } catch (IOException e11) {
                            e10 = e11;
                            if (z10) {
                                Platform.f80935a.get().log(Intrinsics.stringPlus("Callback failure for ", realCall.e()), 4, e10);
                            } else {
                                this.f80655a.onFailure(realCall, e10);
                            }
                            iVarDispatcher = realCall.getClient().dispatcher();
                        } catch (Throwable th2) {
                            th = th2;
                            realCall.cancel();
                            if (!z10) {
                                IOException iOException = new IOException(Intrinsics.stringPlus("canceled due to ", th));
                                kotlin.c.addSuppressed(iOException, th);
                                this.f80655a.onFailure(realCall, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        realCall.getClient().dispatcher().finished$okhttp(this);
                        throw th3;
                    }
                } catch (IOException e12) {
                    z10 = false;
                    e10 = e12;
                } catch (Throwable th4) {
                    z10 = false;
                    th = th4;
                }
                iVarDispatcher.finished$okhttp(this);
            } finally {
                threadCurrentThread.setName(name);
            }
        }
    }

    public static final class b extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f80658a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull RealCall referent, @Nullable Object obj) {
            super(referent);
            Intrinsics.checkNotNullParameter(referent, "referent");
            this.f80658a = obj;
        }

        @Nullable
        public final Object getCallStackTrace() {
            return this.f80658a;
        }
    }

    public static final class c extends AsyncTimeout {
        c() {
        }

        @Override // okio.AsyncTimeout
        protected void c() {
            RealCall.this.cancel();
        }
    }

    public RealCall(@NotNull OkHttpClient client, @NotNull Request originalRequest, boolean z10) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        this.f80637a = client;
        this.f80638b = originalRequest;
        this.f80639c = z10;
        this.f80640e = client.connectionPool().getDelegate$okhttp();
        this.f80641f = client.eventListenerFactory().create(this);
        c cVar = new c();
        cVar.timeout(getClient().callTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.f80642g = cVar;
        this.f80643h = new AtomicBoolean();
        this.f80651p = true;
    }

    private final IOException a(IOException iOException) {
        Socket socketReleaseConnectionNoEvents$okhttp;
        boolean z10 = Util.f80518h;
        if (z10 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        RealConnection realConnection = this.f80646k;
        if (realConnection != null) {
            if (z10 && Thread.holdsLock(realConnection)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + realConnection);
            }
            synchronized (realConnection) {
                socketReleaseConnectionNoEvents$okhttp = releaseConnectionNoEvents$okhttp();
            }
            if (this.f80646k == null) {
                if (socketReleaseConnectionNoEvents$okhttp != null) {
                    Util.closeQuietly(socketReleaseConnectionNoEvents$okhttp);
                }
                this.f80641f.connectionReleased(this, realConnection);
            } else if (socketReleaseConnectionNoEvents$okhttp != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        IOException iOExceptionD = d(iOException);
        if (iOException != null) {
            k kVar = this.f80641f;
            Intrinsics.checkNotNull(iOExceptionD);
            kVar.callFailed(this, iOExceptionD);
        } else {
            this.f80641f.callEnd(this);
        }
        return iOExceptionD;
    }

    private final void b() {
        this.f80644i = Platform.f80935a.get().getStackTraceForCloseable("response.body().close()");
        this.f80641f.callStart(this);
    }

    private final okhttp3.a c(HttpUrl httpUrl) {
        SSLSocketFactory sslSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        if (httpUrl.isHttps()) {
            sslSocketFactory = this.f80637a.sslSocketFactory();
            hostnameVerifier = this.f80637a.hostnameVerifier();
            certificatePinner = this.f80637a.certificatePinner();
        } else {
            sslSocketFactory = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new okhttp3.a(httpUrl.host(), httpUrl.port(), this.f80637a.dns(), this.f80637a.socketFactory(), sslSocketFactory, hostnameVerifier, certificatePinner, this.f80637a.proxyAuthenticator(), this.f80637a.proxy(), this.f80637a.protocols(), this.f80637a.connectionSpecs(), this.f80637a.proxySelector());
    }

    private final IOException d(IOException iOException) {
        if (this.f80647l || !this.f80642g.exit()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String e() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(isCanceled() ? "canceled " : "");
        sb2.append(this.f80639c ? "web socket" : NotificationCompat.CATEGORY_CALL);
        sb2.append(" to ");
        sb2.append(redactedUrl$okhttp());
        return sb2.toString();
    }

    public final void acquireConnectionNoEvents(@NotNull RealConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!Util.f80518h || Thread.holdsLock(connection)) {
            if (this.f80646k != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.f80646k = connection;
            connection.getCalls().add(new b(this, this.f80644i));
            return;
        }
        throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + connection);
    }

    @Override // okhttp3.c
    public void cancel() {
        if (this.f80652q) {
            return;
        }
        this.f80652q = true;
        okhttp3.internal.connection.c cVar = this.f80653r;
        if (cVar != null) {
            cVar.cancel();
        }
        RealConnection realConnection = this.f80654s;
        if (realConnection != null) {
            realConnection.cancel();
        }
        this.f80641f.canceled(this);
    }

    @Override // okhttp3.c
    public void enqueue(@NotNull okhttp3.d responseCallback) {
        Intrinsics.checkNotNullParameter(responseCallback, "responseCallback");
        if (!this.f80643h.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        b();
        this.f80637a.dispatcher().enqueue$okhttp(new a(this, responseCallback));
    }

    public final void enterNetworkInterceptorExchange(@NotNull Request request, boolean z10) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.f80648m != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.f80650o) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.f80649n) {
                throw new IllegalStateException("Check failed.");
            }
            m mVar = m.f77947a;
        }
        if (z10) {
            this.f80645j = new d(this.f80640e, c(request.url()), this, this.f80641f);
        }
    }

    @Override // okhttp3.c
    @NotNull
    public Response execute() {
        if (!this.f80643h.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f80642g.enter();
        b();
        try {
            this.f80637a.dispatcher().executed$okhttp(this);
            return getResponseWithInterceptorChain$okhttp();
        } finally {
            this.f80637a.dispatcher().finished$okhttp(this);
        }
    }

    public final void exitNetworkInterceptorExchange$okhttp(boolean z10) {
        okhttp3.internal.connection.c cVar;
        synchronized (this) {
            if (!this.f80651p) {
                throw new IllegalStateException("released");
            }
            m mVar = m.f77947a;
        }
        if (z10 && (cVar = this.f80653r) != null) {
            cVar.detachWithViolence();
        }
        this.f80648m = null;
    }

    @NotNull
    public final OkHttpClient getClient() {
        return this.f80637a;
    }

    @Nullable
    public final RealConnection getConnection() {
        return this.f80646k;
    }

    @Nullable
    public final RealConnection getConnectionToCancel() {
        return this.f80654s;
    }

    @NotNull
    public final k getEventListener$okhttp() {
        return this.f80641f;
    }

    public final boolean getForWebSocket() {
        return this.f80639c;
    }

    @Nullable
    public final okhttp3.internal.connection.c getInterceptorScopedExchange$okhttp() {
        return this.f80648m;
    }

    @NotNull
    public final Request getOriginalRequest() {
        return this.f80638b;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final okhttp3.Response getResponseWithInterceptorChain$okhttp() throws java.lang.Throwable {
        /*
            r11 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            okhttp3.OkHttpClient r0 = r11.f80637a
            java.util.List r0 = r0.interceptors()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            kotlin.collections.b0.addAll(r2, r0)
            jd.f r0 = new jd.f
            okhttp3.OkHttpClient r1 = r11.f80637a
            r0.<init>(r1)
            r2.add(r0)
            jd.a r0 = new jd.a
            okhttp3.OkHttpClient r1 = r11.f80637a
            okhttp3.h r1 = r1.cookieJar()
            r0.<init>(r1)
            r2.add(r0)
            okhttp3.internal.cache.CacheInterceptor r0 = new okhttp3.internal.cache.CacheInterceptor
            okhttp3.OkHttpClient r1 = r11.f80637a
            okhttp3.Cache r1 = r1.cache()
            r0.<init>(r1)
            r2.add(r0)
            okhttp3.internal.connection.a r0 = okhttp3.internal.connection.a.f80681a
            r2.add(r0)
            boolean r0 = r11.f80639c
            if (r0 != 0) goto L4a
            okhttp3.OkHttpClient r0 = r11.f80637a
            java.util.List r0 = r0.networkInterceptors()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            kotlin.collections.b0.addAll(r2, r0)
        L4a:
            jd.b r0 = new jd.b
            boolean r1 = r11.f80639c
            r0.<init>(r1)
            r2.add(r0)
            okhttp3.internal.http.RealInterceptorChain r9 = new okhttp3.internal.http.RealInterceptorChain
            okhttp3.Request r5 = r11.f80638b
            okhttp3.OkHttpClient r0 = r11.f80637a
            int r6 = r0.connectTimeoutMillis()
            okhttp3.OkHttpClient r0 = r11.f80637a
            int r7 = r0.readTimeoutMillis()
            okhttp3.OkHttpClient r0 = r11.f80637a
            int r8 = r0.writeTimeoutMillis()
            r3 = 0
            r4 = 0
            r0 = r9
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            r1 = 0
            okhttp3.Request r2 = r11.f80638b     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L90
            okhttp3.Response r2 = r9.proceed(r2)     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L90
            boolean r3 = r11.isCanceled()     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L90
            if (r3 != 0) goto L83
            r11.noMoreExchanges$okhttp(r0)
            return r2
        L83:
            okhttp3.internal.Util.closeQuietly(r2)     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L90
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L90
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L90
            throw r2     // Catch: java.lang.Throwable -> L8e java.io.IOException -> L90
        L8e:
            r2 = move-exception
            goto La6
        L90:
            r1 = move-exception
            r2 = 1
            java.io.IOException r1 = r11.noMoreExchanges$okhttp(r1)     // Catch: java.lang.Throwable -> La0
            if (r1 != 0) goto La5
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> La0
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Throwable"
            r1.<init>(r3)     // Catch: java.lang.Throwable -> La0
            throw r1     // Catch: java.lang.Throwable -> La0
        La0:
            r1 = move-exception
            r10 = r2
            r2 = r1
            r1 = r10
            goto La6
        La5:
            throw r1     // Catch: java.lang.Throwable -> La0
        La6:
            if (r1 != 0) goto Lab
            r11.noMoreExchanges$okhttp(r0)
        Lab:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealCall.getResponseWithInterceptorChain$okhttp():okhttp3.Response");
    }

    @NotNull
    public final okhttp3.internal.connection.c initExchange$okhttp(@NotNull RealInterceptorChain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        synchronized (this) {
            if (!this.f80651p) {
                throw new IllegalStateException("released");
            }
            if (this.f80650o) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f80649n) {
                throw new IllegalStateException("Check failed.");
            }
            m mVar = m.f77947a;
        }
        d dVar = this.f80645j;
        Intrinsics.checkNotNull(dVar);
        okhttp3.internal.connection.c cVar = new okhttp3.internal.connection.c(this, this.f80641f, dVar, dVar.find(this.f80637a, chain));
        this.f80648m = cVar;
        this.f80653r = cVar;
        synchronized (this) {
            this.f80649n = true;
            this.f80650o = true;
        }
        if (this.f80652q) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    @Override // okhttp3.c
    public boolean isCanceled() {
        return this.f80652q;
    }

    @Override // okhttp3.c
    public boolean isExecuted() {
        return this.f80643h.get();
    }

    public final <E extends IOException> E messageDone$okhttp(@NotNull okhttp3.internal.connection.c exchange, boolean z10, boolean z11, E e10) {
        boolean z12;
        boolean z13;
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        if (!Intrinsics.areEqual(exchange, this.f80653r)) {
            return e10;
        }
        synchronized (this) {
            z12 = false;
            if (z10) {
                try {
                    if (!this.f80649n) {
                        if (z11 || !this.f80650o) {
                            z13 = false;
                        }
                    }
                    if (z10) {
                        this.f80649n = false;
                    }
                    if (z11) {
                        this.f80650o = false;
                    }
                    boolean z14 = this.f80649n;
                    boolean z15 = (z14 || this.f80650o) ? false : true;
                    if (!z14 && !this.f80650o && !this.f80651p) {
                        z12 = true;
                    }
                    z13 = z12;
                    z12 = z15;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z11) {
                }
                z13 = false;
            }
            m mVar = m.f77947a;
        }
        if (z12) {
            this.f80653r = null;
            RealConnection realConnection = this.f80646k;
            if (realConnection != null) {
                realConnection.incrementSuccessCount$okhttp();
            }
        }
        return z13 ? (E) a(e10) : e10;
    }

    @Nullable
    public final IOException noMoreExchanges$okhttp(@Nullable IOException iOException) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.f80651p) {
                    this.f80651p = false;
                    if (!this.f80649n && !this.f80650o) {
                        z10 = true;
                    }
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10 ? a(iOException) : iOException;
    }

    @NotNull
    public final String redactedUrl$okhttp() {
        return this.f80638b.url().redact();
    }

    @Nullable
    public final Socket releaseConnectionNoEvents$okhttp() {
        RealConnection realConnection = this.f80646k;
        Intrinsics.checkNotNull(realConnection);
        if (Util.f80518h && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + realConnection);
        }
        List<Reference<RealCall>> calls = realConnection.getCalls();
        Iterator<Reference<RealCall>> it = calls.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        calls.remove(i10);
        this.f80646k = null;
        if (calls.isEmpty()) {
            realConnection.setIdleAtNs$okhttp(System.nanoTime());
            if (this.f80640e.connectionBecameIdle(realConnection)) {
                return realConnection.socket();
            }
        }
        return null;
    }

    @Override // okhttp3.c
    @NotNull
    public Request request() {
        return this.f80638b;
    }

    public final boolean retryAfterFailure() {
        d dVar = this.f80645j;
        Intrinsics.checkNotNull(dVar);
        return dVar.retryAfterFailure();
    }

    public final void setConnectionToCancel(@Nullable RealConnection realConnection) {
        this.f80654s = realConnection;
    }

    public final void timeoutEarlyExit() {
        if (this.f80647l) {
            throw new IllegalStateException("Check failed.");
        }
        this.f80647l = true;
        this.f80642g.exit();
    }

    @Override // okhttp3.c
    @NotNull
    public AsyncTimeout timeout() {
        return this.f80642g;
    }

    @Override // okhttp3.c
    @NotNull
    public RealCall clone() {
        return new RealCall(this.f80637a, this.f80638b, this.f80639c);
    }
}
