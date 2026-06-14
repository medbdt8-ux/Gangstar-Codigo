package androidx.graphics.shapes;

import androidx.collection.FloatList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class FloatMappingKt {
    public static final float linearMap(@NotNull FloatList xValues, @NotNull FloatList yValues, float f10) {
        Intrinsics.checkNotNullParameter(xValues, "xValues");
        Intrinsics.checkNotNullParameter(yValues, "yValues");
        if (0.0f > f10 || f10 > 1.0f) {
            throw new IllegalArgumentException(("Invalid progress: " + f10).toString());
        }
        Iterator it = m.until(0, xValues._size).iterator();
        while (it.hasNext()) {
            int iNextInt = ((k0) it).nextInt();
            int i10 = iNextInt + 1;
            if (progressInRange(f10, xValues.get(iNextInt), xValues.get(i10 % xValues.getSize()))) {
                int size = i10 % xValues.getSize();
                float fPositiveModulo = Utils.positiveModulo(xValues.get(size) - xValues.get(iNextInt), 1.0f);
                return Utils.positiveModulo(yValues.get(iNextInt) + (Utils.positiveModulo(yValues.get(size) - yValues.get(iNextInt), 1.0f) * (fPositiveModulo < 0.001f ? 0.5f : Utils.positiveModulo(f10 - xValues.get(iNextInt), 1.0f) / fPositiveModulo)), 1.0f);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final boolean progressInRange(float f10, float f11, float f12) {
        if (f12 >= f11) {
            if (f11 <= f10 && f10 <= f12) {
                return true;
            }
        } else if (f10 >= f11 || f10 <= f12) {
            return true;
        }
        return false;
    }

    public static final void validateProgress(@NotNull FloatList p10) {
        int i10;
        Intrinsics.checkNotNullParameter(p10, "p");
        Boolean boolValueOf = Boolean.TRUE;
        float[] fArr = p10.content;
        int i11 = p10._size;
        int i12 = 0;
        while (true) {
            boolean z10 = true;
            if (i12 >= i11) {
                break;
            }
            float f10 = fArr[i12];
            if (!boolValueOf.booleanValue() || 0.0f > f10 || f10 > 1.0f) {
                z10 = false;
            }
            boolValueOf = Boolean.valueOf(z10);
            i12++;
        }
        if (!boolValueOf.booleanValue()) {
            throw new IllegalArgumentException(("FloatMapping - Progress outside of range: " + FloatList.joinToString$default(p10, null, null, null, 0, null, 31, null)).toString());
        }
        Iterable iterableUntil = m.until(1, p10.getSize());
        if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
            i10 = 0;
        } else {
            Iterator it = iterableUntil.iterator();
            i10 = 0;
            while (it.hasNext()) {
                int iNextInt = ((k0) it).nextInt();
                if (p10.get(iNextInt) < p10.get(iNextInt - 1) && (i10 = i10 + 1) < 0) {
                    b0.throwCountOverflow();
                }
            }
        }
        if (i10 <= 1) {
            return;
        }
        throw new IllegalArgumentException(("FloatMapping - Progress wraps more than once: " + FloatList.joinToString$default(p10, null, null, null, 0, null, 31, null)).toString());
    }
}
