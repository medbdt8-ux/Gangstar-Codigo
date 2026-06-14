package kotlin.collections.unsigned;

import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.UnsignedKt;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class UArraysKt___UArraysJvmKt {

    public static final class a extends kotlin.collections.d implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int[] f77684a;

        a(int[] iArr) {
            this.f77684a = iArr;
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof UInt) {
                return m8389containsWZ4Q5Ns(((UInt) obj).m8271unboximpl());
            }
            return false;
        }

        /* JADX INFO: renamed from: contains-WZ4Q5Ns, reason: not valid java name */
        public boolean m8389containsWZ4Q5Ns(int i10) {
            return UIntArray.m8275containsWZ4Q5Ns(this.f77684a, i10);
        }

        @Override // kotlin.collections.d, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i10) {
            return UInt.m8265boximpl(m8390getpVg5ArA(i10));
        }

        /* JADX INFO: renamed from: get-pVg5ArA, reason: not valid java name */
        public int m8390getpVg5ArA(int i10) {
            return UIntArray.m8279getpVg5ArA(this.f77684a, i10);
        }

        @Override // kotlin.collections.d, kotlin.collections.b
        public int getSize() {
            return UIntArray.m8280getSizeimpl(this.f77684a);
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof UInt) {
                return m8391indexOfWZ4Q5Ns(((UInt) obj).m8271unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: indexOf-WZ4Q5Ns, reason: not valid java name */
        public int m8391indexOfWZ4Q5Ns(int i10) {
            return n.indexOf(this.f77684a, i10);
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return UIntArray.m8282isEmptyimpl(this.f77684a);
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof UInt) {
                return m8392lastIndexOfWZ4Q5Ns(((UInt) obj).m8271unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: lastIndexOf-WZ4Q5Ns, reason: not valid java name */
        public int m8392lastIndexOfWZ4Q5Ns(int i10) {
            return n.lastIndexOf(this.f77684a, i10);
        }
    }

    public static final class b extends kotlin.collections.d implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long[] f77685a;

        b(long[] jArr) {
            this.f77685a = jArr;
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof ULong) {
                return m8393containsVKZWuLQ(((ULong) obj).m8296unboximpl());
            }
            return false;
        }

        /* JADX INFO: renamed from: contains-VKZWuLQ, reason: not valid java name */
        public boolean m8393containsVKZWuLQ(long j10) {
            return ULongArray.m8300containsVKZWuLQ(this.f77685a, j10);
        }

        @Override // kotlin.collections.d, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i10) {
            return ULong.m8290boximpl(m8394getsVKNKU(i10));
        }

        /* JADX INFO: renamed from: get-s-VKNKU, reason: not valid java name */
        public long m8394getsVKNKU(int i10) {
            return ULongArray.m8304getsVKNKU(this.f77685a, i10);
        }

        @Override // kotlin.collections.d, kotlin.collections.b
        public int getSize() {
            return ULongArray.m8305getSizeimpl(this.f77685a);
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof ULong) {
                return m8395indexOfVKZWuLQ(((ULong) obj).m8296unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: indexOf-VKZWuLQ, reason: not valid java name */
        public int m8395indexOfVKZWuLQ(long j10) {
            return n.indexOf(this.f77685a, j10);
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return ULongArray.m8307isEmptyimpl(this.f77685a);
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof ULong) {
                return m8396lastIndexOfVKZWuLQ(((ULong) obj).m8296unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: lastIndexOf-VKZWuLQ, reason: not valid java name */
        public int m8396lastIndexOfVKZWuLQ(long j10) {
            return n.lastIndexOf(this.f77685a, j10);
        }
    }

    public static final class c extends kotlin.collections.d implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f77686a;

        c(byte[] bArr) {
            this.f77686a = bArr;
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof UByte) {
                return m8397contains7apg3OU(((UByte) obj).m8246unboximpl());
            }
            return false;
        }

        /* JADX INFO: renamed from: contains-7apg3OU, reason: not valid java name */
        public boolean m8397contains7apg3OU(byte b10) {
            return UByteArray.m8250contains7apg3OU(this.f77686a, b10);
        }

        @Override // kotlin.collections.d, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i10) {
            return UByte.m8240boximpl(m8398getw2LRezQ(i10));
        }

        /* JADX INFO: renamed from: get-w2LRezQ, reason: not valid java name */
        public byte m8398getw2LRezQ(int i10) {
            return UByteArray.m8254getw2LRezQ(this.f77686a, i10);
        }

        @Override // kotlin.collections.d, kotlin.collections.b
        public int getSize() {
            return UByteArray.m8255getSizeimpl(this.f77686a);
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof UByte) {
                return m8399indexOf7apg3OU(((UByte) obj).m8246unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: indexOf-7apg3OU, reason: not valid java name */
        public int m8399indexOf7apg3OU(byte b10) {
            return n.indexOf(this.f77686a, b10);
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return UByteArray.m8257isEmptyimpl(this.f77686a);
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof UByte) {
                return m8400lastIndexOf7apg3OU(((UByte) obj).m8246unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: lastIndexOf-7apg3OU, reason: not valid java name */
        public int m8400lastIndexOf7apg3OU(byte b10) {
            return n.lastIndexOf(this.f77686a, b10);
        }
    }

    public static final class d extends kotlin.collections.d implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ short[] f77687a;

        d(short[] sArr) {
            this.f77687a = sArr;
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof UShort) {
                return m8401containsxj2QHRw(((UShort) obj).m8321unboximpl());
            }
            return false;
        }

        /* JADX INFO: renamed from: contains-xj2QHRw, reason: not valid java name */
        public boolean m8401containsxj2QHRw(short s10) {
            return UShortArray.m8325containsxj2QHRw(this.f77687a, s10);
        }

        @Override // kotlin.collections.d, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i10) {
            return UShort.m8315boximpl(m8402getMh2AYeg(i10));
        }

        /* JADX INFO: renamed from: get-Mh2AYeg, reason: not valid java name */
        public short m8402getMh2AYeg(int i10) {
            return UShortArray.m8329getMh2AYeg(this.f77687a, i10);
        }

        @Override // kotlin.collections.d, kotlin.collections.b
        public int getSize() {
            return UShortArray.m8330getSizeimpl(this.f77687a);
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof UShort) {
                return m8403indexOfxj2QHRw(((UShort) obj).m8321unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: indexOf-xj2QHRw, reason: not valid java name */
        public int m8403indexOfxj2QHRw(short s10) {
            return n.indexOf(this.f77687a, s10);
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return UShortArray.m8332isEmptyimpl(this.f77687a);
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof UShort) {
                return m8404lastIndexOfxj2QHRw(((UShort) obj).m8321unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: lastIndexOf-xj2QHRw, reason: not valid java name */
        public int m8404lastIndexOfxj2QHRw(short s10) {
            return n.lastIndexOf(this.f77687a, s10);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: asList--ajY-9A, reason: not valid java name */
    public static final List<UInt> m8361asListajY9A(@NotNull int[] asList) {
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        return new a(asList);
    }

    @NotNull
    /* JADX INFO: renamed from: asList-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m8362asListGBYM_sE(@NotNull byte[] asList) {
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        return new c(asList);
    }

    @NotNull
    /* JADX INFO: renamed from: asList-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m8363asListQwZRm1k(@NotNull long[] asList) {
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        return new b(asList);
    }

    @NotNull
    /* JADX INFO: renamed from: asList-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m8364asListrL5Bavg(@NotNull short[] asList) {
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        return new d(asList);
    }

    /* JADX INFO: renamed from: binarySearch-2fe2U9s, reason: not valid java name */
    public static final int m8365binarySearch2fe2U9s(@NotNull int[] binarySearch, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(binarySearch, "$this$binarySearch");
        kotlin.collections.d.Companion.checkRangeIndexes$kotlin_stdlib(i11, i12, UIntArray.m8280getSizeimpl(binarySearch));
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int iUintCompare = UnsignedKt.uintCompare(binarySearch[i14], i10);
            if (iUintCompare < 0) {
                i11 = i14 + 1;
            } else {
                if (iUintCompare <= 0) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* JADX INFO: renamed from: binarySearch-2fe2U9s$default, reason: not valid java name */
    public static /* synthetic */ int m8366binarySearch2fe2U9s$default(int[] iArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = UIntArray.m8280getSizeimpl(iArr);
        }
        return m8365binarySearch2fe2U9s(iArr, i10, i11, i12);
    }

    /* JADX INFO: renamed from: binarySearch-EtDCXyQ, reason: not valid java name */
    public static final int m8367binarySearchEtDCXyQ(@NotNull short[] binarySearch, short s10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(binarySearch, "$this$binarySearch");
        kotlin.collections.d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, UShortArray.m8330getSizeimpl(binarySearch));
        int i12 = s10 & 65535;
        int i13 = i11 - 1;
        while (i10 <= i13) {
            int i14 = (i10 + i13) >>> 1;
            int iUintCompare = UnsignedKt.uintCompare(binarySearch[i14], i12);
            if (iUintCompare < 0) {
                i10 = i14 + 1;
            } else {
                if (iUintCompare <= 0) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: binarySearch-EtDCXyQ$default, reason: not valid java name */
    public static /* synthetic */ int m8368binarySearchEtDCXyQ$default(short[] sArr, short s10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = UShortArray.m8330getSizeimpl(sArr);
        }
        return m8367binarySearchEtDCXyQ(sArr, s10, i10, i11);
    }

    /* JADX INFO: renamed from: binarySearch-K6DWlUc, reason: not valid java name */
    public static final int m8369binarySearchK6DWlUc(@NotNull long[] binarySearch, long j10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(binarySearch, "$this$binarySearch");
        kotlin.collections.d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, ULongArray.m8305getSizeimpl(binarySearch));
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int iUlongCompare = UnsignedKt.ulongCompare(binarySearch[i13], j10);
            if (iUlongCompare < 0) {
                i10 = i13 + 1;
            } else {
                if (iUlongCompare <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: binarySearch-K6DWlUc$default, reason: not valid java name */
    public static /* synthetic */ int m8370binarySearchK6DWlUc$default(long[] jArr, long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = ULongArray.m8305getSizeimpl(jArr);
        }
        return m8369binarySearchK6DWlUc(jArr, j10, i10, i11);
    }

    /* JADX INFO: renamed from: binarySearch-WpHrYlw, reason: not valid java name */
    public static final int m8371binarySearchWpHrYlw(@NotNull byte[] binarySearch, byte b10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(binarySearch, "$this$binarySearch");
        kotlin.collections.d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, UByteArray.m8255getSizeimpl(binarySearch));
        int i12 = b10 & 255;
        int i13 = i11 - 1;
        while (i10 <= i13) {
            int i14 = (i10 + i13) >>> 1;
            int iUintCompare = UnsignedKt.uintCompare(binarySearch[i14], i12);
            if (iUintCompare < 0) {
                i10 = i14 + 1;
            } else {
                if (iUintCompare <= 0) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: binarySearch-WpHrYlw$default, reason: not valid java name */
    public static /* synthetic */ int m8372binarySearchWpHrYlw$default(byte[] bArr, byte b10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = UByteArray.m8255getSizeimpl(bArr);
        }
        return m8371binarySearchWpHrYlw(bArr, b10, i10, i11);
    }

    /* JADX INFO: renamed from: max--ajY-9A, reason: not valid java name */
    public static final /* synthetic */ UInt m8373maxajY9A(int[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        return UArraysKt___UArraysKt.m8461maxOrNullajY9A(max);
    }

    /* JADX INFO: renamed from: max-GBYM_sE, reason: not valid java name */
    public static final /* synthetic */ UByte m8374maxGBYM_sE(byte[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        return UArraysKt___UArraysKt.m8462maxOrNullGBYM_sE(max);
    }

    /* JADX INFO: renamed from: max-QwZRm1k, reason: not valid java name */
    public static final /* synthetic */ ULong m8375maxQwZRm1k(long[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        return UArraysKt___UArraysKt.m8463maxOrNullQwZRm1k(max);
    }

    /* JADX INFO: renamed from: max-rL5Bavg, reason: not valid java name */
    public static final /* synthetic */ UShort m8376maxrL5Bavg(short[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        return UArraysKt___UArraysKt.m8464maxOrNullrL5Bavg(max);
    }

    /* JADX INFO: renamed from: maxWith-XMRcp5o, reason: not valid java name */
    public static final /* synthetic */ UByte m8377maxWithXMRcp5o(byte[] maxWith, Comparator comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return UArraysKt___UArraysKt.m8469maxWithOrNullXMRcp5o(maxWith, comparator);
    }

    /* JADX INFO: renamed from: maxWith-YmdZ_VM, reason: not valid java name */
    public static final /* synthetic */ UInt m8378maxWithYmdZ_VM(int[] maxWith, Comparator comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return UArraysKt___UArraysKt.m8470maxWithOrNullYmdZ_VM(maxWith, comparator);
    }

    /* JADX INFO: renamed from: maxWith-eOHTfZs, reason: not valid java name */
    public static final /* synthetic */ UShort m8379maxWitheOHTfZs(short[] maxWith, Comparator comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return UArraysKt___UArraysKt.m8471maxWithOrNulleOHTfZs(maxWith, comparator);
    }

    /* JADX INFO: renamed from: maxWith-zrEWJaI, reason: not valid java name */
    public static final /* synthetic */ ULong m8380maxWithzrEWJaI(long[] maxWith, Comparator comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return UArraysKt___UArraysKt.m8472maxWithOrNullzrEWJaI(maxWith, comparator);
    }

    /* JADX INFO: renamed from: min--ajY-9A, reason: not valid java name */
    public static final /* synthetic */ UInt m8381minajY9A(int[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        return UArraysKt___UArraysKt.m8477minOrNullajY9A(min);
    }

    /* JADX INFO: renamed from: min-GBYM_sE, reason: not valid java name */
    public static final /* synthetic */ UByte m8382minGBYM_sE(byte[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        return UArraysKt___UArraysKt.m8478minOrNullGBYM_sE(min);
    }

    /* JADX INFO: renamed from: min-QwZRm1k, reason: not valid java name */
    public static final /* synthetic */ ULong m8383minQwZRm1k(long[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        return UArraysKt___UArraysKt.m8479minOrNullQwZRm1k(min);
    }

    /* JADX INFO: renamed from: min-rL5Bavg, reason: not valid java name */
    public static final /* synthetic */ UShort m8384minrL5Bavg(short[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        return UArraysKt___UArraysKt.m8480minOrNullrL5Bavg(min);
    }

    /* JADX INFO: renamed from: minWith-XMRcp5o, reason: not valid java name */
    public static final /* synthetic */ UByte m8385minWithXMRcp5o(byte[] minWith, Comparator comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return UArraysKt___UArraysKt.m8485minWithOrNullXMRcp5o(minWith, comparator);
    }

    /* JADX INFO: renamed from: minWith-YmdZ_VM, reason: not valid java name */
    public static final /* synthetic */ UInt m8386minWithYmdZ_VM(int[] minWith, Comparator comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return UArraysKt___UArraysKt.m8486minWithOrNullYmdZ_VM(minWith, comparator);
    }

    /* JADX INFO: renamed from: minWith-eOHTfZs, reason: not valid java name */
    public static final /* synthetic */ UShort m8387minWitheOHTfZs(short[] minWith, Comparator comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return UArraysKt___UArraysKt.m8487minWithOrNulleOHTfZs(minWith, comparator);
    }

    /* JADX INFO: renamed from: minWith-zrEWJaI, reason: not valid java name */
    public static final /* synthetic */ ULong m8388minWithzrEWJaI(long[] minWith, Comparator comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return UArraysKt___UArraysKt.m8488minWithOrNullzrEWJaI(minWith, comparator);
    }
}
