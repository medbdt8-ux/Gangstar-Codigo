package kotlinx.io.unsafe;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.SegmentKt;
import kotlinx.io._UtilKt;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import yc.a;

/* JADX INFO: loaded from: classes10.dex */
public final class UnsafeBufferOperations {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UnsafeBufferOperations f79207a = new UnsafeBufferOperations();

    private UnsafeBufferOperations() {
    }

    public static /* synthetic */ void moveToTail$default(UnsafeBufferOperations unsafeBufferOperations, Buffer buffer, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = bArr.length;
        }
        unsafeBufferOperations.moveToTail(buffer, bArr, i10, i11);
    }

    public final void forEachSegment(@NotNull Buffer buffer, @NotNull p action) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(action, "action");
        for (Segment head = buffer.getHead(); head != null; head = head.getNext()) {
            action.invoke(UnsafeBufferOperationsKt.f79208a, head);
        }
    }

    public final int getMaxSafeWriteCapacity() {
        return 8192;
    }

    public final void iterate(@NotNull Buffer buffer, @NotNull p iterationAction) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(iterationAction, "iterationAction");
        iterationAction.invoke(UnsafeBufferOperationsKt.f79210c, buffer.getHead());
    }

    public final void moveToTail(@NotNull Buffer buffer, @NotNull byte[] bytes, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        _UtilKt.checkBounds(bytes.length, i10, i11);
        Segment segmentNew$kotlinx_io_core = Segment.f79165h.new$kotlinx_io_core(bytes, i10, i11, a.f83449a, false);
        Segment tail = buffer.getTail();
        if (tail == null) {
            buffer.setHead(segmentNew$kotlinx_io_core);
            buffer.setTail(segmentNew$kotlinx_io_core);
        } else {
            buffer.setTail(tail.push$kotlinx_io_core(segmentNew$kotlinx_io_core));
        }
        buffer.setSizeMut(buffer.getSizeMut() + ((long) (i11 - i10)));
    }

    public final int readFromHead(@NotNull Buffer buffer, @NotNull q readAction) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(readAction, "readAction");
        if (buffer.exhausted()) {
            throw new IllegalArgumentException("Buffer is empty");
        }
        Segment head = buffer.getHead();
        Intrinsics.checkNotNull(head);
        int iIntValue = ((Number) readAction.invoke(head.dataAsByteArray(true), Integer.valueOf(head.getPos()), Integer.valueOf(head.getLimit()))).intValue();
        if (iIntValue != 0) {
            if (iIntValue < 0) {
                throw new IllegalStateException("Returned negative read bytes count");
            }
            if (iIntValue > head.getSize()) {
                throw new IllegalStateException("Returned too many bytes");
            }
            buffer.skip(iIntValue);
        }
        return iIntValue;
    }

    public final int writeToTail(@NotNull Buffer buffer, int i10, @NotNull q writeAction) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(writeAction, "writeAction");
        Segment segmentWritableSegment = buffer.writableSegment(i10);
        byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
        int iIntValue = ((Number) writeAction.invoke(bArrDataAsByteArray, Integer.valueOf(segmentWritableSegment.getLimit()), Integer.valueOf(bArrDataAsByteArray.length))).intValue();
        if (iIntValue == i10) {
            segmentWritableSegment.writeBackData(bArrDataAsByteArray, iIntValue);
            segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iIntValue);
            buffer.setSizeMut(buffer.getSizeMut() + ((long) iIntValue));
            return iIntValue;
        }
        if (iIntValue < 0 || iIntValue > segmentWritableSegment.getRemainingCapacity()) {
            throw new IllegalStateException(("Invalid number of bytes written: " + iIntValue + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
        }
        if (iIntValue == 0) {
            if (SegmentKt.isEmpty(segmentWritableSegment)) {
                buffer.recycleTail();
            }
            return iIntValue;
        }
        segmentWritableSegment.writeBackData(bArrDataAsByteArray, iIntValue);
        segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iIntValue);
        buffer.setSizeMut(buffer.getSizeMut() + ((long) iIntValue));
        return iIntValue;
    }

    public final void iterate(@NotNull Buffer buffer, long j10, @NotNull q iterationAction) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(iterationAction, "iterationAction");
        long j11 = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("Offset must be non-negative: " + j10).toString());
        }
        if (j10 >= buffer.getSize()) {
            throw new IndexOutOfBoundsException("Offset should be less than buffer's size (" + buffer.getSize() + "): " + j10);
        }
        if (buffer.getHead() == null) {
            iterationAction.invoke(UnsafeBufferOperationsKt.f79210c, null, -1L);
            return;
        }
        if (buffer.getSize() - j10 >= j10) {
            Segment head = buffer.getHead();
            while (head != null) {
                long limit = ((long) (head.getLimit() - head.getPos())) + j11;
                if (limit > j10) {
                    break;
                }
                head = head.getNext();
                j11 = limit;
            }
            iterationAction.invoke(UnsafeBufferOperationsKt.f79210c, head, Long.valueOf(j11));
            return;
        }
        Segment tail = buffer.getTail();
        long size = buffer.getSize();
        while (tail != null && size > j10) {
            size -= (long) (tail.getLimit() - tail.getPos());
            if (size <= j10) {
                break;
            } else {
                tail = tail.getPrev();
            }
        }
        iterationAction.invoke(UnsafeBufferOperationsKt.f79210c, tail, Long.valueOf(size));
    }

    public final int readFromHead(@NotNull Buffer buffer, @NotNull p readAction) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(readAction, "readAction");
        if (!buffer.exhausted()) {
            Segment head = buffer.getHead();
            Intrinsics.checkNotNull(head);
            int iIntValue = ((Number) readAction.invoke(UnsafeBufferOperationsKt.f79208a, head)).intValue();
            if (iIntValue != 0) {
                if (iIntValue >= 0) {
                    if (iIntValue <= head.getSize()) {
                        buffer.skip(iIntValue);
                    } else {
                        throw new IllegalStateException("Returned too many bytes");
                    }
                } else {
                    throw new IllegalStateException("Returned negative read bytes count");
                }
            }
            return iIntValue;
        }
        throw new IllegalArgumentException("Buffer is empty");
    }

    public final int writeToTail(@NotNull Buffer buffer, int i10, @NotNull p writeAction) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(writeAction, "writeAction");
        Segment segmentWritableSegment = buffer.writableSegment(i10);
        int iIntValue = ((Number) writeAction.invoke(UnsafeBufferOperationsKt.f79209b, segmentWritableSegment)).intValue();
        if (iIntValue == i10) {
            segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iIntValue);
            buffer.setSizeMut(buffer.getSizeMut() + ((long) iIntValue));
            return iIntValue;
        }
        if (iIntValue < 0 || iIntValue > segmentWritableSegment.getRemainingCapacity()) {
            throw new IllegalStateException(("Invalid number of bytes written: " + iIntValue + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
        }
        if (iIntValue != 0) {
            segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iIntValue);
            buffer.setSizeMut(buffer.getSizeMut() + ((long) iIntValue));
            return iIntValue;
        }
        if (SegmentKt.isEmpty(segmentWritableSegment)) {
            buffer.recycleTail();
        }
        return iIntValue;
    }
}
