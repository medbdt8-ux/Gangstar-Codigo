package kotlinx.io.unsafe;

import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.SegmentKt;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UnsafeBufferOperationsJvmKt {
    public static final long readBulk(@NotNull UnsafeBufferOperations unsafeBufferOperations, @NotNull Buffer buffer, @NotNull ByteBuffer[] iovec, @NotNull p readAction) throws EOFException {
        int i10;
        Intrinsics.checkNotNullParameter(unsafeBufferOperations, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(iovec, "iovec");
        Intrinsics.checkNotNullParameter(readAction, "readAction");
        Segment head = buffer.getHead();
        if (head == null) {
            throw new IllegalArgumentException("buffer is empty.");
        }
        if (iovec.length == 0) {
            throw new IllegalArgumentException("iovec is empty.");
        }
        int i11 = 0;
        long j10 = 0;
        while (true) {
            int pos = head.getPos();
            int limit = head.getLimit() - pos;
            i10 = i11 + 1;
            iovec[i11] = ByteBuffer.wrap(head.dataAsByteArray(true), pos, limit).slice().asReadOnlyBuffer();
            j10 += (long) limit;
            head = head.getNext();
            if (head == null || i10 >= iovec.length) {
                break;
            }
            i11 = i10;
        }
        long jLongValue = ((Number) readAction.invoke(iovec, Integer.valueOf(i10))).longValue();
        if (jLongValue != 0) {
            if (jLongValue < 0 || jLongValue > j10) {
                throw new IllegalStateException("readAction should return a value in range [0, " + j10 + "], but returned: " + jLongValue);
            }
            buffer.skip(jLongValue);
        }
        return jLongValue;
    }

    public static final int readFromHead(@NotNull UnsafeBufferOperations unsafeBufferOperations, @NotNull Buffer buffer, @NotNull l readAction) throws EOFException {
        Intrinsics.checkNotNullParameter(unsafeBufferOperations, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(readAction, "readAction");
        if (buffer.exhausted()) {
            throw new IllegalArgumentException("Buffer is empty");
        }
        Segment head = buffer.getHead();
        Intrinsics.checkNotNull(head);
        byte[] bArrDataAsByteArray = head.dataAsByteArray(true);
        int pos = head.getPos();
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(bArrDataAsByteArray, pos, head.getLimit() - pos).slice().asReadOnlyBuffer();
        Intrinsics.checkNotNull(byteBufferAsReadOnlyBuffer);
        readAction.invoke(byteBufferAsReadOnlyBuffer);
        int iPosition = byteBufferAsReadOnlyBuffer.position();
        if (iPosition != 0) {
            if (iPosition < 0) {
                throw new IllegalStateException("Returned negative read bytes count");
            }
            if (iPosition > head.getSize()) {
                throw new IllegalStateException("Returned too many bytes");
            }
            buffer.skip(iPosition);
        }
        return iPosition;
    }

    public static final int writeToTail(@NotNull UnsafeBufferOperations unsafeBufferOperations, @NotNull Buffer buffer, int i10, @NotNull l writeAction) {
        Intrinsics.checkNotNullParameter(unsafeBufferOperations, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(writeAction, "writeAction");
        Segment segmentWritableSegment = buffer.writableSegment(i10);
        byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
        int limit = segmentWritableSegment.getLimit();
        ByteBuffer byteBufferSlice = ByteBuffer.wrap(bArrDataAsByteArray, limit, bArrDataAsByteArray.length - limit).slice();
        Intrinsics.checkNotNull(byteBufferSlice);
        writeAction.invoke(byteBufferSlice);
        int iPosition = byteBufferSlice.position();
        if (iPosition == i10) {
            segmentWritableSegment.writeBackData(bArrDataAsByteArray, iPosition);
            segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iPosition);
            buffer.setSizeMut(buffer.getSizeMut() + ((long) iPosition));
        } else {
            if (iPosition < 0 || iPosition > segmentWritableSegment.getRemainingCapacity()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + iPosition + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
            }
            if (iPosition != 0) {
                segmentWritableSegment.writeBackData(bArrDataAsByteArray, iPosition);
                segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iPosition);
                buffer.setSizeMut(buffer.getSizeMut() + ((long) iPosition));
            } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                buffer.recycleTail();
            }
        }
        return iPosition;
    }
}
