package kotlin.ranges;

import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import java.util.NoSuchElementException;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.URandomKt;
import kotlin.ranges.n;
import kotlin.ranges.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class URangesKt___URangesKt {
    /* JADX INFO: renamed from: coerceAtLeast-5PvTz6A, reason: not valid java name */
    public static final short m8639coerceAtLeast5PvTz6A(short s10, short s11) {
        return Intrinsics.compare(s10 & 65535, 65535 & s11) < 0 ? s11 : s10;
    }

    /* JADX INFO: renamed from: coerceAtLeast-J1ME1BU, reason: not valid java name */
    public static final int m8640coerceAtLeastJ1ME1BU(int i10, int i11) {
        return Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) < 0 ? i11 : i10;
    }

    /* JADX INFO: renamed from: coerceAtLeast-Kr8caGY, reason: not valid java name */
    public static final byte m8641coerceAtLeastKr8caGY(byte b10, byte b11) {
        return Intrinsics.compare(b10 & 255, b11 & 255) < 0 ? b11 : b10;
    }

    /* JADX INFO: renamed from: coerceAtLeast-eb3DHEI, reason: not valid java name */
    public static final long m8642coerceAtLeasteb3DHEI(long j10, long j11) {
        return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) < 0 ? j11 : j10;
    }

    /* JADX INFO: renamed from: coerceAtMost-5PvTz6A, reason: not valid java name */
    public static final short m8643coerceAtMost5PvTz6A(short s10, short s11) {
        return Intrinsics.compare(s10 & 65535, 65535 & s11) > 0 ? s11 : s10;
    }

    /* JADX INFO: renamed from: coerceAtMost-J1ME1BU, reason: not valid java name */
    public static final int m8644coerceAtMostJ1ME1BU(int i10, int i11) {
        return Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) > 0 ? i11 : i10;
    }

    /* JADX INFO: renamed from: coerceAtMost-Kr8caGY, reason: not valid java name */
    public static final byte m8645coerceAtMostKr8caGY(byte b10, byte b11) {
        return Intrinsics.compare(b10 & 255, b11 & 255) > 0 ? b11 : b10;
    }

    /* JADX INFO: renamed from: coerceAtMost-eb3DHEI, reason: not valid java name */
    public static final long m8646coerceAtMosteb3DHEI(long j10, long j11) {
        return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) > 0 ? j11 : j10;
    }

    /* JADX INFO: renamed from: coerceIn-JPwROB0, reason: not valid java name */
    public static final long m8647coerceInJPwROB0(long j10, @NotNull ClosedRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((ULong) m.coerceIn(ULong.m8290boximpl(j10), (ClosedFloatingPointRange) range)).m8296unboximpl();
        }
        if (!range.isEmpty()) {
            return Long.compare(j10 ^ Long.MIN_VALUE, ((ULong) range.getStart()).m8296unboximpl() ^ Long.MIN_VALUE) < 0 ? ((ULong) range.getStart()).m8296unboximpl() : Long.compare(j10 ^ Long.MIN_VALUE, ((ULong) range.getEndInclusive()).m8296unboximpl() ^ Long.MIN_VALUE) > 0 ? ((ULong) range.getEndInclusive()).m8296unboximpl() : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    /* JADX INFO: renamed from: coerceIn-VKSA0NQ, reason: not valid java name */
    public static final short m8648coerceInVKSA0NQ(short s10, short s11, short s12) {
        int i10 = s11 & 65535;
        int i11 = s12 & 65535;
        if (Intrinsics.compare(i10, i11) <= 0) {
            int i12 = 65535 & s10;
            return Intrinsics.compare(i12, i10) < 0 ? s11 : Intrinsics.compare(i12, i11) > 0 ? s12 : s10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) UShort.m8320toStringimpl(s12)) + " is less than minimum " + ((Object) UShort.m8320toStringimpl(s11)) + '.');
    }

    /* JADX INFO: renamed from: coerceIn-WZ9TVnA, reason: not valid java name */
    public static final int m8649coerceInWZ9TVnA(int i10, int i11, int i12) {
        if (Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) <= 0) {
            return Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) < 0 ? i11 : Integer.compare(i10 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) > 0 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) UInt.m8270toStringimpl(i12)) + " is less than minimum " + ((Object) UInt.m8270toStringimpl(i11)) + '.');
    }

    /* JADX INFO: renamed from: coerceIn-b33U2AM, reason: not valid java name */
    public static final byte m8650coerceInb33U2AM(byte b10, byte b11, byte b12) {
        int i10 = b11 & 255;
        int i11 = b12 & 255;
        if (Intrinsics.compare(i10, i11) <= 0) {
            int i12 = b10 & 255;
            return Intrinsics.compare(i12, i10) < 0 ? b11 : Intrinsics.compare(i12, i11) > 0 ? b12 : b10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) UByte.m8245toStringimpl(b12)) + " is less than minimum " + ((Object) UByte.m8245toStringimpl(b11)) + '.');
    }

    /* JADX INFO: renamed from: coerceIn-sambcqE, reason: not valid java name */
    public static final long m8651coerceInsambcqE(long j10, long j11, long j12) {
        if (Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) <= 0) {
            return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) < 0 ? j11 : Long.compare(j10 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) > 0 ? j12 : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) ULong.m8295toStringimpl(j12)) + " is less than minimum " + ((Object) ULong.m8295toStringimpl(j11)) + '.');
    }

    /* JADX INFO: renamed from: coerceIn-wuiCnnA, reason: not valid java name */
    public static final int m8652coerceInwuiCnnA(int i10, @NotNull ClosedRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((UInt) m.coerceIn(UInt.m8265boximpl(i10), (ClosedFloatingPointRange) range)).m8271unboximpl();
        }
        if (!range.isEmpty()) {
            return Integer.compare(i10 ^ Integer.MIN_VALUE, ((UInt) range.getStart()).m8271unboximpl() ^ Integer.MIN_VALUE) < 0 ? ((UInt) range.getStart()).m8271unboximpl() : Integer.compare(i10 ^ Integer.MIN_VALUE, ((UInt) range.getEndInclusive()).m8271unboximpl() ^ Integer.MIN_VALUE) > 0 ? ((UInt) range.getEndInclusive()).m8271unboximpl() : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    /* JADX INFO: renamed from: contains-68kG9v0, reason: not valid java name */
    public static final boolean m8653contains68kG9v0(@NotNull UIntRange contains, byte b10) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        return contains.m8630containsWZ4Q5Ns(UInt.m8266constructorimpl(b10 & 255));
    }

    /* JADX INFO: renamed from: contains-Gab390E, reason: not valid java name */
    public static final boolean m8654containsGab390E(@NotNull ULongRange contains, int i10) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        return contains.m8635containsVKZWuLQ(ULong.m8291constructorimpl(((long) i10) & 4294967295L));
    }

    /* JADX INFO: renamed from: contains-ULb-yJY, reason: not valid java name */
    public static final boolean m8655containsULbyJY(@NotNull ULongRange contains, byte b10) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        return contains.m8635containsVKZWuLQ(ULong.m8291constructorimpl(((long) b10) & 255));
    }

    /* JADX INFO: renamed from: contains-ZsK3CEQ, reason: not valid java name */
    public static final boolean m8656containsZsK3CEQ(@NotNull UIntRange contains, short s10) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        return contains.m8630containsWZ4Q5Ns(UInt.m8266constructorimpl(s10 & 65535));
    }

    /* JADX INFO: renamed from: contains-fz5IDCE, reason: not valid java name */
    public static final boolean m8657containsfz5IDCE(@NotNull UIntRange contains, long j10) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        return ULong.m8291constructorimpl(j10 >>> 32) == 0 && contains.m8630containsWZ4Q5Ns(UInt.m8266constructorimpl((int) j10));
    }

    /* JADX INFO: renamed from: contains-uhHAxoY, reason: not valid java name */
    public static final boolean m8658containsuhHAxoY(@NotNull ULongRange contains, short s10) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        return contains.m8635containsVKZWuLQ(ULong.m8291constructorimpl(((long) s10) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @NotNull
    /* JADX INFO: renamed from: downTo-5PvTz6A, reason: not valid java name */
    public static final n m8659downTo5PvTz6A(short s10, short s11) {
        return n.f78016e.m8669fromClosedRangeNkh28Cs(UInt.m8266constructorimpl(s10 & 65535), UInt.m8266constructorimpl(s11 & 65535), -1);
    }

    @NotNull
    /* JADX INFO: renamed from: downTo-J1ME1BU, reason: not valid java name */
    public static final n m8660downToJ1ME1BU(int i10, int i11) {
        return n.f78016e.m8669fromClosedRangeNkh28Cs(i10, i11, -1);
    }

    @NotNull
    /* JADX INFO: renamed from: downTo-Kr8caGY, reason: not valid java name */
    public static final n m8661downToKr8caGY(byte b10, byte b11) {
        return n.f78016e.m8669fromClosedRangeNkh28Cs(UInt.m8266constructorimpl(b10 & 255), UInt.m8266constructorimpl(b11 & 255), -1);
    }

    @NotNull
    /* JADX INFO: renamed from: downTo-eb3DHEI, reason: not valid java name */
    public static final p m8662downToeb3DHEI(long j10, long j11) {
        return p.f78024e.m8673fromClosedRange7ftBX0g(j10, j11, -1L);
    }

    public static final int first(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        if (!nVar.isEmpty()) {
            return nVar.m8667getFirstpVg5ArA();
        }
        throw new NoSuchElementException("Progression " + nVar + " is empty.");
    }

    @Nullable
    public static final UInt firstOrNull(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        if (nVar.isEmpty()) {
            return null;
        }
        return UInt.m8265boximpl(nVar.m8667getFirstpVg5ArA());
    }

    public static final int last(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        if (!nVar.isEmpty()) {
            return nVar.m8668getLastpVg5ArA();
        }
        throw new NoSuchElementException("Progression " + nVar + " is empty.");
    }

    @Nullable
    public static final UInt lastOrNull(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        if (nVar.isEmpty()) {
            return null;
        }
        return UInt.m8265boximpl(nVar.m8668getLastpVg5ArA());
    }

    public static final int random(@NotNull UIntRange uIntRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(uIntRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return URandomKt.nextUInt(random, uIntRange);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Nullable
    public static final UInt randomOrNull(@NotNull UIntRange uIntRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(uIntRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (uIntRange.isEmpty()) {
            return null;
        }
        return UInt.m8265boximpl(URandomKt.nextUInt(random, uIntRange));
    }

    @NotNull
    public static final n reversed(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return n.f78016e.m8669fromClosedRangeNkh28Cs(nVar.m8668getLastpVg5ArA(), nVar.m8667getFirstpVg5ArA(), -nVar.getStep());
    }

    @NotNull
    public static final n step(@NotNull n nVar, int i10) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        RangesKt__RangesKt.checkStepIsPositive(i10 > 0, Integer.valueOf(i10));
        n.a aVar = n.f78016e;
        int iM8667getFirstpVg5ArA = nVar.m8667getFirstpVg5ArA();
        int iM8668getLastpVg5ArA = nVar.m8668getLastpVg5ArA();
        if (nVar.getStep() <= 0) {
            i10 = -i10;
        }
        return aVar.m8669fromClosedRangeNkh28Cs(iM8667getFirstpVg5ArA, iM8668getLastpVg5ArA, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: until-5PvTz6A, reason: not valid java name */
    public static final UIntRange m8663until5PvTz6A(short s10, short s11) {
        return Intrinsics.compare(s11 & 65535, 0) <= 0 ? UIntRange.f77976f.getEMPTY() : new UIntRange(UInt.m8266constructorimpl(s10 & 65535), UInt.m8266constructorimpl(UInt.m8266constructorimpl(r3) - 1), null);
    }

    @NotNull
    /* JADX INFO: renamed from: until-J1ME1BU, reason: not valid java name */
    public static final UIntRange m8664untilJ1ME1BU(int i10, int i11) {
        return Integer.compare(i11 ^ Integer.MIN_VALUE, 0 ^ Integer.MIN_VALUE) <= 0 ? UIntRange.f77976f.getEMPTY() : new UIntRange(i10, UInt.m8266constructorimpl(i11 - 1), null);
    }

    @NotNull
    /* JADX INFO: renamed from: until-Kr8caGY, reason: not valid java name */
    public static final UIntRange m8665untilKr8caGY(byte b10, byte b11) {
        return Intrinsics.compare(b11 & 255, 0) <= 0 ? UIntRange.f77976f.getEMPTY() : new UIntRange(UInt.m8266constructorimpl(b10 & 255), UInt.m8266constructorimpl(UInt.m8266constructorimpl(r3) - 1), null);
    }

    @NotNull
    /* JADX INFO: renamed from: until-eb3DHEI, reason: not valid java name */
    public static final ULongRange m8666untileb3DHEI(long j10, long j11) {
        return Long.compare(j11 ^ Long.MIN_VALUE, 0 ^ Long.MIN_VALUE) <= 0 ? ULongRange.f77978f.getEMPTY() : new ULongRange(j10, ULong.m8291constructorimpl(j11 - ULong.m8291constructorimpl(((long) 1) & 4294967295L)), null);
    }

    @Nullable
    public static final ULong firstOrNull(@NotNull p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        if (pVar.isEmpty()) {
            return null;
        }
        return ULong.m8290boximpl(pVar.m8671getFirstsVKNKU());
    }

    @Nullable
    public static final ULong lastOrNull(@NotNull p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        if (pVar.isEmpty()) {
            return null;
        }
        return ULong.m8290boximpl(pVar.m8672getLastsVKNKU());
    }

    @NotNull
    public static final p reversed(@NotNull p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        return p.f78024e.m8673fromClosedRange7ftBX0g(pVar.m8672getLastsVKNKU(), pVar.m8671getFirstsVKNKU(), -pVar.getStep());
    }

    public static final long random(@NotNull ULongRange uLongRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(uLongRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return URandomKt.nextULong(random, uLongRange);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Nullable
    public static final ULong randomOrNull(@NotNull ULongRange uLongRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(uLongRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (uLongRange.isEmpty()) {
            return null;
        }
        return ULong.m8290boximpl(URandomKt.nextULong(random, uLongRange));
    }

    @NotNull
    public static final p step(@NotNull p pVar, long j10) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        RangesKt__RangesKt.checkStepIsPositive(j10 > 0, Long.valueOf(j10));
        p.a aVar = p.f78024e;
        long jM8671getFirstsVKNKU = pVar.m8671getFirstsVKNKU();
        long jM8672getLastsVKNKU = pVar.m8672getLastsVKNKU();
        if (pVar.getStep() <= 0) {
            j10 = -j10;
        }
        return aVar.m8673fromClosedRange7ftBX0g(jM8671getFirstsVKNKU, jM8672getLastsVKNKU, j10);
    }

    public static final long first(@NotNull p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        if (!pVar.isEmpty()) {
            return pVar.m8671getFirstsVKNKU();
        }
        throw new NoSuchElementException("Progression " + pVar + " is empty.");
    }

    public static final long last(@NotNull p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        if (!pVar.isEmpty()) {
            return pVar.m8672getLastsVKNKU();
        }
        throw new NoSuchElementException("Progression " + pVar + " is empty.");
    }
}
