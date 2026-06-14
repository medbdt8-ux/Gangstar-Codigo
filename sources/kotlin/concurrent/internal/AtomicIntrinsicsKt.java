package kotlin.concurrent.internal;

import androidx.compose.animation.core.a;
import com.google.common.util.concurrent.a1;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class AtomicIntrinsicsKt {
    public static final int compareAndExchange(@NotNull AtomicInteger atomicInteger, int i10, int i11) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<this>");
        do {
            int i12 = atomicInteger.get();
            if (i10 != i12) {
                return i12;
            }
        } while (!atomicInteger.compareAndSet(i10, i11));
        return i10;
    }

    public static final long compareAndExchange(@NotNull AtomicLong atomicLong, long j10, long j11) {
        Intrinsics.checkNotNullParameter(atomicLong, "<this>");
        do {
            long j12 = atomicLong.get();
            if (j10 != j12) {
                return j12;
            }
        } while (!atomicLong.compareAndSet(j10, j11));
        return j10;
    }

    public static final boolean compareAndExchange(@NotNull AtomicBoolean atomicBoolean, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<this>");
        do {
            boolean z12 = atomicBoolean.get();
            if (z10 != z12) {
                return z12;
            }
        } while (!atomicBoolean.compareAndSet(z10, z11));
        return z10;
    }

    public static final <T> T compareAndExchange(@NotNull AtomicReference<T> atomicReference, T t10, T t11) {
        Intrinsics.checkNotNullParameter(atomicReference, "<this>");
        do {
            T t12 = atomicReference.get();
            if (t10 != t12) {
                return t12;
            }
        } while (!a.a(atomicReference, t10, t11));
        return t10;
    }

    public static final int compareAndExchange(@NotNull AtomicIntegerArray atomicIntegerArray, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(atomicIntegerArray, "<this>");
        do {
            int i13 = atomicIntegerArray.get(i10);
            if (i11 != i13) {
                return i13;
            }
        } while (!atomicIntegerArray.compareAndSet(i10, i11, i12));
        return i11;
    }

    public static final long compareAndExchange(@NotNull AtomicLongArray atomicLongArray, int i10, long j10, long j11) {
        Intrinsics.checkNotNullParameter(atomicLongArray, "<this>");
        do {
            long j12 = atomicLongArray.get(i10);
            if (j10 != j12) {
                return j12;
            }
        } while (!atomicLongArray.compareAndSet(i10, j10, j11));
        return j10;
    }

    public static final <T> T compareAndExchange(@NotNull AtomicReferenceArray<T> atomicReferenceArray, int i10, T t10, T t11) {
        Intrinsics.checkNotNullParameter(atomicReferenceArray, "<this>");
        do {
            T t12 = atomicReferenceArray.get(i10);
            if (t10 != t12) {
                return t12;
            }
        } while (!a1.a(atomicReferenceArray, i10, t10, t11));
        return t10;
    }
}
