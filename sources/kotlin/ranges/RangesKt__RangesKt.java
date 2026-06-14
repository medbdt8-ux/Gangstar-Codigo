package kotlin.ranges;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public class RangesKt__RangesKt {
    public static final void checkStepIsPositive(boolean z10, @NotNull Number step) {
        Intrinsics.checkNotNullParameter(step, "step");
        if (z10) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
    }

    @NotNull
    public static final <T extends Comparable<? super T>> ClosedRange rangeTo(@NotNull T t10, @NotNull T that) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(that, "that");
        return new f(t10, that);
    }

    @NotNull
    public static final <T extends Comparable<? super T>> OpenEndRange rangeUntil(@NotNull T t10, @NotNull T that) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(that, "that");
        return new e(t10, that);
    }

    @NotNull
    public static final ClosedFloatingPointRange rangeTo(double d10, double d11) {
        return new c(d10, d11);
    }

    @NotNull
    public static final OpenEndRange rangeUntil(double d10, double d11) {
        return new k(d10, d11);
    }

    @NotNull
    public static ClosedFloatingPointRange rangeTo(float f10, float f11) {
        return new d(f10, f11);
    }

    @NotNull
    public static final OpenEndRange rangeUntil(float f10, float f11) {
        return new l(f10, f11);
    }
}
