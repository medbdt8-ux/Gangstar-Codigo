package kotlin.concurrent.atomics;

import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class AtomicArraysKt__AtomicArrays_commonKt {
    public static final /* synthetic */ <T> AtomicReferenceArray<T> AtomicArray(int i10, l init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Intrinsics.reifiedOperationMarker(0, "T");
        Object[] objArr = new Object[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = init.invoke(Integer.valueOf(i11));
        }
        return new AtomicReferenceArray<>(objArr);
    }

    @NotNull
    public static final AtomicIntegerArray AtomicIntArray(int i10, @NotNull l init) {
        Intrinsics.checkNotNullParameter(init, "init");
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = ((Number) init.invoke(Integer.valueOf(i11))).intValue();
        }
        return new AtomicIntegerArray(iArr);
    }

    @NotNull
    public static final AtomicLongArray AtomicLongArray(int i10, @NotNull l init) {
        Intrinsics.checkNotNullParameter(init, "init");
        long[] jArr = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            jArr[i11] = ((Number) init.invoke(Integer.valueOf(i11))).longValue();
        }
        return new AtomicLongArray(jArr);
    }

    public static final int decrementAndFetchAt(@NotNull AtomicIntegerArray atomicIntegerArray, int i10) {
        Intrinsics.checkNotNullParameter(atomicIntegerArray, "<this>");
        return atomicIntegerArray.addAndGet(i10, -1);
    }

    public static final int fetchAndDecrementAt(@NotNull AtomicIntegerArray atomicIntegerArray, int i10) {
        Intrinsics.checkNotNullParameter(atomicIntegerArray, "<this>");
        return atomicIntegerArray.getAndAdd(i10, -1);
    }

    public static final int fetchAndIncrementAt(@NotNull AtomicIntegerArray atomicIntegerArray, int i10) {
        Intrinsics.checkNotNullParameter(atomicIntegerArray, "<this>");
        return atomicIntegerArray.getAndAdd(i10, 1);
    }

    public static final int incrementAndFetchAt(@NotNull AtomicIntegerArray atomicIntegerArray, int i10) {
        Intrinsics.checkNotNullParameter(atomicIntegerArray, "<this>");
        return atomicIntegerArray.addAndGet(i10, 1);
    }

    public static final long decrementAndFetchAt(@NotNull AtomicLongArray atomicLongArray, int i10) {
        Intrinsics.checkNotNullParameter(atomicLongArray, "<this>");
        return atomicLongArray.addAndGet(i10, -1L);
    }

    public static final long fetchAndDecrementAt(@NotNull AtomicLongArray atomicLongArray, int i10) {
        Intrinsics.checkNotNullParameter(atomicLongArray, "<this>");
        return atomicLongArray.getAndAdd(i10, -1L);
    }

    public static final long fetchAndIncrementAt(@NotNull AtomicLongArray atomicLongArray, int i10) {
        Intrinsics.checkNotNullParameter(atomicLongArray, "<this>");
        return atomicLongArray.getAndAdd(i10, 1L);
    }

    public static final long incrementAndFetchAt(@NotNull AtomicLongArray atomicLongArray, int i10) {
        Intrinsics.checkNotNullParameter(atomicLongArray, "<this>");
        return atomicLongArray.addAndGet(i10, 1L);
    }
}
