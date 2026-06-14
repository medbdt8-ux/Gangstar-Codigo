package p9;

import android.graphics.Bitmap;
import java.util.HashMap;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.m;
import v9.g;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g algorithmParams) {
        super(algorithmParams);
        Intrinsics.checkNotNullParameter(algorithmParams, "algorithmParams");
    }

    private final float c(Bitmap bitmap, float f10) {
        int i10;
        int i11;
        int i12 = 0;
        IntRange intRangeUntil = m.until(0, bitmap.getWidth());
        IntRange intRangeUntil2 = m.until(0, bitmap.getHeight());
        int iCount = b0.count(intRangeUntil) * b0.count(intRangeUntil2);
        int[] iArr = new int[bitmap.getWidth()];
        int first = intRangeUntil2.getFirst();
        int last = intRangeUntil2.getLast();
        if (first <= last) {
            int i13 = 0;
            int i14 = 0;
            int i15 = first;
            while (true) {
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i15, bitmap.getWidth(), 1);
                int first2 = intRangeUntil.getFirst();
                int last2 = intRangeUntil.getLast();
                if (first2 <= last2) {
                    int i16 = i14;
                    while (true) {
                        int i17 = iArr[first2];
                        if (i13 == 0) {
                            i16 = i17;
                            i13 = 1;
                        } else {
                            i13 = i17 == i16 ? i13 + 1 : i13 - 1;
                        }
                        if (first2 == last2) {
                            break;
                        }
                        first2++;
                    }
                    i14 = i16;
                }
                if (i15 == last) {
                    break;
                }
                i15++;
            }
            i10 = i13;
            i11 = i14;
        } else {
            i10 = 0;
            i11 = 0;
        }
        float f11 = iCount;
        if (i10 < ((2 * f10) - 1) * f11) {
            return 0.0f;
        }
        int first3 = intRangeUntil2.getFirst();
        int last3 = intRangeUntil2.getLast();
        if (first3 <= last3) {
            int i18 = first3;
            while (true) {
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i18, bitmap.getWidth(), 1);
                int first4 = intRangeUntil.getFirst();
                int last4 = intRangeUntil.getLast();
                if (first4 <= last4) {
                    while (true) {
                        if (iArr[first4] == i11) {
                            i12++;
                        }
                        if (first4 == last4) {
                            break;
                        }
                        first4++;
                    }
                }
                if (i18 == last3) {
                    break;
                }
                i18++;
            }
        }
        return i12 / f11;
    }

    private final float d(Bitmap bitmap) {
        IntRange intRangeUntil = m.until(0, bitmap.getWidth());
        IntRange intRangeUntil2 = m.until(0, bitmap.getHeight());
        int iCount = b0.count(intRangeUntil) * b0.count(intRangeUntil2);
        int[] iArr = new int[bitmap.getWidth()];
        HashMap map = new HashMap();
        int first = intRangeUntil2.getFirst();
        int last = intRangeUntil2.getLast();
        if (first <= last) {
            int i10 = first;
            while (true) {
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i10, bitmap.getWidth(), 1);
                int first2 = intRangeUntil.getFirst();
                int last2 = intRangeUntil.getLast();
                if (first2 <= last2) {
                    while (true) {
                        int i11 = iArr[first2];
                        Integer numValueOf = Integer.valueOf(i11);
                        Integer num = (Integer) map.get(Integer.valueOf(i11));
                        map.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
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
        }
        return (((Integer) b0.maxOrNull((Iterable) map.values())) != null ? r0.intValue() : 0) / iCount;
    }

    @Override // p9.a
    public Boolean a(Bitmap image) {
        Intrinsics.checkNotNullParameter(image, "image");
        float threshold = a().getThreshold();
        float fC = threshold > 0.5f ? c(image, threshold) : d(image);
        boolean z10 = fC >= threshold;
        a(Float.valueOf(fC), Boolean.valueOf(z10));
        return Boolean.valueOf(z10);
    }
}
