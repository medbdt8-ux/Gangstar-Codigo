package kotlin.ranges;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.a;
import kotlin.ranges.g;
import kotlin.ranges.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public class RangesKt___RangesKt extends RangesKt__RangesKt {
    public static final /* synthetic */ boolean byteRangeContains(ClosedRange closedRange, double d10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(d10);
        if (byteExactOrNull != null) {
            return closedRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static final byte coerceAtLeast(byte b10, byte b11) {
        return b10 < b11 ? b11 : b10;
    }

    public static final byte coerceAtMost(byte b10, byte b11) {
        return b10 > b11 ? b11 : b10;
    }

    @NotNull
    public static final <T extends Comparable<? super T>> T coerceIn(@NotNull T t10, @Nullable T t11, @Nullable T t12) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        if (t11 == null || t12 == null) {
            if (t11 != null && t10.compareTo(t11) < 0) {
                return t11;
            }
            if (t12 != null && t10.compareTo(t12) > 0) {
                return t12;
            }
        } else {
            if (t11.compareTo(t12) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t12 + " is less than minimum " + t11 + '.');
            }
            if (t10.compareTo(t11) < 0) {
                return t11;
            }
            if (t10.compareTo(t12) > 0) {
                return t12;
            }
        }
        return t10;
    }

    public static final /* synthetic */ boolean doubleRangeContains(ClosedRange closedRange, byte b10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Double.valueOf(b10));
    }

    @NotNull
    public static final g downTo(int i10, byte b10) {
        return g.f77996e.fromClosedRange(i10, b10, -1);
    }

    public static final int first(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        if (!gVar.isEmpty()) {
            return gVar.getFirst();
        }
        throw new NoSuchElementException("Progression " + gVar + " is empty.");
    }

    @Nullable
    public static final Integer firstOrNull(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        if (gVar.isEmpty()) {
            return null;
        }
        return Integer.valueOf(gVar.getFirst());
    }

    public static final /* synthetic */ boolean floatRangeContains(ClosedRange closedRange, byte b10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Float.valueOf(b10));
    }

    public static final boolean intRangeContains(@NotNull ClosedRange closedRange, byte b10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Integer.valueOf(b10));
    }

    public static final int last(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        if (!gVar.isEmpty()) {
            return gVar.getLast();
        }
        throw new NoSuchElementException("Progression " + gVar + " is empty.");
    }

    @Nullable
    public static final Integer lastOrNull(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        if (gVar.isEmpty()) {
            return null;
        }
        return Integer.valueOf(gVar.getLast());
    }

    public static final boolean longRangeContains(@NotNull ClosedRange closedRange, byte b10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Long.valueOf(b10));
    }

    public static int random(@NotNull IntRange intRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return RandomKt.nextInt(random, intRange);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Nullable
    public static final Integer randomOrNull(@NotNull IntRange intRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (intRange.isEmpty()) {
            return null;
        }
        return Integer.valueOf(RandomKt.nextInt(random, intRange));
    }

    @NotNull
    public static g reversed(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        return g.f77996e.fromClosedRange(gVar.getLast(), gVar.getFirst(), -gVar.getStep());
    }

    public static final boolean shortRangeContains(@NotNull ClosedRange closedRange, byte b10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Short.valueOf(b10));
    }

    @NotNull
    public static g step(@NotNull g gVar, int i10) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        RangesKt__RangesKt.checkStepIsPositive(i10 > 0, Integer.valueOf(i10));
        g.a aVar = g.f77996e;
        int first = gVar.getFirst();
        int last = gVar.getLast();
        if (gVar.getStep() <= 0) {
            i10 = -i10;
        }
        return aVar.fromClosedRange(first, last, i10);
    }

    @Nullable
    public static final Byte toByteExactOrNull(int i10) {
        if (-128 > i10 || i10 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) i10);
    }

    @Nullable
    public static final Integer toIntExactOrNull(long j10) {
        if (-2147483648L > j10 || j10 >= 2147483648L) {
            return null;
        }
        return Integer.valueOf((int) j10);
    }

    @Nullable
    public static final Long toLongExactOrNull(double d10) {
        if (-9.223372036854776E18d > d10 || d10 > 9.223372036854776E18d) {
            return null;
        }
        return Long.valueOf((long) d10);
    }

    @Nullable
    public static final Short toShortExactOrNull(int i10) {
        if (-32768 > i10 || i10 >= 32768) {
            return null;
        }
        return Short.valueOf((short) i10);
    }

    @NotNull
    public static final IntRange until(int i10, byte b10) {
        return new IntRange(i10, b10 - 1);
    }

    public static final /* synthetic */ boolean byteRangeContains(ClosedRange closedRange, float f10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(f10);
        if (byteExactOrNull != null) {
            return closedRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static double coerceAtLeast(double d10, double d11) {
        return d10 < d11 ? d11 : d10;
    }

    public static double coerceAtMost(double d10, double d11) {
        return d10 > d11 ? d11 : d10;
    }

    public static final boolean doubleRangeContains(@NotNull ClosedRange closedRange, float f10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Double.valueOf(f10));
    }

    @NotNull
    public static final i downTo(long j10, byte b10) {
        return i.f78004e.fromClosedRange(j10, b10, -1L);
    }

    @Nullable
    public static final Long firstOrNull(@NotNull i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        if (iVar.isEmpty()) {
            return null;
        }
        return Long.valueOf(iVar.getFirst());
    }

    public static final boolean floatRangeContains(@NotNull ClosedRange closedRange, double d10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Float.valueOf((float) d10));
    }

    public static final boolean intRangeContains(@NotNull OpenEndRange openEndRange, byte b10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        return openEndRange.contains(Integer.valueOf(b10));
    }

    @Nullable
    public static final Long lastOrNull(@NotNull i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        if (iVar.isEmpty()) {
            return null;
        }
        return Long.valueOf(iVar.getLast());
    }

    public static final boolean longRangeContains(@NotNull OpenEndRange openEndRange, byte b10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        return openEndRange.contains(Long.valueOf(b10));
    }

    @NotNull
    public static final i reversed(@NotNull i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        return i.f78004e.fromClosedRange(iVar.getLast(), iVar.getFirst(), -iVar.getStep());
    }

    public static final boolean shortRangeContains(@NotNull OpenEndRange openEndRange, byte b10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        return openEndRange.contains(Short.valueOf(b10));
    }

    @Nullable
    public static final Byte toByteExactOrNull(long j10) {
        if (-128 > j10 || j10 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) j10);
    }

    @Nullable
    public static final Integer toIntExactOrNull(double d10) {
        if (-2.147483648E9d > d10 || d10 > 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) d10);
    }

    @Nullable
    public static final Long toLongExactOrNull(float f10) {
        if (-9.223372E18f > f10 || f10 > 9.223372E18f) {
            return null;
        }
        return Long.valueOf((long) f10);
    }

    @Nullable
    public static final Short toShortExactOrNull(long j10) {
        if (-32768 > j10 || j10 >= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) {
            return null;
        }
        return Short.valueOf((short) j10);
    }

    @NotNull
    public static final LongRange until(long j10, byte b10) {
        return new LongRange(j10, ((long) b10) - 1);
    }

    public static final boolean byteRangeContains(@NotNull ClosedRange closedRange, int i10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(i10);
        if (byteExactOrNull != null) {
            return closedRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static float coerceAtLeast(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    public static float coerceAtMost(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    public static final boolean doubleRangeContains(@NotNull OpenEndRange openEndRange, float f10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        return openEndRange.contains(Double.valueOf(f10));
    }

    @NotNull
    public static final g downTo(byte b10, byte b11) {
        return g.f77996e.fromClosedRange(b10, b11, -1);
    }

    @Nullable
    public static final Character firstOrNull(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar.isEmpty()) {
            return null;
        }
        return Character.valueOf(aVar.getFirst());
    }

    public static final /* synthetic */ boolean floatRangeContains(ClosedRange closedRange, int i10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Float.valueOf(i10));
    }

    public static final /* synthetic */ boolean intRangeContains(ClosedRange closedRange, double d10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Integer intExactOrNull = toIntExactOrNull(d10);
        if (intExactOrNull != null) {
            return closedRange.contains(intExactOrNull);
        }
        return false;
    }

    @Nullable
    public static final Character lastOrNull(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar.isEmpty()) {
            return null;
        }
        return Character.valueOf(aVar.getLast());
    }

    public static final /* synthetic */ boolean longRangeContains(ClosedRange closedRange, double d10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Long longExactOrNull = toLongExactOrNull(d10);
        if (longExactOrNull != null) {
            return closedRange.contains(longExactOrNull);
        }
        return false;
    }

    public static final long random(@NotNull LongRange longRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(longRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return RandomKt.nextLong(random, longRange);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Nullable
    public static final Long randomOrNull(@NotNull LongRange longRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(longRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (longRange.isEmpty()) {
            return null;
        }
        return Long.valueOf(RandomKt.nextLong(random, longRange));
    }

    @NotNull
    public static final a reversed(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return a.f77980e.fromClosedRange(aVar.getLast(), aVar.getFirst(), -aVar.getStep());
    }

    public static final /* synthetic */ boolean shortRangeContains(ClosedRange closedRange, double d10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Short shortExactOrNull = toShortExactOrNull(d10);
        if (shortExactOrNull != null) {
            return closedRange.contains(shortExactOrNull);
        }
        return false;
    }

    @NotNull
    public static final i step(@NotNull i iVar, long j10) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        RangesKt__RangesKt.checkStepIsPositive(j10 > 0, Long.valueOf(j10));
        i.a aVar = i.f78004e;
        long first = iVar.getFirst();
        long last = iVar.getLast();
        if (iVar.getStep() <= 0) {
            j10 = -j10;
        }
        return aVar.fromClosedRange(first, last, j10);
    }

    @Nullable
    public static final Byte toByteExactOrNull(short s10) {
        if (-128 > s10 || s10 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) s10);
    }

    @Nullable
    public static final Integer toIntExactOrNull(float f10) {
        if (-2.1474836E9f > f10 || f10 > 2.1474836E9f) {
            return null;
        }
        return Integer.valueOf((int) f10);
    }

    @Nullable
    public static final Short toShortExactOrNull(double d10) {
        if (-32768.0d > d10 || d10 > 32767.0d) {
            return null;
        }
        return Short.valueOf((short) d10);
    }

    @NotNull
    public static final IntRange until(byte b10, byte b11) {
        return new IntRange(b10, b11 - 1);
    }

    public static final boolean byteRangeContains(@NotNull OpenEndRange openEndRange, int i10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(i10);
        if (byteExactOrNull != null) {
            return openEndRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static int coerceAtLeast(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    public static int coerceAtMost(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    public static final /* synthetic */ boolean doubleRangeContains(ClosedRange closedRange, int i10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Double.valueOf(i10));
    }

    @NotNull
    public static final g downTo(short s10, byte b10) {
        return g.f77996e.fromClosedRange(s10, b10, -1);
    }

    public static final long first(@NotNull i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        if (!iVar.isEmpty()) {
            return iVar.getFirst();
        }
        throw new NoSuchElementException("Progression " + iVar + " is empty.");
    }

    public static final /* synthetic */ boolean floatRangeContains(ClosedRange closedRange, long j10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Float.valueOf(j10));
    }

    public static final /* synthetic */ boolean intRangeContains(ClosedRange closedRange, float f10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Integer intExactOrNull = toIntExactOrNull(f10);
        if (intExactOrNull != null) {
            return closedRange.contains(intExactOrNull);
        }
        return false;
    }

    public static final long last(@NotNull i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        if (!iVar.isEmpty()) {
            return iVar.getLast();
        }
        throw new NoSuchElementException("Progression " + iVar + " is empty.");
    }

    public static final /* synthetic */ boolean longRangeContains(ClosedRange closedRange, float f10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Long longExactOrNull = toLongExactOrNull(f10);
        if (longExactOrNull != null) {
            return closedRange.contains(longExactOrNull);
        }
        return false;
    }

    public static final /* synthetic */ boolean shortRangeContains(ClosedRange closedRange, float f10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Short shortExactOrNull = toShortExactOrNull(f10);
        if (shortExactOrNull != null) {
            return closedRange.contains(shortExactOrNull);
        }
        return false;
    }

    @Nullable
    public static final Byte toByteExactOrNull(double d10) {
        if (-128.0d > d10 || d10 > 127.0d) {
            return null;
        }
        return Byte.valueOf((byte) d10);
    }

    @Nullable
    public static final Short toShortExactOrNull(float f10) {
        if (-32768.0f > f10 || f10 > 32767.0f) {
            return null;
        }
        return Short.valueOf((short) f10);
    }

    @NotNull
    public static final IntRange until(short s10, byte b10) {
        return new IntRange(s10, b10 - 1);
    }

    public static final boolean byteRangeContains(@NotNull ClosedRange closedRange, long j10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(j10);
        if (byteExactOrNull != null) {
            return closedRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static long coerceAtLeast(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    public static long coerceAtMost(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    public static final /* synthetic */ boolean doubleRangeContains(ClosedRange closedRange, long j10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Double.valueOf(j10));
    }

    @NotNull
    public static final a downTo(char c10, char c11) {
        return a.f77980e.fromClosedRange(c10, c11, -1);
    }

    public static final /* synthetic */ boolean floatRangeContains(ClosedRange closedRange, short s10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Float.valueOf(s10));
    }

    public static final boolean intRangeContains(@NotNull ClosedRange closedRange, long j10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Integer intExactOrNull = toIntExactOrNull(j10);
        if (intExactOrNull != null) {
            return closedRange.contains(intExactOrNull);
        }
        return false;
    }

    public static final boolean longRangeContains(@NotNull ClosedRange closedRange, int i10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Long.valueOf(i10));
    }

    public static final char random(@NotNull CharRange charRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(charRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return (char) random.nextInt(charRange.getFirst(), charRange.getLast() + 1);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Nullable
    public static final Character randomOrNull(@NotNull CharRange charRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(charRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (charRange.isEmpty()) {
            return null;
        }
        return Character.valueOf((char) random.nextInt(charRange.getFirst(), charRange.getLast() + 1));
    }

    public static final boolean shortRangeContains(@NotNull ClosedRange closedRange, int i10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Short shortExactOrNull = toShortExactOrNull(i10);
        if (shortExactOrNull != null) {
            return closedRange.contains(shortExactOrNull);
        }
        return false;
    }

    @NotNull
    public static final a step(@NotNull a aVar, int i10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        RangesKt__RangesKt.checkStepIsPositive(i10 > 0, Integer.valueOf(i10));
        a.C1068a c1068a = a.f77980e;
        char first = aVar.getFirst();
        char last = aVar.getLast();
        if (aVar.getStep() <= 0) {
            i10 = -i10;
        }
        return c1068a.fromClosedRange(first, last, i10);
    }

    @Nullable
    public static final Byte toByteExactOrNull(float f10) {
        if (-128.0f > f10 || f10 > 127.0f) {
            return null;
        }
        return Byte.valueOf((byte) f10);
    }

    @NotNull
    public static final CharRange until(char c10, char c11) {
        return Intrinsics.compare((int) c11, 0) <= 0 ? CharRange.f77970f.getEMPTY() : new CharRange(c10, (char) (c11 - 1));
    }

    public static final boolean byteRangeContains(@NotNull OpenEndRange openEndRange, long j10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(j10);
        if (byteExactOrNull != null) {
            return openEndRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static final short coerceAtLeast(short s10, short s11) {
        return s10 < s11 ? s11 : s10;
    }

    public static final short coerceAtMost(short s10, short s11) {
        return s10 > s11 ? s11 : s10;
    }

    public static final /* synthetic */ boolean doubleRangeContains(ClosedRange closedRange, short s10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Double.valueOf(s10));
    }

    @NotNull
    public static g downTo(int i10, int i11) {
        return g.f77996e.fromClosedRange(i10, i11, -1);
    }

    public static final boolean intRangeContains(@NotNull OpenEndRange openEndRange, long j10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        Integer intExactOrNull = toIntExactOrNull(j10);
        if (intExactOrNull != null) {
            return openEndRange.contains(intExactOrNull);
        }
        return false;
    }

    public static final boolean longRangeContains(@NotNull OpenEndRange openEndRange, int i10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        return openEndRange.contains(Long.valueOf(i10));
    }

    public static final boolean shortRangeContains(@NotNull OpenEndRange openEndRange, int i10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        Short shortExactOrNull = toShortExactOrNull(i10);
        if (shortExactOrNull != null) {
            return openEndRange.contains(shortExactOrNull);
        }
        return false;
    }

    public static final boolean byteRangeContains(@NotNull ClosedRange closedRange, short s10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(s10);
        if (byteExactOrNull != null) {
            return closedRange.contains(byteExactOrNull);
        }
        return false;
    }

    @NotNull
    public static <T extends Comparable<? super T>> T coerceAtLeast(@NotNull T t10, @NotNull T minimumValue) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(minimumValue, "minimumValue");
        return t10.compareTo(minimumValue) < 0 ? minimumValue : t10;
    }

    @NotNull
    public static final <T extends Comparable<? super T>> T coerceAtMost(@NotNull T t10, @NotNull T maximumValue) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(maximumValue, "maximumValue");
        return t10.compareTo(maximumValue) > 0 ? maximumValue : t10;
    }

    public static final byte coerceIn(byte b10, byte b11, byte b12) {
        if (b11 <= b12) {
            return b10 < b11 ? b11 : b10 > b12 ? b12 : b10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) b12) + " is less than minimum " + ((int) b11) + '.');
    }

    @NotNull
    public static final i downTo(long j10, int i10) {
        return i.f78004e.fromClosedRange(j10, i10, -1L);
    }

    public static final char first(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (!aVar.isEmpty()) {
            return aVar.getFirst();
        }
        throw new NoSuchElementException("Progression " + aVar + " is empty.");
    }

    public static final boolean intRangeContains(@NotNull ClosedRange closedRange, short s10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Integer.valueOf(s10));
    }

    public static final char last(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (!aVar.isEmpty()) {
            return aVar.getLast();
        }
        throw new NoSuchElementException("Progression " + aVar + " is empty.");
    }

    public static final boolean longRangeContains(@NotNull ClosedRange closedRange, short s10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        return closedRange.contains(Long.valueOf(s10));
    }

    public static final boolean shortRangeContains(@NotNull ClosedRange closedRange, long j10) {
        Intrinsics.checkNotNullParameter(closedRange, "<this>");
        Short shortExactOrNull = toShortExactOrNull(j10);
        if (shortExactOrNull != null) {
            return closedRange.contains(shortExactOrNull);
        }
        return false;
    }

    @NotNull
    public static IntRange until(int i10, int i11) {
        if (i11 <= Integer.MIN_VALUE) {
            return IntRange.f77972f.getEMPTY();
        }
        return new IntRange(i10, i11 - 1);
    }

    public static final boolean byteRangeContains(@NotNull OpenEndRange openEndRange, short s10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(s10);
        if (byteExactOrNull != null) {
            return openEndRange.contains(byteExactOrNull);
        }
        return false;
    }

    public static final short coerceIn(short s10, short s11, short s12) {
        if (s11 <= s12) {
            return s10 < s11 ? s11 : s10 > s12 ? s12 : s10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) s12) + " is less than minimum " + ((int) s11) + '.');
    }

    @NotNull
    public static final g downTo(byte b10, int i10) {
        return g.f77996e.fromClosedRange(b10, i10, -1);
    }

    public static final boolean intRangeContains(@NotNull OpenEndRange openEndRange, short s10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        return openEndRange.contains(Integer.valueOf(s10));
    }

    public static final boolean longRangeContains(@NotNull OpenEndRange openEndRange, short s10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        return openEndRange.contains(Long.valueOf(s10));
    }

    public static final boolean shortRangeContains(@NotNull OpenEndRange openEndRange, long j10) {
        Intrinsics.checkNotNullParameter(openEndRange, "<this>");
        Short shortExactOrNull = toShortExactOrNull(j10);
        if (shortExactOrNull != null) {
            return openEndRange.contains(shortExactOrNull);
        }
        return false;
    }

    public static int coerceIn(int i10, int i11, int i12) {
        if (i11 <= i12) {
            return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    @NotNull
    public static final g downTo(short s10, int i10) {
        return g.f77996e.fromClosedRange(s10, i10, -1);
    }

    @NotNull
    public static final LongRange until(long j10, int i10) {
        return new LongRange(j10, ((long) i10) - 1);
    }

    public static long coerceIn(long j10, long j11, long j12) {
        if (j11 <= j12) {
            return j10 < j11 ? j11 : j10 > j12 ? j12 : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j12 + " is less than minimum " + j11 + '.');
    }

    @NotNull
    public static final i downTo(int i10, long j10) {
        return i.f78004e.fromClosedRange(i10, j10, -1L);
    }

    @NotNull
    public static final IntRange until(byte b10, int i10) {
        if (i10 <= Integer.MIN_VALUE) {
            return IntRange.f77972f.getEMPTY();
        }
        return new IntRange(b10, i10 - 1);
    }

    public static float coerceIn(float f10, float f11, float f12) {
        if (f11 <= f12) {
            return f10 < f11 ? f11 : f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + '.');
    }

    @NotNull
    public static final i downTo(long j10, long j11) {
        return i.f78004e.fromClosedRange(j10, j11, -1L);
    }

    public static double coerceIn(double d10, double d11, double d12) {
        if (d11 <= d12) {
            return d10 < d11 ? d11 : d10 > d12 ? d12 : d10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d12 + " is less than minimum " + d11 + '.');
    }

    @NotNull
    public static final i downTo(byte b10, long j10) {
        return i.f78004e.fromClosedRange(b10, j10, -1L);
    }

    @NotNull
    public static final IntRange until(short s10, int i10) {
        if (i10 <= Integer.MIN_VALUE) {
            return IntRange.f77972f.getEMPTY();
        }
        return new IntRange(s10, i10 - 1);
    }

    @NotNull
    public static <T extends Comparable<? super T>> T coerceIn(@NotNull T t10, @NotNull ClosedFloatingPointRange range) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (!range.isEmpty()) {
            return (!range.lessThanOrEquals(t10, range.getStart()) || range.lessThanOrEquals(range.getStart(), t10)) ? (!range.lessThanOrEquals(range.getEndInclusive(), t10) || range.lessThanOrEquals(t10, range.getEndInclusive())) ? t10 : (T) range.getEndInclusive() : (T) range.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @NotNull
    public static final i downTo(short s10, long j10) {
        return i.f78004e.fromClosedRange(s10, j10, -1L);
    }

    @NotNull
    public static final g downTo(int i10, short s10) {
        return g.f77996e.fromClosedRange(i10, s10, -1);
    }

    @NotNull
    public static final LongRange until(int i10, long j10) {
        if (j10 <= Long.MIN_VALUE) {
            return LongRange.f77974f.getEMPTY();
        }
        return new LongRange(i10, j10 - 1);
    }

    @NotNull
    public static final i downTo(long j10, short s10) {
        return i.f78004e.fromClosedRange(j10, s10, -1L);
    }

    @NotNull
    public static final g downTo(byte b10, short s10) {
        return g.f77996e.fromClosedRange(b10, s10, -1);
    }

    @NotNull
    public static LongRange until(long j10, long j11) {
        if (j11 <= Long.MIN_VALUE) {
            return LongRange.f77974f.getEMPTY();
        }
        return new LongRange(j10, j11 - 1);
    }

    @NotNull
    public static final <T extends Comparable<? super T>> T coerceIn(@NotNull T t10, @NotNull ClosedRange range) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return (T) m.coerceIn((Comparable) t10, (ClosedFloatingPointRange) range);
        }
        if (!range.isEmpty()) {
            return t10.compareTo(range.getStart()) < 0 ? (T) range.getStart() : t10.compareTo(range.getEndInclusive()) > 0 ? (T) range.getEndInclusive() : t10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @NotNull
    public static final g downTo(short s10, short s11) {
        return g.f77996e.fromClosedRange(s10, s11, -1);
    }

    @NotNull
    public static final LongRange until(byte b10, long j10) {
        if (j10 <= Long.MIN_VALUE) {
            return LongRange.f77974f.getEMPTY();
        }
        return new LongRange(b10, j10 - 1);
    }

    @NotNull
    public static final LongRange until(short s10, long j10) {
        if (j10 <= Long.MIN_VALUE) {
            return LongRange.f77974f.getEMPTY();
        }
        return new LongRange(s10, j10 - 1);
    }

    @NotNull
    public static final IntRange until(int i10, short s10) {
        return new IntRange(i10, s10 - 1);
    }

    public static int coerceIn(int i10, @NotNull ClosedRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((Number) m.coerceIn(Integer.valueOf(i10), (ClosedFloatingPointRange) range)).intValue();
        }
        if (!range.isEmpty()) {
            return i10 < ((Number) range.getStart()).intValue() ? ((Number) range.getStart()).intValue() : i10 > ((Number) range.getEndInclusive()).intValue() ? ((Number) range.getEndInclusive()).intValue() : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @NotNull
    public static final LongRange until(long j10, short s10) {
        return new LongRange(j10, ((long) s10) - 1);
    }

    @NotNull
    public static final IntRange until(byte b10, short s10) {
        return new IntRange(b10, s10 - 1);
    }

    @NotNull
    public static final IntRange until(short s10, short s11) {
        return new IntRange(s10, s11 - 1);
    }

    public static long coerceIn(long j10, @NotNull ClosedRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((Number) m.coerceIn(Long.valueOf(j10), (ClosedFloatingPointRange) range)).longValue();
        }
        if (!range.isEmpty()) {
            return j10 < ((Number) range.getStart()).longValue() ? ((Number) range.getStart()).longValue() : j10 > ((Number) range.getEndInclusive()).longValue() ? ((Number) range.getEndInclusive()).longValue() : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }
}
