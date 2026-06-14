package com.vungle.ads.fpd;

import kotlin.jvm.internal.l;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public enum AgeRange {
    AGE_18_20(1, new IntRange(18, 20)),
    AGE_21_30(2, new IntRange(21, 30)),
    AGE_31_40(3, new IntRange(31, 40)),
    AGE_41_50(4, new IntRange(41, 50)),
    AGE_51_60(5, new IntRange(51, 60)),
    AGE_61_70(6, new IntRange(61, 70)),
    AGE_71_75(7, new IntRange(71, 75)),
    OTHERS(0, new IntRange(Integer.MIN_VALUE, Integer.MAX_VALUE));


    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f54094id;

    @NotNull
    private final IntRange range;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final AgeRange fromAge$vungle_ads_release(int i10) {
            AgeRange ageRange;
            AgeRange[] ageRangeArrValues = AgeRange.values();
            int length = ageRangeArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    ageRange = null;
                    break;
                }
                ageRange = ageRangeArrValues[i11];
                IntRange range = ageRange.getRange();
                int first = range.getFirst();
                if (i10 <= range.getLast() && first <= i10) {
                    break;
                }
                i11++;
            }
            return ageRange == null ? AgeRange.OTHERS : ageRange;
        }

        private a() {
        }
    }

    AgeRange(int i10, IntRange intRange) {
        this.f54094id = i10;
        this.range = intRange;
    }

    public final int getId() {
        return this.f54094id;
    }

    @NotNull
    public final IntRange getRange() {
        return this.range;
    }
}
