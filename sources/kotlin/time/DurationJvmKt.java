package kotlin.time;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DurationJvmKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f78316a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal[] f78317b;

    static {
        ThreadLocal[] threadLocalArr = new ThreadLocal[4];
        for (int i10 = 0; i10 < 4; i10++) {
            threadLocalArr[i10] = new ThreadLocal();
        }
        f78317b = threadLocalArr;
    }

    private static final DecimalFormat a(int i10) {
        DecimalFormat decimalFormat = new DecimalFormat("0");
        if (i10 > 0) {
            decimalFormat.setMinimumFractionDigits(i10);
        }
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return decimalFormat;
    }

    @NotNull
    public static final String formatToExactDecimals(double d10, int i10) {
        DecimalFormat decimalFormatA;
        ThreadLocal[] threadLocalArr = f78317b;
        if (i10 < threadLocalArr.length) {
            ThreadLocal threadLocal = threadLocalArr[i10];
            Object objA = threadLocal.get();
            if (objA == null) {
                objA = a(i10);
                threadLocal.set(objA);
            }
            decimalFormatA = (DecimalFormat) objA;
        } else {
            decimalFormatA = a(i10);
        }
        String str = decimalFormatA.format(d10);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final boolean getDurationAssertionsEnabled() {
        return f78316a;
    }
}
