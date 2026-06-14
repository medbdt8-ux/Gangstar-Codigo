package okhttp3.internal.http1;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.h;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.HttpHeaders;
import okio.Buffer;
import okio.a0;
import okio.k;
import okio.x;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Http1ExchangeCodec implements jd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f80747h = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OkHttpClient f80748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RealConnection f80749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final okio.e f80750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final okio.d f80751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f80752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kd.a f80753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Headers f80754g;

    private abstract class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f80755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f80756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Http1ExchangeCodec f80757c;

        public a(Http1ExchangeCodec this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f80757c = this$0;
            this.f80755a = new k(this$0.f80750c.timeout());
        }

        @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
        public abstract /* synthetic */ void close() throws IOException;

        protected final boolean d() {
            return this.f80756b;
        }

        protected final void e(boolean z10) {
            this.f80756b = z10;
        }

        @Override // okio.z
        public long read(@NotNull Buffer sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                return this.f80757c.f80750c.read(sink, j10);
            } catch (IOException e10) {
                this.f80757c.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
                throw e10;
            }
        }

        public final void responseBodyComplete() {
            if (this.f80757c.f80752e == 6) {
                return;
            }
            if (this.f80757c.f80752e != 5) {
                throw new IllegalStateException(Intrinsics.stringPlus("state: ", Integer.valueOf(this.f80757c.f80752e)));
            }
            this.f80757c.a(this.f80755a);
            this.f80757c.f80752e = 6;
        }

        @Override // okio.z
        @NotNull
        public a0 timeout() {
            return this.f80755a;
        }
    }

    private final class b implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f80758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f80759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Http1ExchangeCodec f80760c;

        public b(Http1ExchangeCodec this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f80760c = this$0;
            this.f80758a = new k(this$0.f80751d.timeout());
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f80759b) {
                return;
            }
            this.f80759b = true;
            this.f80760c.f80751d.writeUtf8("0\r\n\r\n");
            this.f80760c.a(this.f80758a);
            this.f80760c.f80752e = 3;
        }

        @Override // okio.x, java.io.Flushable
        public synchronized void flush() {
            if (this.f80759b) {
                return;
            }
            this.f80760c.f80751d.flush();
        }

        @Override // okio.x
        @NotNull
        public a0 timeout() {
            return this.f80758a;
        }

        @Override // okio.x
        public void write(@NotNull Buffer source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f80759b) {
                throw new IllegalStateException("closed");
            }
            if (j10 == 0) {
                return;
            }
            this.f80760c.f80751d.writeHexadecimalUnsignedLong(j10);
            this.f80760c.f80751d.writeUtf8("\r\n");
            this.f80760c.f80751d.write(source, j10);
            this.f80760c.f80751d.writeUtf8("\r\n");
        }
    }

    private final class c extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final HttpUrl f80761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f80762f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f80763g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Http1ExchangeCodec f80764h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull Http1ExchangeCodec this$0, HttpUrl url) {
            super(this$0);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(url, "url");
            this.f80764h = this$0;
            this.f80761e = url;
            this.f80762f = -1L;
            this.f80763g = true;
        }

        private final void h() throws IOException {
            if (this.f80762f != -1) {
                this.f80764h.f80750c.readUtf8LineStrict();
            }
            try {
                this.f80762f = this.f80764h.f80750c.readHexadecimalUnsignedLong();
                String string = j.trim(this.f80764h.f80750c.readUtf8LineStrict()).toString();
                if (this.f80762f < 0 || (string.length() > 0 && !j.startsWith$default(string, ";", false, 2, (Object) null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f80762f + string + '\"');
                }
                if (this.f80762f == 0) {
                    this.f80763g = false;
                    Http1ExchangeCodec http1ExchangeCodec = this.f80764h;
                    http1ExchangeCodec.f80754g = http1ExchangeCodec.f80753f.readHeaders();
                    OkHttpClient okHttpClient = this.f80764h.f80748a;
                    Intrinsics.checkNotNull(okHttpClient);
                    h hVarCookieJar = okHttpClient.cookieJar();
                    HttpUrl httpUrl = this.f80761e;
                    Headers headers = this.f80764h.f80754g;
                    Intrinsics.checkNotNull(headers);
                    HttpHeaders.receiveHeaders(hVarCookieJar, httpUrl, headers);
                    responseBodyComplete();
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.a, okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (d()) {
                return;
            }
            if (this.f80763g && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.f80764h.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
            }
            e(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.a, okio.z
        public long read(@NotNull Buffer sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", Long.valueOf(j10)).toString());
            }
            if (d()) {
                throw new IllegalStateException("closed");
            }
            if (!this.f80763g) {
                return -1L;
            }
            long j11 = this.f80762f;
            if (j11 == 0 || j11 == -1) {
                h();
                if (!this.f80763g) {
                    return -1L;
                }
            }
            long j12 = super.read(sink, Math.min(j10, this.f80762f));
            if (j12 != -1) {
                this.f80762f -= j12;
                return j12;
            }
            this.f80764h.getConnection().noNewExchanges$okhttp();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            responseBodyComplete();
            throw protocolException;
        }
    }

    public static final class d {
        public /* synthetic */ d(l lVar) {
            this();
        }

        private d() {
        }
    }

    private final class e extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f80765e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Http1ExchangeCodec f80766f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Http1ExchangeCodec this$0, long j10) {
            super(this$0);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f80766f = this$0;
            this.f80765e = j10;
            if (j10 == 0) {
                responseBodyComplete();
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.a, okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (d()) {
                return;
            }
            if (this.f80765e != 0 && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.f80766f.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
            }
            e(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.a, okio.z
        public long read(@NotNull Buffer sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", Long.valueOf(j10)).toString());
            }
            if (d()) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f80765e;
            if (j11 == 0) {
                return -1L;
            }
            long j12 = super.read(sink, Math.min(j11, j10));
            if (j12 == -1) {
                this.f80766f.getConnection().noNewExchanges$okhttp();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                responseBodyComplete();
                throw protocolException;
            }
            long j13 = this.f80765e - j12;
            this.f80765e = j13;
            if (j13 == 0) {
                responseBodyComplete();
            }
            return j12;
        }
    }

    private final class f implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f80767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f80768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Http1ExchangeCodec f80769c;

        public f(Http1ExchangeCodec this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f80769c = this$0;
            this.f80767a = new k(this$0.f80751d.timeout());
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f80768b) {
                return;
            }
            this.f80768b = true;
            this.f80769c.a(this.f80767a);
            this.f80769c.f80752e = 3;
        }

        @Override // okio.x, java.io.Flushable
        public void flush() throws IOException {
            if (this.f80768b) {
                return;
            }
            this.f80769c.f80751d.flush();
        }

        @Override // okio.x
        @NotNull
        public a0 timeout() {
            return this.f80767a;
        }

        @Override // okio.x
        public void write(@NotNull Buffer source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f80768b) {
                throw new IllegalStateException("closed");
            }
            Util.checkOffsetAndCount(source.size(), 0L, j10);
            this.f80769c.f80751d.write(source, j10);
        }
    }

    private final class g extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f80770e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Http1ExchangeCodec f80771f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Http1ExchangeCodec this$0) {
            super(this$0);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f80771f = this$0;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.a, okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (d()) {
                return;
            }
            if (!this.f80770e) {
                responseBodyComplete();
            }
            e(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.a, okio.z
        public long read(@NotNull Buffer sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", Long.valueOf(j10)).toString());
            }
            if (d()) {
                throw new IllegalStateException("closed");
            }
            if (this.f80770e) {
                return -1L;
            }
            long j11 = super.read(sink, j10);
            if (j11 != -1) {
                return j11;
            }
            this.f80770e = true;
            responseBodyComplete();
            return -1L;
        }
    }

    public Http1ExchangeCodec(@Nullable OkHttpClient okHttpClient, @NotNull RealConnection connection, @NotNull okio.e source, @NotNull okio.d sink) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f80748a = okHttpClient;
        this.f80749b = connection;
        this.f80750c = source;
        this.f80751d = sink;
        this.f80753f = new kd.a(source);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(k kVar) {
        a0 a0VarDelegate = kVar.delegate();
        kVar.setDelegate(a0.f81145f);
        a0VarDelegate.clearDeadline();
        a0VarDelegate.clearTimeout();
    }

    private final boolean b(Request request) {
        return j.equals("chunked", request.header("Transfer-Encoding"), true);
    }

    private final boolean c(Response response) {
        return j.equals("chunked", Response.header$default(response, "Transfer-Encoding", null, 2, null), true);
    }

    private final x d() {
        int i10 = this.f80752e;
        if (i10 != 1) {
            throw new IllegalStateException(Intrinsics.stringPlus("state: ", Integer.valueOf(i10)).toString());
        }
        this.f80752e = 2;
        return new b(this);
    }

    private final z e(HttpUrl httpUrl) {
        int i10 = this.f80752e;
        if (i10 != 4) {
            throw new IllegalStateException(Intrinsics.stringPlus("state: ", Integer.valueOf(i10)).toString());
        }
        this.f80752e = 5;
        return new c(this, httpUrl);
    }

    private final z f(long j10) {
        int i10 = this.f80752e;
        if (i10 != 4) {
            throw new IllegalStateException(Intrinsics.stringPlus("state: ", Integer.valueOf(i10)).toString());
        }
        this.f80752e = 5;
        return new e(this, j10);
    }

    private final x g() {
        int i10 = this.f80752e;
        if (i10 != 1) {
            throw new IllegalStateException(Intrinsics.stringPlus("state: ", Integer.valueOf(i10)).toString());
        }
        this.f80752e = 2;
        return new f(this);
    }

    private final z h() {
        int i10 = this.f80752e;
        if (i10 != 4) {
            throw new IllegalStateException(Intrinsics.stringPlus("state: ", Integer.valueOf(i10)).toString());
        }
        this.f80752e = 5;
        getConnection().noNewExchanges$okhttp();
        return new g(this);
    }

    @Override // jd.c
    public void cancel() {
        getConnection().cancel();
    }

    @Override // jd.c
    @NotNull
    public x createRequestBody(@NotNull Request request, long j10) throws ProtocolException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.body() != null && request.body().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (b(request)) {
            return d();
        }
        if (j10 != -1) {
            return g();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // jd.c
    public void finishRequest() {
        this.f80751d.flush();
    }

    @Override // jd.c
    public void flushRequest() throws IOException {
        this.f80751d.flush();
    }

    @Override // jd.c
    @NotNull
    public RealConnection getConnection() {
        return this.f80749b;
    }

    public final boolean isClosed() {
        return this.f80752e == 6;
    }

    @Override // jd.c
    @NotNull
    public z openResponseBodySource(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!HttpHeaders.promisesBody(response)) {
            return f(0L);
        }
        if (c(response)) {
            return e(response.request().url());
        }
        long jHeadersContentLength = Util.headersContentLength(response);
        return jHeadersContentLength != -1 ? f(jHeadersContentLength) : h();
    }

    @Override // jd.c
    @Nullable
    public Response.a readResponseHeaders(boolean z10) {
        int i10 = this.f80752e;
        if (i10 != 1 && i10 != 3) {
            throw new IllegalStateException(Intrinsics.stringPlus("state: ", Integer.valueOf(i10)).toString());
        }
        try {
            jd.g gVar = jd.g.f77354d.parse(this.f80753f.readLine());
            Response.a aVarHeaders = new Response.a().protocol(gVar.f77355a).code(gVar.f77356b).message(gVar.f77357c).headers(this.f80753f.readHeaders());
            if (z10 && gVar.f77356b == 100) {
                return null;
            }
            if (gVar.f77356b == 100) {
                this.f80752e = 3;
                return aVarHeaders;
            }
            this.f80752e = 4;
            return aVarHeaders;
        } catch (EOFException e10) {
            throw new IOException(Intrinsics.stringPlus("unexpected end of stream on ", getConnection().route().address().url().redact()), e10);
        }
    }

    @Override // jd.c
    public long reportedContentLength(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!HttpHeaders.promisesBody(response)) {
            return 0L;
        }
        if (c(response)) {
            return -1L;
        }
        return Util.headersContentLength(response);
    }

    public final void skipConnectBody(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        long jHeadersContentLength = Util.headersContentLength(response);
        if (jHeadersContentLength == -1) {
            return;
        }
        z zVarF = f(jHeadersContentLength);
        Util.skipAll(zVarF, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        zVarF.close();
    }

    @Override // jd.c
    @NotNull
    public Headers trailers() {
        if (this.f80752e != 6) {
            throw new IllegalStateException("too early; can't read the trailers yet");
        }
        Headers headers = this.f80754g;
        return headers == null ? Util.f80512b : headers;
    }

    public final void writeRequest(@NotNull Headers headers, @NotNull String requestLine) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestLine, "requestLine");
        int i10 = this.f80752e;
        if (i10 != 0) {
            throw new IllegalStateException(Intrinsics.stringPlus("state: ", Integer.valueOf(i10)).toString());
        }
        this.f80751d.writeUtf8(requestLine).writeUtf8("\r\n");
        int size = headers.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f80751d.writeUtf8(headers.name(i11)).writeUtf8(": ").writeUtf8(headers.value(i11)).writeUtf8("\r\n");
        }
        this.f80751d.writeUtf8("\r\n");
        this.f80752e = 1;
    }

    @Override // jd.c
    public void writeRequestHeaders(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        jd.e eVar = jd.e.f77351a;
        Proxy.Type type = getConnection().route().proxy().type();
        Intrinsics.checkNotNullExpressionValue(type, "connection.route().proxy.type()");
        writeRequest(request.headers(), eVar.get(request, type));
    }
}
