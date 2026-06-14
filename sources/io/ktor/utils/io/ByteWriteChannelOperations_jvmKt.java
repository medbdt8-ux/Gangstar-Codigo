package io.ktor.utils.io;

import io.ktor.utils.io.core.OutputArraysJVMKt;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.SegmentKt;
import kotlinx.io.SinksJvmKt;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteWriteChannelOperations_jvmKt {
    @Nullable
    public static final Object write(@NotNull ByteWriteChannel byteWriteChannel, int i10, @NotNull l lVar, @NotNull jc.c<? super m> cVar) {
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        Buffer buffer = byteWriteChannel.getWriteBuffer().getBuffer();
        Segment segmentWritableSegment = buffer.writableSegment(i10);
        byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
        int limit = segmentWritableSegment.getLimit();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDataAsByteArray, limit, bArrDataAsByteArray.length - limit);
        Intrinsics.checkNotNull(byteBufferWrap);
        lVar.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - limit;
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
        Object objFlush = byteWriteChannel.flush(cVar);
        return objFlush == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlush : m.f77947a;
    }

    public static /* synthetic */ Object write$default(ByteWriteChannel byteWriteChannel, int i10, l lVar, jc.c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        return write(byteWriteChannel, i10, lVar, cVar);
    }

    public static final int writeAvailable(@NotNull ByteWriteChannel byteWriteChannel, int i10, @NotNull l block) {
        Intrinsics.checkNotNullParameter(byteWriteChannel, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (i10 <= 0) {
            throw new IllegalArgumentException("min should be positive");
        }
        if (i10 > 1048576) {
            throw new IllegalArgumentException(("Min(" + i10 + ") shouldn't be greater than 1048576").toString());
        }
        if (byteWriteChannel.isClosedForWrite()) {
            return -1;
        }
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        Buffer buffer = byteWriteChannel.getWriteBuffer().getBuffer();
        Segment segmentWritableSegment = buffer.writableSegment(i10);
        byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
        int limit = segmentWritableSegment.getLimit();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDataAsByteArray, limit, bArrDataAsByteArray.length - limit);
        Intrinsics.checkNotNull(byteBufferWrap);
        block.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - limit;
        int iPosition2 = byteBufferWrap.position() - limit;
        if (iPosition2 == i10) {
            segmentWritableSegment.writeBackData(bArrDataAsByteArray, iPosition2);
            segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iPosition2);
            buffer.setSizeMut(buffer.getSizeMut() + ((long) iPosition2));
        } else {
            if (iPosition2 < 0 || iPosition2 > segmentWritableSegment.getRemainingCapacity()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + iPosition2 + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
            }
            if (iPosition2 != 0) {
                segmentWritableSegment.writeBackData(bArrDataAsByteArray, iPosition2);
                segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iPosition2);
                buffer.setSizeMut(buffer.getSizeMut() + ((long) iPosition2));
            } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                buffer.recycleTail();
            }
        }
        return iPosition;
    }

    public static /* synthetic */ int writeAvailable$default(ByteWriteChannel byteWriteChannel, int i10, l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        return writeAvailable(byteWriteChannel, i10, lVar);
    }

    @Nullable
    public static final Object writeByteBuffer(@NotNull ByteWriteChannel byteWriteChannel, @NotNull ByteBuffer byteBuffer, @NotNull jc.c<? super m> cVar) {
        OutputArraysJVMKt.writeByteBuffer(byteWriteChannel.getWriteBuffer(), byteBuffer);
        Object objFlush = byteWriteChannel.flush(cVar);
        return objFlush == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlush : m.f77947a;
    }

    @Nullable
    public static final Object writeFully(@NotNull ByteWriteChannel byteWriteChannel, @NotNull ByteBuffer byteBuffer, @NotNull jc.c<? super m> cVar) {
        OutputArraysJVMKt.writeByteBuffer(byteWriteChannel.getWriteBuffer(), byteBuffer);
        Object objFlush = byteWriteChannel.flush(cVar);
        return objFlush == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlush : m.f77947a;
    }

    public static final void writeAvailable(@NotNull ByteWriteChannel byteWriteChannel, @NotNull ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(byteWriteChannel, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        SinksJvmKt.write(byteWriteChannel.getWriteBuffer(), buffer);
    }
}
