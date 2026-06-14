package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import ld.a;
import ld.g;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import okio.a0;
import okio.e;
import okio.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Http2Reader implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f80902f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f80903g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f80904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f80905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f80906c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a.C1080a f80907e;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final Logger getLogger() {
            return Http2Reader.f80903g;
        }

        public final int lengthWithoutPadding(int i10, int i11, int i12) throws IOException {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i12 + " > remaining length " + i10);
        }

        private a() {
        }
    }

    public static final class b implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f80908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f80909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f80910c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f80911e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f80912f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f80913g;

        public b(@NotNull e source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.f80908a = source;
        }

        private final void d() throws IOException {
            int i10 = this.f80911e;
            int medium = Util.readMedium(this.f80908a);
            this.f80912f = medium;
            this.f80909b = medium;
            int iAnd = Util.and(this.f80908a.readByte(), 255);
            this.f80910c = Util.and(this.f80908a.readByte(), 255);
            a aVar = Http2Reader.f80902f;
            if (aVar.getLogger().isLoggable(Level.FINE)) {
                aVar.getLogger().fine(ld.b.f79806a.frameLog(true, this.f80911e, this.f80909b, iAnd, this.f80910c));
            }
            int i11 = this.f80908a.readInt() & Integer.MAX_VALUE;
            this.f80911e = i11;
            if (iAnd == 9) {
                if (i11 != i10) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iAnd + " != TYPE_CONTINUATION");
            }
        }

        @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public final int getFlags() {
            return this.f80910c;
        }

        public final int getLeft() {
            return this.f80912f;
        }

        public final int getLength() {
            return this.f80909b;
        }

        public final int getPadding() {
            return this.f80913g;
        }

        public final int getStreamId() {
            return this.f80911e;
        }

        @Override // okio.z
        public long read(@NotNull Buffer sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            while (true) {
                int i10 = this.f80912f;
                if (i10 != 0) {
                    long j11 = this.f80908a.read(sink, Math.min(j10, i10));
                    if (j11 == -1) {
                        return -1L;
                    }
                    this.f80912f -= (int) j11;
                    return j11;
                }
                this.f80908a.skip(this.f80913g);
                this.f80913g = 0;
                if ((this.f80910c & 4) != 0) {
                    return -1L;
                }
                d();
            }
        }

        public final void setFlags(int i10) {
            this.f80910c = i10;
        }

        public final void setLeft(int i10) {
            this.f80912f = i10;
        }

        public final void setLength(int i10) {
            this.f80909b = i10;
        }

        public final void setPadding(int i10) {
            this.f80913g = i10;
        }

        public final void setStreamId(int i10) {
            this.f80911e = i10;
        }

        @Override // okio.z
        @NotNull
        public a0 timeout() {
            return this.f80908a.timeout();
        }
    }

    public interface c {
        void ackSettings();

        void alternateService(int i10, @NotNull String str, @NotNull ByteString byteString, @NotNull String str2, int i11, long j10);

        void data(boolean z10, int i10, @NotNull e eVar, int i11) throws IOException;

        void goAway(int i10, @NotNull ErrorCode errorCode, @NotNull ByteString byteString);

        void headers(boolean z10, int i10, int i11, @NotNull List<Header> list);

        void ping(boolean z10, int i10, int i11);

        void priority(int i10, int i11, int i12, boolean z10);

        void pushPromise(int i10, int i11, @NotNull List<Header> list) throws IOException;

        void rstStream(int i10, @NotNull ErrorCode errorCode);

        void settings(boolean z10, @NotNull g gVar);

        void windowUpdate(int i10, long j10);
    }

    static {
        Logger logger = Logger.getLogger(ld.b.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(Http2::class.java.name)");
        f80903g = logger;
    }

    public Http2Reader(@NotNull e source, boolean z10) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f80904a = source;
        this.f80905b = z10;
        b bVar = new b(source);
        this.f80906c = bVar;
        this.f80907e = new a.C1080a(bVar, 4096, 0, 4, null);
    }

    private final void a(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        if ((i11 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iAnd = (i11 & 8) != 0 ? Util.and(this.f80904a.readByte(), 255) : 0;
        cVar.data(z10, i12, this.f80904a, f80902f.lengthWithoutPadding(i10, i11, iAnd));
        this.f80904a.skip(iAnd);
    }

    private final void b(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 < 8) {
            throw new IOException(Intrinsics.stringPlus("TYPE_GOAWAY length < 8: ", Integer.valueOf(i10)));
        }
        if (i12 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i13 = this.f80904a.readInt();
        int i14 = this.f80904a.readInt();
        int i15 = i10 - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.f80772a.fromHttp2(i14);
        if (errorCodeFromHttp2 == null) {
            throw new IOException(Intrinsics.stringPlus("TYPE_GOAWAY unexpected error code: ", Integer.valueOf(i14)));
        }
        ByteString byteString = ByteString.f81072e;
        if (i15 > 0) {
            byteString = this.f80904a.readByteString(i15);
        }
        cVar.goAway(i13, errorCodeFromHttp2, byteString);
    }

    private final List c(int i10, int i11, int i12, int i13) throws IOException {
        this.f80906c.setLeft(i10);
        b bVar = this.f80906c;
        bVar.setLength(bVar.getLeft());
        this.f80906c.setPadding(i11);
        this.f80906c.setFlags(i12);
        this.f80906c.setStreamId(i13);
        this.f80907e.readHeaders();
        return this.f80907e.getAndResetHeaderList();
    }

    private final void d(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        int iAnd = (i11 & 8) != 0 ? Util.and(this.f80904a.readByte(), 255) : 0;
        if ((i11 & 32) != 0) {
            f(cVar, i12);
            i10 -= 5;
        }
        cVar.headers(z10, i12, -1, c(f80902f.lengthWithoutPadding(i10, i11, iAnd), iAnd, i11, i12));
    }

    private final void e(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 8) {
            throw new IOException(Intrinsics.stringPlus("TYPE_PING length != 8: ", Integer.valueOf(i10)));
        }
        if (i12 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.ping((i11 & 1) != 0, this.f80904a.readInt(), this.f80904a.readInt());
    }

    private final void f(c cVar, int i10) throws IOException {
        int i11 = this.f80904a.readInt();
        cVar.priority(i10, i11 & Integer.MAX_VALUE, Util.and(this.f80904a.readByte(), 255) + 1, (Integer.MIN_VALUE & i11) != 0);
    }

    private final void g(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 == 5) {
            if (i12 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            f(cVar, i12);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i10 + " != 5");
        }
    }

    private final void h(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iAnd = (i11 & 8) != 0 ? Util.and(this.f80904a.readByte(), 255) : 0;
        cVar.pushPromise(i12, this.f80904a.readInt() & Integer.MAX_VALUE, c(f80902f.lengthWithoutPadding(i10 - 4, i11, iAnd), iAnd, i11, i12));
    }

    private final void i(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i10 + " != 4");
        }
        if (i12 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i13 = this.f80904a.readInt();
        ErrorCode errorCodeFromHttp2 = ErrorCode.f80772a.fromHttp2(i13);
        if (errorCodeFromHttp2 == null) {
            throw new IOException(Intrinsics.stringPlus("TYPE_RST_STREAM unexpected error code: ", Integer.valueOf(i13)));
        }
        cVar.rstStream(i12, errorCodeFromHttp2);
    }

    private final void j(c cVar, int i10, int i11, int i12) throws IOException {
        int i13;
        if (i12 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i11 & 1) != 0) {
            if (i10 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.ackSettings();
            return;
        }
        if (i10 % 6 != 0) {
            throw new IOException(Intrinsics.stringPlus("TYPE_SETTINGS length % 6 != 0: ", Integer.valueOf(i10)));
        }
        g gVar = new g();
        kotlin.ranges.g gVarStep = m.step(m.until(0, i10), 6);
        int first = gVarStep.getFirst();
        int last = gVarStep.getLast();
        int step = gVarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int i14 = first + step;
                int iAnd = Util.and(this.f80904a.readShort(), 65535);
                i13 = this.f80904a.readInt();
                if (iAnd != 2) {
                    if (iAnd == 3) {
                        iAnd = 4;
                    } else if (iAnd != 4) {
                        if (iAnd == 5 && (i13 < 16384 || i13 > 16777215)) {
                            break;
                        }
                    } else {
                        if (i13 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iAnd = 7;
                    }
                } else if (i13 != 0 && i13 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                gVar.set(iAnd, i13);
                if (first == last) {
                    break;
                } else {
                    first = i14;
                }
            }
            throw new IOException(Intrinsics.stringPlus("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", Integer.valueOf(i13)));
        }
        cVar.settings(false, gVar);
    }

    private final void k(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException(Intrinsics.stringPlus("TYPE_WINDOW_UPDATE length !=4: ", Integer.valueOf(i10)));
        }
        long jAnd = Util.and(this.f80904a.readInt(), 2147483647L);
        if (jAnd == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        cVar.windowUpdate(i12, jAnd);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f80904a.close();
    }

    public final boolean nextFrame(boolean z10, @NotNull c handler) throws IOException {
        Intrinsics.checkNotNullParameter(handler, "handler");
        try {
            this.f80904a.require(9L);
            int medium = Util.readMedium(this.f80904a);
            if (medium > 16384) {
                throw new IOException(Intrinsics.stringPlus("FRAME_SIZE_ERROR: ", Integer.valueOf(medium)));
            }
            int iAnd = Util.and(this.f80904a.readByte(), 255);
            int iAnd2 = Util.and(this.f80904a.readByte(), 255);
            int i10 = this.f80904a.readInt() & Integer.MAX_VALUE;
            Logger logger = f80903g;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(ld.b.f79806a.frameLog(true, i10, medium, iAnd, iAnd2));
            }
            if (z10 && iAnd != 4) {
                throw new IOException(Intrinsics.stringPlus("Expected a SETTINGS frame but was ", ld.b.f79806a.formattedType$okhttp(iAnd)));
            }
            switch (iAnd) {
                case 0:
                    a(handler, medium, iAnd2, i10);
                    return true;
                case 1:
                    d(handler, medium, iAnd2, i10);
                    return true;
                case 2:
                    g(handler, medium, iAnd2, i10);
                    return true;
                case 3:
                    i(handler, medium, iAnd2, i10);
                    return true;
                case 4:
                    j(handler, medium, iAnd2, i10);
                    return true;
                case 5:
                    h(handler, medium, iAnd2, i10);
                    return true;
                case 6:
                    e(handler, medium, iAnd2, i10);
                    return true;
                case 7:
                    b(handler, medium, iAnd2, i10);
                    return true;
                case 8:
                    k(handler, medium, iAnd2, i10);
                    return true;
                default:
                    this.f80904a.skip(medium);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void readConnectionPreface(@NotNull c handler) throws IOException {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (this.f80905b) {
            if (!nextFrame(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        e eVar = this.f80904a;
        ByteString byteString = ld.b.f79807b;
        ByteString byteString2 = eVar.readByteString(byteString.size());
        Logger logger = f80903g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(Util.format(Intrinsics.stringPlus("<< CONNECTION ", byteString2.hex()), new Object[0]));
        }
        if (!Intrinsics.areEqual(byteString, byteString2)) {
            throw new IOException(Intrinsics.stringPlus("Expected a connection header but was ", byteString2.utf8()));
        }
    }
}
