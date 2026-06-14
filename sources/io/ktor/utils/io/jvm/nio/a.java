package io.ktor.utils.io.jvm.nio;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.SegmentKt;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import org.jetbrains.annotations.NotNull;
import yc.d;

/* JADX INFO: loaded from: classes10.dex */
class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadableByteChannel f70086a;

    public a(@NotNull ReadableByteChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.f70086a = channel;
    }

    @Override // yc.d, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f70086a.close();
    }

    @Override // yc.d
    public long readAtMostTo(@NotNull Buffer sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j10, 2147483647L);
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        Segment segmentWritableSegment = sink.writableSegment(1);
        byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
        int limit = segmentWritableSegment.getLimit();
        int i10 = this.f70086a.read(ByteBuffer.wrap(bArrDataAsByteArray, limit, Math.min(iMin, bArrDataAsByteArray.length - limit)));
        int iMax = Math.max(i10, 0);
        if (iMax == 1) {
            segmentWritableSegment.writeBackData(bArrDataAsByteArray, iMax);
            segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iMax);
            sink.setSizeMut(sink.getSizeMut() + ((long) iMax));
        } else {
            if (iMax < 0 || iMax > segmentWritableSegment.getRemainingCapacity()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + iMax + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
            }
            if (iMax != 0) {
                segmentWritableSegment.writeBackData(bArrDataAsByteArray, iMax);
                segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iMax);
                sink.setSizeMut(sink.getSizeMut() + ((long) iMax));
            } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                sink.recycleTail();
            }
        }
        return i10;
    }

    @NotNull
    public String toString() {
        return "ReadableByteChannelSource(" + this.f70086a + ')';
    }
}
