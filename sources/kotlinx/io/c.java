package kotlinx.io;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class c implements yc.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f79201a;

    public c(@NotNull OutputStream out) {
        Intrinsics.checkNotNullParameter(out, "out");
        this.f79201a = out;
    }

    @Override // yc.c, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f79201a.close();
    }

    @Override // yc.c, java.io.Flushable
    public void flush() throws IOException {
        this.f79201a.flush();
    }

    @NotNull
    public String toString() {
        return "RawSink(" + this.f79201a + ')';
    }

    @Override // yc.c
    public void write(@NotNull Buffer source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        _UtilKt.checkOffsetAndCount(source.getSize(), 0L, j10);
        while (j10 > 0) {
            UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
            if (source.exhausted()) {
                throw new IllegalArgumentException("Buffer is empty");
            }
            Segment head = source.getHead();
            Intrinsics.checkNotNull(head);
            byte[] bArrDataAsByteArray = head.dataAsByteArray(true);
            int pos = head.getPos();
            int iMin = (int) Math.min(j10, head.getLimit() - pos);
            this.f79201a.write(bArrDataAsByteArray, pos, iMin);
            long j11 = iMin;
            j10 -= j11;
            if (iMin != 0) {
                if (iMin < 0) {
                    throw new IllegalStateException("Returned negative read bytes count");
                }
                if (iMin > head.getSize()) {
                    throw new IllegalStateException("Returned too many bytes");
                }
                source.skip(j11);
            }
        }
    }
}
