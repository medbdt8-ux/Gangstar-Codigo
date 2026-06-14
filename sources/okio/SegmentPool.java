package okio;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SegmentPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SegmentPool f81119a = new SegmentPool();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f81120b = 65536;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w f81121c = new w(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f81122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReference[] f81123e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f81122d = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        f81123e = atomicReferenceArr;
    }

    private SegmentPool() {
    }

    private final AtomicReference a() {
        return f81123e[(int) (Thread.currentThread().getId() & (((long) f81122d) - 1))];
    }

    public static final void recycle(@NotNull w segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.f81237f != null || segment.f81238g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f81235d) {
            return;
        }
        AtomicReference atomicReferenceA = f81119a.a();
        w wVar = f81121c;
        w wVar2 = (w) atomicReferenceA.getAndSet(wVar);
        if (wVar2 == wVar) {
            return;
        }
        int i10 = wVar2 != null ? wVar2.f81234c : 0;
        if (i10 >= f81120b) {
            atomicReferenceA.set(wVar2);
            return;
        }
        segment.f81237f = wVar2;
        segment.f81233b = 0;
        segment.f81234c = i10 + 8192;
        atomicReferenceA.set(segment);
    }

    @NotNull
    public static final w take() {
        AtomicReference atomicReferenceA = f81119a.a();
        w wVar = f81121c;
        w wVar2 = (w) atomicReferenceA.getAndSet(wVar);
        if (wVar2 == wVar) {
            return new w();
        }
        if (wVar2 == null) {
            atomicReferenceA.set(null);
            return new w();
        }
        atomicReferenceA.set(wVar2.f81237f);
        wVar2.f81237f = null;
        wVar2.f81234c = 0;
        return wVar2;
    }

    public final int getByteCount() {
        w wVar = (w) a().get();
        if (wVar == null) {
            return 0;
        }
        return wVar.f81234c;
    }

    public final int getMAX_SIZE() {
        return f81120b;
    }
}
