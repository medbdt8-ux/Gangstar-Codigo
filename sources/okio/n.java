package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class n implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f81214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Inflater f81215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f81216c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81217e;

    public n(@NotNull e source, @NotNull Inflater inflater) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.f81214a = source;
        this.f81215b = inflater;
    }

    private final void d() throws IOException {
        int i10 = this.f81216c;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f81215b.getRemaining();
        this.f81216c -= remaining;
        this.f81214a.skip(remaining);
    }

    @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f81217e) {
            return;
        }
        this.f81215b.end();
        this.f81217e = true;
        this.f81214a.close();
    }

    @Override // okio.z
    public long read(@NotNull Buffer sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            long orInflate = readOrInflate(sink, j10);
            if (orInflate > 0) {
                return orInflate;
            }
            if (this.f81215b.finished() || this.f81215b.needsDictionary()) {
                return -1L;
            }
        } while (!this.f81214a.exhausted());
        throw new EOFException("source exhausted prematurely");
    }

    public final long readOrInflate(@NotNull Buffer sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f81217e) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            w wVarWritableSegment$okio = sink.writableSegment$okio(1);
            int iMin = (int) Math.min(j10, 8192 - wVarWritableSegment$okio.f81234c);
            refill();
            int iInflate = this.f81215b.inflate(wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81234c, iMin);
            d();
            if (iInflate > 0) {
                wVarWritableSegment$okio.f81234c += iInflate;
                long j11 = iInflate;
                sink.setSize$okio(sink.size() + j11);
                return j11;
            }
            if (wVarWritableSegment$okio.f81233b == wVarWritableSegment$okio.f81234c) {
                sink.f81060a = wVarWritableSegment$okio.pop();
                SegmentPool.recycle(wVarWritableSegment$okio);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean refill() throws IOException {
        if (!this.f81215b.needsInput()) {
            return false;
        }
        if (this.f81214a.exhausted()) {
            return true;
        }
        w wVar = this.f81214a.getBuffer().f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81234c;
        int i11 = wVar.f81233b;
        int i12 = i10 - i11;
        this.f81216c = i12;
        this.f81215b.setInput(wVar.f81232a, i11, i12);
        return false;
    }

    @Override // okio.z
    @NotNull
    public a0 timeout() {
        return this.f81214a.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(@NotNull z source, @NotNull Inflater inflater) {
        this(Okio.buffer(source), inflater);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
