package okio;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class u implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f81223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f81224b;

    public u(@NotNull OutputStream out, @NotNull a0 timeout) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f81223a = out;
        this.f81224b = timeout;
    }

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f81223a.close();
    }

    @Override // okio.x, java.io.Flushable
    public void flush() throws IOException {
        this.f81223a.flush();
    }

    @Override // okio.x
    @NotNull
    public a0 timeout() {
        return this.f81224b;
    }

    @NotNull
    public String toString() {
        return "sink(" + this.f81223a + ')';
    }

    @Override // okio.x
    public void write(@NotNull Buffer source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        SegmentedByteString.checkOffsetAndCount(source.size(), 0L, j10);
        while (j10 > 0) {
            this.f81224b.throwIfReached();
            w wVar = source.f81060a;
            Intrinsics.checkNotNull(wVar);
            int iMin = (int) Math.min(j10, wVar.f81234c - wVar.f81233b);
            this.f81223a.write(wVar.f81232a, wVar.f81233b, iMin);
            wVar.f81233b += iMin;
            long j11 = iMin;
            j10 -= j11;
            source.setSize$okio(source.size() - j11);
            if (wVar.f81233b == wVar.f81234c) {
                source.f81060a = wVar.pop();
                SegmentPool.recycle(wVar);
            }
        }
    }
}
