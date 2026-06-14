package okhttp3.internal.ws;

import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.ranges.IntRange;
import kotlin.text.j;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.k;
import okhttp3.o;
import okhttp3.p;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qd.d;

/* JADX INFO: loaded from: classes10.dex */
public final class RealWebSocket implements o, d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Request f80972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f80973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Random f80974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f80975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WebSocketExtensions f80976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f80977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f80978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private okhttp3.c f80979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private id.a f80980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private qd.d f80981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private qd.e f80982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TaskQueue f80983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f80984m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private d f80985n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayDeque f80986o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayDeque f80987p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f80988q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f80989r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f80990s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f80991t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f80992u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f80993v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f80994w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f80995x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f80996y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f80971z = new b(null);
    private static final List A = b0.listOf(Protocol.HTTP_1_1);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f80997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f80998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f80999c;

        public a(int i10, @Nullable ByteString byteString, long j10) {
            this.f80997a = i10;
            this.f80998b = byteString;
            this.f80999c = j10;
        }

        public final long getCancelAfterCloseMillis() {
            return this.f80999c;
        }

        public final int getCode() {
            return this.f80997a;
        }

        @Nullable
        public final ByteString getReason() {
            return this.f80998b;
        }
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f81000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f81001b;

        public c(int i10, @NotNull ByteString data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.f81000a = i10;
            this.f81001b = data;
        }

        @NotNull
        public final ByteString getData() {
            return this.f81001b;
        }

        public final int getFormatOpcode() {
            return this.f81000a;
        }
    }

    public static abstract class d implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f81002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final okio.e f81003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final okio.d f81004c;

        public d(boolean z10, @NotNull okio.e source, @NotNull okio.d sink) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sink, "sink");
            this.f81002a = z10;
            this.f81003b = source;
            this.f81004c = sink;
        }

        public final boolean getClient() {
            return this.f81002a;
        }

        @NotNull
        public final okio.d getSink() {
            return this.f81004c;
        }

        @NotNull
        public final okio.e getSource() {
            return this.f81003b;
        }
    }

    private final class e extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ RealWebSocket f81005e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(RealWebSocket this$0) {
            super(Intrinsics.stringPlus(this$0.f80984m, " writer"), false, 2, null);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f81005e = this$0;
        }

        @Override // id.a
        public long runOnce() {
            try {
                return this.f81005e.writeOneFrame$okhttp() ? 0L : -1L;
            } catch (IOException e10) {
                this.f81005e.failWebSocket(e10, null);
                return -1L;
            }
        }
    }

    public static final class f implements okhttp3.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Request f81007b;

        f(Request request) {
            this.f81007b = request;
        }

        @Override // okhttp3.d
        public void onFailure(@NotNull okhttp3.c call, @NotNull IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            RealWebSocket.this.failWebSocket(e10, null);
        }

        @Override // okhttp3.d
        public void onResponse(@NotNull okhttp3.c call, @NotNull Response response) throws IOException {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            okhttp3.internal.connection.c cVarExchange = response.exchange();
            try {
                RealWebSocket.this.checkUpgradeSuccess$okhttp(response, cVarExchange);
                Intrinsics.checkNotNull(cVarExchange);
                d dVarNewWebSocketStreams = cVarExchange.newWebSocketStreams();
                WebSocketExtensions webSocketExtensions = WebSocketExtensions.f81014g.parse(response.headers());
                RealWebSocket.this.f80976e = webSocketExtensions;
                if (!RealWebSocket.this.a(webSocketExtensions)) {
                    RealWebSocket realWebSocket = RealWebSocket.this;
                    synchronized (realWebSocket) {
                        realWebSocket.f80987p.clear();
                        realWebSocket.close(1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                try {
                    RealWebSocket.this.initReaderAndWriter(Util.f80519i + " WebSocket " + this.f81007b.url().redact(), dVarNewWebSocketStreams);
                    RealWebSocket.this.getListener$okhttp().onOpen(RealWebSocket.this, response);
                    RealWebSocket.this.loopReader();
                } catch (Exception e10) {
                    RealWebSocket.this.failWebSocket(e10, null);
                }
            } catch (IOException e11) {
                if (cVarExchange != null) {
                    cVarExchange.webSocketUpgradeFailed();
                }
                RealWebSocket.this.failWebSocket(e11, response);
                Util.closeQuietly(response);
            }
        }
    }

    public static final class g extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f81008e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ RealWebSocket f81009f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f81010g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, RealWebSocket realWebSocket, long j10) {
            super(str, false, 2, null);
            this.f81008e = str;
            this.f81009f = realWebSocket;
            this.f81010g = j10;
        }

        @Override // id.a
        public long runOnce() {
            this.f81009f.writePingFrame$okhttp();
            return this.f81010g;
        }
    }

    public static final class h extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f81011e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f81012f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ RealWebSocket f81013g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, RealWebSocket realWebSocket) {
            super(str, z10);
            this.f81011e = str;
            this.f81012f = z10;
            this.f81013g = realWebSocket;
        }

        @Override // id.a
        public long runOnce() {
            this.f81013g.cancel();
            return -1L;
        }
    }

    public RealWebSocket(@NotNull TaskRunner taskRunner, @NotNull Request originalRequest, @NotNull p listener, @NotNull Random random, long j10, @Nullable WebSocketExtensions webSocketExtensions, long j11) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(random, "random");
        this.f80972a = originalRequest;
        this.f80973b = listener;
        this.f80974c = random;
        this.f80975d = j10;
        this.f80976e = webSocketExtensions;
        this.f80977f = j11;
        this.f80983l = taskRunner.newQueue();
        this.f80986o = new ArrayDeque();
        this.f80987p = new ArrayDeque();
        this.f80990s = -1;
        if (!Intrinsics.areEqual("GET", originalRequest.method())) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("Request must be GET: ", originalRequest.method()).toString());
        }
        ByteString.Companion companion = ByteString.f81071c;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        m mVar = m.f77947a;
        this.f80978g = ByteString.Companion.of$default(companion, bArr, 0, 0, 3, null).base64();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(WebSocketExtensions webSocketExtensions) {
        if (!webSocketExtensions.f81020f && webSocketExtensions.f81016b == null) {
            return webSocketExtensions.f81018d == null || new IntRange(8, 15).contains(webSocketExtensions.f81018d.intValue());
        }
        return false;
    }

    private final void b() {
        if (!Util.f80518h || Thread.holdsLock(this)) {
            id.a aVar = this.f80980i;
            if (aVar != null) {
                TaskQueue.schedule$default(this.f80983l, aVar, 0L, 2, null);
                return;
            }
            return;
        }
        throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
    }

    private final synchronized boolean c(ByteString byteString, int i10) {
        if (!this.f80992u && !this.f80989r) {
            if (this.f80988q + ((long) byteString.size()) > 16777216) {
                close(1001, null);
                return false;
            }
            this.f80988q += (long) byteString.size();
            this.f80987p.add(new c(i10, byteString));
            b();
            return true;
        }
        return false;
    }

    public final void awaitTermination(long j10, @NotNull TimeUnit timeUnit) throws InterruptedException {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.f80983l.idleLatch().await(j10, timeUnit);
    }

    @Override // okhttp3.o
    public void cancel() {
        okhttp3.c cVar = this.f80979h;
        Intrinsics.checkNotNull(cVar);
        cVar.cancel();
    }

    public final void checkUpgradeSuccess$okhttp(@NotNull Response response, @Nullable okhttp3.internal.connection.c cVar) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.code() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + response.code() + ' ' + response.message() + '\'');
        }
        String strHeader$default = Response.header$default(response, "Connection", null, 2, null);
        if (!j.equals("Upgrade", strHeader$default, true)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + ((Object) strHeader$default) + '\'');
        }
        String strHeader$default2 = Response.header$default(response, "Upgrade", null, 2, null);
        if (!j.equals("websocket", strHeader$default2, true)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + ((Object) strHeader$default2) + '\'');
        }
        String strHeader$default3 = Response.header$default(response, "Sec-WebSocket-Accept", null, 2, null);
        String strBase64 = ByteString.f81071c.encodeUtf8(Intrinsics.stringPlus(this.f80978g, WebSocketProtocol.ACCEPT_MAGIC)).sha1().base64();
        if (Intrinsics.areEqual(strBase64, strHeader$default3)) {
            if (cVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strBase64 + "' but was '" + ((Object) strHeader$default3) + '\'');
    }

    @Override // okhttp3.o
    public boolean close(int i10, @Nullable String str) {
        return close(i10, str, 60000L);
    }

    public final void connect(@NotNull OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        if (this.f80972a.header("Sec-WebSocket-Extensions") != null) {
            failWebSocket(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        OkHttpClient okHttpClientBuild = client.newBuilder().eventListener(k.f81025b).protocols(A).build();
        Request requestBuild = this.f80972a.newBuilder().header("Upgrade", "websocket").header("Connection", "Upgrade").header("Sec-WebSocket-Key", this.f80978g).header("Sec-WebSocket-Version", "13").header("Sec-WebSocket-Extensions", "permessage-deflate").build();
        RealCall realCall = new RealCall(okHttpClientBuild, requestBuild, true);
        this.f80979h = realCall;
        Intrinsics.checkNotNull(realCall);
        realCall.enqueue(new f(requestBuild));
    }

    public final void failWebSocket(@NotNull Exception e10, @Nullable Response response) {
        Intrinsics.checkNotNullParameter(e10, "e");
        synchronized (this) {
            if (this.f80992u) {
                return;
            }
            this.f80992u = true;
            d dVar = this.f80985n;
            this.f80985n = null;
            qd.d dVar2 = this.f80981j;
            this.f80981j = null;
            qd.e eVar = this.f80982k;
            this.f80982k = null;
            this.f80983l.shutdown();
            m mVar = m.f77947a;
            try {
                this.f80973b.onFailure(this, e10, response);
            } finally {
                if (dVar != null) {
                    Util.closeQuietly(dVar);
                }
                if (dVar2 != null) {
                    Util.closeQuietly(dVar2);
                }
                if (eVar != null) {
                    Util.closeQuietly(eVar);
                }
            }
        }
    }

    @NotNull
    public final p getListener$okhttp() {
        return this.f80973b;
    }

    public final void initReaderAndWriter(@NotNull String name, @NotNull d streams) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(streams, "streams");
        WebSocketExtensions webSocketExtensions = this.f80976e;
        Intrinsics.checkNotNull(webSocketExtensions);
        synchronized (this) {
            try {
                this.f80984m = name;
                this.f80985n = streams;
                this.f80982k = new qd.e(streams.getClient(), streams.getSink(), this.f80974c, webSocketExtensions.f81015a, webSocketExtensions.noContextTakeover(streams.getClient()), this.f80977f);
                this.f80980i = new e(this);
                long j10 = this.f80975d;
                if (j10 != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j10);
                    this.f80983l.schedule(new g(Intrinsics.stringPlus(name, " ping"), this, nanos), nanos);
                }
                if (!this.f80987p.isEmpty()) {
                    b();
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f80981j = new qd.d(streams.getClient(), streams.getSource(), this, webSocketExtensions.f81015a, webSocketExtensions.noContextTakeover(!streams.getClient()));
    }

    public final void loopReader() throws IOException {
        while (this.f80990s == -1) {
            qd.d dVar = this.f80981j;
            Intrinsics.checkNotNull(dVar);
            dVar.processNextFrame();
        }
    }

    @Override // qd.d.a
    public void onReadClose(int i10, @NotNull String reason) {
        d dVar;
        qd.d dVar2;
        qd.e eVar;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (i10 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this) {
            try {
                if (this.f80990s != -1) {
                    throw new IllegalStateException("already closed");
                }
                this.f80990s = i10;
                this.f80991t = reason;
                dVar = null;
                if (this.f80989r && this.f80987p.isEmpty()) {
                    d dVar3 = this.f80985n;
                    this.f80985n = null;
                    dVar2 = this.f80981j;
                    this.f80981j = null;
                    eVar = this.f80982k;
                    this.f80982k = null;
                    this.f80983l.shutdown();
                    dVar = dVar3;
                } else {
                    dVar2 = null;
                    eVar = null;
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            this.f80973b.onClosing(this, i10, reason);
            if (dVar != null) {
                this.f80973b.onClosed(this, i10, reason);
            }
        } finally {
            if (dVar != null) {
                Util.closeQuietly(dVar);
            }
            if (dVar2 != null) {
                Util.closeQuietly(dVar2);
            }
            if (eVar != null) {
                Util.closeQuietly(eVar);
            }
        }
    }

    @Override // qd.d.a
    public void onReadMessage(@NotNull String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        this.f80973b.onMessage(this, text);
    }

    @Override // qd.d.a
    public synchronized void onReadPing(@NotNull ByteString payload) {
        try {
            Intrinsics.checkNotNullParameter(payload, "payload");
            if (!this.f80992u && (!this.f80989r || !this.f80987p.isEmpty())) {
                this.f80986o.add(payload);
                b();
                this.f80994w++;
            }
        } finally {
        }
    }

    @Override // qd.d.a
    public synchronized void onReadPong(@NotNull ByteString payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.f80995x++;
        this.f80996y = false;
    }

    public final synchronized boolean pong(@NotNull ByteString payload) {
        try {
            Intrinsics.checkNotNullParameter(payload, "payload");
            if (!this.f80992u && (!this.f80989r || !this.f80987p.isEmpty())) {
                this.f80986o.add(payload);
                b();
                return true;
            }
            return false;
        } finally {
        }
    }

    public final boolean processNextFrame() throws IOException {
        try {
            qd.d dVar = this.f80981j;
            Intrinsics.checkNotNull(dVar);
            dVar.processNextFrame();
            return this.f80990s == -1;
        } catch (Exception e10) {
            failWebSocket(e10, null);
            return false;
        }
    }

    @Override // okhttp3.o
    public synchronized long queueSize() {
        return this.f80988q;
    }

    public final synchronized int receivedPingCount() {
        return this.f80994w;
    }

    public final synchronized int receivedPongCount() {
        return this.f80995x;
    }

    @Override // okhttp3.o
    @NotNull
    public Request request() {
        return this.f80972a;
    }

    @Override // okhttp3.o
    public boolean send(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return c(ByteString.f81071c.encodeUtf8(text), 1);
    }

    public final synchronized int sentPingCount() {
        return this.f80993v;
    }

    public final void tearDown() throws InterruptedException {
        this.f80983l.shutdown();
        this.f80983l.idleLatch().await(10L, TimeUnit.SECONDS);
    }

    public final boolean writeOneFrame$okhttp() throws IOException {
        String str;
        qd.d dVar;
        qd.e eVar;
        int i10;
        d dVar2;
        synchronized (this) {
            try {
                if (this.f80992u) {
                    return false;
                }
                qd.e eVar2 = this.f80982k;
                Object objPoll = this.f80986o.poll();
                Object obj = null;
                if (objPoll == null) {
                    Object objPoll2 = this.f80987p.poll();
                    if (objPoll2 instanceof a) {
                        i10 = this.f80990s;
                        str = this.f80991t;
                        if (i10 != -1) {
                            dVar2 = this.f80985n;
                            this.f80985n = null;
                            dVar = this.f80981j;
                            this.f80981j = null;
                            eVar = this.f80982k;
                            this.f80982k = null;
                            this.f80983l.shutdown();
                        } else {
                            long cancelAfterCloseMillis = ((a) objPoll2).getCancelAfterCloseMillis();
                            this.f80983l.schedule(new h(Intrinsics.stringPlus(this.f80984m, " cancel"), true, this), TimeUnit.MILLISECONDS.toNanos(cancelAfterCloseMillis));
                            dVar2 = null;
                            dVar = null;
                            eVar = null;
                        }
                    } else {
                        if (objPoll2 == null) {
                            return false;
                        }
                        str = null;
                        dVar = null;
                        eVar = null;
                        i10 = -1;
                        dVar2 = null;
                    }
                    obj = objPoll2;
                } else {
                    str = null;
                    dVar = null;
                    eVar = null;
                    i10 = -1;
                    dVar2 = null;
                }
                m mVar = m.f77947a;
                try {
                    if (objPoll != null) {
                        Intrinsics.checkNotNull(eVar2);
                        eVar2.writePong((ByteString) objPoll);
                    } else if (obj instanceof c) {
                        c cVar = (c) obj;
                        Intrinsics.checkNotNull(eVar2);
                        eVar2.writeMessageFrame(cVar.getFormatOpcode(), cVar.getData());
                        synchronized (this) {
                            this.f80988q -= (long) cVar.getData().size();
                        }
                    } else {
                        if (!(obj instanceof a)) {
                            throw new AssertionError();
                        }
                        a aVar = (a) obj;
                        Intrinsics.checkNotNull(eVar2);
                        eVar2.writeClose(aVar.getCode(), aVar.getReason());
                        if (dVar2 != null) {
                            p pVar = this.f80973b;
                            Intrinsics.checkNotNull(str);
                            pVar.onClosed(this, i10, str);
                        }
                    }
                    return true;
                } finally {
                    if (dVar2 != null) {
                        Util.closeQuietly(dVar2);
                    }
                    if (dVar != null) {
                        Util.closeQuietly(dVar);
                    }
                    if (eVar != null) {
                        Util.closeQuietly(eVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void writePingFrame$okhttp() {
        synchronized (this) {
            try {
                if (this.f80992u) {
                    return;
                }
                qd.e eVar = this.f80982k;
                if (eVar == null) {
                    return;
                }
                int i10 = this.f80996y ? this.f80993v : -1;
                this.f80993v++;
                this.f80996y = true;
                m mVar = m.f77947a;
                if (i10 == -1) {
                    try {
                        eVar.writePing(ByteString.f81072e);
                        return;
                    } catch (IOException e10) {
                        failWebSocket(e10, null);
                        return;
                    }
                }
                failWebSocket(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f80975d + "ms (after " + (i10 - 1) + " successful ping/pongs)"), null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean close(int i10, @Nullable String str, long j10) {
        ByteString byteStringEncodeUtf8;
        try {
            qd.c.f82016a.validateCloseCode(i10);
            if (str != null) {
                byteStringEncodeUtf8 = ByteString.f81071c.encodeUtf8(str);
                if (byteStringEncodeUtf8.size() > 123) {
                    throw new IllegalArgumentException(Intrinsics.stringPlus("reason.size() > 123: ", str).toString());
                }
            } else {
                byteStringEncodeUtf8 = null;
            }
            if (!this.f80992u && !this.f80989r) {
                this.f80989r = true;
                this.f80987p.add(new a(i10, byteStringEncodeUtf8, j10));
                b();
                return true;
            }
            return false;
        } finally {
        }
    }

    @Override // qd.d.a
    public void onReadMessage(@NotNull ByteString bytes) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f80973b.onMessage(this, bytes);
    }

    @Override // okhttp3.o
    public boolean send(@NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return c(bytes, 2);
    }
}
