package okio;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class o implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f81218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f81219b;

    public o(@NotNull InputStream input, @NotNull a0 timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f81218a = input;
        this.f81219b = timeout;
    }

    @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f81218a.close();
    }

    @Override // okio.z
    public long read(@NotNull Buffer sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        try {
            this.f81219b.throwIfReached();
            w wVarWritableSegment$okio = sink.writableSegment$okio(1);
            int i10 = this.f81218a.read(wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81234c, (int) Math.min(j10, 8192 - wVarWritableSegment$okio.f81234c));
            if (i10 != -1) {
                wVarWritableSegment$okio.f81234c += i10;
                long j11 = i10;
                sink.setSize$okio(sink.size() + j11);
                return j11;
            }
            if (wVarWritableSegment$okio.f81233b != wVarWritableSegment$okio.f81234c) {
                return -1L;
            }
            sink.f81060a = wVarWritableSegment$okio.pop();
            SegmentPool.recycle(wVarWritableSegment$okio);
            return -1L;
        } catch (AssertionError e10) {
            if (Okio.isAndroidGetsocknameError(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // okio.z
    @NotNull
    public a0 timeout() {
        return this.f81219b;
    }

    @NotNull
    public String toString() {
        return "source(" + this.f81218a + ')';
    }
}
