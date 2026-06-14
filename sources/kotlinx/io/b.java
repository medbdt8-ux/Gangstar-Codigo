package kotlinx.io;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import org.jetbrains.annotations.NotNull;
import yc.d;

/* JADX INFO: loaded from: classes10.dex */
class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f79193a;

    public b(@NotNull InputStream input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.f79193a = input;
    }

    @Override // yc.d, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f79193a.close();
    }

    @Override // yc.d
    public long readAtMostTo(@NotNull Buffer sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
        }
        try {
            UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
            Segment segmentWritableSegment = sink.writableSegment(1);
            int i10 = 0;
            byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
            long j11 = this.f79193a.read(bArrDataAsByteArray, segmentWritableSegment.getLimit(), (int) Math.min(j10, bArrDataAsByteArray.length - r4));
            if (j11 != -1) {
                i10 = (int) j11;
            }
            if (i10 == 1) {
                segmentWritableSegment.writeBackData(bArrDataAsByteArray, i10);
                segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i10);
                sink.setSizeMut(sink.getSizeMut() + ((long) i10));
            } else {
                if (i10 < 0 || i10 > segmentWritableSegment.getRemainingCapacity()) {
                    throw new IllegalStateException(("Invalid number of bytes written: " + i10 + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
                }
                if (i10 != 0) {
                    segmentWritableSegment.writeBackData(bArrDataAsByteArray, i10);
                    segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i10);
                    sink.setSizeMut(sink.getSizeMut() + ((long) i10));
                } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                    sink.recycleTail();
                }
            }
            return j11;
        } catch (AssertionError e10) {
            if (JvmCoreKt.isAndroidGetsocknameError(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @NotNull
    public String toString() {
        return "RawSource(" + this.f79193a + ')';
    }
}
