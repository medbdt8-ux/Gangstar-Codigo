package kotlinx.io;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.bytestring.ByteString;
import kotlinx.io.bytestring.ByteStringBuilder;
import kotlinx.io.bytestring.ByteStringKt;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import kotlinx.io.unsafe.UnsafeBufferOperationsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BuffersKt {
    public static final long indexOf(@NotNull Buffer buffer, byte b10, long j10, long j11) {
        long size;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        long jMin = Math.min(j11, buffer.getSize());
        _UtilKt.checkBounds(buffer.getSize(), j10, jMin);
        if (j10 == jMin || buffer.getHead() == null) {
            return -1L;
        }
        if (buffer.getSize() - j10 < j10) {
            Segment tail = buffer.getTail();
            size = buffer.getSize();
            while (tail != null && size > j10) {
                size -= (long) (tail.getLimit() - tail.getPos());
                if (size <= j10) {
                    break;
                }
                tail = tail.getPrev();
            }
            if (size == -1) {
                return -1L;
            }
            while (jMin > size) {
                Intrinsics.checkNotNull(tail);
                iIndexOf = SegmentKt.indexOf(tail, b10, Math.max((int) (j10 - size), 0), Math.min(tail.getSize(), (int) (jMin - size)));
                if (iIndexOf == -1) {
                    size += (long) tail.getSize();
                    tail = tail.getNext();
                    if (tail == null || size >= jMin) {
                        return -1L;
                    }
                }
            }
            throw new IllegalStateException("Check failed.");
        }
        Segment head = buffer.getHead();
        size = 0;
        while (head != null) {
            long limit = ((long) (head.getLimit() - head.getPos())) + size;
            if (limit > j10) {
                break;
            }
            head = head.getNext();
            size = limit;
        }
        if (size == -1) {
            return -1L;
        }
        while (jMin > size) {
            Intrinsics.checkNotNull(head);
            iIndexOf = SegmentKt.indexOf(head, b10, Math.max((int) (j10 - size), 0), Math.min(head.getSize(), (int) (jMin - size)));
            if (iIndexOf == -1) {
                size += (long) head.getSize();
                head = head.getNext();
                if (head == null || size >= jMin) {
                    return -1L;
                }
            }
        }
        throw new IllegalStateException("Check failed.");
        return size + ((long) iIndexOf);
    }

    public static /* synthetic */ long indexOf$default(Buffer buffer, byte b10, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = buffer.getSize();
        }
        return indexOf(buffer, b10, j12, j11);
    }

    @NotNull
    public static final ByteString snapshot(@NotNull Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.getSize() == 0) {
            return ByteStringKt.ByteString();
        }
        if (buffer.getSize() > 2147483647L) {
            throw new IllegalStateException(("Buffer is too long (" + buffer.getSize() + ") to be converted into a byte string.").toString());
        }
        ByteStringBuilder byteStringBuilder = new ByteStringBuilder((int) buffer.getSize());
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        for (Segment head = buffer.getHead(); head != null; head = head.getNext()) {
            bd.b unused = UnsafeBufferOperationsKt.f79208a;
            byteStringBuilder.append(head.dataAsByteArray(true), head.getPos(), head.getLimit());
        }
        return byteStringBuilder.toByteString();
    }
}
