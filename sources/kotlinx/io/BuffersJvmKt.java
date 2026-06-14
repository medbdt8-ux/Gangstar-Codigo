package kotlinx.io;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import kotlinx.io.unsafe.UnsafeBufferOperationsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BuffersJvmKt {

    public static final class a implements ByteChannel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Buffer f79158a;

        a(Buffer buffer) {
            this.f79158a = buffer;
        }

        @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.nio.channels.Channel
        public boolean isOpen() {
            return true;
        }

        @Override // java.nio.channels.ReadableByteChannel
        public int read(ByteBuffer sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return BuffersJvmKt.readAtMostTo(this.f79158a, sink);
        }

        @Override // java.nio.channels.WritableByteChannel
        public int write(ByteBuffer source) {
            Intrinsics.checkNotNullParameter(source, "source");
            long size = this.f79158a.getSize();
            BuffersJvmKt.transferFrom(this.f79158a, source);
            return (int) (this.f79158a.getSize() - size);
        }
    }

    private static final void a(Buffer buffer, InputStream inputStream, long j10, boolean z10) throws IOException {
        long j11 = j10;
        boolean z11 = false;
        while (!z11) {
            if (j11 <= 0 && !z10) {
                return;
            }
            UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
            Segment segmentWritableSegment = buffer.writableSegment(1);
            byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
            int i10 = inputStream.read(bArrDataAsByteArray, segmentWritableSegment.getLimit(), (int) Math.min(j11, bArrDataAsByteArray.length - r7));
            if (i10 != -1) {
                j11 -= (long) i10;
            } else {
                if (!z10) {
                    throw new EOFException("Stream exhausted before " + j10 + " bytes were read.");
                }
                i10 = 0;
                z11 = true;
            }
            if (i10 == 1) {
                segmentWritableSegment.writeBackData(bArrDataAsByteArray, i10);
                segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i10);
                buffer.setSizeMut(buffer.getSizeMut() + ((long) i10));
            } else {
                if (i10 < 0 || i10 > segmentWritableSegment.getRemainingCapacity()) {
                    throw new IllegalStateException(("Invalid number of bytes written: " + i10 + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
                }
                if (i10 != 0) {
                    segmentWritableSegment.writeBackData(bArrDataAsByteArray, i10);
                    segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i10);
                    buffer.setSizeMut(buffer.getSizeMut() + ((long) i10));
                } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                    buffer.recycleTail();
                }
            }
        }
    }

    @NotNull
    public static final ByteChannel asByteChannel(@NotNull Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        return new a(buffer);
    }

    public static final void copyTo(@NotNull Buffer buffer, @NotNull OutputStream out, long j10, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        _UtilKt.checkBounds(buffer.getSize(), j10, j11);
        if (j10 == j11) {
            return;
        }
        long j12 = j11 - j10;
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        if (j10 < 0) {
            throw new IllegalArgumentException(("Offset must be non-negative: " + j10).toString());
        }
        if (j10 >= buffer.getSize()) {
            throw new IndexOutOfBoundsException("Offset should be less than buffer's size (" + buffer.getSize() + "): " + j10);
        }
        if (buffer.getHead() == null) {
            bd.a aVar = UnsafeBufferOperationsKt.f79210c;
            Segment next = null;
            Intrinsics.checkNotNull(null);
            int i10 = (int) (j10 - (-1));
            while (j12 > 0) {
                byte[] bArrDataAsByteArray = next.dataAsByteArray(true);
                int pos = next.getPos();
                int iMin = (int) Math.min((next.getLimit() - pos) - i10, j12);
                out.write(bArrDataAsByteArray, pos + i10, iMin);
                j12 -= (long) iMin;
                next = aVar.next(next);
                if (next == null) {
                    return;
                } else {
                    i10 = 0;
                }
            }
            return;
        }
        if (buffer.getSize() - j10 < j10) {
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
            bd.a aVar2 = UnsafeBufferOperationsKt.f79210c;
            Intrinsics.checkNotNull(tail);
            int i11 = (int) (j10 - size);
            while (j12 > 0) {
                byte[] bArrDataAsByteArray2 = tail.dataAsByteArray(true);
                int pos2 = tail.getPos();
                int iMin2 = (int) Math.min((tail.getLimit() - pos2) - i11, j12);
                out.write(bArrDataAsByteArray2, pos2 + i11, iMin2);
                j12 -= (long) iMin2;
                tail = aVar2.next(tail);
                if (tail == null) {
                    return;
                } else {
                    i11 = 0;
                }
            }
            return;
        }
        Segment head = buffer.getHead();
        long j13 = 0;
        while (head != null) {
            long limit = ((long) (head.getLimit() - head.getPos())) + j13;
            if (limit > j10) {
                break;
            }
            head = head.getNext();
            j13 = limit;
        }
        bd.a aVar3 = UnsafeBufferOperationsKt.f79210c;
        Intrinsics.checkNotNull(head);
        int i12 = (int) (j10 - j13);
        while (j12 > 0) {
            byte[] bArrDataAsByteArray3 = head.dataAsByteArray(true);
            int pos3 = head.getPos();
            int iMin3 = (int) Math.min((head.getLimit() - pos3) - i12, j12);
            out.write(bArrDataAsByteArray3, pos3 + i12, iMin3);
            j12 -= (long) iMin3;
            head = aVar3.next(head);
            if (head == null) {
                return;
            } else {
                i12 = 0;
            }
        }
    }

    public static /* synthetic */ void copyTo$default(Buffer buffer, OutputStream outputStream, long j10, long j11, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = buffer.getSize();
        }
        copyTo(buffer, outputStream, j12, j11);
    }

    public static final int readAtMostTo(@NotNull Buffer buffer, @NotNull ByteBuffer sink) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (buffer.exhausted()) {
            return -1;
        }
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        if (buffer.exhausted()) {
            throw new IllegalArgumentException("Buffer is empty");
        }
        Segment head = buffer.getHead();
        Intrinsics.checkNotNull(head);
        byte[] bArrDataAsByteArray = head.dataAsByteArray(true);
        int pos = head.getPos();
        int iMin = Math.min(sink.remaining(), head.getLimit() - pos);
        sink.put(bArrDataAsByteArray, pos, iMin);
        if (iMin != 0) {
            if (iMin < 0) {
                throw new IllegalStateException("Returned negative read bytes count");
            }
            if (iMin > head.getSize()) {
                throw new IllegalStateException("Returned too many bytes");
            }
            buffer.skip(iMin);
        }
        return iMin;
    }

    public static final void readTo(@NotNull Buffer buffer, @NotNull OutputStream out, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        _UtilKt.checkOffsetAndCount(buffer.getSize(), 0L, j10);
        while (j10 > 0) {
            UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
            if (buffer.exhausted()) {
                throw new IllegalArgumentException("Buffer is empty");
            }
            Segment head = buffer.getHead();
            Intrinsics.checkNotNull(head);
            byte[] bArrDataAsByteArray = head.dataAsByteArray(true);
            int pos = head.getPos();
            int iMin = (int) Math.min(j10, head.getLimit() - pos);
            out.write(bArrDataAsByteArray, pos, iMin);
            long j11 = iMin;
            j10 -= j11;
            if (iMin != 0) {
                if (iMin < 0) {
                    throw new IllegalStateException("Returned negative read bytes count");
                }
                if (iMin > head.getSize()) {
                    throw new IllegalStateException("Returned too many bytes");
                }
                buffer.skip(j11);
            }
        }
    }

    public static /* synthetic */ void readTo$default(Buffer buffer, OutputStream outputStream, long j10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = buffer.getSize();
        }
        readTo(buffer, outputStream, j10);
    }

    @NotNull
    public static final Buffer transferFrom(@NotNull Buffer buffer, @NotNull InputStream input) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        a(buffer, input, Long.MAX_VALUE, true);
        return buffer;
    }

    @NotNull
    public static final Buffer write(@NotNull Buffer buffer, @NotNull InputStream input, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        if (j10 >= 0) {
            a(buffer, input, j10, false);
            return buffer;
        }
        throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
    }

    @NotNull
    public static final Buffer transferFrom(@NotNull Buffer buffer, @NotNull ByteBuffer source) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        while (iRemaining > 0) {
            UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
            Segment segmentWritableSegment = buffer.writableSegment(1);
            byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
            int limit = segmentWritableSegment.getLimit();
            int iMin = Math.min(iRemaining, bArrDataAsByteArray.length - limit);
            source.get(bArrDataAsByteArray, limit, iMin);
            iRemaining -= iMin;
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
        }
        return buffer;
    }
}
