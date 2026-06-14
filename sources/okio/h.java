package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f81161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deflater f81162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f81163c;

    public h(@NotNull d sink, @NotNull Deflater deflater) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
        this.f81161a = sink;
        this.f81162b = deflater;
    }

    private final void a(boolean z10) throws IOException {
        w wVarWritableSegment$okio;
        int iDeflate;
        Buffer buffer = this.f81161a.getBuffer();
        while (true) {
            wVarWritableSegment$okio = buffer.writableSegment$okio(1);
            if (z10) {
                try {
                    Deflater deflater = this.f81162b;
                    byte[] bArr = wVarWritableSegment$okio.f81232a;
                    int i10 = wVarWritableSegment$okio.f81234c;
                    iDeflate = deflater.deflate(bArr, i10, 8192 - i10, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                Deflater deflater2 = this.f81162b;
                byte[] bArr2 = wVarWritableSegment$okio.f81232a;
                int i11 = wVarWritableSegment$okio.f81234c;
                iDeflate = deflater2.deflate(bArr2, i11, 8192 - i11);
            }
            if (iDeflate > 0) {
                wVarWritableSegment$okio.f81234c += iDeflate;
                buffer.setSize$okio(buffer.size() + ((long) iDeflate));
                this.f81161a.emitCompleteSegments();
            } else if (this.f81162b.needsInput()) {
                break;
            }
        }
        if (wVarWritableSegment$okio.f81233b == wVarWritableSegment$okio.f81234c) {
            buffer.f81060a = wVarWritableSegment$okio.pop();
            SegmentPool.recycle(wVarWritableSegment$okio);
        }
    }

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f81163c) {
            return;
        }
        try {
            finishDeflate$okio();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f81162b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f81161a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f81163c = true;
        if (th != null) {
            throw th;
        }
    }

    public final void finishDeflate$okio() throws IOException {
        this.f81162b.finish();
        a(false);
    }

    @Override // okio.x, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.f81161a.flush();
    }

    @Override // okio.x
    @NotNull
    public a0 timeout() {
        return this.f81161a.timeout();
    }

    @NotNull
    public String toString() {
        return "DeflaterSink(" + this.f81161a + ')';
    }

    @Override // okio.x
    public void write(@NotNull Buffer source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        SegmentedByteString.checkOffsetAndCount(source.size(), 0L, j10);
        while (j10 > 0) {
            w wVar = source.f81060a;
            Intrinsics.checkNotNull(wVar);
            int iMin = (int) Math.min(j10, wVar.f81234c - wVar.f81233b);
            this.f81162b.setInput(wVar.f81232a, wVar.f81233b, iMin);
            a(false);
            long j11 = iMin;
            source.setSize$okio(source.size() - j11);
            int i10 = wVar.f81233b + iMin;
            wVar.f81233b = i10;
            if (i10 == wVar.f81234c) {
                source.f81060a = wVar.pop();
                SegmentPool.recycle(wVar);
            }
            j10 -= j11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull x sink, @NotNull Deflater deflater) {
        this(Okio.buffer(sink), deflater);
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
    }
}
