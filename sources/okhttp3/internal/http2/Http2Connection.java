package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.l;
import kotlin.m;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.ByteString;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Http2Connection implements Closeable {
    public static final a E = new a(null);
    private static final ld.g F;
    private final Socket A;
    private final ld.d B;
    private final c C;
    private final Set D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f80798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f80799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f80800c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f80801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f80804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TaskRunner f80805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TaskQueue f80806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TaskQueue f80807k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final TaskQueue f80808l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ld.f f80809m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f80810n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f80811o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f80812p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f80813q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f80814r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f80815s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f80816t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ld.g f80817u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ld.g f80818v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f80819w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f80820x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f80821y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f80822z;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f80823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TaskRunner f80824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Socket f80825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f80826d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public okio.e f80827e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public okio.d f80828f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b f80829g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ld.f f80830h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f80831i;

        public Builder(boolean z10, @NotNull TaskRunner taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            this.f80823a = z10;
            this.f80824b = taskRunner;
            this.f80829g = b.f80833b;
            this.f80830h = ld.f.f79855b;
        }

        public static /* synthetic */ Builder socket$default(Builder builder, Socket socket, String str, okio.e eVar, okio.d dVar, int i10, Object obj) throws IOException {
            if ((i10 & 2) != 0) {
                str = Util.peerName(socket);
            }
            if ((i10 & 4) != 0) {
                eVar = Okio.buffer(Okio.source(socket));
            }
            if ((i10 & 8) != 0) {
                dVar = Okio.buffer(Okio.sink(socket));
            }
            return builder.socket(socket, str, eVar, dVar);
        }

        @NotNull
        public final Http2Connection build() {
            return new Http2Connection(this);
        }

        public final boolean getClient$okhttp() {
            return this.f80823a;
        }

        @NotNull
        public final String getConnectionName$okhttp() {
            String str = this.f80826d;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("connectionName");
            return null;
        }

        @NotNull
        public final b getListener$okhttp() {
            return this.f80829g;
        }

        public final int getPingIntervalMillis$okhttp() {
            return this.f80831i;
        }

        @NotNull
        public final ld.f getPushObserver$okhttp() {
            return this.f80830h;
        }

        @NotNull
        public final okio.d getSink$okhttp() {
            okio.d dVar = this.f80828f;
            if (dVar != null) {
                return dVar;
            }
            Intrinsics.throwUninitializedPropertyAccessException("sink");
            return null;
        }

        @NotNull
        public final Socket getSocket$okhttp() {
            Socket socket = this.f80825c;
            if (socket != null) {
                return socket;
            }
            Intrinsics.throwUninitializedPropertyAccessException("socket");
            return null;
        }

        @NotNull
        public final okio.e getSource$okhttp() {
            okio.e eVar = this.f80827e;
            if (eVar != null) {
                return eVar;
            }
            Intrinsics.throwUninitializedPropertyAccessException("source");
            return null;
        }

        @NotNull
        public final TaskRunner getTaskRunner$okhttp() {
            return this.f80824b;
        }

        @NotNull
        public final Builder listener(@NotNull b listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            setListener$okhttp(listener);
            return this;
        }

        @NotNull
        public final Builder pingIntervalMillis(int i10) {
            setPingIntervalMillis$okhttp(i10);
            return this;
        }

        @NotNull
        public final Builder pushObserver(@NotNull ld.f pushObserver) {
            Intrinsics.checkNotNullParameter(pushObserver, "pushObserver");
            setPushObserver$okhttp(pushObserver);
            return this;
        }

        public final void setClient$okhttp(boolean z10) {
            this.f80823a = z10;
        }

        public final void setConnectionName$okhttp(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f80826d = str;
        }

        public final void setListener$okhttp(@NotNull b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<set-?>");
            this.f80829g = bVar;
        }

        public final void setPingIntervalMillis$okhttp(int i10) {
            this.f80831i = i10;
        }

        public final void setPushObserver$okhttp(@NotNull ld.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "<set-?>");
            this.f80830h = fVar;
        }

        public final void setSink$okhttp(@NotNull okio.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "<set-?>");
            this.f80828f = dVar;
        }

        public final void setSocket$okhttp(@NotNull Socket socket) {
            Intrinsics.checkNotNullParameter(socket, "<set-?>");
            this.f80825c = socket;
        }

        public final void setSource$okhttp(@NotNull okio.e eVar) {
            Intrinsics.checkNotNullParameter(eVar, "<set-?>");
            this.f80827e = eVar;
        }

        @NotNull
        public final Builder socket(@NotNull Socket socket) throws IOException {
            Intrinsics.checkNotNullParameter(socket, "socket");
            return socket$default(this, socket, null, null, null, 14, null);
        }

        @NotNull
        public final Builder socket(@NotNull Socket socket, @NotNull String peerName) throws IOException {
            Intrinsics.checkNotNullParameter(socket, "socket");
            Intrinsics.checkNotNullParameter(peerName, "peerName");
            return socket$default(this, socket, peerName, null, null, 12, null);
        }

        @NotNull
        public final Builder socket(@NotNull Socket socket, @NotNull String peerName, @NotNull okio.e source) throws IOException {
            Intrinsics.checkNotNullParameter(socket, "socket");
            Intrinsics.checkNotNullParameter(peerName, "peerName");
            Intrinsics.checkNotNullParameter(source, "source");
            return socket$default(this, socket, peerName, source, null, 8, null);
        }

        @NotNull
        public final Builder socket(@NotNull Socket socket, @NotNull String peerName, @NotNull okio.e source, @NotNull okio.d sink) throws IOException {
            String strStringPlus;
            Intrinsics.checkNotNullParameter(socket, "socket");
            Intrinsics.checkNotNullParameter(peerName, "peerName");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sink, "sink");
            setSocket$okhttp(socket);
            if (getClient$okhttp()) {
                strStringPlus = Util.f80519i + ' ' + peerName;
            } else {
                strStringPlus = Intrinsics.stringPlus("MockWebServer ", peerName);
            }
            setConnectionName$okhttp(strStringPlus);
            setSource$okhttp(source);
            setSink$okhttp(sink);
            return this;
        }
    }

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final ld.g getDEFAULT_SETTINGS() {
            return Http2Connection.F;
        }

        private a() {
        }
    }

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1102b f80832a = new C1102b(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f80833b = new a();

        public static final class a extends b {
            a() {
            }

            @Override // okhttp3.internal.http2.Http2Connection.b
            public void onStream(@NotNull ld.c stream) throws IOException {
                Intrinsics.checkNotNullParameter(stream, "stream");
                stream.close(ErrorCode.REFUSED_STREAM, null);
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.http2.Http2Connection$b$b, reason: collision with other inner class name */
        public static final class C1102b {
            public /* synthetic */ C1102b(l lVar) {
                this();
            }

            private C1102b() {
            }
        }

        public void onSettings(@NotNull Http2Connection connection, @NotNull ld.g settings) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(settings, "settings");
        }

        public abstract void onStream(@NotNull ld.c cVar) throws IOException;
    }

    public final class c implements Http2Reader.c, oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Http2Reader f80834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Http2Connection f80835b;

        public static final class a extends id.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f80836e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f80837f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Http2Connection f80838g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Ref$ObjectRef f80839h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z10, Http2Connection http2Connection, Ref$ObjectRef ref$ObjectRef) {
                super(str, z10);
                this.f80836e = str;
                this.f80837f = z10;
                this.f80838g = http2Connection;
                this.f80839h = ref$ObjectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // id.a
            public long runOnce() {
                this.f80838g.getListener$okhttp().onSettings(this.f80838g, (ld.g) this.f80839h.element);
                return -1L;
            }
        }

        public static final class b extends id.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f80840e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f80841f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Http2Connection f80842g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ ld.c f80843h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z10, Http2Connection http2Connection, ld.c cVar) {
                super(str, z10);
                this.f80840e = str;
                this.f80841f = z10;
                this.f80842g = http2Connection;
                this.f80843h = cVar;
            }

            @Override // id.a
            public long runOnce() {
                try {
                    this.f80842g.getListener$okhttp().onStream(this.f80843h);
                    return -1L;
                } catch (IOException e10) {
                    Platform.f80935a.get().log(Intrinsics.stringPlus("Http2Connection.Listener failure for ", this.f80842g.getConnectionName$okhttp()), 4, e10);
                    try {
                        this.f80843h.close(ErrorCode.PROTOCOL_ERROR, e10);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.http2.Http2Connection$c$c, reason: collision with other inner class name */
        public static final class C1103c extends id.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f80844e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f80845f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Http2Connection f80846g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ int f80847h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ int f80848i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1103c(String str, boolean z10, Http2Connection http2Connection, int i10, int i11) {
                super(str, z10);
                this.f80844e = str;
                this.f80845f = z10;
                this.f80846g = http2Connection;
                this.f80847h = i10;
                this.f80848i = i11;
            }

            @Override // id.a
            public long runOnce() {
                this.f80846g.writePing(true, this.f80847h, this.f80848i);
                return -1L;
            }
        }

        public static final class d extends id.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f80849e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f80850f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ c f80851g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ boolean f80852h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ ld.g f80853i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, boolean z10, c cVar, boolean z11, ld.g gVar) {
                super(str, z10);
                this.f80849e = str;
                this.f80850f = z10;
                this.f80851g = cVar;
                this.f80852h = z11;
                this.f80853i = gVar;
            }

            @Override // id.a
            public long runOnce() {
                this.f80851g.applyAndAckSettings(this.f80852h, this.f80853i);
                return -1L;
            }
        }

        public c(@NotNull Http2Connection this$0, Http2Reader reader) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.f80835b = this$0;
            this.f80834a = reader;
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void ackSettings() {
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void alternateService(int i10, @NotNull String origin, @NotNull ByteString protocol, @NotNull String host, int i11, long j10) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            Intrinsics.checkNotNullParameter(host, "host");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [T, ld.g] */
        /* JADX WARN: Type inference failed for: r13v3 */
        public final void applyAndAckSettings(boolean z10, @NotNull ld.g settings) {
            ?? r13;
            long initialWindowSize;
            int i10;
            ld.c[] cVarArr;
            Intrinsics.checkNotNullParameter(settings, "settings");
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ld.d writer = this.f80835b.getWriter();
            Http2Connection http2Connection = this.f80835b;
            synchronized (writer) {
                synchronized (http2Connection) {
                    try {
                        ld.g peerSettings = http2Connection.getPeerSettings();
                        if (z10) {
                            r13 = settings;
                        } else {
                            ld.g gVar = new ld.g();
                            gVar.merge(peerSettings);
                            gVar.merge(settings);
                            r13 = gVar;
                        }
                        ref$ObjectRef.element = r13;
                        initialWindowSize = ((long) r13.getInitialWindowSize()) - ((long) peerSettings.getInitialWindowSize());
                        i10 = 0;
                        if (initialWindowSize == 0 || http2Connection.getStreams$okhttp().isEmpty()) {
                            cVarArr = null;
                        } else {
                            Object[] array = http2Connection.getStreams$okhttp().values().toArray(new ld.c[0]);
                            if (array == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                            }
                            cVarArr = (ld.c[]) array;
                        }
                        http2Connection.setPeerSettings((ld.g) ref$ObjectRef.element);
                        http2Connection.f80808l.schedule(new a(Intrinsics.stringPlus(http2Connection.getConnectionName$okhttp(), " onSettings"), true, http2Connection, ref$ObjectRef), 0L);
                        m mVar = m.f77947a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    http2Connection.getWriter().applyAndAckSettings((ld.g) ref$ObjectRef.element);
                } catch (IOException e10) {
                    http2Connection.a(e10);
                }
                m mVar2 = m.f77947a;
            }
            if (cVarArr != null) {
                int length = cVarArr.length;
                while (i10 < length) {
                    ld.c cVar = cVarArr[i10];
                    i10++;
                    synchronized (cVar) {
                        cVar.addBytesToWriteWindow(initialWindowSize);
                        m mVar3 = m.f77947a;
                    }
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void data(boolean z10, int i10, @NotNull okio.e source, int i11) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f80835b.pushedStream$okhttp(i10)) {
                this.f80835b.pushDataLater$okhttp(i10, source, i11, z10);
                return;
            }
            ld.c stream = this.f80835b.getStream(i10);
            if (stream == null) {
                this.f80835b.writeSynResetLater$okhttp(i10, ErrorCode.PROTOCOL_ERROR);
                long j10 = i11;
                this.f80835b.updateConnectionFlowControl$okhttp(j10);
                source.skip(j10);
                return;
            }
            stream.receiveData(source, i11);
            if (z10) {
                stream.receiveHeaders(Util.f80512b, true);
            }
        }

        @NotNull
        public final Http2Reader getReader$okhttp() {
            return this.f80834a;
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void goAway(int i10, @NotNull ErrorCode errorCode, @NotNull ByteString debugData) {
            int i11;
            Object[] array;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(debugData, "debugData");
            debugData.size();
            Http2Connection http2Connection = this.f80835b;
            synchronized (http2Connection) {
                i11 = 0;
                array = http2Connection.getStreams$okhttp().values().toArray(new ld.c[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                http2Connection.f80804h = true;
                m mVar = m.f77947a;
            }
            ld.c[] cVarArr = (ld.c[]) array;
            int length = cVarArr.length;
            while (i11 < length) {
                ld.c cVar = cVarArr[i11];
                i11++;
                if (cVar.getId() > i10 && cVar.isLocallyInitiated()) {
                    cVar.receiveRstStream(ErrorCode.REFUSED_STREAM);
                    this.f80835b.removeStream$okhttp(cVar.getId());
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void headers(boolean z10, int i10, int i11, @NotNull List<Header> headerBlock) {
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            if (this.f80835b.pushedStream$okhttp(i10)) {
                this.f80835b.pushHeadersLater$okhttp(i10, headerBlock, z10);
                return;
            }
            Http2Connection http2Connection = this.f80835b;
            synchronized (http2Connection) {
                ld.c stream = http2Connection.getStream(i10);
                if (stream != null) {
                    m mVar = m.f77947a;
                    stream.receiveHeaders(Util.toHeaders(headerBlock), z10);
                    return;
                }
                if (http2Connection.f80804h) {
                    return;
                }
                if (i10 <= http2Connection.getLastGoodStreamId$okhttp()) {
                    return;
                }
                if (i10 % 2 == http2Connection.getNextStreamId$okhttp() % 2) {
                    return;
                }
                ld.c cVar = new ld.c(i10, http2Connection, false, z10, Util.toHeaders(headerBlock));
                http2Connection.setLastGoodStreamId$okhttp(i10);
                http2Connection.getStreams$okhttp().put(Integer.valueOf(i10), cVar);
                http2Connection.f80805i.newQueue().schedule(new b(http2Connection.getConnectionName$okhttp() + '[' + i10 + "] onStream", true, http2Connection, cVar), 0L);
            }
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            m9044invoke();
            return m.f77947a;
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void ping(boolean z10, int i10, int i11) {
            if (!z10) {
                this.f80835b.f80806j.schedule(new C1103c(Intrinsics.stringPlus(this.f80835b.getConnectionName$okhttp(), " ping"), true, this.f80835b, i10, i11), 0L);
                return;
            }
            Http2Connection http2Connection = this.f80835b;
            synchronized (http2Connection) {
                try {
                    if (i10 == 1) {
                        http2Connection.f80811o++;
                    } else if (i10 != 2) {
                        if (i10 == 3) {
                            http2Connection.f80815s++;
                            http2Connection.notifyAll();
                        }
                        m mVar = m.f77947a;
                    } else {
                        http2Connection.f80813q++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void priority(int i10, int i11, int i12, boolean z10) {
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void pushPromise(int i10, int i11, @NotNull List<Header> requestHeaders) {
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            this.f80835b.pushRequestLater$okhttp(i11, requestHeaders);
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void rstStream(int i10, @NotNull ErrorCode errorCode) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            if (this.f80835b.pushedStream$okhttp(i10)) {
                this.f80835b.pushResetLater$okhttp(i10, errorCode);
                return;
            }
            ld.c cVarRemoveStream$okhttp = this.f80835b.removeStream$okhttp(i10);
            if (cVarRemoveStream$okhttp == null) {
                return;
            }
            cVarRemoveStream$okhttp.receiveRstStream(errorCode);
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void settings(boolean z10, @NotNull ld.g settings) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            this.f80835b.f80806j.schedule(new d(Intrinsics.stringPlus(this.f80835b.getConnectionName$okhttp(), " applyAndAckSettings"), true, this, z10, settings), 0L);
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void windowUpdate(int i10, long j10) {
            if (i10 == 0) {
                Http2Connection http2Connection = this.f80835b;
                synchronized (http2Connection) {
                    http2Connection.f80822z = http2Connection.getWriteBytesMaximum() + j10;
                    http2Connection.notifyAll();
                    m mVar = m.f77947a;
                }
                return;
            }
            ld.c stream = this.f80835b.getStream(i10);
            if (stream != null) {
                synchronized (stream) {
                    stream.addBytesToWriteWindow(j10);
                    m mVar2 = m.f77947a;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http2.ErrorCode] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, okhttp3.internal.http2.Http2Reader] */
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
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public void m9044invoke() throws Throwable {
            ErrorCode errorCode;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            IOException e10 = null;
            try {
                try {
                    this.f80834a.readConnectionPreface(this);
                    while (this.f80834a.nextFrame(false, this)) {
                    }
                    ErrorCode errorCode3 = ErrorCode.NO_ERROR;
                    try {
                        this.f80835b.close$okhttp(errorCode3, ErrorCode.CANCEL, null);
                        errorCode = errorCode3;
                    } catch (IOException e11) {
                        e10 = e11;
                        ErrorCode errorCode4 = ErrorCode.PROTOCOL_ERROR;
                        Http2Connection http2Connection = this.f80835b;
                        http2Connection.close$okhttp(errorCode4, errorCode4, e10);
                        errorCode = http2Connection;
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f80835b.close$okhttp(errorCode, errorCode2, e10);
                    Util.closeQuietly(this.f80834a);
                    throw th;
                }
            } catch (IOException e12) {
                e10 = e12;
            } catch (Throwable th2) {
                th = th2;
                errorCode = errorCode2;
                this.f80835b.close$okhttp(errorCode, errorCode2, e10);
                Util.closeQuietly(this.f80834a);
                throw th;
            }
            errorCode2 = this.f80834a;
            Util.closeQuietly((Closeable) errorCode2);
        }
    }

    public static final class d extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80854e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f80855f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Http2Connection f80856g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f80857h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Buffer f80858i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f80859j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f80860k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, boolean z10, Http2Connection http2Connection, int i10, Buffer buffer, int i11, boolean z11) {
            super(str, z10);
            this.f80854e = str;
            this.f80855f = z10;
            this.f80856g = http2Connection;
            this.f80857h = i10;
            this.f80858i = buffer;
            this.f80859j = i11;
            this.f80860k = z11;
        }

        @Override // id.a
        public long runOnce() {
            try {
                boolean zOnData = this.f80856g.f80809m.onData(this.f80857h, this.f80858i, this.f80859j, this.f80860k);
                if (zOnData) {
                    this.f80856g.getWriter().rstStream(this.f80857h, ErrorCode.CANCEL);
                }
                if (!zOnData && !this.f80860k) {
                    return -1L;
                }
                synchronized (this.f80856g) {
                    this.f80856g.D.remove(Integer.valueOf(this.f80857h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    public static final class e extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80861e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f80862f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Http2Connection f80863g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f80864h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f80865i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f80866j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z10, Http2Connection http2Connection, int i10, List list, boolean z11) {
            super(str, z10);
            this.f80861e = str;
            this.f80862f = z10;
            this.f80863g = http2Connection;
            this.f80864h = i10;
            this.f80865i = list;
            this.f80866j = z11;
        }

        @Override // id.a
        public long runOnce() {
            boolean zOnHeaders = this.f80863g.f80809m.onHeaders(this.f80864h, this.f80865i, this.f80866j);
            if (zOnHeaders) {
                try {
                    this.f80863g.getWriter().rstStream(this.f80864h, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zOnHeaders && !this.f80866j) {
                return -1L;
            }
            synchronized (this.f80863g) {
                this.f80863g.D.remove(Integer.valueOf(this.f80864h));
            }
            return -1L;
        }
    }

    public static final class f extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f80868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Http2Connection f80869g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f80870h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f80871i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z10, Http2Connection http2Connection, int i10, List list) {
            super(str, z10);
            this.f80867e = str;
            this.f80868f = z10;
            this.f80869g = http2Connection;
            this.f80870h = i10;
            this.f80871i = list;
        }

        @Override // id.a
        public long runOnce() {
            if (!this.f80869g.f80809m.onRequest(this.f80870h, this.f80871i)) {
                return -1L;
            }
            try {
                this.f80869g.getWriter().rstStream(this.f80870h, ErrorCode.CANCEL);
                synchronized (this.f80869g) {
                    this.f80869g.D.remove(Integer.valueOf(this.f80870h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    public static final class g extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80872e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f80873f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Http2Connection f80874g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f80875h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ ErrorCode f80876i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z10, Http2Connection http2Connection, int i10, ErrorCode errorCode) {
            super(str, z10);
            this.f80872e = str;
            this.f80873f = z10;
            this.f80874g = http2Connection;
            this.f80875h = i10;
            this.f80876i = errorCode;
        }

        @Override // id.a
        public long runOnce() {
            this.f80874g.f80809m.onReset(this.f80875h, this.f80876i);
            synchronized (this.f80874g) {
                this.f80874g.D.remove(Integer.valueOf(this.f80875h));
                m mVar = m.f77947a;
            }
            return -1L;
        }
    }

    public static final class h extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f80878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Http2Connection f80879g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, Http2Connection http2Connection) {
            super(str, z10);
            this.f80877e = str;
            this.f80878f = z10;
            this.f80879g = http2Connection;
        }

        @Override // id.a
        public long runOnce() {
            this.f80879g.writePing(false, 2, 0);
            return -1L;
        }
    }

    public static final class i extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80880e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Http2Connection f80881f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f80882g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, Http2Connection http2Connection, long j10) {
            super(str, false, 2, null);
            this.f80880e = str;
            this.f80881f = http2Connection;
            this.f80882g = j10;
        }

        @Override // id.a
        public long runOnce() {
            boolean z10;
            synchronized (this.f80881f) {
                if (this.f80881f.f80811o < this.f80881f.f80810n) {
                    z10 = true;
                } else {
                    this.f80881f.f80810n++;
                    z10 = false;
                }
            }
            if (z10) {
                this.f80881f.a(null);
                return -1L;
            }
            this.f80881f.writePing(false, 1, 0);
            return this.f80882g;
        }
    }

    public static final class j extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80883e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f80884f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Http2Connection f80885g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f80886h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ ErrorCode f80887i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, boolean z10, Http2Connection http2Connection, int i10, ErrorCode errorCode) {
            super(str, z10);
            this.f80883e = str;
            this.f80884f = z10;
            this.f80885g = http2Connection;
            this.f80886h = i10;
            this.f80887i = errorCode;
        }

        @Override // id.a
        public long runOnce() {
            try {
                this.f80885g.writeSynReset$okhttp(this.f80886h, this.f80887i);
                return -1L;
            } catch (IOException e10) {
                this.f80885g.a(e10);
                return -1L;
            }
        }
    }

    public static final class k extends id.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80888e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f80889f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Http2Connection f80890g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f80891h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f80892i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z10, Http2Connection http2Connection, int i10, long j10) {
            super(str, z10);
            this.f80888e = str;
            this.f80889f = z10;
            this.f80890g = http2Connection;
            this.f80891h = i10;
            this.f80892i = j10;
        }

        @Override // id.a
        public long runOnce() {
            try {
                this.f80890g.getWriter().windowUpdate(this.f80891h, this.f80892i);
                return -1L;
            } catch (IOException e10) {
                this.f80890g.a(e10);
                return -1L;
            }
        }
    }

    static {
        ld.g gVar = new ld.g();
        gVar.set(7, 65535);
        gVar.set(5, 16384);
        F = gVar;
    }

    public Http2Connection(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean client$okhttp = builder.getClient$okhttp();
        this.f80798a = client$okhttp;
        this.f80799b = builder.getListener$okhttp();
        this.f80800c = new LinkedHashMap();
        String connectionName$okhttp = builder.getConnectionName$okhttp();
        this.f80801e = connectionName$okhttp;
        this.f80803g = builder.getClient$okhttp() ? 3 : 2;
        TaskRunner taskRunner$okhttp = builder.getTaskRunner$okhttp();
        this.f80805i = taskRunner$okhttp;
        TaskQueue taskQueueNewQueue = taskRunner$okhttp.newQueue();
        this.f80806j = taskQueueNewQueue;
        this.f80807k = taskRunner$okhttp.newQueue();
        this.f80808l = taskRunner$okhttp.newQueue();
        this.f80809m = builder.getPushObserver$okhttp();
        ld.g gVar = new ld.g();
        if (builder.getClient$okhttp()) {
            gVar.set(7, 16777216);
        }
        this.f80817u = gVar;
        this.f80818v = F;
        this.f80822z = r2.getInitialWindowSize();
        this.A = builder.getSocket$okhttp();
        this.B = new ld.d(builder.getSink$okhttp(), client$okhttp);
        this.C = new c(this, new Http2Reader(builder.getSource$okhttp(), client$okhttp));
        this.D = new LinkedHashSet();
        if (builder.getPingIntervalMillis$okhttp() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.getPingIntervalMillis$okhttp());
            taskQueueNewQueue.schedule(new i(Intrinsics.stringPlus(connectionName$okhttp, " ping"), this, nanos), nanos);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        close$okhttp(errorCode, errorCode, iOException);
    }

    private final ld.c b(int i10, List list, boolean z10) throws IOException {
        int nextStreamId$okhttp;
        ld.c cVar;
        boolean z11 = true;
        boolean z12 = !z10;
        synchronized (this.B) {
            try {
                synchronized (this) {
                    try {
                        if (getNextStreamId$okhttp() > 1073741823) {
                            shutdown(ErrorCode.REFUSED_STREAM);
                        }
                        if (this.f80804h) {
                            throw new ConnectionShutdownException();
                        }
                        nextStreamId$okhttp = getNextStreamId$okhttp();
                        setNextStreamId$okhttp(getNextStreamId$okhttp() + 2);
                        cVar = new ld.c(nextStreamId$okhttp, this, z12, false, null);
                        if (z10 && getWriteBytesTotal() < getWriteBytesMaximum() && cVar.getWriteBytesTotal() < cVar.getWriteBytesMaximum()) {
                            z11 = false;
                        }
                        if (cVar.isOpen()) {
                            getStreams$okhttp().put(Integer.valueOf(nextStreamId$okhttp), cVar);
                        }
                        m mVar = m.f77947a;
                    } finally {
                    }
                }
                if (i10 == 0) {
                    getWriter().headers(z12, nextStreamId$okhttp, list);
                } else {
                    if (getClient$okhttp()) {
                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                    }
                    getWriter().pushPromise(i10, nextStreamId$okhttp, list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z11) {
            this.B.flush();
        }
        return cVar;
    }

    public static /* synthetic */ void start$default(Http2Connection http2Connection, boolean z10, TaskRunner taskRunner, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            taskRunner = TaskRunner.f80626i;
        }
        http2Connection.start(z10, taskRunner);
    }

    public final synchronized void awaitPong() throws InterruptedException {
        while (this.f80815s < this.f80814r) {
            wait();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void close$okhttp(@NotNull ErrorCode connectionCode, @NotNull ErrorCode streamCode, @Nullable IOException iOException) {
        int i10;
        Object[] array;
        Intrinsics.checkNotNullParameter(connectionCode, "connectionCode");
        Intrinsics.checkNotNullParameter(streamCode, "streamCode");
        if (Util.f80518h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        try {
            shutdown(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (getStreams$okhttp().isEmpty()) {
                    array = null;
                } else {
                    array = getStreams$okhttp().values().toArray(new ld.c[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                    getStreams$okhttp().clear();
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        ld.c[] cVarArr = (ld.c[]) array;
        if (cVarArr != null) {
            for (ld.c cVar : cVarArr) {
                try {
                    cVar.close(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            getWriter().close();
        } catch (IOException unused3) {
        }
        try {
            getSocket$okhttp().close();
        } catch (IOException unused4) {
        }
        this.f80806j.shutdown();
        this.f80807k.shutdown();
        this.f80808l.shutdown();
    }

    public final void flush() throws IOException {
        this.B.flush();
    }

    public final boolean getClient$okhttp() {
        return this.f80798a;
    }

    @NotNull
    public final String getConnectionName$okhttp() {
        return this.f80801e;
    }

    public final int getLastGoodStreamId$okhttp() {
        return this.f80802f;
    }

    @NotNull
    public final b getListener$okhttp() {
        return this.f80799b;
    }

    public final int getNextStreamId$okhttp() {
        return this.f80803g;
    }

    @NotNull
    public final ld.g getOkHttpSettings() {
        return this.f80817u;
    }

    @NotNull
    public final ld.g getPeerSettings() {
        return this.f80818v;
    }

    public final long getReadBytesAcknowledged() {
        return this.f80820x;
    }

    public final long getReadBytesTotal() {
        return this.f80819w;
    }

    @NotNull
    public final c getReaderRunnable() {
        return this.C;
    }

    @NotNull
    public final Socket getSocket$okhttp() {
        return this.A;
    }

    @Nullable
    public final synchronized ld.c getStream(int i10) {
        return (ld.c) this.f80800c.get(Integer.valueOf(i10));
    }

    @NotNull
    public final Map<Integer, ld.c> getStreams$okhttp() {
        return this.f80800c;
    }

    public final long getWriteBytesMaximum() {
        return this.f80822z;
    }

    public final long getWriteBytesTotal() {
        return this.f80821y;
    }

    @NotNull
    public final ld.d getWriter() {
        return this.B;
    }

    public final synchronized boolean isHealthy(long j10) {
        if (this.f80804h) {
            return false;
        }
        if (this.f80813q < this.f80812p) {
            if (j10 >= this.f80816t) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final ld.c newStream(@NotNull List<Header> requestHeaders, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        return b(0, requestHeaders, z10);
    }

    public final synchronized int openStreamCount() {
        return this.f80800c.size();
    }

    public final void pushDataLater$okhttp(int i10, @NotNull okio.e source, int i11, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Buffer buffer = new Buffer();
        long j10 = i11;
        source.require(j10);
        source.read(buffer, j10);
        this.f80807k.schedule(new d(this.f80801e + '[' + i10 + "] onData", true, this, i10, buffer, i11, z10), 0L);
    }

    public final void pushHeadersLater$okhttp(int i10, @NotNull List<Header> requestHeaders, boolean z10) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        this.f80807k.schedule(new e(this.f80801e + '[' + i10 + "] onHeaders", true, this, i10, requestHeaders, z10), 0L);
    }

    public final void pushRequestLater$okhttp(int i10, @NotNull List<Header> requestHeaders) {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        synchronized (this) {
            if (this.D.contains(Integer.valueOf(i10))) {
                writeSynResetLater$okhttp(i10, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.D.add(Integer.valueOf(i10));
            this.f80807k.schedule(new f(this.f80801e + '[' + i10 + "] onRequest", true, this, i10, requestHeaders), 0L);
        }
    }

    public final void pushResetLater$okhttp(int i10, @NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.f80807k.schedule(new g(this.f80801e + '[' + i10 + "] onReset", true, this, i10, errorCode), 0L);
    }

    @NotNull
    public final ld.c pushStream(int i10, @NotNull List<Header> requestHeaders, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        if (this.f80798a) {
            throw new IllegalStateException("Client cannot push requests.");
        }
        return b(i10, requestHeaders, z10);
    }

    public final boolean pushedStream$okhttp(int i10) {
        return i10 != 0 && (i10 & 1) == 0;
    }

    @Nullable
    public final synchronized ld.c removeStream$okhttp(int i10) {
        ld.c cVar;
        cVar = (ld.c) this.f80800c.remove(Integer.valueOf(i10));
        notifyAll();
        return cVar;
    }

    public final void sendDegradedPingLater$okhttp() {
        synchronized (this) {
            long j10 = this.f80813q;
            long j11 = this.f80812p;
            if (j10 < j11) {
                return;
            }
            this.f80812p = j11 + 1;
            this.f80816t = System.nanoTime() + ((long) com.applovin.shadow.okhttp3.internal.http2.Http2Connection.DEGRADED_PONG_TIMEOUT_NS);
            m mVar = m.f77947a;
            this.f80806j.schedule(new h(Intrinsics.stringPlus(this.f80801e, " ping"), true, this), 0L);
        }
    }

    public final void setLastGoodStreamId$okhttp(int i10) {
        this.f80802f = i10;
    }

    public final void setNextStreamId$okhttp(int i10) {
        this.f80803g = i10;
    }

    public final void setPeerSettings(@NotNull ld.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<set-?>");
        this.f80818v = gVar;
    }

    public final void setSettings(@NotNull ld.g settings) throws IOException {
        Intrinsics.checkNotNullParameter(settings, "settings");
        synchronized (this.B) {
            synchronized (this) {
                if (this.f80804h) {
                    throw new ConnectionShutdownException();
                }
                getOkHttpSettings().merge(settings);
                m mVar = m.f77947a;
            }
            getWriter().settings(settings);
        }
    }

    public final void shutdown(@NotNull ErrorCode statusCode) throws IOException {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        synchronized (this.B) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            synchronized (this) {
                if (this.f80804h) {
                    return;
                }
                this.f80804h = true;
                ref$IntRef.element = getLastGoodStreamId$okhttp();
                m mVar = m.f77947a;
                getWriter().goAway(ref$IntRef.element, statusCode, Util.f80511a);
            }
        }
    }

    public final void start() throws IOException {
        start$default(this, false, null, 3, null);
    }

    public final synchronized void updateConnectionFlowControl$okhttp(long j10) {
        long j11 = this.f80819w + j10;
        this.f80819w = j11;
        long j12 = j11 - this.f80820x;
        if (j12 >= this.f80817u.getInitialWindowSize() / 2) {
            writeWindowUpdateLater$okhttp(0, j12);
            this.f80820x += j12;
        }
    }

    public final void writeData(int i10, boolean z10, @Nullable Buffer buffer, long j10) throws IOException {
        int iMin;
        long j11;
        if (j10 == 0) {
            this.B.data(z10, i10, buffer, 0);
            return;
        }
        while (j10 > 0) {
            synchronized (this) {
                while (getWriteBytesTotal() >= getWriteBytesMaximum()) {
                    try {
                        try {
                            if (!getStreams$okhttp().containsKey(Integer.valueOf(i10))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j10, getWriteBytesMaximum() - getWriteBytesTotal()), getWriter().maxDataLength());
                j11 = iMin;
                this.f80821y = getWriteBytesTotal() + j11;
                m mVar = m.f77947a;
            }
            j10 -= j11;
            this.B.data(z10 && j10 == 0, i10, buffer, iMin);
        }
    }

    public final void writeHeaders$okhttp(int i10, boolean z10, @NotNull List<Header> alternating) throws IOException {
        Intrinsics.checkNotNullParameter(alternating, "alternating");
        this.B.headers(z10, i10, alternating);
    }

    public final void writePing(boolean z10, int i10, int i11) {
        try {
            this.B.ping(z10, i10, i11);
        } catch (IOException e10) {
            a(e10);
        }
    }

    public final void writePingAndAwaitPong() throws InterruptedException {
        writePing();
        awaitPong();
    }

    public final void writeSynReset$okhttp(int i10, @NotNull ErrorCode statusCode) throws IOException {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        this.B.rstStream(i10, statusCode);
    }

    public final void writeSynResetLater$okhttp(int i10, @NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.f80806j.schedule(new j(this.f80801e + '[' + i10 + "] writeSynReset", true, this, i10, errorCode), 0L);
    }

    public final void writeWindowUpdateLater$okhttp(int i10, long j10) {
        this.f80806j.schedule(new k(this.f80801e + '[' + i10 + "] windowUpdate", true, this, i10, j10), 0L);
    }

    public final void start(boolean z10) throws IOException {
        start$default(this, z10, null, 2, null);
    }

    public final void start(boolean z10, @NotNull TaskRunner taskRunner) throws IOException {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        if (z10) {
            this.B.connectionPreface();
            this.B.settings(this.f80817u);
            if (this.f80817u.getInitialWindowSize() != 65535) {
                this.B.windowUpdate(0, r5 - 65535);
            }
        }
        taskRunner.newQueue().schedule(new TaskQueue.b(this.f80801e, true, this.C), 0L);
    }

    public final void writePing() throws InterruptedException {
        synchronized (this) {
            this.f80814r++;
        }
        writePing(false, 3, 1330343787);
    }
}
