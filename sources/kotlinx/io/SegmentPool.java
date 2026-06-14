package kotlinx.io;

import com.google.common.util.concurrent.a1;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import yc.e;
import yc.f;

/* JADX INFO: loaded from: classes10.dex */
public final class SegmentPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SegmentPool f79173a = new SegmentPool();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f79174b = 65536;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Segment f79175c = Segment.f79165h.new$kotlinx_io_core(new byte[0], 0, 0, null, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f79176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f79177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f79178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f79179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f79180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicReferenceArray f79181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AtomicReferenceArray f79182j;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f79176d = iHighestOneBit;
        int iCoerceAtLeast = m.coerceAtLeast(iHighestOneBit / 2, 1);
        f79177e = iCoerceAtLeast;
        String str = Intrinsics.areEqual(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304";
        f79178f = str;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", str);
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
        Integer intOrNull = j.toIntOrNull(property);
        int iCoerceAtLeast2 = intOrNull != null ? m.coerceAtLeast(intOrNull.intValue(), 0) : 0;
        f79179g = iCoerceAtLeast2;
        f79180h = m.coerceAtLeast(iCoerceAtLeast2 / iCoerceAtLeast, 8192);
        f79181i = new AtomicReferenceArray(iHighestOneBit);
        f79182j = new AtomicReferenceArray(iCoerceAtLeast);
    }

    private SegmentPool() {
    }

    private final int a(long j10) {
        return (int) (j10 & Thread.currentThread().getId());
    }

    private final int b() {
        return a(((long) f79176d) - 1);
    }

    private final int c() {
        return a(((long) f79177e) - 1);
    }

    private static final void d(Segment segment) {
        segment.setPos(0);
        segment.f79170e = true;
        int iC = f79173a.c();
        AtomicReferenceArray atomicReferenceArray = f79182j;
        int i10 = 0;
        while (true) {
            Segment segment2 = (Segment) atomicReferenceArray.get(iC);
            if (segment2 != f79175c) {
                int limit = (segment2 != null ? segment2.getLimit() : 0) + 8192;
                if (limit > f79180h) {
                    int i11 = f79177e;
                    if (i10 >= i11) {
                        return;
                    }
                    i10++;
                    iC = (iC + 1) & (i11 - 1);
                } else {
                    segment.setNext(segment2);
                    segment.setLimit(limit);
                    if (a1.a(atomicReferenceArray, iC, segment2, segment)) {
                        return;
                    }
                }
            }
        }
    }

    private static final Segment e() {
        AtomicReferenceArray atomicReferenceArray = f79182j;
        int iC = f79173a.c();
        int i10 = 0;
        while (true) {
            Segment segment = f79175c;
            Segment segment2 = (Segment) atomicReferenceArray.getAndSet(iC, segment);
            if (!Intrinsics.areEqual(segment2, segment)) {
                if (segment2 != null) {
                    atomicReferenceArray.set(iC, segment2.getNext());
                    segment2.setNext(null);
                    segment2.setLimit(0);
                    return segment2;
                }
                atomicReferenceArray.set(iC, null);
                int i11 = f79177e;
                if (i10 >= i11) {
                    return Segment.f79165h.new$kotlinx_io_core();
                }
                iC = (iC + 1) & (i11 - 1);
                i10++;
            }
        }
    }

    public static final void recycle(@NotNull Segment segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.getNext() != null || segment.getPrev() != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        f copyTracker$kotlinx_io_core = segment.getCopyTracker$kotlinx_io_core();
        if (copyTracker$kotlinx_io_core != null && copyTracker$kotlinx_io_core.removeCopy()) {
            return;
        }
        AtomicReferenceArray atomicReferenceArray = f79181i;
        int iB = f79173a.b();
        segment.setPos(0);
        segment.f79170e = true;
        while (true) {
            Segment segment2 = (Segment) atomicReferenceArray.get(iB);
            if (segment2 != f79175c) {
                int limit = segment2 != null ? segment2.getLimit() : 0;
                if (limit >= f79174b) {
                    if (f79179g > 0) {
                        d(segment);
                        return;
                    }
                    return;
                } else {
                    segment.setNext(segment2);
                    segment.setLimit(limit + 8192);
                    if (a1.a(atomicReferenceArray, iB, segment2, segment)) {
                        return;
                    }
                }
            }
        }
    }

    @NotNull
    public static final Segment take() {
        Segment segment;
        Segment segment2;
        AtomicReferenceArray atomicReferenceArray = f79181i;
        int iB = f79173a.b();
        do {
            segment = f79175c;
            segment2 = (Segment) atomicReferenceArray.getAndSet(iB, segment);
        } while (Intrinsics.areEqual(segment2, segment));
        if (segment2 == null) {
            atomicReferenceArray.set(iB, null);
            return f79179g > 0 ? e() : Segment.f79165h.new$kotlinx_io_core();
        }
        atomicReferenceArray.set(iB, segment2.getNext());
        segment2.setNext(null);
        segment2.setLimit(0);
        return segment2;
    }

    @NotNull
    public static final f tracker() {
        return new e();
    }

    public final int getByteCount() {
        Segment segment = (Segment) f79181i.get(b());
        if (segment == null) {
            return 0;
        }
        return segment.getLimit();
    }

    public final int getHASH_BUCKET_COUNT$kotlinx_io_core() {
        return f79176d;
    }

    public final int getMAX_SIZE() {
        return f79174b;
    }

    public final int getSECOND_LEVEL_POOL_TOTAL_SIZE$kotlinx_io_core() {
        return f79179g;
    }
}
