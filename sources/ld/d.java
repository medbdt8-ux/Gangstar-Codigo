package ld;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import ld.a;
import okhttp3.internal.Util;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Header;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f79839h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Logger f79840i = Logger.getLogger(b.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okio.d f79841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f79842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Buffer f79843c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f79845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a.b f79846g;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public d(@NotNull okio.d sink, boolean z10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f79841a = sink;
        this.f79842b = z10;
        Buffer buffer = new Buffer();
        this.f79843c = buffer;
        this.f79844e = 16384;
        this.f79846g = new a.b(0, false, buffer, 3, null);
    }

    private final void a(int i10, long j10) throws IOException {
        while (j10 > 0) {
            long jMin = Math.min(this.f79844e, j10);
            j10 -= jMin;
            frameHeader(i10, (int) jMin, 9, j10 == 0 ? 4 : 0);
            this.f79841a.write(this.f79843c, jMin);
        }
    }

    public final synchronized void applyAndAckSettings(@NotNull g peerSettings) throws IOException {
        try {
            Intrinsics.checkNotNullParameter(peerSettings, "peerSettings");
            if (this.f79845f) {
                throw new IOException("closed");
            }
            this.f79844e = peerSettings.getMaxFrameSize(this.f79844e);
            if (peerSettings.getHeaderTableSize() != -1) {
                this.f79846g.resizeHeaderTable(peerSettings.getHeaderTableSize());
            }
            frameHeader(0, 0, 4, 1);
            this.f79841a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f79845f = true;
        this.f79841a.close();
    }

    public final synchronized void connectionPreface() throws IOException {
        try {
            if (this.f79845f) {
                throw new IOException("closed");
            }
            if (this.f79842b) {
                Logger logger = f79840i;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Util.format(Intrinsics.stringPlus(">> CONNECTION ", b.f79807b.hex()), new Object[0]));
                }
                this.f79841a.write(b.f79807b);
                this.f79841a.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void data(boolean z10, int i10, @Nullable Buffer buffer, int i11) throws IOException {
        if (this.f79845f) {
            throw new IOException("closed");
        }
        dataFrame(i10, z10 ? 1 : 0, buffer, i11);
    }

    public final void dataFrame(int i10, int i11, @Nullable Buffer buffer, int i12) throws IOException {
        frameHeader(i10, i12, 0, i11);
        if (i12 > 0) {
            okio.d dVar = this.f79841a;
            Intrinsics.checkNotNull(buffer);
            dVar.write(buffer, i12);
        }
    }

    public final synchronized void flush() throws IOException {
        if (this.f79845f) {
            throw new IOException("closed");
        }
        this.f79841a.flush();
    }

    public final void frameHeader(int i10, int i11, int i12, int i13) throws IOException {
        Logger logger = f79840i;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(b.f79806a.frameLog(false, i10, i11, i12, i13));
        }
        if (i11 > this.f79844e) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f79844e + ": " + i11).toString());
        }
        if ((Integer.MIN_VALUE & i10) != 0) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("reserved bit set: ", Integer.valueOf(i10)).toString());
        }
        Util.writeMedium(this.f79841a, i11);
        this.f79841a.writeByte(i12 & 255);
        this.f79841a.writeByte(i13 & 255);
        this.f79841a.writeInt(i10 & Integer.MAX_VALUE);
    }

    @NotNull
    public final a.b getHpackWriter() {
        return this.f79846g;
    }

    public final synchronized void goAway(int i10, @NotNull ErrorCode errorCode, @NotNull byte[] debugData) throws IOException {
        try {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(debugData, "debugData");
            if (this.f79845f) {
                throw new IOException("closed");
            }
            if (errorCode.getHttpCode() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            frameHeader(0, debugData.length + 8, 7, 0);
            this.f79841a.writeInt(i10);
            this.f79841a.writeInt(errorCode.getHttpCode());
            if (!(debugData.length == 0)) {
                this.f79841a.write(debugData);
            }
            this.f79841a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void headers(boolean z10, int i10, @NotNull List<Header> headerBlock) throws IOException {
        Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
        if (this.f79845f) {
            throw new IOException("closed");
        }
        this.f79846g.writeHeaders(headerBlock);
        long size = this.f79843c.size();
        long jMin = Math.min(this.f79844e, size);
        int i11 = size == jMin ? 4 : 0;
        if (z10) {
            i11 |= 1;
        }
        frameHeader(i10, (int) jMin, 1, i11);
        this.f79841a.write(this.f79843c, jMin);
        if (size > jMin) {
            a(i10, size - jMin);
        }
    }

    public final int maxDataLength() {
        return this.f79844e;
    }

    public final synchronized void ping(boolean z10, int i10, int i11) throws IOException {
        if (this.f79845f) {
            throw new IOException("closed");
        }
        frameHeader(0, 8, 6, z10 ? 1 : 0);
        this.f79841a.writeInt(i10);
        this.f79841a.writeInt(i11);
        this.f79841a.flush();
    }

    public final synchronized void pushPromise(int i10, int i11, @NotNull List<Header> requestHeaders) throws IOException {
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        if (this.f79845f) {
            throw new IOException("closed");
        }
        this.f79846g.writeHeaders(requestHeaders);
        long size = this.f79843c.size();
        int iMin = (int) Math.min(((long) this.f79844e) - 4, size);
        long j10 = iMin;
        frameHeader(i10, iMin + 4, 5, size == j10 ? 4 : 0);
        this.f79841a.writeInt(i11 & Integer.MAX_VALUE);
        this.f79841a.write(this.f79843c, j10);
        if (size > j10) {
            a(i10, size - j10);
        }
    }

    public final synchronized void rstStream(int i10, @NotNull ErrorCode errorCode) throws IOException {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (this.f79845f) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        frameHeader(i10, 4, 3, 0);
        this.f79841a.writeInt(errorCode.getHttpCode());
        this.f79841a.flush();
    }

    public final synchronized void settings(@NotNull g settings) throws IOException {
        try {
            Intrinsics.checkNotNullParameter(settings, "settings");
            if (this.f79845f) {
                throw new IOException("closed");
            }
            int i10 = 0;
            frameHeader(0, settings.size() * 6, 4, 0);
            while (i10 < 10) {
                int i11 = i10 + 1;
                if (settings.isSet(i10)) {
                    this.f79841a.writeShort(i10 != 4 ? i10 != 7 ? i10 : 4 : 3);
                    this.f79841a.writeInt(settings.get(i10));
                }
                i10 = i11;
            }
            this.f79841a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void windowUpdate(int i10, long j10) throws IOException {
        if (this.f79845f) {
            throw new IOException("closed");
        }
        if (j10 == 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ", Long.valueOf(j10)).toString());
        }
        frameHeader(i10, 4, 8, 0);
        this.f79841a.writeInt((int) j10);
        this.f79841a.flush();
    }
}
