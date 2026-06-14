package okhttp3.internal.http2;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import jd.c;
import jd.e;
import jd.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealInterceptorChain;
import okio.a0;
import okio.x;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Http2ExchangeCodec implements c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f80893g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List f80894h = Util.immutableListOf("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", com.applovin.shadow.okhttp3.internal.http2.Header.TARGET_METHOD_UTF8, com.applovin.shadow.okhttp3.internal.http2.Header.TARGET_PATH_UTF8, com.applovin.shadow.okhttp3.internal.http2.Header.TARGET_SCHEME_UTF8, com.applovin.shadow.okhttp3.internal.http2.Header.TARGET_AUTHORITY_UTF8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List f80895i = Util.immutableListOf("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RealConnection f80896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RealInterceptorChain f80897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Http2Connection f80898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile ld.c f80899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Protocol f80900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f80901f;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final List<Header> http2HeadersList(@NotNull Request request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Headers headers = request.headers();
            ArrayList arrayList = new ArrayList(headers.size() + 4);
            arrayList.add(new Header(Header.f80791g, request.method()));
            arrayList.add(new Header(Header.f80792h, e.f77351a.requestPath(request.url())));
            String strHeader = request.header("Host");
            if (strHeader != null) {
                arrayList.add(new Header(Header.f80794j, strHeader));
            }
            arrayList.add(new Header(Header.f80793i, request.url().scheme()));
            int size = headers.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                String strName = headers.name(i10);
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String lowerCase = strName.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!Http2ExchangeCodec.f80894h.contains(lowerCase) || (Intrinsics.areEqual(lowerCase, "te") && Intrinsics.areEqual(headers.value(i10), "trailers"))) {
                    arrayList.add(new Header(lowerCase, headers.value(i10)));
                }
                i10 = i11;
            }
            return arrayList;
        }

        @NotNull
        public final Response.a readHttp2HeadersList(@NotNull Headers headerBlock, @NotNull Protocol protocol) throws IOException {
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            Headers.a aVar = new Headers.a();
            int size = headerBlock.size();
            g gVar = null;
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                String strName = headerBlock.name(i10);
                String strValue = headerBlock.value(i10);
                if (Intrinsics.areEqual(strName, com.applovin.shadow.okhttp3.internal.http2.Header.RESPONSE_STATUS_UTF8)) {
                    gVar = g.f77354d.parse(Intrinsics.stringPlus("HTTP/1.1 ", strValue));
                } else if (!Http2ExchangeCodec.f80895i.contains(strName)) {
                    aVar.addLenient$okhttp(strName, strValue);
                }
                i10 = i11;
            }
            if (gVar != null) {
                return new Response.a().protocol(protocol).code(gVar.f77356b).message(gVar.f77357c).headers(aVar.build());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        private a() {
        }
    }

    public Http2ExchangeCodec(@NotNull OkHttpClient client, @NotNull RealConnection connection, @NotNull RealInterceptorChain chain, @NotNull Http2Connection http2Connection) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(http2Connection, "http2Connection");
        this.f80896a = connection;
        this.f80897b = chain;
        this.f80898c = http2Connection;
        List<Protocol> listProtocols = client.protocols();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f80900e = listProtocols.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // jd.c
    public void cancel() {
        this.f80901f = true;
        ld.c cVar = this.f80899d;
        if (cVar == null) {
            return;
        }
        cVar.closeLater(ErrorCode.CANCEL);
    }

    @Override // jd.c
    @NotNull
    public x createRequestBody(@NotNull Request request, long j10) {
        Intrinsics.checkNotNullParameter(request, "request");
        ld.c cVar = this.f80899d;
        Intrinsics.checkNotNull(cVar);
        return cVar.getSink();
    }

    @Override // jd.c
    public void finishRequest() throws IOException {
        ld.c cVar = this.f80899d;
        Intrinsics.checkNotNull(cVar);
        cVar.getSink().close();
    }

    @Override // jd.c
    public void flushRequest() throws IOException {
        this.f80898c.flush();
    }

    @Override // jd.c
    @NotNull
    public RealConnection getConnection() {
        return this.f80896a;
    }

    @Override // jd.c
    @NotNull
    public z openResponseBodySource(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ld.c cVar = this.f80899d;
        Intrinsics.checkNotNull(cVar);
        return cVar.getSource$okhttp();
    }

    @Override // jd.c
    @Nullable
    public Response.a readResponseHeaders(boolean z10) throws IOException {
        ld.c cVar = this.f80899d;
        Intrinsics.checkNotNull(cVar);
        Response.a http2HeadersList = f80893g.readHttp2HeadersList(cVar.takeHeaders(), this.f80900e);
        if (z10 && http2HeadersList.getCode$okhttp() == 100) {
            return null;
        }
        return http2HeadersList;
    }

    @Override // jd.c
    public long reportedContentLength(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (HttpHeaders.promisesBody(response)) {
            return Util.headersContentLength(response);
        }
        return 0L;
    }

    @Override // jd.c
    @NotNull
    public Headers trailers() {
        ld.c cVar = this.f80899d;
        Intrinsics.checkNotNull(cVar);
        return cVar.trailers();
    }

    @Override // jd.c
    public void writeRequestHeaders(@NotNull Request request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.f80899d != null) {
            return;
        }
        this.f80899d = this.f80898c.newStream(f80893g.http2HeadersList(request), request.body() != null);
        if (this.f80901f) {
            ld.c cVar = this.f80899d;
            Intrinsics.checkNotNull(cVar);
            cVar.closeLater(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        ld.c cVar2 = this.f80899d;
        Intrinsics.checkNotNull(cVar2);
        a0 timeout = cVar2.readTimeout();
        long readTimeoutMillis$okhttp = this.f80897b.getReadTimeoutMillis$okhttp();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeout.timeout(readTimeoutMillis$okhttp, timeUnit);
        ld.c cVar3 = this.f80899d;
        Intrinsics.checkNotNull(cVar3);
        cVar3.writeTimeout().timeout(this.f80897b.getWriteTimeoutMillis$okhttp(), timeUnit);
    }
}
