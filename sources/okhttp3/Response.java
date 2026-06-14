package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.internal.http.HttpHeaders;
import okio.Buffer;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Response implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Request f80442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Protocol f80443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f80444c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f80445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handshake f80446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Headers f80447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ResponseBody f80448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Response f80449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Response f80450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Response f80451k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f80452l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f80453m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final okhttp3.internal.connection.c f80454n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CacheControl f80455o;

    public Response(@NotNull Request request, @NotNull Protocol protocol, @NotNull String message, int i10, @Nullable Handshake handshake, @NotNull Headers headers, @Nullable ResponseBody responseBody, @Nullable Response response, @Nullable Response response2, @Nullable Response response3, long j10, long j11, @Nullable okhttp3.internal.connection.c cVar) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f80442a = request;
        this.f80443b = protocol;
        this.f80444c = message;
        this.f80445e = i10;
        this.f80446f = handshake;
        this.f80447g = headers;
        this.f80448h = responseBody;
        this.f80449i = response;
        this.f80450j = response2;
        this.f80451k = response3;
        this.f80452l = j10;
        this.f80453m = j11;
        this.f80454n = cVar;
    }

    public static /* synthetic */ String header$default(Response response, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return response.header(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name */
    public final ResponseBody m9014deprecated_body() {
        return this.f80448h;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_cacheControl, reason: not valid java name */
    public final CacheControl m9015deprecated_cacheControl() {
        return cacheControl();
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_cacheResponse, reason: not valid java name */
    public final Response m9016deprecated_cacheResponse() {
        return this.f80450j;
    }

    /* JADX INFO: renamed from: -deprecated_code, reason: not valid java name */
    public final int m9017deprecated_code() {
        return this.f80445e;
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_handshake, reason: not valid java name */
    public final Handshake m9018deprecated_handshake() {
        return this.f80446f;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name */
    public final Headers m9019deprecated_headers() {
        return this.f80447g;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_message, reason: not valid java name */
    public final String m9020deprecated_message() {
        return this.f80444c;
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_networkResponse, reason: not valid java name */
    public final Response m9021deprecated_networkResponse() {
        return this.f80449i;
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_priorResponse, reason: not valid java name */
    public final Response m9022deprecated_priorResponse() {
        return this.f80451k;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_protocol, reason: not valid java name */
    public final Protocol m9023deprecated_protocol() {
        return this.f80443b;
    }

    /* JADX INFO: renamed from: -deprecated_receivedResponseAtMillis, reason: not valid java name */
    public final long m9024deprecated_receivedResponseAtMillis() {
        return this.f80453m;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_request, reason: not valid java name */
    public final Request m9025deprecated_request() {
        return this.f80442a;
    }

    /* JADX INFO: renamed from: -deprecated_sentRequestAtMillis, reason: not valid java name */
    public final long m9026deprecated_sentRequestAtMillis() {
        return this.f80452l;
    }

    @Nullable
    public final ResponseBody body() {
        return this.f80448h;
    }

    @NotNull
    public final CacheControl cacheControl() {
        CacheControl cacheControl = this.f80455o;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl cacheControl2 = CacheControl.f80159n.parse(this.f80447g);
        this.f80455o = cacheControl2;
        return cacheControl2;
    }

    @Nullable
    public final Response cacheResponse() {
        return this.f80450j;
    }

    @NotNull
    public final List<e> challenges() {
        String str;
        Headers headers = this.f80447g;
        int i10 = this.f80445e;
        if (i10 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i10 != 407) {
                return b0.emptyList();
            }
            str = "Proxy-Authenticate";
        }
        return HttpHeaders.parseChallenges(headers, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ResponseBody responseBody = this.f80448h;
        if (responseBody == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        responseBody.close();
    }

    public final int code() {
        return this.f80445e;
    }

    @Nullable
    public final okhttp3.internal.connection.c exchange() {
        return this.f80454n;
    }

    @Nullable
    public final Handshake handshake() {
        return this.f80446f;
    }

    @Nullable
    public final String header(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return header$default(this, name, null, 2, null);
    }

    @NotNull
    public final Headers headers() {
        return this.f80447g;
    }

    public final boolean isRedirect() {
        int i10 = this.f80445e;
        if (i10 != 307 && i10 != 308) {
            switch (i10) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public final boolean isSuccessful() {
        int i10 = this.f80445e;
        return 200 <= i10 && i10 < 300;
    }

    @NotNull
    public final String message() {
        return this.f80444c;
    }

    @Nullable
    public final Response networkResponse() {
        return this.f80449i;
    }

    @NotNull
    public final a newBuilder() {
        return new a(this);
    }

    @NotNull
    public final ResponseBody peekBody(long j10) throws IOException {
        ResponseBody responseBody = this.f80448h;
        Intrinsics.checkNotNull(responseBody);
        okio.e eVarPeek = responseBody.source().peek();
        Buffer buffer = new Buffer();
        eVarPeek.request(j10);
        buffer.write((z) eVarPeek, Math.min(j10, eVarPeek.getBuffer().size()));
        return ResponseBody.Companion.create(buffer, this.f80448h.contentType(), buffer.size());
    }

    @Nullable
    public final Response priorResponse() {
        return this.f80451k;
    }

    @NotNull
    public final Protocol protocol() {
        return this.f80443b;
    }

    public final long receivedResponseAtMillis() {
        return this.f80453m;
    }

    @NotNull
    public final Request request() {
        return this.f80442a;
    }

    public final long sentRequestAtMillis() {
        return this.f80452l;
    }

    @NotNull
    public String toString() {
        return "Response{protocol=" + this.f80443b + ", code=" + this.f80445e + ", message=" + this.f80444c + ", url=" + this.f80442a.url() + '}';
    }

    @NotNull
    public final Headers trailers() throws IOException {
        okhttp3.internal.connection.c cVar = this.f80454n;
        if (cVar != null) {
            return cVar.trailers();
        }
        throw new IllegalStateException("trailers not available");
    }

    @Nullable
    public final String header(@NotNull String name, @Nullable String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str2 = this.f80447g.get(name);
        return str2 == null ? str : str2;
    }

    @NotNull
    public final List<String> headers(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f80447g.values(name);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Request f80456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Protocol f80457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f80458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f80459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handshake f80460e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Headers.a f80461f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ResponseBody f80462g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Response f80463h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Response f80464i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Response f80465j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f80466k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f80467l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private okhttp3.internal.connection.c f80468m;

        public a() {
            this.f80458c = -1;
            this.f80461f = new Headers.a();
        }

        private final void a(Response response) {
            if (response != null && response.body() != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private final void b(String str, Response response) {
            if (response == null) {
                return;
            }
            if (response.body() != null) {
                throw new IllegalArgumentException(Intrinsics.stringPlus(str, ".body != null").toString());
            }
            if (response.networkResponse() != null) {
                throw new IllegalArgumentException(Intrinsics.stringPlus(str, ".networkResponse != null").toString());
            }
            if (response.cacheResponse() != null) {
                throw new IllegalArgumentException(Intrinsics.stringPlus(str, ".cacheResponse != null").toString());
            }
            if (response.priorResponse() != null) {
                throw new IllegalArgumentException(Intrinsics.stringPlus(str, ".priorResponse != null").toString());
            }
        }

        @NotNull
        public a addHeader(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            getHeaders$okhttp().add(name, value);
            return this;
        }

        @NotNull
        public a body(@Nullable ResponseBody responseBody) {
            setBody$okhttp(responseBody);
            return this;
        }

        @NotNull
        public Response build() {
            int i10 = this.f80458c;
            if (i10 < 0) {
                throw new IllegalStateException(Intrinsics.stringPlus("code < 0: ", Integer.valueOf(getCode$okhttp())).toString());
            }
            Request request = this.f80456a;
            if (request == null) {
                throw new IllegalStateException("request == null");
            }
            Protocol protocol = this.f80457b;
            if (protocol == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f80459d;
            if (str != null) {
                return new Response(request, protocol, str, i10, this.f80460e, this.f80461f.build(), this.f80462g, this.f80463h, this.f80464i, this.f80465j, this.f80466k, this.f80467l, this.f80468m);
            }
            throw new IllegalStateException("message == null");
        }

        @NotNull
        public a cacheResponse(@Nullable Response response) {
            b("cacheResponse", response);
            setCacheResponse$okhttp(response);
            return this;
        }

        @NotNull
        public a code(int i10) {
            setCode$okhttp(i10);
            return this;
        }

        @Nullable
        public final ResponseBody getBody$okhttp() {
            return this.f80462g;
        }

        @Nullable
        public final Response getCacheResponse$okhttp() {
            return this.f80464i;
        }

        public final int getCode$okhttp() {
            return this.f80458c;
        }

        @Nullable
        public final okhttp3.internal.connection.c getExchange$okhttp() {
            return this.f80468m;
        }

        @Nullable
        public final Handshake getHandshake$okhttp() {
            return this.f80460e;
        }

        @NotNull
        public final Headers.a getHeaders$okhttp() {
            return this.f80461f;
        }

        @Nullable
        public final String getMessage$okhttp() {
            return this.f80459d;
        }

        @Nullable
        public final Response getNetworkResponse$okhttp() {
            return this.f80463h;
        }

        @Nullable
        public final Response getPriorResponse$okhttp() {
            return this.f80465j;
        }

        @Nullable
        public final Protocol getProtocol$okhttp() {
            return this.f80457b;
        }

        public final long getReceivedResponseAtMillis$okhttp() {
            return this.f80467l;
        }

        @Nullable
        public final Request getRequest$okhttp() {
            return this.f80456a;
        }

        public final long getSentRequestAtMillis$okhttp() {
            return this.f80466k;
        }

        @NotNull
        public a handshake(@Nullable Handshake handshake) {
            setHandshake$okhttp(handshake);
            return this;
        }

        @NotNull
        public a header(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            getHeaders$okhttp().set(name, value);
            return this;
        }

        @NotNull
        public a headers(@NotNull Headers headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            setHeaders$okhttp(headers.newBuilder());
            return this;
        }

        public final void initExchange$okhttp(@NotNull okhttp3.internal.connection.c deferredTrailers) {
            Intrinsics.checkNotNullParameter(deferredTrailers, "deferredTrailers");
            this.f80468m = deferredTrailers;
        }

        @NotNull
        public a message(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            setMessage$okhttp(message);
            return this;
        }

        @NotNull
        public a networkResponse(@Nullable Response response) {
            b("networkResponse", response);
            setNetworkResponse$okhttp(response);
            return this;
        }

        @NotNull
        public a priorResponse(@Nullable Response response) {
            a(response);
            setPriorResponse$okhttp(response);
            return this;
        }

        @NotNull
        public a protocol(@NotNull Protocol protocol) {
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            setProtocol$okhttp(protocol);
            return this;
        }

        @NotNull
        public a receivedResponseAtMillis(long j10) {
            setReceivedResponseAtMillis$okhttp(j10);
            return this;
        }

        @NotNull
        public a removeHeader(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            getHeaders$okhttp().removeAll(name);
            return this;
        }

        @NotNull
        public a request(@NotNull Request request) {
            Intrinsics.checkNotNullParameter(request, "request");
            setRequest$okhttp(request);
            return this;
        }

        @NotNull
        public a sentRequestAtMillis(long j10) {
            setSentRequestAtMillis$okhttp(j10);
            return this;
        }

        public final void setBody$okhttp(@Nullable ResponseBody responseBody) {
            this.f80462g = responseBody;
        }

        public final void setCacheResponse$okhttp(@Nullable Response response) {
            this.f80464i = response;
        }

        public final void setCode$okhttp(int i10) {
            this.f80458c = i10;
        }

        public final void setExchange$okhttp(@Nullable okhttp3.internal.connection.c cVar) {
            this.f80468m = cVar;
        }

        public final void setHandshake$okhttp(@Nullable Handshake handshake) {
            this.f80460e = handshake;
        }

        public final void setHeaders$okhttp(@NotNull Headers.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            this.f80461f = aVar;
        }

        public final void setMessage$okhttp(@Nullable String str) {
            this.f80459d = str;
        }

        public final void setNetworkResponse$okhttp(@Nullable Response response) {
            this.f80463h = response;
        }

        public final void setPriorResponse$okhttp(@Nullable Response response) {
            this.f80465j = response;
        }

        public final void setProtocol$okhttp(@Nullable Protocol protocol) {
            this.f80457b = protocol;
        }

        public final void setReceivedResponseAtMillis$okhttp(long j10) {
            this.f80467l = j10;
        }

        public final void setRequest$okhttp(@Nullable Request request) {
            this.f80456a = request;
        }

        public final void setSentRequestAtMillis$okhttp(long j10) {
            this.f80466k = j10;
        }

        public a(@NotNull Response response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.f80458c = -1;
            this.f80456a = response.request();
            this.f80457b = response.protocol();
            this.f80458c = response.code();
            this.f80459d = response.message();
            this.f80460e = response.handshake();
            this.f80461f = response.headers().newBuilder();
            this.f80462g = response.body();
            this.f80463h = response.networkResponse();
            this.f80464i = response.cacheResponse();
            this.f80465j = response.priorResponse();
            this.f80466k = response.sentRequestAtMillis();
            this.f80467l = response.receivedResponseAtMillis();
            this.f80468m = response.exchange();
        }
    }
}
