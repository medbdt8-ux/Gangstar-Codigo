package okio.internal;

import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import oc.q;
import okio.Buffer;
import okio.ByteString;
import okio.C4168SegmentedByteString;
import okio.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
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

    public static final void commonCopyInto(@NotNull C4168SegmentedByteString c4168SegmentedByteString, int i10, @NotNull byte[] target, int i11, int i12) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        long j10 = i12;
        okio.SegmentedByteString.checkOffsetAndCount(c4168SegmentedByteString.size(), i10, j10);
        okio.SegmentedByteString.checkOffsetAndCount(target.length, i11, j10);
        int i13 = i12 + i10;
        int iSegment = segment(c4168SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c4168SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i15 = c4168SegmentedByteString.getDirectory$okio()[iSegment] - i14;
            int i16 = c4168SegmentedByteString.getDirectory$okio()[c4168SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            int i17 = i16 + (i10 - i14);
            n.copyInto(c4168SegmentedByteString.getSegments$okio()[iSegment], target, i11, i17, i17 + iMin);
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(@NotNull C4168SegmentedByteString c4168SegmentedByteString, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        if (obj == c4168SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c4168SegmentedByteString.size() && c4168SegmentedByteString.rangeEquals(0, byteString, 0, c4168SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(@NotNull C4168SegmentedByteString c4168SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        return c4168SegmentedByteString.getDirectory$okio()[c4168SegmentedByteString.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(@NotNull C4168SegmentedByteString c4168SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        int hashCode$okio = c4168SegmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = c4168SegmentedByteString.getSegments$okio().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = c4168SegmentedByteString.getDirectory$okio()[length + i10];
            int i14 = c4168SegmentedByteString.getDirectory$okio()[i10];
            byte[] bArr = c4168SegmentedByteString.getSegments$okio()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        c4168SegmentedByteString.setHashCode$okio(i11);
        return i11;
    }

    public static final byte commonInternalGet(@NotNull C4168SegmentedByteString c4168SegmentedByteString, int i10) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c4168SegmentedByteString.getDirectory$okio()[c4168SegmentedByteString.getSegments$okio().length - 1], i10, 1L);
        int iSegment = segment(c4168SegmentedByteString, i10);
        return c4168SegmentedByteString.getSegments$okio()[iSegment][(i10 - (iSegment == 0 ? 0 : c4168SegmentedByteString.getDirectory$okio()[iSegment - 1])) + c4168SegmentedByteString.getDirectory$okio()[c4168SegmentedByteString.getSegments$okio().length + iSegment]];
    }

    public static final boolean commonRangeEquals(@NotNull C4168SegmentedByteString c4168SegmentedByteString, int i10, @NotNull ByteString other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i10 < 0 || i10 > c4168SegmentedByteString.size() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iSegment = segment(c4168SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c4168SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i15 = c4168SegmentedByteString.getDirectory$okio()[iSegment] - i14;
            int i16 = c4168SegmentedByteString.getDirectory$okio()[c4168SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!other.rangeEquals(i11, c4168SegmentedByteString.getSegments$okio()[iSegment], i16 + (i10 - i14), iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
        return true;
    }

    @NotNull
    public static final ByteString commonSubstring(@NotNull C4168SegmentedByteString c4168SegmentedByteString, int i10, int i11) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c4168SegmentedByteString, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i10 + " < 0").toString());
        }
        if (iResolveDefaultParameter > c4168SegmentedByteString.size()) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + c4168SegmentedByteString.size() + ')').toString());
        }
        int i12 = iResolveDefaultParameter - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " < beginIndex=" + i10).toString());
        }
        if (i10 == 0 && iResolveDefaultParameter == c4168SegmentedByteString.size()) {
            return c4168SegmentedByteString;
        }
        if (i10 == iResolveDefaultParameter) {
            return ByteString.f81072e;
        }
        int iSegment = segment(c4168SegmentedByteString, i10);
        int iSegment2 = segment(c4168SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) n.copyOfRange(c4168SegmentedByteString.getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i13 = iSegment;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(c4168SegmentedByteString.getDirectory$okio()[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = c4168SegmentedByteString.getDirectory$okio()[c4168SegmentedByteString.getSegments$okio().length + i13];
                if (i13 == iSegment2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iSegment != 0 ? c4168SegmentedByteString.getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i10 - i16);
        return new C4168SegmentedByteString(bArr, iArr);
    }

    @NotNull
    public static final byte[] commonToByteArray(@NotNull C4168SegmentedByteString c4168SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        byte[] bArr = new byte[c4168SegmentedByteString.size()];
        int length = c4168SegmentedByteString.getSegments$okio().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = c4168SegmentedByteString.getDirectory$okio()[length + i10];
            int i14 = c4168SegmentedByteString.getDirectory$okio()[i10];
            int i15 = i14 - i11;
            n.copyInto(c4168SegmentedByteString.getSegments$okio()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    public static final void commonWrite(@NotNull C4168SegmentedByteString c4168SegmentedByteString, @NotNull Buffer buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i12 = i10 + i11;
        int iSegment = segment(c4168SegmentedByteString, i10);
        while (i10 < i12) {
            int i13 = iSegment == 0 ? 0 : c4168SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i14 = c4168SegmentedByteString.getDirectory$okio()[iSegment] - i13;
            int i15 = c4168SegmentedByteString.getDirectory$okio()[c4168SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = i15 + (i10 - i13);
            w wVar = new w(c4168SegmentedByteString.getSegments$okio()[iSegment], i16, i16 + iMin, true, false);
            w wVar2 = buffer.f81060a;
            if (wVar2 == null) {
                wVar.f81238g = wVar;
                wVar.f81237f = wVar;
                buffer.f81060a = wVar;
            } else {
                Intrinsics.checkNotNull(wVar2);
                w wVar3 = wVar2.f81238g;
                Intrinsics.checkNotNull(wVar3);
                wVar3.push(wVar);
            }
            i10 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i11));
    }

    public static final void forEachSegment(@NotNull C4168SegmentedByteString c4168SegmentedByteString, @NotNull q action) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int length = c4168SegmentedByteString.getSegments$okio().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = c4168SegmentedByteString.getDirectory$okio()[length + i10];
            int i13 = c4168SegmentedByteString.getDirectory$okio()[i10];
            action.invoke(c4168SegmentedByteString.getSegments$okio()[i10], Integer.valueOf(i12), Integer.valueOf(i13 - i11));
            i10++;
            i11 = i13;
        }
    }

    public static final int segment(@NotNull C4168SegmentedByteString c4168SegmentedByteString, int i10) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c4168SegmentedByteString.getDirectory$okio(), i10 + 1, 0, c4168SegmentedByteString.getSegments$okio().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public static final boolean commonRangeEquals(@NotNull C4168SegmentedByteString c4168SegmentedByteString, int i10, @NotNull byte[] other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(c4168SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i10 < 0 || i10 > c4168SegmentedByteString.size() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iSegment = segment(c4168SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c4168SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i15 = c4168SegmentedByteString.getDirectory$okio()[iSegment] - i14;
            int i16 = c4168SegmentedByteString.getDirectory$okio()[c4168SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!okio.SegmentedByteString.arrayRangeEquals(c4168SegmentedByteString.getSegments$okio()[iSegment], i16 + (i10 - i14), other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
        return true;
    }
}
