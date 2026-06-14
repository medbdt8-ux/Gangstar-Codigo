package kotlin.time;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.PlaybackException;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.audiomob.sdk.data.responses.TimeValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import oc.p;
import oc.q;
import oc.r;
import oc.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Duration implements Comparable<Duration> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f78311b = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f78312c = m8698constructorimpl(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f78313e = DurationKt.b(4611686018427387903L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f78314f = DurationKt.b(-4611686018427387903L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f78315a;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8740getDaysUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8743getHoursUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8746getMicrosecondsUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8749getMillisecondsUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8752getMinutesUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8755getNanosecondsUwyO8pc$annotations(double d10) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8758getSecondsUwyO8pc$annotations(double d10) {
        }

        public final double convert(double d10, @NotNull DurationUnit sourceUnit, @NotNull DurationUnit targetUnit) {
            Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
            Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
            return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(d10, sourceUnit, targetUnit);
        }

        /* JADX INFO: renamed from: getINFINITE-UwyO8pc, reason: not valid java name */
        public final long m8761getINFINITEUwyO8pc() {
            return Duration.f78313e;
        }

        /* JADX INFO: renamed from: getNEG_INFINITE-UwyO8pc$kotlin_stdlib, reason: not valid java name */
        public final long m8762getNEG_INFINITEUwyO8pc$kotlin_stdlib() {
            return Duration.f78314f;
        }

        /* JADX INFO: renamed from: getZERO-UwyO8pc, reason: not valid java name */
        public final long m8763getZEROUwyO8pc() {
            return Duration.f78312c;
        }

        /* JADX INFO: renamed from: parse-UwyO8pc, reason: not valid java name */
        public final long m8764parseUwyO8pc(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return DurationKt.h(value, false);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid duration string format: '" + value + "'.", e10);
            }
        }

        /* JADX INFO: renamed from: parseIsoString-UwyO8pc, reason: not valid java name */
        public final long m8765parseIsoStringUwyO8pc(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return DurationKt.h(value, true);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e10);
            }
        }

        @Nullable
        /* JADX INFO: renamed from: parseIsoStringOrNull-FghU774, reason: not valid java name */
        public final Duration m8766parseIsoStringOrNullFghU774(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return Duration.m8696boximpl(DurationKt.h(value, true));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @Nullable
        /* JADX INFO: renamed from: parseOrNull-FghU774, reason: not valid java name */
        public final Duration m8767parseOrNullFghU774(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return Duration.m8696boximpl(DurationKt.h(value, false));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8741getDaysUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8744getHoursUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8747getMicrosecondsUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8750getMillisecondsUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8753getMinutesUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8756getNanosecondsUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8759getSecondsUwyO8pc$annotations(int i10) {
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8742getDaysUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8745getHoursUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8748getMicrosecondsUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8751getMillisecondsUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8754getMinutesUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8757getNanosecondsUwyO8pc$annotations(long j10) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m8760getSecondsUwyO8pc$annotations(long j10) {
        }
    }

    private /* synthetic */ Duration(long j10) {
        this.f78315a = j10;
    }

    private static final long a(long j10, long j11, long j12) {
        long jG = DurationKt.g(j12);
        long j13 = j11 + jG;
        if (-4611686018426L > j13 || j13 >= 4611686018427L) {
            return DurationKt.b(kotlin.ranges.m.coerceIn(j13, -4611686018427387903L, 4611686018427387903L));
        }
        return DurationKt.d(DurationKt.f(j13) + (j12 - DurationKt.f(jG)));
    }

    private static final void b(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String strPadStart = kotlin.text.j.padStart(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strPadStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strPadStart.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strPadStart, 0, ((i13 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strPadStart, 0, i15);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Duration m8696boximpl(long j10) {
        return new Duration(j10);
    }

    private static final DurationUnit c(long j10) {
        return f(j10) ? DurationUnit.f78318a : DurationUnit.f78320c;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m8698constructorimpl(long j10) {
        if (DurationJvmKt.getDurationAssertionsEnabled()) {
            if (f(j10)) {
                long jD = d(j10);
                if (-4611686018426999999L > jD || jD >= 4611686018427000000L) {
                    throw new AssertionError(d(j10) + " ns is out of nanoseconds range");
                }
            } else {
                long jD2 = d(j10);
                if (-4611686018427387903L > jD2 || jD2 >= 4611686018427387904L) {
                    throw new AssertionError(d(j10) + " ms is out of milliseconds range");
                }
                long jD3 = d(j10);
                if (-4611686018426L <= jD3 && jD3 < 4611686018427L) {
                    throw new AssertionError(d(j10) + " ms is denormalized");
                }
            }
        }
        return j10;
    }

    private static final long d(long j10) {
        return j10 >> 1;
    }

    /* JADX INFO: renamed from: div-LRDsOJo, reason: not valid java name */
    public static final double m8699divLRDsOJo(long j10, long j11) {
        DurationUnit durationUnit = (DurationUnit) kotlin.comparisons.a.maxOf(c(j10), c(j11));
        return m8729toDoubleimpl(j10, durationUnit) / m8729toDoubleimpl(j11, durationUnit);
    }

    /* JADX INFO: renamed from: div-UwyO8pc, reason: not valid java name */
    public static final long m8701divUwyO8pc(long j10, int i10) {
        if (i10 == 0) {
            if (m8720isPositiveimpl(j10)) {
                return f78313e;
            }
            if (m8719isNegativeimpl(j10)) {
                return f78314f;
            }
            throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
        }
        if (f(j10)) {
            return DurationKt.d(d(j10) / ((long) i10));
        }
        if (m8718isInfiniteimpl(j10)) {
            return m8724timesUwyO8pc(j10, kotlin.math.b.getSign(i10));
        }
        long j11 = i10;
        long jD = d(j10) / j11;
        if (-4611686018426L > jD || jD >= 4611686018427L) {
            return DurationKt.b(jD);
        }
        return DurationKt.d(DurationKt.f(jD) + (DurationKt.f(d(j10) - (jD * j11)) / j11));
    }

    private static final boolean e(long j10) {
        return (((int) j10) & 1) == 1;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8702equalsimpl(long j10, Object obj) {
        return (obj instanceof Duration) && j10 == ((Duration) obj).m8739unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8703equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    private static final boolean f(long j10) {
        return (((int) j10) & 1) == 0;
    }

    /* JADX INFO: renamed from: getAbsoluteValue-UwyO8pc, reason: not valid java name */
    public static final long m8704getAbsoluteValueUwyO8pc(long j10) {
        return m8719isNegativeimpl(j10) ? m8737unaryMinusUwyO8pc(j10) : j10;
    }

    public static /* synthetic */ void getHoursComponent$annotations() {
    }

    /* JADX INFO: renamed from: getHoursComponent-impl, reason: not valid java name */
    public static final int m8705getHoursComponentimpl(long j10) {
        if (m8718isInfiniteimpl(j10)) {
            return 0;
        }
        return (int) (m8707getInWholeHoursimpl(j10) % ((long) 24));
    }

    /* JADX INFO: renamed from: getInWholeDays-impl, reason: not valid java name */
    public static final long m8706getInWholeDaysimpl(long j10) {
        return m8732toLongimpl(j10, DurationUnit.f78324h);
    }

    /* JADX INFO: renamed from: getInWholeHours-impl, reason: not valid java name */
    public static final long m8707getInWholeHoursimpl(long j10) {
        return m8732toLongimpl(j10, DurationUnit.f78323g);
    }

    /* JADX INFO: renamed from: getInWholeMicroseconds-impl, reason: not valid java name */
    public static final long m8708getInWholeMicrosecondsimpl(long j10) {
        return m8732toLongimpl(j10, DurationUnit.f78319b);
    }

    /* JADX INFO: renamed from: getInWholeMilliseconds-impl, reason: not valid java name */
    public static final long m8709getInWholeMillisecondsimpl(long j10) {
        return (e(j10) && m8717isFiniteimpl(j10)) ? d(j10) : m8732toLongimpl(j10, DurationUnit.f78320c);
    }

    /* JADX INFO: renamed from: getInWholeMinutes-impl, reason: not valid java name */
    public static final long m8710getInWholeMinutesimpl(long j10) {
        return m8732toLongimpl(j10, DurationUnit.f78322f);
    }

    /* JADX INFO: renamed from: getInWholeNanoseconds-impl, reason: not valid java name */
    public static final long m8711getInWholeNanosecondsimpl(long j10) {
        long jD = d(j10);
        if (f(j10)) {
            return jD;
        }
        if (jD > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (jD < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return DurationKt.f(jD);
    }

    /* JADX INFO: renamed from: getInWholeSeconds-impl, reason: not valid java name */
    public static final long m8712getInWholeSecondsimpl(long j10) {
        return m8732toLongimpl(j10, DurationUnit.f78321e);
    }

    public static /* synthetic */ void getMinutesComponent$annotations() {
    }

    /* JADX INFO: renamed from: getMinutesComponent-impl, reason: not valid java name */
    public static final int m8713getMinutesComponentimpl(long j10) {
        if (m8718isInfiniteimpl(j10)) {
            return 0;
        }
        return (int) (m8710getInWholeMinutesimpl(j10) % ((long) 60));
    }

    public static /* synthetic */ void getNanosecondsComponent$annotations() {
    }

    /* JADX INFO: renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m8714getNanosecondsComponentimpl(long j10) {
        if (m8718isInfiniteimpl(j10)) {
            return 0;
        }
        return (int) (e(j10) ? DurationKt.f(d(j10) % ((long) 1000)) : d(j10) % ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS));
    }

    public static /* synthetic */ void getSecondsComponent$annotations() {
    }

    /* JADX INFO: renamed from: getSecondsComponent-impl, reason: not valid java name */
    public static final int m8715getSecondsComponentimpl(long j10) {
        if (m8718isInfiniteimpl(j10)) {
            return 0;
        }
        return (int) (m8712getInWholeSecondsimpl(j10) % ((long) 60));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8716hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m8717isFiniteimpl(long j10) {
        return !m8718isInfiniteimpl(j10);
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m8718isInfiniteimpl(long j10) {
        return j10 == f78313e || j10 == f78314f;
    }

    /* JADX INFO: renamed from: isNegative-impl, reason: not valid java name */
    public static final boolean m8719isNegativeimpl(long j10) {
        return j10 < 0;
    }

    /* JADX INFO: renamed from: isPositive-impl, reason: not valid java name */
    public static final boolean m8720isPositiveimpl(long j10) {
        return j10 > 0;
    }

    /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
    public static final long m8721minusLRDsOJo(long j10, long j11) {
        return m8722plusLRDsOJo(j10, m8737unaryMinusUwyO8pc(j11));
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m8722plusLRDsOJo(long j10, long j11) {
        if (m8718isInfiniteimpl(j10)) {
            if (m8717isFiniteimpl(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m8718isInfiniteimpl(j11)) {
            return j11;
        }
        if ((((int) j10) & 1) != (((int) j11) & 1)) {
            return e(j10) ? a(j10, d(j10), d(j11)) : a(j10, d(j11), d(j10));
        }
        long jD = d(j10) + d(j11);
        return f(j10) ? DurationKt.e(jD) : DurationKt.c(jD);
    }

    /* JADX INFO: renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m8724timesUwyO8pc(long j10, int i10) {
        if (m8718isInfiniteimpl(j10)) {
            if (i10 != 0) {
                return i10 > 0 ? j10 : m8737unaryMinusUwyO8pc(j10);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i10 == 0) {
            return f78312c;
        }
        long jD = d(j10);
        long j11 = i10;
        long j12 = jD * j11;
        if (!f(j10)) {
            return j12 / j11 == jD ? DurationKt.b(kotlin.ranges.m.coerceIn(j12, new LongRange(-4611686018427387903L, 4611686018427387903L))) : kotlin.math.b.getSign(jD) * kotlin.math.b.getSign(i10) > 0 ? f78313e : f78314f;
        }
        if (-2147483647L <= jD && jD < 2147483648L) {
            return DurationKt.d(j12);
        }
        if (j12 / j11 == jD) {
            return DurationKt.e(j12);
        }
        long jG = DurationKt.g(jD);
        long j13 = jG * j11;
        long jG2 = DurationKt.g((jD - DurationKt.f(jG)) * j11) + j13;
        return (j13 / j11 != jG || (jG2 ^ j13) < 0) ? kotlin.math.b.getSign(jD) * kotlin.math.b.getSign(i10) > 0 ? f78313e : f78314f : DurationKt.b(kotlin.ranges.m.coerceIn(jG2, new LongRange(-4611686018427387903L, 4611686018427387903L)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m8728toComponentsimpl(long j10, @NotNull s action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (T) action.invoke(Long.valueOf(m8706getInWholeDaysimpl(j10)), Integer.valueOf(m8705getHoursComponentimpl(j10)), Integer.valueOf(m8713getMinutesComponentimpl(j10)), Integer.valueOf(m8715getSecondsComponentimpl(j10)), Integer.valueOf(m8714getNanosecondsComponentimpl(j10)));
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    public static final double m8729toDoubleimpl(long j10, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 == f78313e) {
            return Double.POSITIVE_INFINITY;
        }
        if (j10 == f78314f) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(d(j10), c(j10), unit);
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    public static final int m8730toIntimpl(long j10, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (int) kotlin.ranges.m.coerceIn(m8732toLongimpl(j10, unit), -2147483648L, 2147483647L);
    }

    @NotNull
    /* JADX INFO: renamed from: toIsoString-impl, reason: not valid java name */
    public static final String m8731toIsoStringimpl(long j10) {
        StringBuilder sb2 = new StringBuilder();
        if (m8719isNegativeimpl(j10)) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jM8704getAbsoluteValueUwyO8pc = m8704getAbsoluteValueUwyO8pc(j10);
        long jM8707getInWholeHoursimpl = m8707getInWholeHoursimpl(jM8704getAbsoluteValueUwyO8pc);
        int iM8713getMinutesComponentimpl = m8713getMinutesComponentimpl(jM8704getAbsoluteValueUwyO8pc);
        int iM8715getSecondsComponentimpl = m8715getSecondsComponentimpl(jM8704getAbsoluteValueUwyO8pc);
        int iM8714getNanosecondsComponentimpl = m8714getNanosecondsComponentimpl(jM8704getAbsoluteValueUwyO8pc);
        if (m8718isInfiniteimpl(j10)) {
            jM8707getInWholeHoursimpl = 9999999999999L;
        }
        boolean z10 = false;
        boolean z11 = jM8707getInWholeHoursimpl != 0;
        boolean z12 = (iM8715getSecondsComponentimpl == 0 && iM8714getNanosecondsComponentimpl == 0) ? false : true;
        if (iM8713getMinutesComponentimpl != 0 || (z12 && z11)) {
            z10 = true;
        }
        if (z11) {
            sb2.append(jM8707getInWholeHoursimpl);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(iM8713getMinutesComponentimpl);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            b(j10, sb2, iM8715getSecondsComponentimpl, iM8714getNanosecondsComponentimpl, 9, ExifInterface.LATITUDE_SOUTH, true);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m8732toLongimpl(long j10, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 == f78313e) {
            return Long.MAX_VALUE;
        }
        if (j10 == f78314f) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(d(j10), c(j10), unit);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8733toStringimpl(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f78313e) {
            return "Infinity";
        }
        if (j10 == f78314f) {
            return "-Infinity";
        }
        boolean zM8719isNegativeimpl = m8719isNegativeimpl(j10);
        StringBuilder sb2 = new StringBuilder();
        if (zM8719isNegativeimpl) {
            sb2.append('-');
        }
        long jM8704getAbsoluteValueUwyO8pc = m8704getAbsoluteValueUwyO8pc(j10);
        long jM8706getInWholeDaysimpl = m8706getInWholeDaysimpl(jM8704getAbsoluteValueUwyO8pc);
        int iM8705getHoursComponentimpl = m8705getHoursComponentimpl(jM8704getAbsoluteValueUwyO8pc);
        int iM8713getMinutesComponentimpl = m8713getMinutesComponentimpl(jM8704getAbsoluteValueUwyO8pc);
        int iM8715getSecondsComponentimpl = m8715getSecondsComponentimpl(jM8704getAbsoluteValueUwyO8pc);
        int iM8714getNanosecondsComponentimpl = m8714getNanosecondsComponentimpl(jM8704getAbsoluteValueUwyO8pc);
        int i10 = 0;
        boolean z10 = jM8706getInWholeDaysimpl != 0;
        boolean z11 = iM8705getHoursComponentimpl != 0;
        boolean z12 = iM8713getMinutesComponentimpl != 0;
        boolean z13 = (iM8715getSecondsComponentimpl == 0 && iM8714getNanosecondsComponentimpl == 0) ? false : true;
        if (z10) {
            sb2.append(jM8706getInWholeDaysimpl);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM8705getHoursComponentimpl);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM8713getMinutesComponentimpl);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iM8715getSecondsComponentimpl != 0 || z10 || z11 || z12) {
                b(j10, sb2, iM8715getSecondsComponentimpl, iM8714getNanosecondsComponentimpl, 9, "s", false);
            } else if (iM8714getNanosecondsComponentimpl >= 1000000) {
                b(j10, sb2, iM8714getNanosecondsComponentimpl / PlaybackException.CUSTOM_ERROR_CODE_BASE, iM8714getNanosecondsComponentimpl % PlaybackException.CUSTOM_ERROR_CODE_BASE, 6, TimeValue.UNIT_MILLISECOND, false);
            } else if (iM8714getNanosecondsComponentimpl >= 1000) {
                b(j10, sb2, iM8714getNanosecondsComponentimpl / 1000, iM8714getNanosecondsComponentimpl % 1000, 3, "us", false);
            } else {
                sb2.append(iM8714getNanosecondsComponentimpl);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (zM8719isNegativeimpl && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: toString-impl$default, reason: not valid java name */
    public static /* synthetic */ String m8735toStringimpl$default(long j10, DurationUnit durationUnit, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return m8734toStringimpl(j10, durationUnit, i10);
    }

    /* JADX INFO: renamed from: truncateTo-UwyO8pc$kotlin_stdlib, reason: not valid java name */
    public static final long m8736truncateToUwyO8pc$kotlin_stdlib(long j10, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        DurationUnit durationUnitC = c(j10);
        if (unit.compareTo(durationUnitC) <= 0 || m8718isInfiniteimpl(j10)) {
            return j10;
        }
        return DurationKt.toDuration(d(j10) - (d(j10) % DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(1L, unit, durationUnitC)), durationUnitC);
    }

    /* JADX INFO: renamed from: unaryMinus-UwyO8pc, reason: not valid java name */
    public static final long m8737unaryMinusUwyO8pc(long j10) {
        return DurationKt.a(-d(j10), ((int) j10) & 1);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Duration duration) {
        return m8738compareToLRDsOJo(duration.m8739unboximpl());
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public int m8738compareToLRDsOJo(long j10) {
        return m8697compareToLRDsOJo(this.f78315a, j10);
    }

    public boolean equals(Object obj) {
        return m8702equalsimpl(this.f78315a, obj);
    }

    public int hashCode() {
        return m8716hashCodeimpl(this.f78315a);
    }

    @NotNull
    public String toString() {
        return m8733toStringimpl(this.f78315a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m8739unboximpl() {
        return this.f78315a;
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public static int m8697compareToLRDsOJo(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return Intrinsics.compare(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return m8719isNegativeimpl(j10) ? -i10 : i10;
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m8727toComponentsimpl(long j10, @NotNull r action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (T) action.invoke(Long.valueOf(m8707getInWholeHoursimpl(j10)), Integer.valueOf(m8713getMinutesComponentimpl(j10)), Integer.valueOf(m8715getSecondsComponentimpl(j10)), Integer.valueOf(m8714getNanosecondsComponentimpl(j10)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m8726toComponentsimpl(long j10, @NotNull q action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (T) action.invoke(Long.valueOf(m8710getInWholeMinutesimpl(j10)), Integer.valueOf(m8715getSecondsComponentimpl(j10)), Integer.valueOf(m8714getNanosecondsComponentimpl(j10)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m8725toComponentsimpl(long j10, @NotNull p action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (T) action.invoke(Long.valueOf(m8712getInWholeSecondsimpl(j10)), Integer.valueOf(m8714getNanosecondsComponentimpl(j10)));
    }

    /* JADX INFO: renamed from: div-UwyO8pc, reason: not valid java name */
    public static final long m8700divUwyO8pc(long j10, double d10) {
        int iRoundToInt = kotlin.math.b.roundToInt(d10);
        if (iRoundToInt == d10 && iRoundToInt != 0) {
            return m8701divUwyO8pc(j10, iRoundToInt);
        }
        DurationUnit durationUnitC = c(j10);
        return DurationKt.toDuration(m8729toDoubleimpl(j10, durationUnitC) / d10, durationUnitC);
    }

    /* JADX INFO: renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m8723timesUwyO8pc(long j10, double d10) {
        int iRoundToInt = kotlin.math.b.roundToInt(d10);
        if (iRoundToInt == d10) {
            return m8724timesUwyO8pc(j10, iRoundToInt);
        }
        DurationUnit durationUnitC = c(j10);
        return DurationKt.toDuration(m8729toDoubleimpl(j10, durationUnitC) * d10, durationUnitC);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static final String m8734toStringimpl(long j10, @NotNull DurationUnit unit, int i10) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (i10 >= 0) {
            double dM8729toDoubleimpl = m8729toDoubleimpl(j10, unit);
            if (Double.isInfinite(dM8729toDoubleimpl)) {
                return String.valueOf(dM8729toDoubleimpl);
            }
            return DurationJvmKt.formatToExactDecimals(dM8729toDoubleimpl, kotlin.ranges.m.coerceAtMost(i10, 12)) + DurationUnitKt__DurationUnitKt.shortName(unit);
        }
        throw new IllegalArgumentException(("decimals must be not negative, but was " + i10).toString());
    }
}
