package ld;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Header;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.StreamResetException;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.a0;
import okio.x;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f79811o = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f79812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Http2Connection f79813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f79814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f79815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f79816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f79817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f79818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f79819h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C1081c f79820i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f79821j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f79822k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f79823l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ErrorCode f79824m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IOException f79825n;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: ld.c$c, reason: collision with other inner class name */
    public final class C1081c implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f79831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f79832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Buffer f79833c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Buffer f79834e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Headers f79835f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f79836g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ c f79837h;

        public C1081c(c this$0, long j10, boolean z10) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f79837h = this$0;
            this.f79831a = j10;
            this.f79832b = z10;
            this.f79833c = new Buffer();
            this.f79834e = new Buffer();
        }

        private final void f(long j10) {
            c cVar = this.f79837h;
            if (!Util.f80518h || !Thread.holdsLock(cVar)) {
                this.f79837h.getConnection().updateConnectionFlowControl$okhttp(j10);
                return;
            }
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + cVar);
        }

        @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long size;
            c cVar = this.f79837h;
            synchronized (cVar) {
                setClosed$okhttp(true);
                size = getReadBuffer().size();
                getReadBuffer().clear();
                cVar.notifyAll();
                m mVar = m.f77947a;
            }
            if (size > 0) {
                f(size);
            }
            this.f79837h.cancelStreamIfNecessary$okhttp();
        }

        public final boolean getClosed$okhttp() {
            return this.f79836g;
        }

        public final boolean getFinished$okhttp() {
            return this.f79832b;
        }

        @NotNull
        public final Buffer getReadBuffer() {
            return this.f79834e;
        }

        @NotNull
        public final Buffer getReceiveBuffer() {
            return this.f79833c;
        }

        @Nullable
        public final Headers getTrailers() {
            return this.f79835f;
        }

        @Override // okio.z
        public long read(@NotNull Buffer sink, long j10) throws IOException {
            IOException errorException$okhttp;
            boolean z10;
            long j11;
            Intrinsics.checkNotNullParameter(sink, "sink");
            long j12 = 0;
            if (j10 < 0) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", Long.valueOf(j10)).toString());
            }
            while (true) {
                c cVar = this.f79837h;
                synchronized (cVar) {
                    cVar.getReadTimeout$okhttp().enter();
                    try {
                        if (cVar.getErrorCode$okhttp() != null) {
                            errorException$okhttp = cVar.getErrorException$okhttp();
                            if (errorException$okhttp == null) {
                                ErrorCode errorCode$okhttp = cVar.getErrorCode$okhttp();
                                Intrinsics.checkNotNull(errorCode$okhttp);
                                errorException$okhttp = new StreamResetException(errorCode$okhttp);
                            }
                        } else {
                            errorException$okhttp = null;
                        }
                        if (getClosed$okhttp()) {
                            throw new IOException("stream closed");
                        }
                        z10 = false;
                        if (getReadBuffer().size() > j12) {
                            j11 = getReadBuffer().read(sink, Math.min(j10, getReadBuffer().size()));
                            cVar.setReadBytesTotal$okhttp(cVar.getReadBytesTotal() + j11);
                            long readBytesTotal = cVar.getReadBytesTotal() - cVar.getReadBytesAcknowledged();
                            if (errorException$okhttp == null && readBytesTotal >= cVar.getConnection().getOkHttpSettings().getInitialWindowSize() / 2) {
                                cVar.getConnection().writeWindowUpdateLater$okhttp(cVar.getId(), readBytesTotal);
                                cVar.setReadBytesAcknowledged$okhttp(cVar.getReadBytesTotal());
                            }
                        } else {
                            if (!getFinished$okhttp() && errorException$okhttp == null) {
                                cVar.waitForIo$okhttp();
                                z10 = true;
                            }
                            j11 = -1;
                        }
                        cVar.getReadTimeout$okhttp().exitAndThrowIfTimedOut();
                        m mVar = m.f77947a;
                    } finally {
                    }
                }
                if (!z10) {
                    if (j11 != -1) {
                        f(j11);
                        return j11;
                    }
                    if (errorException$okhttp == null) {
                        return -1L;
                    }
                    throw errorException$okhttp;
                }
                j12 = 0;
            }
        }

        public final void receive$okhttp(@NotNull okio.e source, long j10) throws IOException {
            boolean finished$okhttp;
            boolean z10;
            long size;
            Intrinsics.checkNotNullParameter(source, "source");
            c cVar = this.f79837h;
            if (Util.f80518h && Thread.holdsLock(cVar)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + cVar);
            }
            while (j10 > 0) {
                synchronized (this.f79837h) {
                    finished$okhttp = getFinished$okhttp();
                    z10 = getReadBuffer().size() + j10 > this.f79831a;
                    m mVar = m.f77947a;
                }
                if (z10) {
                    source.skip(j10);
                    this.f79837h.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (finished$okhttp) {
                    source.skip(j10);
                    return;
                }
                long j11 = source.read(this.f79833c, j10);
                if (j11 == -1) {
                    throw new EOFException();
                }
                j10 -= j11;
                c cVar2 = this.f79837h;
                synchronized (cVar2) {
                    try {
                        if (getClosed$okhttp()) {
                            size = getReceiveBuffer().size();
                            getReceiveBuffer().clear();
                        } else {
                            boolean z11 = getReadBuffer().size() == 0;
                            getReadBuffer().writeAll(getReceiveBuffer());
                            if (z11) {
                                cVar2.notifyAll();
                            }
                            size = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (size > 0) {
                    f(size);
                }
            }
        }

        public final void setClosed$okhttp(boolean z10) {
            this.f79836g = z10;
        }

        public final void setFinished$okhttp(boolean z10) {
            this.f79832b = z10;
        }

        public final void setTrailers(@Nullable Headers headers) {
            this.f79835f = headers;
        }

        @Override // okio.z
        @NotNull
        public a0 timeout() {
            return this.f79837h.getReadTimeout$okhttp();
        }
    }

    public final class d extends AsyncTimeout {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ c f79838p;

        public d(c this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f79838p = this$0;
        }

        @Override // okio.AsyncTimeout
        protected IOException a(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.AsyncTimeout
        protected void c() {
            this.f79838p.closeLater(ErrorCode.CANCEL);
            this.f79838p.getConnection().sendDegradedPingLater$okhttp();
        }

        public final void exitAndThrowIfTimedOut() throws IOException {
            if (exit()) {
                throw a(null);
            }
        }
    }

    public c(int i10, @NotNull Http2Connection connection, boolean z10, boolean z11, @Nullable Headers headers) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.f79812a = i10;
        this.f79813b = connection;
        this.f79817f = connection.getPeerSettings().getInitialWindowSize();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f79818g = arrayDeque;
        this.f79820i = new C1081c(this, connection.getOkHttpSettings().getInitialWindowSize(), z11);
        this.f79821j = new b(this, z10);
        this.f79822k = new d(this);
        this.f79823l = new d(this);
        if (headers == null) {
            if (!isLocallyInitiated()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (isLocallyInitiated()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(headers);
        }
    }

    private final boolean a(ErrorCode errorCode, IOException iOException) {
        if (Util.f80518h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (getErrorCode$okhttp() != null) {
                return false;
            }
            if (getSource$okhttp().getFinished$okhttp() && getSink$okhttp().getFinished()) {
                return false;
            }
            setErrorCode$okhttp(errorCode);
            setErrorException$okhttp(iOException);
            notifyAll();
            m mVar = m.f77947a;
            this.f79813b.removeStream$okhttp(this.f79812a);
            return true;
        }
    }

    public final void addBytesToWriteWindow(long j10) {
        this.f79817f += j10;
        if (j10 > 0) {
            notifyAll();
        }
    }

    public final void cancelStreamIfNecessary$okhttp() throws IOException {
        boolean z10;
        boolean zIsOpen;
        if (Util.f80518h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z10 = !getSource$okhttp().getFinished$okhttp() && getSource$okhttp().getClosed$okhttp() && (getSink$okhttp().getFinished() || getSink$okhttp().getClosed());
                zIsOpen = isOpen();
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            close(ErrorCode.CANCEL, null);
        } else {
            if (zIsOpen) {
                return;
            }
            this.f79813b.removeStream$okhttp(this.f79812a);
        }
    }

    public final void checkOutNotClosed$okhttp() throws IOException {
        if (this.f79821j.getClosed()) {
            throw new IOException("stream closed");
        }
        if (this.f79821j.getFinished()) {
            throw new IOException("stream finished");
        }
        if (this.f79824m != null) {
            IOException iOException = this.f79825n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f79824m;
            Intrinsics.checkNotNull(errorCode);
            throw new StreamResetException(errorCode);
        }
    }

    public final void close(@NotNull ErrorCode rstStatusCode, @Nullable IOException iOException) throws IOException {
        Intrinsics.checkNotNullParameter(rstStatusCode, "rstStatusCode");
        if (a(rstStatusCode, iOException)) {
            this.f79813b.writeSynReset$okhttp(this.f79812a, rstStatusCode);
        }
    }

    public final void closeLater(@NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (a(errorCode, null)) {
            this.f79813b.writeSynResetLater$okhttp(this.f79812a, errorCode);
        }
    }

    public final void enqueueTrailers(@NotNull Headers trailers) {
        Intrinsics.checkNotNullParameter(trailers, "trailers");
        synchronized (this) {
            if (getSink$okhttp().getFinished()) {
                throw new IllegalStateException("already finished");
            }
            if (trailers.size() == 0) {
                throw new IllegalArgumentException("trailers.size() == 0");
            }
            getSink$okhttp().setTrailers(trailers);
            m mVar = m.f77947a;
        }
    }

    @NotNull
    public final Http2Connection getConnection() {
        return this.f79813b;
    }

    @Nullable
    public final synchronized ErrorCode getErrorCode$okhttp() {
        return this.f79824m;
    }

    @Nullable
    public final IOException getErrorException$okhttp() {
        return this.f79825n;
    }

    public final int getId() {
        return this.f79812a;
    }

    public final long getReadBytesAcknowledged() {
        return this.f79815d;
    }

    public final long getReadBytesTotal() {
        return this.f79814c;
    }

    @NotNull
    public final d getReadTimeout$okhttp() {
        return this.f79822k;
    }

    @NotNull
    public final x getSink() {
        synchronized (this) {
            try {
                if (!this.f79819h && !isLocallyInitiated()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f79821j;
    }

    @NotNull
    public final b getSink$okhttp() {
        return this.f79821j;
    }

    @NotNull
    public final z getSource() {
        return this.f79820i;
    }

    @NotNull
    public final C1081c getSource$okhttp() {
        return this.f79820i;
    }

    public final long getWriteBytesMaximum() {
        return this.f79817f;
    }

    public final long getWriteBytesTotal() {
        return this.f79816e;
    }

    @NotNull
    public final d getWriteTimeout$okhttp() {
        return this.f79823l;
    }

    public final boolean isLocallyInitiated() {
        return this.f79813b.getClient$okhttp() == ((this.f79812a & 1) == 1);
    }

    public final synchronized boolean isOpen() {
        try {
            if (this.f79824m != null) {
                return false;
            }
            if (this.f79820i.getFinished$okhttp() || this.f79820i.getClosed$okhttp()) {
                if (this.f79821j.getFinished() || this.f79821j.getClosed()) {
                    if (this.f79819h) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final a0 readTimeout() {
        return this.f79822k;
    }

    public final void receiveData(@NotNull okio.e source, int i10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!Util.f80518h || !Thread.holdsLock(this)) {
            this.f79820i.receive$okhttp(source, i10);
            return;
        }
        throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
    }

    public final void receiveHeaders(@NotNull Headers headers, boolean z10) {
        boolean zIsOpen;
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (Util.f80518h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.f79819h && z10) {
                    getSource$okhttp().setTrailers(headers);
                } else {
                    this.f79819h = true;
                    this.f79818g.add(headers);
                }
                if (z10) {
                    getSource$okhttp().setFinished$okhttp(true);
                }
                zIsOpen = isOpen();
                notifyAll();
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zIsOpen) {
            return;
        }
        this.f79813b.removeStream$okhttp(this.f79812a);
    }

    public final synchronized void receiveRstStream(@NotNull ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (this.f79824m == null) {
            this.f79824m = errorCode;
            notifyAll();
        }
    }

    public final void setErrorCode$okhttp(@Nullable ErrorCode errorCode) {
        this.f79824m = errorCode;
    }

    public final void setErrorException$okhttp(@Nullable IOException iOException) {
        this.f79825n = iOException;
    }

    public final void setReadBytesAcknowledged$okhttp(long j10) {
        this.f79815d = j10;
    }

    public final void setReadBytesTotal$okhttp(long j10) {
        this.f79814c = j10;
    }

    public final void setWriteBytesMaximum$okhttp(long j10) {
        this.f79817f = j10;
    }

    public final void setWriteBytesTotal$okhttp(long j10) {
        this.f79816e = j10;
    }

    @NotNull
    public final synchronized Headers takeHeaders() throws IOException {
        Object objRemoveFirst;
        this.f79822k.enter();
        while (this.f79818g.isEmpty() && this.f79824m == null) {
            try {
                waitForIo$okhttp();
            } catch (Throwable th) {
                this.f79822k.exitAndThrowIfTimedOut();
                throw th;
            }
        }
        this.f79822k.exitAndThrowIfTimedOut();
        if (this.f79818g.isEmpty()) {
            IOException iOException = this.f79825n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f79824m;
            Intrinsics.checkNotNull(errorCode);
            throw new StreamResetException(errorCode);
        }
        objRemoveFirst = this.f79818g.removeFirst();
        Intrinsics.checkNotNullExpressionValue(objRemoveFirst, "headersQueue.removeFirst()");
        return (Headers) objRemoveFirst;
    }

    @NotNull
    public final synchronized Headers trailers() throws IOException {
        Headers trailers;
        if (!this.f79820i.getFinished$okhttp() || !this.f79820i.getReceiveBuffer().exhausted() || !this.f79820i.getReadBuffer().exhausted()) {
            if (this.f79824m == null) {
                throw new IllegalStateException("too early; can't read the trailers yet");
            }
            IOException iOException = this.f79825n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f79824m;
            Intrinsics.checkNotNull(errorCode);
            throw new StreamResetException(errorCode);
        }
        trailers = this.f79820i.getTrailers();
        if (trailers == null) {
            trailers = Util.f80512b;
        }
        return trailers;
    }

    public final void waitForIo$okhttp() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final void writeHeaders(@NotNull List<Header> responseHeaders, boolean z10, boolean z11) throws IOException {
        boolean z12;
        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
        if (Util.f80518h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                this.f79819h = true;
                if (z10) {
                    getSink$okhttp().setFinished(true);
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z11) {
            synchronized (this.f79813b) {
                z12 = getConnection().getWriteBytesTotal() >= getConnection().getWriteBytesMaximum();
            }
            z11 = z12;
        }
        this.f79813b.writeHeaders$okhttp(this.f79812a, z10, responseHeaders);
        if (z11) {
            this.f79813b.flush();
        }
    }

    @NotNull
    public final a0 writeTimeout() {
        return this.f79823l;
    }

    public final class b implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f79826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Buffer f79827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Headers f79828c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f79829e;

        public b(c this$0, boolean z10) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            c.this = this$0;
            this.f79826a = z10;
            this.f79827b = new Buffer();
        }

        private final void a(boolean z10) throws IOException {
            long jMin;
            boolean z11;
            c cVar = c.this;
            synchronized (cVar) {
                try {
                    cVar.getWriteTimeout$okhttp().enter();
                    while (cVar.getWriteBytesTotal() >= cVar.getWriteBytesMaximum() && !getFinished() && !getClosed() && cVar.getErrorCode$okhttp() == null) {
                        try {
                            cVar.waitForIo$okhttp();
                        } finally {
                            cVar.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
                        }
                    }
                    cVar.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
                    cVar.checkOutNotClosed$okhttp();
                    jMin = Math.min(cVar.getWriteBytesMaximum() - cVar.getWriteBytesTotal(), this.f79827b.size());
                    cVar.setWriteBytesTotal$okhttp(cVar.getWriteBytesTotal() + jMin);
                    z11 = z10 && jMin == this.f79827b.size();
                    m mVar = m.f77947a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c.this.getWriteTimeout$okhttp().enter();
            try {
                c.this.getConnection().writeData(c.this.getId(), z11, this.f79827b, jMin);
            } finally {
                cVar = c.this;
            }
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            c cVar = c.this;
            if (Util.f80518h && Thread.holdsLock(cVar)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + cVar);
            }
            c cVar2 = c.this;
            synchronized (cVar2) {
                if (getClosed()) {
                    return;
                }
                boolean z10 = cVar2.getErrorCode$okhttp() == null;
                m mVar = m.f77947a;
                if (!c.this.getSink$okhttp().f79826a) {
                    boolean z11 = this.f79827b.size() > 0;
                    if (this.f79828c != null) {
                        while (this.f79827b.size() > 0) {
                            a(false);
                        }
                        Http2Connection connection = c.this.getConnection();
                        int id2 = c.this.getId();
                        Headers headers = this.f79828c;
                        Intrinsics.checkNotNull(headers);
                        connection.writeHeaders$okhttp(id2, z10, Util.toHeaderList(headers));
                    } else if (z11) {
                        while (this.f79827b.size() > 0) {
                            a(true);
                        }
                    } else if (z10) {
                        c.this.getConnection().writeData(c.this.getId(), true, null, 0L);
                    }
                }
                synchronized (c.this) {
                    setClosed(true);
                    m mVar2 = m.f77947a;
                }
                c.this.getConnection().flush();
                c.this.cancelStreamIfNecessary$okhttp();
            }
        }

        @Override // okio.x, java.io.Flushable
        public void flush() throws IOException {
            c cVar = c.this;
            if (Util.f80518h && Thread.holdsLock(cVar)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + cVar);
            }
            c cVar2 = c.this;
            synchronized (cVar2) {
                cVar2.checkOutNotClosed$okhttp();
                m mVar = m.f77947a;
            }
            while (this.f79827b.size() > 0) {
                a(false);
                c.this.getConnection().flush();
            }
        }

        public final boolean getClosed() {
            return this.f79829e;
        }

        public final boolean getFinished() {
            return this.f79826a;
        }

        @Nullable
        public final Headers getTrailers() {
            return this.f79828c;
        }

        public final void setClosed(boolean z10) {
            this.f79829e = z10;
        }

        public final void setFinished(boolean z10) {
            this.f79826a = z10;
        }

        public final void setTrailers(@Nullable Headers headers) {
            this.f79828c = headers;
        }

        @Override // okio.x
        @NotNull
        public a0 timeout() {
            return c.this.getWriteTimeout$okhttp();
        }

        @Override // okio.x
        public void write(@NotNull Buffer source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            c cVar = c.this;
            if (!Util.f80518h || !Thread.holdsLock(cVar)) {
                this.f79827b.write(source, j10);
                while (this.f79827b.size() >= 16384) {
                    a(false);
                }
            } else {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + cVar);
            }
        }

        public /* synthetic */ b(boolean z10, int i10, l lVar) {
            this(c.this, (i10 & 1) != 0 ? false : z10);
        }
    }
}
