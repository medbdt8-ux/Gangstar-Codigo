package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class LongSaturatedMathKt {
    private static final long a(long j10, long j11, long j12) {
        if (!Duration.m8718isInfiniteimpl(j11) || (j10 ^ j12) >= 0) {
            return j10;
        }
        throw new IllegalArgumentException("Summing infinities of different signs");
    }

    private static final long b(long j10) {
        return j10 < 0 ? Duration.f78311b.m8762getNEG_INFINITEUwyO8pc$kotlin_stdlib() : Duration.f78311b.m8761getINFINITEUwyO8pc();
    }

    private static final long c(long j10, DurationUnit durationUnit, long j11) {
        long jM8701divUwyO8pc = Duration.m8701divUwyO8pc(j11, 2);
        long jM8732toLongimpl = Duration.m8732toLongimpl(jM8701divUwyO8pc, durationUnit);
        return (1 | (jM8732toLongimpl - 1)) == Long.MAX_VALUE ? jM8732toLongimpl : m8771saturatingAddNuflL3o(m8771saturatingAddNuflL3o(j10, durationUnit, jM8701divUwyO8pc), durationUnit, Duration.m8721minusLRDsOJo(j11, jM8701divUwyO8pc));
    }

    private static final long d(long j10, long j11, DurationUnit durationUnit) {
        long j12 = j10 - j11;
        if (((j12 ^ j10) & (~(j12 ^ j11))) >= 0) {
            return DurationKt.toDuration(j12, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.f78320c;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return Duration.m8737unaryMinusUwyO8pc(b(j12));
        }
        long jConvertDurationUnit = DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(1L, durationUnit2, durationUnit);
        long j13 = (j10 / jConvertDurationUnit) - (j11 / jConvertDurationUnit);
        long j14 = (j10 % jConvertDurationUnit) - (j11 % jConvertDurationUnit);
        Duration.Companion companion = Duration.f78311b;
        return Duration.m8722plusLRDsOJo(DurationKt.toDuration(j13, durationUnit2), DurationKt.toDuration(j14, durationUnit));
    }

    public static final boolean isSaturated(long j10) {
        return ((j10 - 1) | 1) == Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: saturatingAdd-NuflL3o, reason: not valid java name */
    public static final long m8771saturatingAddNuflL3o(long j10, @NotNull DurationUnit unit, long j11) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        long jM8732toLongimpl = Duration.m8732toLongimpl(j11, unit);
        if (((j10 - 1) | 1) == Long.MAX_VALUE) {
            return a(j10, j11, jM8732toLongimpl);
        }
        if ((1 | (jM8732toLongimpl - 1)) == Long.MAX_VALUE) {
            return c(j10, unit, j11);
        }
        long j12 = j10 + jM8732toLongimpl;
        return ((j10 ^ j12) & (jM8732toLongimpl ^ j12)) < 0 ? j10 < 0 ? Long.MIN_VALUE : Long.MAX_VALUE : j12;
    }

    public static final long saturatingDiff(long j10, long j11, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (1 | (j11 - 1)) == Long.MAX_VALUE ? Duration.m8737unaryMinusUwyO8pc(b(j11)) : d(j10, j11, unit);
    }

    public static final long saturatingOriginsDiff(long j10, long j11, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return ((j11 - 1) | 1) == Long.MAX_VALUE ? j10 == j11 ? Duration.f78311b.m8763getZEROUwyO8pc() : Duration.m8737unaryMinusUwyO8pc(b(j11)) : (1 | (j10 - 1)) == Long.MAX_VALUE ? b(j10) : d(j10, j11, unit);
    }
}
