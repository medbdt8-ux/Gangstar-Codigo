package okhttp3;

import android.support.v4.media.session.PlaybackStateCompat;
import com.tapjoy.TJAdUnitConstants;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.Okio;
import okio.Options;
import okio.a0;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MultipartReader implements Closeable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f80348j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Options f80349k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okio.e f80350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f80351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteString f80352c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ByteString f80353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f80355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f80356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f80357i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final Options getAfterBoundaryOptions() {
            return MultipartReader.f80349k;
        }

        private a() {
        }
    }

    public static final class b implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Headers f80358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final okio.e f80359b;

        public b(@NotNull Headers headers, @NotNull okio.e body) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(body, "body");
            this.f80358a = headers;
            this.f80359b = body;
        }

        @NotNull
        public final okio.e body() {
            return this.f80359b;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f80359b.close();
        }

        @NotNull
        public final Headers headers() {
            return this.f80358a;
        }
    }

    private final class c implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0 f80360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MultipartReader f80361b;

        public c(MultipartReader this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f80361b = this$0;
            this.f80360a = new a0();
        }

        @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (Intrinsics.areEqual(this.f80361b.f80357i, this)) {
                this.f80361b.f80357i = null;
            }
        }

        @Override // okio.z
        public long read(@NotNull Buffer sink, long j10) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", Long.valueOf(j10)).toString());
            }
            if (!Intrinsics.areEqual(this.f80361b.f80357i, this)) {
                throw new IllegalStateException("closed");
            }
            a0 a0VarTimeout = this.f80361b.f80350a.timeout();
            a0 a0Var = this.f80360a;
            MultipartReader multipartReader = this.f80361b;
            long jTimeoutNanos = a0VarTimeout.timeoutNanos();
            long jMinTimeout = a0.f81144e.minTimeout(a0Var.timeoutNanos(), a0VarTimeout.timeoutNanos());
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            a0VarTimeout.timeout(jMinTimeout, timeUnit);
            if (!a0VarTimeout.hasDeadline()) {
                if (a0Var.hasDeadline()) {
                    a0VarTimeout.deadlineNanoTime(a0Var.deadlineNanoTime());
                }
                try {
                    long jF = multipartReader.f(j10);
                    long j11 = jF == 0 ? -1L : multipartReader.f80350a.read(sink, jF);
                    a0VarTimeout.timeout(jTimeoutNanos, timeUnit);
                    if (a0Var.hasDeadline()) {
                        a0VarTimeout.clearDeadline();
                    }
                    return j11;
                } catch (Throwable th) {
                    a0VarTimeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                    if (a0Var.hasDeadline()) {
                        a0VarTimeout.clearDeadline();
                    }
                    throw th;
                }
            }
            long jDeadlineNanoTime = a0VarTimeout.deadlineNanoTime();
            if (a0Var.hasDeadline()) {
                a0VarTimeout.deadlineNanoTime(Math.min(a0VarTimeout.deadlineNanoTime(), a0Var.deadlineNanoTime()));
            }
            try {
                long jF2 = multipartReader.f(j10);
                long j12 = jF2 == 0 ? -1L : multipartReader.f80350a.read(sink, jF2);
                a0VarTimeout.timeout(jTimeoutNanos, timeUnit);
                if (a0Var.hasDeadline()) {
                    a0VarTimeout.deadlineNanoTime(jDeadlineNanoTime);
                }
                return j12;
            } catch (Throwable th2) {
                a0VarTimeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                if (a0Var.hasDeadline()) {
                    a0VarTimeout.deadlineNanoTime(jDeadlineNanoTime);
                }
                throw th2;
            }
        }

        @Override // okio.z
        @NotNull
        public a0 timeout() {
            return this.f80360a;
        }
    }

    static {
        Options.a aVar = Options.f81105c;
        ByteString.Companion companion = ByteString.f81071c;
        f80349k = aVar.of(companion.encodeUtf8("\r\n"), companion.encodeUtf8("--"), companion.encodeUtf8(" "), companion.encodeUtf8("\t"));
    }

    public MultipartReader(@NotNull okio.e source, @NotNull String boundary) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        this.f80350a = source;
        this.f80351b = boundary;
        this.f80352c = new Buffer().writeUtf8("--").writeUtf8(boundary).readByteString();
        this.f80353e = new Buffer().writeUtf8("\r\n--").writeUtf8(boundary).readByteString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long f(long j10) throws IOException {
        this.f80350a.require(this.f80353e.size());
        long jIndexOf = this.f80350a.getBuffer().indexOf(this.f80353e);
        return jIndexOf == -1 ? Math.min(j10, (this.f80350a.getBuffer().size() - ((long) this.f80353e.size())) + 1) : Math.min(j10, jIndexOf);
    }

    @NotNull
    public final String boundary() {
        return this.f80351b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f80355g) {
            return;
        }
        this.f80355g = true;
        this.f80357i = null;
        this.f80350a.close();
    }

    @Nullable
    public final b nextPart() throws IOException {
        if (this.f80355g) {
            throw new IllegalStateException("closed");
        }
        if (this.f80356h) {
            return null;
        }
        if (this.f80354f == 0 && this.f80350a.rangeEquals(0L, this.f80352c)) {
            this.f80350a.skip(this.f80352c.size());
        } else {
            while (true) {
                long jF = f(PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                if (jF == 0) {
                    break;
                }
                this.f80350a.skip(jF);
            }
            this.f80350a.skip(this.f80353e.size());
        }
        boolean z10 = false;
        while (true) {
            int iSelect = this.f80350a.select(f80349k);
            if (iSelect == -1) {
                throw new ProtocolException("unexpected characters after boundary");
            }
            if (iSelect == 0) {
                this.f80354f++;
                Headers headers = new kd.a(this.f80350a).readHeaders();
                c cVar = new c(this);
                this.f80357i = cVar;
                return new b(headers, Okio.buffer(cVar));
            }
            if (iSelect == 1) {
                if (z10) {
                    throw new ProtocolException("unexpected characters after boundary");
                }
                if (this.f80354f == 0) {
                    throw new ProtocolException("expected at least 1 part");
                }
                this.f80356h = true;
                return null;
            }
            if (iSelect == 2 || iSelect == 3) {
                z10 = true;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultipartReader(@NotNull ResponseBody response) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        okio.e eVarSource = response.source();
        MediaType mediaTypeContentType = response.contentType();
        String strParameter = mediaTypeContentType == null ? null : mediaTypeContentType.parameter(TJAdUnitConstants.String.BOUNDARY);
        if (strParameter != null) {
            this(eVarSource, strParameter);
            return;
        }
        throw new ProtocolException("expected the Content-Type to have a boundary parameter");
    }
}
