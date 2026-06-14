package kotlin.random;

import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.ULongRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class URandomKt {
    /* JADX INFO: renamed from: checkUIntRangeBounds-J1ME1BU, reason: not valid java name */
    public static final void m8620checkUIntRangeBoundsJ1ME1BU(int i10, int i11) {
        if (Integer.compare(i11 ^ Integer.MIN_VALUE, i10 ^ Integer.MIN_VALUE) <= 0) {
            throw new IllegalArgumentException(RandomKt.boundsErrorMessage(UInt.m8265boximpl(i10), UInt.m8265boximpl(i11)).toString());
        }
    }

    /* JADX INFO: renamed from: checkULongRangeBounds-eb3DHEI, reason: not valid java name */
    public static final void m8621checkULongRangeBoundseb3DHEI(long j10, long j11) {
        if (Long.compare(j11 ^ Long.MIN_VALUE, j10 ^ Long.MIN_VALUE) <= 0) {
            throw new IllegalArgumentException(RandomKt.boundsErrorMessage(ULong.m8290boximpl(j10), ULong.m8290boximpl(j11)).toString());
        }
    }

    @NotNull
    public static final byte[] nextUBytes(@NotNull Random random, int i10) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        return UByteArray.m8249constructorimpl(random.nextBytes(i10));
    }

    @NotNull
    /* JADX INFO: renamed from: nextUBytes-EVgfTAA, reason: not valid java name */
    public static final byte[] m8622nextUBytesEVgfTAA(@NotNull Random nextUBytes, @NotNull byte[] array) {
        Intrinsics.checkNotNullParameter(nextUBytes, "$this$nextUBytes");
        Intrinsics.checkNotNullParameter(array, "array");
        nextUBytes.nextBytes(array);
        return array;
    }

    @NotNull
    /* JADX INFO: renamed from: nextUBytes-Wvrt4B4, reason: not valid java name */
    public static final byte[] m8623nextUBytesWvrt4B4(@NotNull Random nextUBytes, @NotNull byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(nextUBytes, "$this$nextUBytes");
        Intrinsics.checkNotNullParameter(array, "array");
        nextUBytes.nextBytes(array, i10, i11);
        return array;
    }

    /* JADX INFO: renamed from: nextUBytes-Wvrt4B4$default, reason: not valid java name */
    public static /* synthetic */ byte[] m8624nextUBytesWvrt4B4$default(Random random, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = UByteArray.m8255getSizeimpl(bArr);
        }
        return m8623nextUBytesWvrt4B4(random, bArr, i10, i11);
    }

    public static final int nextUInt(@NotNull Random random) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        return UInt.m8266constructorimpl(random.nextInt());
    }

    /* JADX INFO: renamed from: nextUInt-a8DCA5k, reason: not valid java name */
    public static final int m8625nextUInta8DCA5k(@NotNull Random nextUInt, int i10, int i11) {
        Intrinsics.checkNotNullParameter(nextUInt, "$this$nextUInt");
        m8620checkUIntRangeBoundsJ1ME1BU(i10, i11);
        return UInt.m8266constructorimpl(nextUInt.nextInt(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) ^ Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: nextUInt-qCasIEU, reason: not valid java name */
    public static final int m8626nextUIntqCasIEU(@NotNull Random nextUInt, int i10) {
        Intrinsics.checkNotNullParameter(nextUInt, "$this$nextUInt");
        return m8625nextUInta8DCA5k(nextUInt, 0, i10);
    }

    public static final long nextULong(@NotNull Random random) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        return ULong.m8291constructorimpl(random.nextLong());
    }

    /* JADX INFO: renamed from: nextULong-V1Xi4fY, reason: not valid java name */
    public static final long m8627nextULongV1Xi4fY(@NotNull Random nextULong, long j10) {
        Intrinsics.checkNotNullParameter(nextULong, "$this$nextULong");
        return m8628nextULongjmpaWc(nextULong, 0L, j10);
    }

    /* JADX INFO: renamed from: nextULong-jmpaW-c, reason: not valid java name */
    public static final long m8628nextULongjmpaWc(@NotNull Random nextULong, long j10, long j11) {
        Intrinsics.checkNotNullParameter(nextULong, "$this$nextULong");
        m8621checkULongRangeBoundseb3DHEI(j10, j11);
        return ULong.m8291constructorimpl(nextULong.nextLong(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) ^ Long.MIN_VALUE);
    }

    public static final int nextUInt(@NotNull Random random, @NotNull UIntRange range) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (!range.isEmpty()) {
            return Integer.compare(range.m8668getLastpVg5ArA() ^ Integer.MIN_VALUE, (-1) ^ Integer.MIN_VALUE) < 0 ? m8625nextUInta8DCA5k(random, range.m8667getFirstpVg5ArA(), UInt.m8266constructorimpl(range.m8668getLastpVg5ArA() + 1)) : Integer.compare(range.m8667getFirstpVg5ArA() ^ Integer.MIN_VALUE, 0 ^ Integer.MIN_VALUE) > 0 ? UInt.m8266constructorimpl(m8625nextUInta8DCA5k(random, UInt.m8266constructorimpl(range.m8667getFirstpVg5ArA() - 1), range.m8668getLastpVg5ArA()) + 1) : nextUInt(random);
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + range);
    }

    public static final long nextULong(@NotNull Random random, @NotNull ULongRange range) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        if (Long.compare(range.m8672getLastsVKNKU() ^ Long.MIN_VALUE, (-1) ^ Long.MIN_VALUE) < 0) {
            return m8628nextULongjmpaWc(random, range.m8671getFirstsVKNKU(), ULong.m8291constructorimpl(range.m8672getLastsVKNKU() + ULong.m8291constructorimpl(((long) 1) & 4294967295L)));
        }
        if (Long.compare(range.m8671getFirstsVKNKU() ^ Long.MIN_VALUE, 0 ^ Long.MIN_VALUE) <= 0) {
            return nextULong(random);
        }
        long j10 = ((long) 1) & 4294967295L;
        return ULong.m8291constructorimpl(m8628nextULongjmpaWc(random, ULong.m8291constructorimpl(range.m8671getFirstsVKNKU() - ULong.m8291constructorimpl(j10)), range.m8672getLastsVKNKU()) + ULong.m8291constructorimpl(j10));
    }
}
