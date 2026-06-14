package kotlinx.io;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import kotlinx.io.unsafe.UnsafeBufferOperationsKt;
import org.jetbrains.annotations.NotNull;
import yc.d;

/* JADX INFO: loaded from: classes10.dex */
public final class Buffer implements Source, Sink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Segment f79155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Segment f79156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f79157c;

    public static /* synthetic */ void copyTo$default(Buffer buffer, Buffer buffer2, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = buffer.getSize();
        }
        buffer.copyTo(buffer2, j12, j11);
    }

    private final Void f(long j10) throws EOFException {
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + getSize() + ", required: " + j10 + ')');
    }

    public static /* synthetic */ void getBuffer$annotations() {
    }

    public static /* synthetic */ void getHead$annotations() {
    }

    public static /* synthetic */ void getSizeMut$annotations() {
    }

    public static /* synthetic */ void getTail$annotations() {
    }

    public final void clear() throws EOFException {
        skip(getSize());
    }

    @Override // kotlinx.io.Source, yc.d, java.lang.AutoCloseable
    public void close() {
    }

    public final long completeSegmentByteCount$kotlinx_io_core() {
        long size = getSize();
        if (size == 0) {
            return 0L;
        }
        Segment segment = this.f79156b;
        Intrinsics.checkNotNull(segment);
        return (segment.getLimit() >= 8192 || !segment.f79170e) ? size : size - ((long) (segment.getLimit() - segment.getPos()));
    }

    @NotNull
    public final Buffer copy() {
        Buffer buffer = new Buffer();
        if (getSize() == 0) {
            return buffer;
        }
        Segment segment = this.f79155a;
        Intrinsics.checkNotNull(segment);
        Segment segmentSharedCopy$kotlinx_io_core = segment.sharedCopy$kotlinx_io_core();
        buffer.f79155a = segmentSharedCopy$kotlinx_io_core;
        buffer.f79156b = segmentSharedCopy$kotlinx_io_core;
        for (Segment next = segment.getNext(); next != null; next = next.getNext()) {
            Segment segment2 = buffer.f79156b;
            Intrinsics.checkNotNull(segment2);
            buffer.f79156b = segment2.push$kotlinx_io_core(next.sharedCopy$kotlinx_io_core());
        }
        buffer.f79157c = getSize();
        return buffer;
    }

    public final void copyTo(@NotNull Buffer out, long j10, long j11) {
        Intrinsics.checkNotNullParameter(out, "out");
        _UtilKt.checkBounds(getSize(), j10, j11);
        if (j10 == j11) {
            return;
        }
        long limit = j11 - j10;
        out.f79157c += limit;
        Segment next = this.f79155a;
        while (true) {
            Intrinsics.checkNotNull(next);
            if (j10 < next.getLimit() - next.getPos()) {
                break;
            }
            j10 -= (long) (next.getLimit() - next.getPos());
            next = next.getNext();
        }
        while (limit > 0) {
            Intrinsics.checkNotNull(next);
            Segment segmentSharedCopy$kotlinx_io_core = next.sharedCopy$kotlinx_io_core();
            segmentSharedCopy$kotlinx_io_core.setPos(segmentSharedCopy$kotlinx_io_core.getPos() + ((int) j10));
            segmentSharedCopy$kotlinx_io_core.setLimit(Math.min(segmentSharedCopy$kotlinx_io_core.getPos() + ((int) limit), segmentSharedCopy$kotlinx_io_core.getLimit()));
            if (out.getHead() == null) {
                out.setHead(segmentSharedCopy$kotlinx_io_core);
                out.setTail(segmentSharedCopy$kotlinx_io_core);
            } else {
                Segment tail = out.getTail();
                Intrinsics.checkNotNull(tail);
                out.setTail(tail.push$kotlinx_io_core(segmentSharedCopy$kotlinx_io_core));
            }
            limit -= (long) (segmentSharedCopy$kotlinx_io_core.getLimit() - segmentSharedCopy$kotlinx_io_core.getPos());
            next = next.getNext();
            j10 = 0;
        }
    }

    @Override // kotlinx.io.Sink
    public void emit() {
    }

    @Override // kotlinx.io.Source
    public boolean exhausted() {
        return getSize() == 0;
    }

    @Override // kotlinx.io.Sink, yc.c, java.io.Flushable
    public void flush() {
    }

    public final byte get(long j10) {
        long j11 = 0;
        if (j10 < 0 || j10 >= getSize()) {
            throw new IndexOutOfBoundsException("position (" + j10 + ") is not within the range [0..size(" + getSize() + "))");
        }
        if (j10 == 0) {
            Segment segment = this.f79155a;
            Intrinsics.checkNotNull(segment);
            return segment.getUnchecked$kotlinx_io_core(0);
        }
        if (getHead() == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        if (getSize() - j10 >= j10) {
            Segment head = getHead();
            while (head != null) {
                long limit = ((long) (head.getLimit() - head.getPos())) + j11;
                if (limit > j10) {
                    break;
                }
                head = head.getNext();
                j11 = limit;
            }
            Intrinsics.checkNotNull(head);
            return head.getUnchecked$kotlinx_io_core((int) (j10 - j11));
        }
        Segment tail = getTail();
        long size = getSize();
        while (tail != null && size > j10) {
            size -= (long) (tail.getLimit() - tail.getPos());
            if (size <= j10) {
                break;
            }
            tail = tail.getPrev();
        }
        Intrinsics.checkNotNull(tail);
        return tail.getUnchecked$kotlinx_io_core((int) (j10 - size));
    }

    @Override // kotlinx.io.Source, kotlinx.io.Sink
    @NotNull
    public Buffer getBuffer() {
        return this;
    }

    public final /* synthetic */ Segment getHead() {
        return this.f79155a;
    }

    public final long getSize() {
        return this.f79157c;
    }

    public final /* synthetic */ long getSizeMut() {
        return this.f79157c;
    }

    public final /* synthetic */ Segment getTail() {
        return this.f79156b;
    }

    @Override // kotlinx.io.Sink
    public void hintEmit() {
    }

    @Override // kotlinx.io.Source
    @NotNull
    public Source peek() {
        return CoreKt.buffered(new yc.b(this));
    }

    @Override // kotlinx.io.Source
    public int readAtMostTo(@NotNull byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        _UtilKt.checkBounds(sink.length, i10, i11);
        Segment segment = this.f79155a;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i11 - i10, segment.getSize());
        segment.readTo$kotlinx_io_core(sink, i10, i10 + iMin);
        this.f79157c -= (long) iMin;
        if (SegmentKt.isEmpty(segment)) {
            recycleHead$kotlinx_io_core();
        }
        return iMin;
    }

    @Override // kotlinx.io.Source
    public byte readByte() throws EOFException {
        Segment segment = this.f79155a;
        if (segment == null) {
            f(1L);
            throw new KotlinNothingValueException();
        }
        int size = segment.getSize();
        if (size == 0) {
            recycleHead$kotlinx_io_core();
            return readByte();
        }
        byte byte$kotlinx_io_core = segment.readByte$kotlinx_io_core();
        this.f79157c--;
        if (size == 1) {
            recycleHead$kotlinx_io_core();
        }
        return byte$kotlinx_io_core;
    }

    @Override // kotlinx.io.Source
    public int readInt() throws EOFException {
        Segment segment = this.f79155a;
        if (segment == null) {
            f(4L);
            throw new KotlinNothingValueException();
        }
        int size = segment.getSize();
        if (size < 4) {
            require(4L);
            if (size != 0) {
                return (readShort() << 16) | (readShort() & 65535);
            }
            recycleHead$kotlinx_io_core();
            return readInt();
        }
        int int$kotlinx_io_core = segment.readInt$kotlinx_io_core();
        this.f79157c -= 4;
        if (size == 4) {
            recycleHead$kotlinx_io_core();
        }
        return int$kotlinx_io_core;
    }

    @Override // kotlinx.io.Source
    public long readLong() throws EOFException {
        Segment segment = this.f79155a;
        if (segment == null) {
            f(8L);
            throw new KotlinNothingValueException();
        }
        int size = segment.getSize();
        if (size < 8) {
            require(8L);
            if (size != 0) {
                return (((long) readInt()) << 32) | (((long) readInt()) & 4294967295L);
            }
            recycleHead$kotlinx_io_core();
            return readLong();
        }
        long long$kotlinx_io_core = segment.readLong$kotlinx_io_core();
        this.f79157c -= 8;
        if (size == 8) {
            recycleHead$kotlinx_io_core();
        }
        return long$kotlinx_io_core;
    }

    @Override // kotlinx.io.Source
    public short readShort() throws EOFException {
        Segment segment = this.f79155a;
        if (segment == null) {
            f(2L);
            throw new KotlinNothingValueException();
        }
        int size = segment.getSize();
        if (size < 2) {
            require(2L);
            if (size != 0) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            recycleHead$kotlinx_io_core();
            return readShort();
        }
        short short$kotlinx_io_core = segment.readShort$kotlinx_io_core();
        this.f79157c -= 2;
        if (size == 2) {
            recycleHead$kotlinx_io_core();
        }
        return short$kotlinx_io_core;
    }

    @Override // kotlinx.io.Source
    public void readTo(@NotNull yc.c sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
        }
        if (getSize() >= j10) {
            sink.write(this, j10);
            return;
        }
        sink.write(this, getSize());
        throw new EOFException("Buffer exhausted before writing " + j10 + " bytes. Only " + getSize() + " bytes were written.");
    }

    public final void recycleHead$kotlinx_io_core() {
        Segment segment = this.f79155a;
        Intrinsics.checkNotNull(segment);
        Segment next = segment.getNext();
        this.f79155a = next;
        if (next == null) {
            this.f79156b = null;
        } else {
            next.setPrev(null);
        }
        segment.setNext(null);
        SegmentPool.recycle(segment);
    }

    public final /* synthetic */ void recycleTail() {
        Segment segment = this.f79156b;
        Intrinsics.checkNotNull(segment);
        Segment prev = segment.getPrev();
        this.f79156b = prev;
        if (prev == null) {
            this.f79155a = null;
        } else {
            prev.setNext(null);
        }
        segment.setPrev(null);
        SegmentPool.recycle(segment);
    }

    @Override // kotlinx.io.Source
    public boolean request(long j10) {
        if (j10 >= 0) {
            return getSize() >= j10;
        }
        throw new IllegalArgumentException(("byteCount: " + j10 + " < 0").toString());
    }

    @Override // kotlinx.io.Source
    public void require(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (getSize() >= j10) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + getSize() + ", required: " + j10 + ')');
    }

    public final /* synthetic */ void setHead(Segment segment) {
        this.f79155a = segment;
    }

    public final /* synthetic */ void setSizeMut(long j10) {
        this.f79157c = j10;
    }

    public final /* synthetic */ void setTail(Segment segment) {
        this.f79156b = segment;
    }

    @Override // kotlinx.io.Source
    public void skip(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
        }
        long j11 = j10;
        while (j11 > 0) {
            Segment segment = this.f79155a;
            if (segment == null) {
                throw new EOFException("Buffer exhausted before skipping " + j10 + " bytes.");
            }
            int iMin = (int) Math.min(j11, segment.getLimit() - segment.getPos());
            long j12 = iMin;
            this.f79157c -= j12;
            j11 -= j12;
            segment.setPos(segment.getPos() + iMin);
            if (segment.getPos() == segment.getLimit()) {
                recycleHead$kotlinx_io_core();
            }
        }
    }

    @NotNull
    public String toString() {
        if (getSize() == 0) {
            return "Buffer(size=0)";
        }
        long j10 = 64;
        int iMin = (int) Math.min(j10, getSize());
        StringBuilder sb2 = new StringBuilder((iMin * 2) + (getSize() > j10 ? 1 : 0));
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        int i10 = 0;
        for (Segment head = getHead(); head != null; head = head.getNext()) {
            bd.b bVar = UnsafeBufferOperationsKt.f79208a;
            int i11 = 0;
            while (i10 < iMin && i11 < head.getSize()) {
                int i12 = i11 + 1;
                byte unchecked = bVar.getUnchecked(head, i11);
                i10++;
                sb2.append(_UtilKt.getHEX_DIGIT_CHARS()[(unchecked >> 4) & 15]);
                sb2.append(_UtilKt.getHEX_DIGIT_CHARS()[unchecked & 15]);
                i11 = i12;
            }
        }
        if (getSize() > j10) {
            sb2.append((char) 8230);
        }
        return "Buffer(size=" + getSize() + " hex=" + ((Object) sb2) + ')';
    }

    @Override // kotlinx.io.Sink
    public long transferFrom(@NotNull d source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long atMostTo = source.readAtMostTo(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (atMostTo == -1) {
                return j10;
            }
            j10 += atMostTo;
        }
    }

    @Override // kotlinx.io.Source
    public long transferTo(@NotNull yc.c sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = getSize();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    public final /* synthetic */ Segment writableSegment(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException(("unexpected capacity (" + i10 + "), should be in range [1, 8192]").toString());
        }
        Segment segment = this.f79156b;
        if (segment == null) {
            Segment segmentTake = SegmentPool.take();
            this.f79155a = segmentTake;
            this.f79156b = segmentTake;
            return segmentTake;
        }
        Intrinsics.checkNotNull(segment);
        if (segment.getLimit() + i10 <= 8192 && segment.f79170e) {
            return segment;
        }
        Segment segmentPush$kotlinx_io_core = segment.push$kotlinx_io_core(SegmentPool.take());
        this.f79156b = segmentPush$kotlinx_io_core;
        return segmentPush$kotlinx_io_core;
    }

    @Override // kotlinx.io.Sink
    public void write(@NotNull byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        _UtilKt.checkBounds(source.length, i10, i11);
        int i12 = i10;
        while (i12 < i11) {
            Segment segmentWritableSegment = writableSegment(1);
            int iMin = Math.min(i11 - i12, segmentWritableSegment.getRemainingCapacity()) + i12;
            segmentWritableSegment.write$kotlinx_io_core(source, i12, iMin);
            i12 = iMin;
        }
        this.f79157c += (long) (i11 - i10);
    }

    @Override // kotlinx.io.Sink
    public void writeByte(byte b10) {
        writableSegment(1).writeByte$kotlinx_io_core(b10);
        this.f79157c++;
    }

    @Override // kotlinx.io.Sink
    public void writeInt(int i10) {
        writableSegment(4).writeInt$kotlinx_io_core(i10);
        this.f79157c += 4;
    }

    @Override // kotlinx.io.Sink
    public void writeLong(long j10) {
        writableSegment(8).writeLong$kotlinx_io_core(j10);
        this.f79157c += 8;
    }

    @Override // kotlinx.io.Sink
    public void writeShort(short s10) {
        writableSegment(2).writeShort$kotlinx_io_core(s10);
        this.f79157c += 2;
    }

    @Override // kotlinx.io.Sink
    public void write(@NotNull d source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
        }
        long j11 = j10;
        while (j11 > 0) {
            long atMostTo = source.readAtMostTo(this, j11);
            if (atMostTo == -1) {
                throw new EOFException("Source exhausted before reading " + j10 + " bytes. Only " + (j10 - j11) + " were read.");
            }
            j11 -= atMostTo;
        }
    }

    @Override // kotlinx.io.Source, yc.d
    public long readAtMostTo(@NotNull Buffer sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
        }
        if (getSize() == 0) {
            return -1L;
        }
        if (j10 > getSize()) {
            j10 = getSize();
        }
        sink.write(this, j10);
        return j10;
    }

    @Override // kotlinx.io.Sink, yc.c
    public void write(@NotNull Buffer source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != this) {
            _UtilKt.checkOffsetAndCount(source.f79157c, 0L, j10);
            while (j10 > 0) {
                Intrinsics.checkNotNull(source.f79155a);
                if (j10 < r0.getSize()) {
                    Segment segment = this.f79156b;
                    if (segment != null && segment.f79170e) {
                        if ((((long) segment.getLimit()) + j10) - ((long) (segment.getShared$kotlinx_io_core() ? 0 : segment.getPos())) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            Segment segment2 = source.f79155a;
                            Intrinsics.checkNotNull(segment2);
                            segment2.writeTo$kotlinx_io_core(segment, (int) j10);
                            source.f79157c -= j10;
                            this.f79157c += j10;
                            return;
                        }
                    }
                    Segment segment3 = source.f79155a;
                    Intrinsics.checkNotNull(segment3);
                    source.f79155a = segment3.split$kotlinx_io_core((int) j10);
                }
                Segment segment4 = source.f79155a;
                Intrinsics.checkNotNull(segment4);
                long size = segment4.getSize();
                Segment segmentPop$kotlinx_io_core = segment4.pop$kotlinx_io_core();
                source.f79155a = segmentPop$kotlinx_io_core;
                if (segmentPop$kotlinx_io_core == null) {
                    source.f79156b = null;
                }
                if (getHead() == null) {
                    setHead(segment4);
                    setTail(segment4);
                } else {
                    Segment tail = getTail();
                    Intrinsics.checkNotNull(tail);
                    setTail(tail.push$kotlinx_io_core(segment4).compact$kotlinx_io_core());
                    Segment tail2 = getTail();
                    Intrinsics.checkNotNull(tail2);
                    if (tail2.getPrev() == null) {
                        setHead(getTail());
                    }
                }
                source.f79157c -= size;
                this.f79157c += size;
                j10 -= size;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }
}
