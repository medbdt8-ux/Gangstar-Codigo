package kotlinx.io;

import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.bytestring.ByteString;
import kotlinx.io.bytestring.ByteStringKt;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteStringsKt {
    public static final long indexOf(@NotNull Source source, @NotNull ByteString byteString, long j10) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        long jMax = Math.max(0L, j10);
        if (ByteStringKt.isEmpty(byteString)) {
            source.request(jMax);
            return Math.min(jMax, source.getBuffer().getSize());
        }
        while (source.request(((long) byteString.getSize()) + jMax)) {
            long jIndexOf = indexOf(source.getBuffer(), byteString, jMax);
            if (jIndexOf >= 0) {
                return jIndexOf;
            }
            jMax = (source.getBuffer().getSize() - ((long) byteString.getSize())) + 1;
        }
        return -1L;
    }

    public static /* synthetic */ long indexOf$default(Source source, ByteString byteString, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        return indexOf(source, byteString, j10);
    }

    @NotNull
    public static final ByteString readByteString(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return zc.a.f83644a.wrapUnsafe(SourcesKt.readByteArray(source));
    }

    public static final void write(@NotNull Sink sink, @NotNull ByteString byteString, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        _UtilKt.checkBounds(byteString.getSize(), i10, i11);
        if (i11 == i10) {
            return;
        }
        Buffer buffer = sink.getBuffer();
        zc.a aVar = zc.a.f83644a;
        byte[] backingArrayReference = byteString.getBackingArrayReference();
        while (i10 < i11) {
            UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
            Segment segmentWritableSegment = buffer.writableSegment(1);
            byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
            int limit = segmentWritableSegment.getLimit();
            int iMin = Math.min(i11 - i10, bArrDataAsByteArray.length - limit);
            int i12 = i10 + iMin;
            n.copyInto(backingArrayReference, bArrDataAsByteArray, limit, i10, i12);
            if (iMin == 1) {
                segmentWritableSegment.writeBackData(bArrDataAsByteArray, iMin);
                segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iMin);
                buffer.setSizeMut(buffer.getSizeMut() + ((long) iMin));
            } else {
                if (iMin < 0 || iMin > segmentWritableSegment.getRemainingCapacity()) {
                    throw new IllegalStateException(("Invalid number of bytes written: " + iMin + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
                }
                if (iMin != 0) {
                    segmentWritableSegment.writeBackData(bArrDataAsByteArray, iMin);
                    segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iMin);
                    buffer.setSizeMut(buffer.getSizeMut() + ((long) iMin));
                } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                    buffer.recycleTail();
                }
            }
            i10 = i12;
        }
        sink.hintEmit();
    }

    public static /* synthetic */ void write$default(Sink sink, ByteString byteString, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = byteString.getSize();
        }
        write(sink, byteString, i10, i11);
    }

    public static /* synthetic */ long indexOf$default(Buffer buffer, ByteString byteString, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        return indexOf(buffer, byteString, j10);
    }

    @NotNull
    public static final ByteString readByteString(@NotNull Source source, int i10) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return zc.a.f83644a.wrapUnsafe(SourcesKt.readByteArray(source, i10));
    }

    public static final long indexOf(@NotNull Buffer buffer, @NotNull ByteString byteString, long j10) {
        long j11;
        long j12;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        long size = 0;
        long jMax = Math.max(0L, Math.min(j10, buffer.getSize()));
        if (ByteStringKt.isEmpty(byteString)) {
            return jMax;
        }
        if (jMax > buffer.getSize() - ((long) byteString.getSize())) {
            return -1L;
        }
        zc.a aVar = zc.a.f83644a;
        byte[] backingArrayReference = byteString.getBackingArrayReference();
        if (buffer.getHead() == null) {
            return -1L;
        }
        if (buffer.getSize() - jMax < jMax) {
            Segment tail = buffer.getTail();
            long size2 = buffer.getSize();
            while (tail != null && size2 > jMax) {
                size2 -= (long) (tail.getLimit() - tail.getPos());
                if (size2 <= jMax) {
                    break;
                }
                tail = tail.getPrev();
            }
            if (size2 == -1) {
                return -1L;
            }
            do {
                Intrinsics.checkNotNull(tail);
                int iMax = Math.max((int) (jMax - size2), 0);
                int iIndexOfBytesInbound = SegmentKt.indexOfBytesInbound(tail, backingArrayReference, iMax);
                if (iIndexOfBytesInbound == -1) {
                    int iIndexOfBytesOutbound = SegmentKt.indexOfBytesOutbound(tail, backingArrayReference, Math.max(iMax, (tail.getSize() - backingArrayReference.length) + 1));
                    if (iIndexOfBytesOutbound == -1) {
                        size2 += (long) tail.getSize();
                        tail = tail.getNext();
                        if (tail == null) {
                            break;
                        }
                    } else {
                        j12 = iIndexOfBytesOutbound;
                    }
                } else {
                    j12 = iIndexOfBytesInbound;
                }
                return size2 + j12;
            } while (((long) byteString.getSize()) + size2 <= buffer.getSize());
            return -1L;
        }
        Segment head = buffer.getHead();
        while (head != null) {
            long limit = ((long) (head.getLimit() - head.getPos())) + size;
            if (limit > jMax) {
                break;
            }
            head = head.getNext();
            size = limit;
        }
        if (size == -1) {
            return -1L;
        }
        do {
            Intrinsics.checkNotNull(head);
            int iMax2 = Math.max((int) (jMax - size), 0);
            int iIndexOfBytesInbound2 = SegmentKt.indexOfBytesInbound(head, backingArrayReference, iMax2);
            if (iIndexOfBytesInbound2 == -1) {
                int iIndexOfBytesOutbound2 = SegmentKt.indexOfBytesOutbound(head, backingArrayReference, Math.max(iMax2, (head.getSize() - backingArrayReference.length) + 1));
                if (iIndexOfBytesOutbound2 == -1) {
                    size += (long) head.getSize();
                    head = head.getNext();
                    if (head == null) {
                        break;
                    }
                } else {
                    j11 = iIndexOfBytesOutbound2;
                }
            } else {
                j11 = iIndexOfBytesInbound2;
            }
            return size + j11;
        } while (((long) byteString.getSize()) + size <= buffer.getSize());
        return -1L;
    }
}
