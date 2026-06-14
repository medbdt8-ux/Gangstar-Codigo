package kotlin.internal;

import kotlin.UInt;
import kotlin.ULong;
import lc.b;
import lc.c;

/* JADX INFO: loaded from: classes10.dex */
public final class UProgressionUtilKt {
    private static final int a(int i10, int i11, int i12) {
        int iA = b.a(i10, i12);
        int iA2 = b.a(i11, i12);
        int iCompare = Integer.compare(iA ^ Integer.MIN_VALUE, iA2 ^ Integer.MIN_VALUE);
        int iM8266constructorimpl = UInt.m8266constructorimpl(iA - iA2);
        return iCompare >= 0 ? iM8266constructorimpl : UInt.m8266constructorimpl(iM8266constructorimpl + i12);
    }

    private static final long b(long j10, long j11, long j12) {
        long jA = c.a(j10, j12);
        long jA2 = c.a(j11, j12);
        int iCompare = Long.compare(jA ^ Long.MIN_VALUE, jA2 ^ Long.MIN_VALUE);
        long jM8291constructorimpl = ULong.m8291constructorimpl(jA - jA2);
        return iCompare >= 0 ? jM8291constructorimpl : ULong.m8291constructorimpl(jM8291constructorimpl + j12);
    }

    /* JADX INFO: renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m8618getProgressionLastElement7ftBX0g(long j10, long j11, long j12) {
        if (j12 > 0) {
            return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) >= 0 ? j11 : ULong.m8291constructorimpl(j11 - b(j11, j10, ULong.m8291constructorimpl(j12)));
        }
        if (j12 < 0) {
            return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) <= 0 ? j11 : ULong.m8291constructorimpl(j11 + b(j10, j11, ULong.m8291constructorimpl(-j12)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* JADX INFO: renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m8619getProgressionLastElementNkh28Cs(int i10, int i11, int i12) {
        if (i12 > 0) {
            return Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) >= 0 ? i11 : UInt.m8266constructorimpl(i11 - a(i11, i10, UInt.m8266constructorimpl(i12)));
        }
        if (i12 < 0) {
            return Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) <= 0 ? i11 : UInt.m8266constructorimpl(i11 + a(i10, i11, UInt.m8266constructorimpl(-i12)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
