package p9;

import android.graphics.Bitmap;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.m;
import v9.g;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g algorithmParams) {
        super(algorithmParams);
        Intrinsics.checkNotNullParameter(algorithmParams, "algorithmParams");
    }

    private final float c(Bitmap bitmap) {
        float f10;
        float f11;
        IntRange intRangeUntil = m.until(0, bitmap.getWidth());
        IntRange intRangeUntil2 = m.until(0, bitmap.getHeight());
        int iCount = b0.count(intRangeUntil) * b0.count(intRangeUntil2);
        int[] iArr = new int[bitmap.getWidth()];
        int first = intRangeUntil2.getFirst();
        int last = intRangeUntil2.getLast();
        if (first <= last) {
            int i10 = first;
            f10 = 0.0f;
            f11 = 0.0f;
            while (true) {
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i10, bitmap.getWidth(), 1);
                int first2 = intRangeUntil.getFirst();
                int last2 = intRangeUntil.getLast();
                if (first2 <= last2) {
                    while (true) {
                        float fA = a(iArr[first2]);
                        f10 += fA;
                        f11 += fA * fA;
                        if (first2 == last2) {
                            break;
                        }
                        first2++;
                    }
                }
                if (i10 == last) {
                    break;
                }
                i10++;
            }
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        float f12 = iCount;
        float f13 = f10 / f12;
        float f14 = (f11 / f12) - (f13 * f13);
        if (f14 < 0.0f) {
            return 0.0f;
        }
        return (float) Math.sqrt(f14);
    }

    @Override // p9.a
    public Boolean a(Bitmap image) {
        Intrinsics.checkNotNullParameter(image, "image");
        float fC = c(image);
        boolean z10 = fC <= a().getThreshold();
        a(Float.valueOf(fC), Boolean.valueOf(z10));
        return Boolean.valueOf(z10);
    }
}
