package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;
import okio.internal._ZlibJvmKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class l implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RealBufferedSink f81204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deflater f81205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f81206c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CRC32 f81208f;

    public l(@NotNull x sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        RealBufferedSink realBufferedSink = new RealBufferedSink(sink);
        this.f81204a = realBufferedSink;
        Deflater deflater = new Deflater(_ZlibJvmKt.getDEFAULT_COMPRESSION(), true);
        this.f81205b = deflater;
        this.f81206c = new h((d) realBufferedSink, deflater);
        this.f81208f = new CRC32();
        Buffer buffer = realBufferedSink.f81112b;
        buffer.writeShort(8075);
        buffer.writeByte(8);
        buffer.writeByte(0);
        buffer.writeInt(0);
        buffer.writeByte(0);
        buffer.writeByte(0);
    }

    private final void a(Buffer buffer, long j10) {
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        while (j10 > 0) {
            int iMin = (int) Math.min(j10, wVar.f81234c - wVar.f81233b);
            this.f81208f.update(wVar.f81232a, wVar.f81233b, iMin);
            j10 -= (long) iMin;
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
        }
    }

    private final void d() {
        this.f81204a.writeIntLe((int) this.f81208f.getValue());
        this.f81204a.writeIntLe((int) this.f81205b.getBytesRead());
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_deflater, reason: not valid java name */
    public final Deflater m9070deprecated_deflater() {
        return this.f81205b;
    }

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f81207e) {
            return;
        }
        try {
            this.f81206c.finishDeflate$okio();
            d();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f81205b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f81204a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f81207e = true;
        if (th != null) {
            throw th;
        }
    }

    @NotNull
    public final Deflater deflater() {
        return this.f81205b;
    }

    @Override // okio.x, java.io.Flushable
    public void flush() throws IOException {
        this.f81206c.flush();
    }

    @Override // okio.x
    @NotNull
    public a0 timeout() {
        return this.f81204a.timeout();
    }

    @Override // okio.x
    public void write(@NotNull Buffer source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (j10 == 0) {
            return;
        }
        a(source, j10);
        this.f81206c.write(source, j10);
    }
}
