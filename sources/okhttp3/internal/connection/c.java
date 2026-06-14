package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.k;
import okio.Buffer;
import okio.Okio;
import okio.i;
import okio.j;
import okio.x;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RealCall f80686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f80687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f80688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final jd.c f80689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f80690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RealConnection f80691f;

    private final class a extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f80692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f80693c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f80694e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f80695f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ c f80696g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull c this$0, x delegate, long j10) {
            super(delegate);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f80696g = this$0;
            this.f80692b = j10;
        }

        private final IOException a(IOException iOException) {
            if (this.f80693c) {
                return iOException;
            }
            this.f80693c = true;
            return this.f80696g.bodyComplete(this.f80694e, false, true, iOException);
        }

        @Override // okio.i, okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f80695f) {
                return;
            }
            this.f80695f = true;
            long j10 = this.f80692b;
            if (j10 != -1 && this.f80694e != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // okio.i, okio.x, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // okio.i, okio.x
        public void write(@NotNull Buffer source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f80695f) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f80692b;
            if (j11 == -1 || this.f80694e + j10 <= j11) {
                try {
                    super.write(source, j10);
                    this.f80694e += j10;
                    return;
                } catch (IOException e10) {
                    throw a(e10);
                }
            }
            throw new ProtocolException("expected " + this.f80692b + " bytes but received " + (this.f80694e + j10));
        }
    }

    public final class b extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f80697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f80698c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f80699e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f80700f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f80701g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ c f80702h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull c this$0, z delegate, long j10) {
            super(delegate);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f80702h = this$0;
            this.f80697b = j10;
            this.f80699e = true;
            if (j10 == 0) {
                complete(null);
            }
        }

        @Override // okio.j, okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f80701g) {
                return;
            }
            this.f80701g = true;
            try {
                super.close();
                complete(null);
            } catch (IOException e10) {
                throw complete(e10);
            }
        }

        public final <E extends IOException> E complete(E e10) {
            if (this.f80700f) {
                return e10;
            }
            this.f80700f = true;
            if (e10 == null && this.f80699e) {
                this.f80699e = false;
                this.f80702h.getEventListener$okhttp().responseBodyStart(this.f80702h.getCall$okhttp());
            }
            return (E) this.f80702h.bodyComplete(this.f80698c, true, false, e10);
        }

        @Override // okio.j, okio.z
        public long read(@NotNull Buffer sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.f80701g) {
                throw new IllegalStateException("closed");
            }
            try {
                long j11 = delegate().read(sink, j10);
                if (this.f80699e) {
                    this.f80699e = false;
                    this.f80702h.getEventListener$okhttp().responseBodyStart(this.f80702h.getCall$okhttp());
                }
                if (j11 == -1) {
                    complete(null);
                    return -1L;
                }
                long j12 = this.f80698c + j11;
                long j13 = this.f80697b;
                if (j13 != -1 && j12 > j13) {
                    throw new ProtocolException("expected " + this.f80697b + " bytes but received " + j12);
                }
                this.f80698c = j12;
                if (j12 == j13) {
                    complete(null);
                }
                return j11;
            } catch (IOException e10) {
                throw complete(e10);
            }
        }
    }

    public c(@NotNull RealCall call, @NotNull k eventListener, @NotNull d finder, @NotNull jd.c codec) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(codec, "codec");
        this.f80686a = call;
        this.f80687b = eventListener;
        this.f80688c = finder;
        this.f80689d = codec;
        this.f80691f = codec.getConnection();
    }

    private final void a(IOException iOException) {
        this.f80688c.trackFailure(iOException);
        this.f80689d.getConnection().trackFailure$okhttp(this.f80686a, iOException);
    }

    public final <E extends IOException> E bodyComplete(long j10, boolean z10, boolean z11, E e10) {
        if (e10 != null) {
            a(e10);
        }
        if (z11) {
            if (e10 != null) {
                this.f80687b.requestFailed(this.f80686a, e10);
            } else {
                this.f80687b.requestBodyEnd(this.f80686a, j10);
            }
        }
        if (z10) {
            if (e10 != null) {
                this.f80687b.responseFailed(this.f80686a, e10);
            } else {
                this.f80687b.responseBodyEnd(this.f80686a, j10);
            }
        }
        return (E) this.f80686a.messageDone$okhttp(this, z11, z10, e10);
    }

    public final void cancel() {
        this.f80689d.cancel();
    }

    @NotNull
    public final x createRequestBody(@NotNull Request request, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f80690e = z10;
        RequestBody requestBodyBody = request.body();
        Intrinsics.checkNotNull(requestBodyBody);
        long jContentLength = requestBodyBody.contentLength();
        this.f80687b.requestBodyStart(this.f80686a);
        return new a(this, this.f80689d.createRequestBody(request, jContentLength), jContentLength);
    }

    public final void detachWithViolence() {
        this.f80689d.cancel();
        this.f80686a.messageDone$okhttp(this, true, true, null);
    }

    public final void finishRequest() throws IOException {
        try {
            this.f80689d.finishRequest();
        } catch (IOException e10) {
            this.f80687b.requestFailed(this.f80686a, e10);
            a(e10);
            throw e10;
        }
    }

    public final void flushRequest() throws IOException {
        try {
            this.f80689d.flushRequest();
        } catch (IOException e10) {
            this.f80687b.requestFailed(this.f80686a, e10);
            a(e10);
            throw e10;
        }
    }

    @NotNull
    public final RealCall getCall$okhttp() {
        return this.f80686a;
    }

    @NotNull
    public final RealConnection getConnection$okhttp() {
        return this.f80691f;
    }

    @NotNull
    public final k getEventListener$okhttp() {
        return this.f80687b;
    }

    @NotNull
    public final d getFinder$okhttp() {
        return this.f80688c;
    }

    public final boolean isCoalescedConnection$okhttp() {
        return !Intrinsics.areEqual(this.f80688c.getAddress$okhttp().url().host(), this.f80691f.route().address().url().host());
    }

    public final boolean isDuplex$okhttp() {
        return this.f80690e;
    }

    @NotNull
    public final RealWebSocket.d newWebSocketStreams() throws SocketException {
        this.f80686a.timeoutEarlyExit();
        return this.f80689d.getConnection().newWebSocketStreams$okhttp(this);
    }

    public final void noNewExchangesOnConnection() {
        this.f80689d.getConnection().noNewExchanges$okhttp();
    }

    public final void noRequestBody() {
        this.f80686a.messageDone$okhttp(this, true, false, null);
    }

    @NotNull
    public final ResponseBody openResponseBody(@NotNull Response response) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            String strHeader$default = Response.header$default(response, "Content-Type", null, 2, null);
            long jReportedContentLength = this.f80689d.reportedContentLength(response);
            return new jd.d(strHeader$default, jReportedContentLength, Okio.buffer(new b(this, this.f80689d.openResponseBodySource(response), jReportedContentLength)));
        } catch (IOException e10) {
            this.f80687b.responseFailed(this.f80686a, e10);
            a(e10);
            throw e10;
        }
    }

    @Nullable
    public final Response.a readResponseHeaders(boolean z10) throws IOException {
        try {
            Response.a responseHeaders = this.f80689d.readResponseHeaders(z10);
            if (responseHeaders != null) {
                responseHeaders.initExchange$okhttp(this);
            }
            return responseHeaders;
        } catch (IOException e10) {
            this.f80687b.responseFailed(this.f80686a, e10);
            a(e10);
            throw e10;
        }
    }

    public final void responseHeadersEnd(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.f80687b.responseHeadersEnd(this.f80686a, response);
    }

    public final void responseHeadersStart() {
        this.f80687b.responseHeadersStart(this.f80686a);
    }

    @NotNull
    public final Headers trailers() throws IOException {
        return this.f80689d.trailers();
    }

    public final void webSocketUpgradeFailed() {
        bodyComplete(-1L, true, true, null);
    }

    public final void writeRequestHeaders(@NotNull Request request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            this.f80687b.requestHeadersStart(this.f80686a);
            this.f80689d.writeRequestHeaders(request);
            this.f80687b.requestHeadersEnd(this.f80686a, request);
        } catch (IOException e10) {
            this.f80687b.requestFailed(this.f80686a, e10);
            a(e10);
            throw e10;
        }
    }
}
