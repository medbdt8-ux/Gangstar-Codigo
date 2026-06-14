package kotlinx.io;

import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yc.f;

/* JADX INFO: loaded from: classes10.dex */
public final class Segment {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f79165h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f79166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f79168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f79169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f79170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Segment f79171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Segment f79172g;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public final /* synthetic */ Segment new$kotlinx_io_core() {
            return new Segment(null);
        }

        private a() {
        }

        public final /* synthetic */ Segment new$kotlinx_io_core(byte[] data, int i10, int i11, f fVar, boolean z10) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Segment(data, i10, i11, fVar, z10, null);
        }
    }

    public /* synthetic */ Segment(l lVar) {
        this();
    }

    public static /* synthetic */ void getLimit$annotations() {
    }

    public static /* synthetic */ void getNext$annotations() {
    }

    public static /* synthetic */ void getPos$annotations() {
    }

    public static /* synthetic */ void getPrev$annotations() {
    }

    @NotNull
    public final Segment compact$kotlinx_io_core() {
        int i10;
        Segment segment = this.f79172g;
        if (segment == null) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.checkNotNull(segment);
        if (!segment.f79170e) {
            return this;
        }
        int i11 = this.f79168c - this.f79167b;
        Segment segment2 = this.f79172g;
        Intrinsics.checkNotNull(segment2);
        int i12 = 8192 - segment2.f79168c;
        Segment segment3 = this.f79172g;
        Intrinsics.checkNotNull(segment3);
        if (segment3.getShared$kotlinx_io_core()) {
            i10 = 0;
        } else {
            Segment segment4 = this.f79172g;
            Intrinsics.checkNotNull(segment4);
            i10 = segment4.f79167b;
        }
        if (i11 > i12 + i10) {
            return this;
        }
        Segment segment5 = this.f79172g;
        Intrinsics.checkNotNull(segment5);
        writeTo$kotlinx_io_core(segment5, i11);
        if (pop$kotlinx_io_core() != null) {
            throw new IllegalStateException("Check failed.");
        }
        SegmentPool.recycle(this);
        return segment5;
    }

    public final /* synthetic */ byte[] dataAsByteArray(boolean z10) {
        return this.f79166a;
    }

    @Nullable
    public final f getCopyTracker$kotlinx_io_core() {
        return this.f79169d;
    }

    public final /* synthetic */ int getLimit() {
        return this.f79168c;
    }

    public final /* synthetic */ Segment getNext() {
        return this.f79171f;
    }

    public final /* synthetic */ int getPos() {
        return this.f79167b;
    }

    public final /* synthetic */ Segment getPrev() {
        return this.f79172g;
    }

    public final int getRemainingCapacity() {
        return this.f79166a.length - this.f79168c;
    }

    public final boolean getShared$kotlinx_io_core() {
        f fVar = this.f79169d;
        if (fVar != null) {
            return fVar.getShared();
        }
        return false;
    }

    public final int getSize() {
        return this.f79168c - this.f79167b;
    }

    public final byte getUnchecked$kotlinx_io_core(int i10) {
        return this.f79166a[this.f79167b + i10];
    }

    @Nullable
    public final Segment pop$kotlinx_io_core() {
        Segment segment = this.f79171f;
        Segment segment2 = this.f79172g;
        if (segment2 != null) {
            Intrinsics.checkNotNull(segment2);
            segment2.f79171f = this.f79171f;
        }
        Segment segment3 = this.f79171f;
        if (segment3 != null) {
            Intrinsics.checkNotNull(segment3);
            segment3.f79172g = this.f79172g;
        }
        this.f79171f = null;
        this.f79172g = null;
        return segment;
    }

    @NotNull
    public final Segment push$kotlinx_io_core(@NotNull Segment segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.f79172g = this;
        segment.f79171f = this.f79171f;
        Segment segment2 = this.f79171f;
        if (segment2 != null) {
            Intrinsics.checkNotNull(segment2);
            segment2.f79172g = segment;
        }
        this.f79171f = segment;
        return segment;
    }

    public final byte readByte$kotlinx_io_core() {
        byte[] bArr = this.f79166a;
        int i10 = this.f79167b;
        this.f79167b = i10 + 1;
        return bArr[i10];
    }

    public final int readInt$kotlinx_io_core() {
        byte[] bArr = this.f79166a;
        int i10 = this.f79167b;
        int i11 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24);
        int i12 = i11 | ((bArr[i10 + 2] & 255) << 8);
        int i13 = (bArr[i10 + 3] & 255) | i12;
        this.f79167b = i10 + 4;
        return i13;
    }

    public final long readLong$kotlinx_io_core() {
        byte[] bArr = this.f79166a;
        int i10 = this.f79167b;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        long j11 = j10 | (((long) bArr[i10 + 7]) & 255);
        this.f79167b = i10 + 8;
        return j11;
    }

    public final short readShort$kotlinx_io_core() {
        byte[] bArr = this.f79166a;
        int i10 = this.f79167b;
        int i11 = (bArr[i10] & 255) << 8;
        short s10 = (short) ((bArr[i10 + 1] & 255) | i11);
        this.f79167b = i10 + 2;
        return s10;
    }

    public final void readTo$kotlinx_io_core(@NotNull byte[] dst, int i10, int i11) {
        Intrinsics.checkNotNullParameter(dst, "dst");
        int i12 = i11 - i10;
        byte[] bArr = this.f79166a;
        int i13 = this.f79167b;
        n.copyInto(bArr, dst, i10, i13, i13 + i12);
        this.f79167b += i12;
    }

    public final void setCopyTracker$kotlinx_io_core(@Nullable f fVar) {
        this.f79169d = fVar;
    }

    public final /* synthetic */ void setLimit(int i10) {
        this.f79168c = i10;
    }

    public final /* synthetic */ void setNext(Segment segment) {
        this.f79171f = segment;
    }

    public final /* synthetic */ void setPos(int i10) {
        this.f79167b = i10;
    }

    public final /* synthetic */ void setPrev(Segment segment) {
        this.f79172g = segment;
    }

    public final void setUnchecked$kotlinx_io_core(int i10, byte b10) {
        this.f79166a[this.f79168c + i10] = b10;
    }

    @NotNull
    public final Segment sharedCopy$kotlinx_io_core() {
        f fVarTracker = this.f79169d;
        if (fVarTracker == null) {
            fVarTracker = SegmentPool.tracker();
            this.f79169d = fVarTracker;
        }
        f fVar = fVarTracker;
        byte[] bArr = this.f79166a;
        int i10 = this.f79167b;
        int i11 = this.f79168c;
        fVar.addCopy();
        m mVar = m.f77947a;
        return new Segment(bArr, i10, i11, fVar, false);
    }

    @NotNull
    public final Segment split$kotlinx_io_core(int i10) {
        Segment segmentTake;
        if (i10 <= 0 || i10 > this.f79168c - this.f79167b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            segmentTake = sharedCopy$kotlinx_io_core();
        } else {
            segmentTake = SegmentPool.take();
            byte[] bArr = this.f79166a;
            byte[] bArr2 = segmentTake.f79166a;
            int i11 = this.f79167b;
            n.copyInto$default(bArr, bArr2, 0, i11, i11 + i10, 2, (Object) null);
        }
        segmentTake.f79168c = segmentTake.f79167b + i10;
        this.f79167b += i10;
        Segment segment = this.f79172g;
        if (segment != null) {
            Intrinsics.checkNotNull(segment);
            segment.push$kotlinx_io_core(segmentTake);
        } else {
            segmentTake.f79171f = this;
            this.f79172g = segmentTake;
        }
        return segmentTake;
    }

    public final void write$kotlinx_io_core(@NotNull byte[] src, int i10, int i11) {
        Intrinsics.checkNotNullParameter(src, "src");
        n.copyInto(src, this.f79166a, this.f79168c, i10, i11);
        this.f79168c += i11 - i10;
    }

    public final /* synthetic */ void writeBackData(byte[] data, int i10) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void writeByte$kotlinx_io_core(byte b10) {
        byte[] bArr = this.f79166a;
        int i10 = this.f79168c;
        this.f79168c = i10 + 1;
        bArr[i10] = b10;
    }

    public final void writeInt$kotlinx_io_core(int i10) {
        byte[] bArr = this.f79166a;
        int i11 = this.f79168c;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        this.f79168c = i11 + 4;
    }

    public final void writeLong$kotlinx_io_core(long j10) {
        byte[] bArr = this.f79166a;
        int i10 = this.f79168c;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        this.f79168c = i10 + 8;
    }

    public final void writeShort$kotlinx_io_core(short s10) {
        byte[] bArr = this.f79166a;
        int i10 = this.f79168c;
        bArr[i10] = (byte) ((s10 >>> 8) & 255);
        bArr[i10 + 1] = (byte) (s10 & 255);
        this.f79168c = i10 + 2;
    }

    public final void writeTo$kotlinx_io_core(@NotNull Segment sink, int i10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.f79170e) {
            throw new IllegalStateException("only owner can write");
        }
        if (sink.f79168c + i10 > 8192) {
            if (sink.getShared$kotlinx_io_core()) {
                throw new IllegalArgumentException();
            }
            int i11 = sink.f79168c;
            int i12 = sink.f79167b;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f79166a;
            n.copyInto$default(bArr, bArr, 0, i12, i11, 2, (Object) null);
            sink.f79168c -= sink.f79167b;
            sink.f79167b = 0;
        }
        byte[] bArr2 = this.f79166a;
        byte[] bArr3 = sink.f79166a;
        int i13 = sink.f79168c;
        int i14 = this.f79167b;
        n.copyInto(bArr2, bArr3, i13, i14, i14 + i10);
        sink.f79168c += i10;
        this.f79167b += i10;
    }

    public /* synthetic */ Segment(byte[] bArr, int i10, int i11, f fVar, boolean z10, l lVar) {
        this(bArr, i10, i11, fVar, z10);
    }

    public final void setUnchecked$kotlinx_io_core(int i10, byte b10, byte b11) {
        byte[] bArr = this.f79166a;
        int i11 = this.f79168c + i10;
        bArr[i11] = b10;
        bArr[i11 + 1] = b11;
    }

    private Segment() {
        this.f79166a = new byte[8192];
        this.f79170e = true;
        this.f79169d = null;
    }

    public final void setUnchecked$kotlinx_io_core(int i10, byte b10, byte b11, byte b12) {
        byte[] bArr = this.f79166a;
        int i11 = this.f79168c + i10;
        bArr[i11] = b10;
        bArr[i11 + 1] = b11;
        bArr[i11 + 2] = b12;
    }

    private Segment(byte[] bArr, int i10, int i11, f fVar, boolean z10) {
        this.f79166a = bArr;
        this.f79167b = i10;
        this.f79168c = i11;
        this.f79169d = fVar;
        this.f79170e = z10;
    }

    public final void setUnchecked$kotlinx_io_core(int i10, byte b10, byte b11, byte b12, byte b13) {
        byte[] bArr = this.f79166a;
        int i11 = this.f79168c + i10;
        bArr[i11] = b10;
        bArr[i11 + 1] = b11;
        bArr[i11 + 2] = b12;
        bArr[i11 + 3] = b13;
    }
}
