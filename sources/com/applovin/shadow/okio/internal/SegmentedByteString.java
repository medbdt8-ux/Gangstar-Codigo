package com.applovin.shadow.okio.internal;

import com.applovin.shadow.okio.Buffer;
import com.applovin.shadow.okio.ByteString;
import com.applovin.shadow.okio.C1428SegmentedByteString;
import com.applovin.shadow.okio.Segment;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.applovin.shadow.okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class SegmentedByteString {
    public static final int binarySearch(@NotNull int[] iArr, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    public static final void commonCopyInto(@NotNull C1428SegmentedByteString c1428SegmentedByteString, int i10, @NotNull byte[] target, int i11, int i12) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        long j10 = i12;
        com.applovin.shadow.okio.SegmentedByteString.checkOffsetAndCount(c1428SegmentedByteString.size(), i10, j10);
        com.applovin.shadow.okio.SegmentedByteString.checkOffsetAndCount(target.length, i11, j10);
        int i13 = i12 + i10;
        int iSegment = segment(c1428SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c1428SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i15 = c1428SegmentedByteString.getDirectory$okio()[iSegment] - i14;
            int i16 = c1428SegmentedByteString.getDirectory$okio()[c1428SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            int i17 = i16 + (i10 - i14);
            n.copyInto(c1428SegmentedByteString.getSegments$okio()[iSegment], target, i11, i17, i17 + iMin);
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(@NotNull C1428SegmentedByteString c1428SegmentedByteString, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        if (obj == c1428SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c1428SegmentedByteString.size() && c1428SegmentedByteString.rangeEquals(0, byteString, 0, c1428SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(@NotNull C1428SegmentedByteString c1428SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        return c1428SegmentedByteString.getDirectory$okio()[c1428SegmentedByteString.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(@NotNull C1428SegmentedByteString c1428SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        int hashCode$okio = c1428SegmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = c1428SegmentedByteString.getSegments$okio().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = c1428SegmentedByteString.getDirectory$okio()[length + i10];
            int i14 = c1428SegmentedByteString.getDirectory$okio()[i10];
            byte[] bArr = c1428SegmentedByteString.getSegments$okio()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        c1428SegmentedByteString.setHashCode$okio(i11);
        return i11;
    }

    public static final byte commonInternalGet(@NotNull C1428SegmentedByteString c1428SegmentedByteString, int i10) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        com.applovin.shadow.okio.SegmentedByteString.checkOffsetAndCount(c1428SegmentedByteString.getDirectory$okio()[c1428SegmentedByteString.getSegments$okio().length - 1], i10, 1L);
        int iSegment = segment(c1428SegmentedByteString, i10);
        return c1428SegmentedByteString.getSegments$okio()[iSegment][(i10 - (iSegment == 0 ? 0 : c1428SegmentedByteString.getDirectory$okio()[iSegment - 1])) + c1428SegmentedByteString.getDirectory$okio()[c1428SegmentedByteString.getSegments$okio().length + iSegment]];
    }

    public static final boolean commonRangeEquals(@NotNull C1428SegmentedByteString c1428SegmentedByteString, int i10, @NotNull ByteString other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i10 < 0 || i10 > c1428SegmentedByteString.size() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iSegment = segment(c1428SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c1428SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i15 = c1428SegmentedByteString.getDirectory$okio()[iSegment] - i14;
            int i16 = c1428SegmentedByteString.getDirectory$okio()[c1428SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!other.rangeEquals(i11, c1428SegmentedByteString.getSegments$okio()[iSegment], i16 + (i10 - i14), iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
        return true;
    }

    @NotNull
    public static final ByteString commonSubstring(@NotNull C1428SegmentedByteString c1428SegmentedByteString, int i10, int i11) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        int iResolveDefaultParameter = com.applovin.shadow.okio.SegmentedByteString.resolveDefaultParameter(c1428SegmentedByteString, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i10 + " < 0").toString());
        }
        if (iResolveDefaultParameter > c1428SegmentedByteString.size()) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + c1428SegmentedByteString.size() + ')').toString());
        }
        int i12 = iResolveDefaultParameter - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " < beginIndex=" + i10).toString());
        }
        if (i10 == 0 && iResolveDefaultParameter == c1428SegmentedByteString.size()) {
            return c1428SegmentedByteString;
        }
        if (i10 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c1428SegmentedByteString, i10);
        int iSegment2 = segment(c1428SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) n.copyOfRange(c1428SegmentedByteString.getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i13 = iSegment;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(c1428SegmentedByteString.getDirectory$okio()[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = c1428SegmentedByteString.getDirectory$okio()[c1428SegmentedByteString.getSegments$okio().length + i13];
                if (i13 == iSegment2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iSegment != 0 ? c1428SegmentedByteString.getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i10 - i16);
        return new C1428SegmentedByteString(bArr, iArr);
    }

    @NotNull
    public static final byte[] commonToByteArray(@NotNull C1428SegmentedByteString c1428SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        byte[] bArr = new byte[c1428SegmentedByteString.size()];
        int length = c1428SegmentedByteString.getSegments$okio().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = c1428SegmentedByteString.getDirectory$okio()[length + i10];
            int i14 = c1428SegmentedByteString.getDirectory$okio()[i10];
            int i15 = i14 - i11;
            n.copyInto(c1428SegmentedByteString.getSegments$okio()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    public static final void commonWrite(@NotNull C1428SegmentedByteString c1428SegmentedByteString, @NotNull Buffer buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i12 = i10 + i11;
        int iSegment = segment(c1428SegmentedByteString, i10);
        while (i10 < i12) {
            int i13 = iSegment == 0 ? 0 : c1428SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i14 = c1428SegmentedByteString.getDirectory$okio()[iSegment] - i13;
            int i15 = c1428SegmentedByteString.getDirectory$okio()[c1428SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = i15 + (i10 - i13);
            Segment segment = new Segment(c1428SegmentedByteString.getSegments$okio()[iSegment], i16, i16 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                Intrinsics.checkNotNull(segment2);
                Segment segment3 = segment2.prev;
                Intrinsics.checkNotNull(segment3);
                segment3.push(segment);
            }
            i10 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i11));
    }

    public static final void forEachSegment(@NotNull C1428SegmentedByteString c1428SegmentedByteString, @NotNull q action) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int length = c1428SegmentedByteString.getSegments$okio().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = c1428SegmentedByteString.getDirectory$okio()[length + i10];
            int i13 = c1428SegmentedByteString.getDirectory$okio()[i10];
            action.invoke(c1428SegmentedByteString.getSegments$okio()[i10], Integer.valueOf(i12), Integer.valueOf(i13 - i11));
            i10++;
            i11 = i13;
        }
    }

    public static final int segment(@NotNull C1428SegmentedByteString c1428SegmentedByteString, int i10) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c1428SegmentedByteString.getDirectory$okio(), i10 + 1, 0, c1428SegmentedByteString.getSegments$okio().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private static final void forEachSegment(C1428SegmentedByteString c1428SegmentedByteString, int i10, int i11, q qVar) {
        int iSegment = segment(c1428SegmentedByteString, i10);
        while (i10 < i11) {
            int i12 = iSegment == 0 ? 0 : c1428SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i13 = c1428SegmentedByteString.getDirectory$okio()[iSegment] - i12;
            int i14 = c1428SegmentedByteString.getDirectory$okio()[c1428SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i11, i13 + i12) - i10;
            qVar.invoke(c1428SegmentedByteString.getSegments$okio()[iSegment], Integer.valueOf(i14 + (i10 - i12)), Integer.valueOf(iMin));
            i10 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(@NotNull C1428SegmentedByteString c1428SegmentedByteString, int i10, @NotNull byte[] other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(c1428SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i10 < 0 || i10 > c1428SegmentedByteString.size() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iSegment = segment(c1428SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c1428SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i15 = c1428SegmentedByteString.getDirectory$okio()[iSegment] - i14;
            int i16 = c1428SegmentedByteString.getDirectory$okio()[c1428SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!com.applovin.shadow.okio.SegmentedByteString.arrayRangeEquals(c1428SegmentedByteString.getSegments$okio()[iSegment], i16 + (i10 - i14), other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
        return true;
    }
}
