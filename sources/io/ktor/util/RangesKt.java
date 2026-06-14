package io.ktor.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class RangesKt {
    public static final boolean contains(@NotNull LongRange longRange, @NotNull LongRange other) {
        Intrinsics.checkNotNullParameter(longRange, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return other.getFirst() >= longRange.getStart().longValue() && other.getLast() <= longRange.getEndInclusive().longValue();
    }
}
