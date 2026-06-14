package kotlin.collections.unsigned;

import com.ironsource.C3411b4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.collections.IndexedValue;
import kotlin.collections.UArraySortingKt;
import kotlin.collections.b0;
import kotlin.collections.i0;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public class UArraysKt___UArraysKt extends UArraysKt___UArraysJvmKt {
    /* JADX INFO: renamed from: contentEquals-FGO6Aew, reason: not valid java name */
    public static boolean m8405contentEqualsFGO6Aew(@Nullable short[] sArr, @Nullable short[] sArr2) {
        if (sArr == null) {
            sArr = null;
        }
        if (sArr2 == null) {
            sArr2 = null;
        }
        return Arrays.equals(sArr, sArr2);
    }

    /* JADX INFO: renamed from: contentEquals-KJPZfPQ, reason: not valid java name */
    public static boolean m8406contentEqualsKJPZfPQ(@Nullable int[] iArr, @Nullable int[] iArr2) {
        if (iArr == null) {
            iArr = null;
        }
        if (iArr2 == null) {
            iArr2 = null;
        }
        return Arrays.equals(iArr, iArr2);
    }

    /* JADX INFO: renamed from: contentEquals-kV0jMPg, reason: not valid java name */
    public static boolean m8407contentEqualskV0jMPg(@Nullable byte[] bArr, @Nullable byte[] bArr2) {
        if (bArr == null) {
            bArr = null;
        }
        if (bArr2 == null) {
            bArr2 = null;
        }
        return Arrays.equals(bArr, bArr2);
    }

    /* JADX INFO: renamed from: contentEquals-lec5QzE, reason: not valid java name */
    public static boolean m8408contentEqualslec5QzE(@Nullable long[] jArr, @Nullable long[] jArr2) {
        if (jArr == null) {
            jArr = null;
        }
        if (jArr2 == null) {
            jArr2 = null;
        }
        return Arrays.equals(jArr, jArr2);
    }

    /* JADX INFO: renamed from: contentHashCode-2csIQuQ, reason: not valid java name */
    public static final int m8409contentHashCode2csIQuQ(@Nullable byte[] bArr) {
        if (bArr == null) {
            bArr = null;
        }
        return Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: contentHashCode-XUkPCBk, reason: not valid java name */
    public static final int m8410contentHashCodeXUkPCBk(@Nullable int[] iArr) {
        if (iArr == null) {
            iArr = null;
        }
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: contentHashCode-d-6D3K8, reason: not valid java name */
    public static final int m8411contentHashCoded6D3K8(@Nullable short[] sArr) {
        if (sArr == null) {
            sArr = null;
        }
        return Arrays.hashCode(sArr);
    }

    /* JADX INFO: renamed from: contentHashCode-uLth9ew, reason: not valid java name */
    public static final int m8412contentHashCodeuLth9ew(@Nullable long[] jArr) {
        if (jArr == null) {
            jArr = null;
        }
        return Arrays.hashCode(jArr);
    }

    @NotNull
    /* JADX INFO: renamed from: contentToString-2csIQuQ, reason: not valid java name */
    public static String m8413contentToString2csIQuQ(@Nullable byte[] bArr) {
        String strJoinToString$default;
        return (bArr == null || (strJoinToString$default = b0.joinToString$default(UByteArray.m8247boximpl(bArr), ", ", C3411b4.j.f36700d, C3411b4.j.f36702e, 0, null, null, 56, null)) == null) ? "null" : strJoinToString$default;
    }

    @NotNull
    /* JADX INFO: renamed from: contentToString-XUkPCBk, reason: not valid java name */
    public static String m8414contentToStringXUkPCBk(@Nullable int[] iArr) {
        String strJoinToString$default;
        return (iArr == null || (strJoinToString$default = b0.joinToString$default(UIntArray.m8272boximpl(iArr), ", ", C3411b4.j.f36700d, C3411b4.j.f36702e, 0, null, null, 56, null)) == null) ? "null" : strJoinToString$default;
    }

    @NotNull
    /* JADX INFO: renamed from: contentToString-d-6D3K8, reason: not valid java name */
    public static String m8415contentToStringd6D3K8(@Nullable short[] sArr) {
        String strJoinToString$default;
        return (sArr == null || (strJoinToString$default = b0.joinToString$default(UShortArray.m8322boximpl(sArr), ", ", C3411b4.j.f36700d, C3411b4.j.f36702e, 0, null, null, 56, null)) == null) ? "null" : strJoinToString$default;
    }

    @NotNull
    /* JADX INFO: renamed from: contentToString-uLth9ew, reason: not valid java name */
    public static String m8416contentToStringuLth9ew(@Nullable long[] jArr) {
        String strJoinToString$default;
        return (jArr == null || (strJoinToString$default = b0.joinToString$default(ULongArray.m8297boximpl(jArr), ", ", C3411b4.j.f36700d, C3411b4.j.f36702e, 0, null, null, 56, null)) == null) ? "null" : strJoinToString$default;
    }

    @NotNull
    /* JADX INFO: renamed from: drop-PpDY95g, reason: not valid java name */
    public static final List<UByte> m8417dropPpDY95g(@NotNull byte[] drop, int i10) {
        Intrinsics.checkNotNullParameter(drop, "$this$drop");
        if (i10 >= 0) {
            return m8577takeLastPpDY95g(drop, m.coerceAtLeast(UByteArray.m8255getSizeimpl(drop) - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: drop-nggk6HY, reason: not valid java name */
    public static final List<UShort> m8418dropnggk6HY(@NotNull short[] drop, int i10) {
        Intrinsics.checkNotNullParameter(drop, "$this$drop");
        if (i10 >= 0) {
            return m8578takeLastnggk6HY(drop, m.coerceAtLeast(UShortArray.m8330getSizeimpl(drop) - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: drop-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m8419dropqFRl0hI(@NotNull int[] drop, int i10) {
        Intrinsics.checkNotNullParameter(drop, "$this$drop");
        if (i10 >= 0) {
            return m8579takeLastqFRl0hI(drop, m.coerceAtLeast(UIntArray.m8280getSizeimpl(drop) - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: drop-r7IrZao, reason: not valid java name */
    public static final List<ULong> m8420dropr7IrZao(@NotNull long[] drop, int i10) {
        Intrinsics.checkNotNullParameter(drop, "$this$drop");
        if (i10 >= 0) {
            return m8580takeLastr7IrZao(drop, m.coerceAtLeast(ULongArray.m8305getSizeimpl(drop) - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: dropLast-PpDY95g, reason: not valid java name */
    public static final List<UByte> m8421dropLastPpDY95g(@NotNull byte[] dropLast, int i10) {
        Intrinsics.checkNotNullParameter(dropLast, "$this$dropLast");
        if (i10 >= 0) {
            return m8573takePpDY95g(dropLast, m.coerceAtLeast(UByteArray.m8255getSizeimpl(dropLast) - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: dropLast-nggk6HY, reason: not valid java name */
    public static final List<UShort> m8422dropLastnggk6HY(@NotNull short[] dropLast, int i10) {
        Intrinsics.checkNotNullParameter(dropLast, "$this$dropLast");
        if (i10 >= 0) {
            return m8574takenggk6HY(dropLast, m.coerceAtLeast(UShortArray.m8330getSizeimpl(dropLast) - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: dropLast-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m8423dropLastqFRl0hI(@NotNull int[] dropLast, int i10) {
        Intrinsics.checkNotNullParameter(dropLast, "$this$dropLast");
        if (i10 >= 0) {
            return m8575takeqFRl0hI(dropLast, m.coerceAtLeast(UIntArray.m8280getSizeimpl(dropLast) - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: dropLast-r7IrZao, reason: not valid java name */
    public static final List<ULong> m8424dropLastr7IrZao(@NotNull long[] dropLast, int i10) {
        Intrinsics.checkNotNullParameter(dropLast, "$this$dropLast");
        if (i10 >= 0) {
            return m8576taker7IrZao(dropLast, m.coerceAtLeast(ULongArray.m8305getSizeimpl(dropLast) - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator e(byte[] bArr) {
        return UByteArray.m8258iteratorimpl(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator f(long[] jArr) {
        return ULongArray.m8308iteratorimpl(jArr);
    }

    /* JADX INFO: renamed from: fill-2fe2U9s, reason: not valid java name */
    public static final void m8425fill2fe2U9s(@NotNull int[] fill, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        n.fill(fill, i10, i11, i12);
    }

    /* JADX INFO: renamed from: fill-2fe2U9s$default, reason: not valid java name */
    public static /* synthetic */ void m8426fill2fe2U9s$default(int[] iArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = UIntArray.m8280getSizeimpl(iArr);
        }
        m8425fill2fe2U9s(iArr, i10, i11, i12);
    }

    /* JADX INFO: renamed from: fill-EtDCXyQ, reason: not valid java name */
    public static final void m8427fillEtDCXyQ(@NotNull short[] fill, short s10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        n.fill(fill, s10, i10, i11);
    }

    /* JADX INFO: renamed from: fill-EtDCXyQ$default, reason: not valid java name */
    public static /* synthetic */ void m8428fillEtDCXyQ$default(short[] sArr, short s10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = UShortArray.m8330getSizeimpl(sArr);
        }
        m8427fillEtDCXyQ(sArr, s10, i10, i11);
    }

    /* JADX INFO: renamed from: fill-K6DWlUc, reason: not valid java name */
    public static final void m8429fillK6DWlUc(@NotNull long[] fill, long j10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        n.fill(fill, j10, i10, i11);
    }

    /* JADX INFO: renamed from: fill-K6DWlUc$default, reason: not valid java name */
    public static /* synthetic */ void m8430fillK6DWlUc$default(long[] jArr, long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = ULongArray.m8305getSizeimpl(jArr);
        }
        m8429fillK6DWlUc(jArr, j10, i10, i11);
    }

    /* JADX INFO: renamed from: fill-WpHrYlw, reason: not valid java name */
    public static final void m8431fillWpHrYlw(@NotNull byte[] fill, byte b10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        n.fill(fill, b10, i10, i11);
    }

    /* JADX INFO: renamed from: fill-WpHrYlw$default, reason: not valid java name */
    public static /* synthetic */ void m8432fillWpHrYlw$default(byte[] bArr, byte b10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = UByteArray.m8255getSizeimpl(bArr);
        }
        m8431fillWpHrYlw(bArr, b10, i10, i11);
    }

    @Nullable
    /* JADX INFO: renamed from: firstOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m8433firstOrNullajY9A(@NotNull int[] firstOrNull) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        if (UIntArray.m8282isEmptyimpl(firstOrNull)) {
            return null;
        }
        return UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(firstOrNull, 0));
    }

    @Nullable
    /* JADX INFO: renamed from: firstOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m8434firstOrNullGBYM_sE(@NotNull byte[] firstOrNull) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        if (UByteArray.m8257isEmptyimpl(firstOrNull)) {
            return null;
        }
        return UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(firstOrNull, 0));
    }

    @Nullable
    /* JADX INFO: renamed from: firstOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m8435firstOrNullQwZRm1k(@NotNull long[] firstOrNull) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        if (ULongArray.m8307isEmptyimpl(firstOrNull)) {
            return null;
        }
        return ULong.m8290boximpl(ULongArray.m8304getsVKNKU(firstOrNull, 0));
    }

    @Nullable
    /* JADX INFO: renamed from: firstOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m8436firstOrNullrL5Bavg(@NotNull short[] firstOrNull) {
        Intrinsics.checkNotNullParameter(firstOrNull, "$this$firstOrNull");
        if (UShortArray.m8332isEmptyimpl(firstOrNull)) {
            return null;
        }
        return UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(firstOrNull, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator g(int[] iArr) {
        return UIntArray.m8283iteratorimpl(iArr);
    }

    @NotNull
    /* JADX INFO: renamed from: getIndices--ajY-9A, reason: not valid java name */
    public static final IntRange m8437getIndicesajY9A(@NotNull int[] indices) {
        Intrinsics.checkNotNullParameter(indices, "$this$indices");
        return n.getIndices(indices);
    }

    /* JADX INFO: renamed from: getIndices--ajY-9A$annotations, reason: not valid java name */
    public static /* synthetic */ void m8438getIndicesajY9A$annotations(int[] iArr) {
    }

    @NotNull
    /* JADX INFO: renamed from: getIndices-GBYM_sE, reason: not valid java name */
    public static final IntRange m8439getIndicesGBYM_sE(@NotNull byte[] indices) {
        Intrinsics.checkNotNullParameter(indices, "$this$indices");
        return n.getIndices(indices);
    }

    /* JADX INFO: renamed from: getIndices-GBYM_sE$annotations, reason: not valid java name */
    public static /* synthetic */ void m8440getIndicesGBYM_sE$annotations(byte[] bArr) {
    }

    @NotNull
    /* JADX INFO: renamed from: getIndices-QwZRm1k, reason: not valid java name */
    public static final IntRange m8441getIndicesQwZRm1k(@NotNull long[] indices) {
        Intrinsics.checkNotNullParameter(indices, "$this$indices");
        return n.getIndices(indices);
    }

    /* JADX INFO: renamed from: getIndices-QwZRm1k$annotations, reason: not valid java name */
    public static /* synthetic */ void m8442getIndicesQwZRm1k$annotations(long[] jArr) {
    }

    @NotNull
    /* JADX INFO: renamed from: getIndices-rL5Bavg, reason: not valid java name */
    public static final IntRange m8443getIndicesrL5Bavg(@NotNull short[] indices) {
        Intrinsics.checkNotNullParameter(indices, "$this$indices");
        return n.getIndices(indices);
    }

    /* JADX INFO: renamed from: getIndices-rL5Bavg$annotations, reason: not valid java name */
    public static /* synthetic */ void m8444getIndicesrL5Bavg$annotations(short[] sArr) {
    }

    /* JADX INFO: renamed from: getLastIndex--ajY-9A, reason: not valid java name */
    public static final int m8445getLastIndexajY9A(@NotNull int[] lastIndex) {
        Intrinsics.checkNotNullParameter(lastIndex, "$this$lastIndex");
        return n.getLastIndex(lastIndex);
    }

    /* JADX INFO: renamed from: getLastIndex--ajY-9A$annotations, reason: not valid java name */
    public static /* synthetic */ void m8446getLastIndexajY9A$annotations(int[] iArr) {
    }

    /* JADX INFO: renamed from: getLastIndex-GBYM_sE, reason: not valid java name */
    public static final int m8447getLastIndexGBYM_sE(@NotNull byte[] lastIndex) {
        Intrinsics.checkNotNullParameter(lastIndex, "$this$lastIndex");
        return n.getLastIndex(lastIndex);
    }

    /* JADX INFO: renamed from: getLastIndex-GBYM_sE$annotations, reason: not valid java name */
    public static /* synthetic */ void m8448getLastIndexGBYM_sE$annotations(byte[] bArr) {
    }

    /* JADX INFO: renamed from: getLastIndex-QwZRm1k, reason: not valid java name */
    public static final int m8449getLastIndexQwZRm1k(@NotNull long[] lastIndex) {
        Intrinsics.checkNotNullParameter(lastIndex, "$this$lastIndex");
        return n.getLastIndex(lastIndex);
    }

    /* JADX INFO: renamed from: getLastIndex-QwZRm1k$annotations, reason: not valid java name */
    public static /* synthetic */ void m8450getLastIndexQwZRm1k$annotations(long[] jArr) {
    }

    /* JADX INFO: renamed from: getLastIndex-rL5Bavg, reason: not valid java name */
    public static final int m8451getLastIndexrL5Bavg(@NotNull short[] lastIndex) {
        Intrinsics.checkNotNullParameter(lastIndex, "$this$lastIndex");
        return n.getLastIndex(lastIndex);
    }

    /* JADX INFO: renamed from: getLastIndex-rL5Bavg$annotations, reason: not valid java name */
    public static /* synthetic */ void m8452getLastIndexrL5Bavg$annotations(short[] sArr) {
    }

    @Nullable
    /* JADX INFO: renamed from: getOrNull-PpDY95g, reason: not valid java name */
    public static final UByte m8453getOrNullPpDY95g(@NotNull byte[] getOrNull, int i10) {
        Intrinsics.checkNotNullParameter(getOrNull, "$this$getOrNull");
        if (i10 < 0 || i10 >= UByteArray.m8255getSizeimpl(getOrNull)) {
            return null;
        }
        return UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(getOrNull, i10));
    }

    @Nullable
    /* JADX INFO: renamed from: getOrNull-nggk6HY, reason: not valid java name */
    public static final UShort m8454getOrNullnggk6HY(@NotNull short[] getOrNull, int i10) {
        Intrinsics.checkNotNullParameter(getOrNull, "$this$getOrNull");
        if (i10 < 0 || i10 >= UShortArray.m8330getSizeimpl(getOrNull)) {
            return null;
        }
        return UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(getOrNull, i10));
    }

    @Nullable
    /* JADX INFO: renamed from: getOrNull-qFRl0hI, reason: not valid java name */
    public static final UInt m8455getOrNullqFRl0hI(@NotNull int[] getOrNull, int i10) {
        Intrinsics.checkNotNullParameter(getOrNull, "$this$getOrNull");
        if (i10 < 0 || i10 >= UIntArray.m8280getSizeimpl(getOrNull)) {
            return null;
        }
        return UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(getOrNull, i10));
    }

    @Nullable
    /* JADX INFO: renamed from: getOrNull-r7IrZao, reason: not valid java name */
    public static final ULong m8456getOrNullr7IrZao(@NotNull long[] getOrNull, int i10) {
        Intrinsics.checkNotNullParameter(getOrNull, "$this$getOrNull");
        if (i10 < 0 || i10 >= ULongArray.m8305getSizeimpl(getOrNull)) {
            return null;
        }
        return ULong.m8290boximpl(ULongArray.m8304getsVKNKU(getOrNull, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator h(short[] sArr) {
        return UShortArray.m8333iteratorimpl(sArr);
    }

    @Nullable
    /* JADX INFO: renamed from: lastOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m8457lastOrNullajY9A(@NotNull int[] lastOrNull) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        if (UIntArray.m8282isEmptyimpl(lastOrNull)) {
            return null;
        }
        return UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(lastOrNull, UIntArray.m8280getSizeimpl(lastOrNull) - 1));
    }

    @Nullable
    /* JADX INFO: renamed from: lastOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m8458lastOrNullGBYM_sE(@NotNull byte[] lastOrNull) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        if (UByteArray.m8257isEmptyimpl(lastOrNull)) {
            return null;
        }
        return UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(lastOrNull, UByteArray.m8255getSizeimpl(lastOrNull) - 1));
    }

    @Nullable
    /* JADX INFO: renamed from: lastOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m8459lastOrNullQwZRm1k(@NotNull long[] lastOrNull) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        if (ULongArray.m8307isEmptyimpl(lastOrNull)) {
            return null;
        }
        return ULong.m8290boximpl(ULongArray.m8304getsVKNKU(lastOrNull, ULongArray.m8305getSizeimpl(lastOrNull) - 1));
    }

    @Nullable
    /* JADX INFO: renamed from: lastOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m8460lastOrNullrL5Bavg(@NotNull short[] lastOrNull) {
        Intrinsics.checkNotNullParameter(lastOrNull, "$this$lastOrNull");
        if (UShortArray.m8332isEmptyimpl(lastOrNull)) {
            return null;
        }
        return UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(lastOrNull, UShortArray.m8330getSizeimpl(lastOrNull) - 1));
    }

    @Nullable
    /* JADX INFO: renamed from: maxOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m8461maxOrNullajY9A(@NotNull int[] maxOrNull) {
        Intrinsics.checkNotNullParameter(maxOrNull, "$this$maxOrNull");
        if (UIntArray.m8282isEmptyimpl(maxOrNull)) {
            return null;
        }
        int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(maxOrNull, 0);
        int lastIndex = n.getLastIndex(maxOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM8279getpVg5ArA2 = UIntArray.m8279getpVg5ArA(maxOrNull, i10);
                if (Integer.compare(iM8279getpVg5ArA ^ Integer.MIN_VALUE, iM8279getpVg5ArA2 ^ Integer.MIN_VALUE) < 0) {
                    iM8279getpVg5ArA = iM8279getpVg5ArA2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UInt.m8265boximpl(iM8279getpVg5ArA);
    }

    @Nullable
    /* JADX INFO: renamed from: maxOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m8462maxOrNullGBYM_sE(@NotNull byte[] maxOrNull) {
        Intrinsics.checkNotNullParameter(maxOrNull, "$this$maxOrNull");
        if (UByteArray.m8257isEmptyimpl(maxOrNull)) {
            return null;
        }
        byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(maxOrNull, 0);
        int lastIndex = n.getLastIndex(maxOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM8254getw2LRezQ2 = UByteArray.m8254getw2LRezQ(maxOrNull, i10);
                if (Intrinsics.compare(bM8254getw2LRezQ & 255, bM8254getw2LRezQ2 & 255) < 0) {
                    bM8254getw2LRezQ = bM8254getw2LRezQ2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UByte.m8240boximpl(bM8254getw2LRezQ);
    }

    @Nullable
    /* JADX INFO: renamed from: maxOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m8463maxOrNullQwZRm1k(@NotNull long[] maxOrNull) {
        Intrinsics.checkNotNullParameter(maxOrNull, "$this$maxOrNull");
        if (ULongArray.m8307isEmptyimpl(maxOrNull)) {
            return null;
        }
        long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(maxOrNull, 0);
        int lastIndex = n.getLastIndex(maxOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM8304getsVKNKU2 = ULongArray.m8304getsVKNKU(maxOrNull, i10);
                if (Long.compare(jM8304getsVKNKU ^ Long.MIN_VALUE, jM8304getsVKNKU2 ^ Long.MIN_VALUE) < 0) {
                    jM8304getsVKNKU = jM8304getsVKNKU2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return ULong.m8290boximpl(jM8304getsVKNKU);
    }

    @Nullable
    /* JADX INFO: renamed from: maxOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m8464maxOrNullrL5Bavg(@NotNull short[] maxOrNull) {
        Intrinsics.checkNotNullParameter(maxOrNull, "$this$maxOrNull");
        if (UShortArray.m8332isEmptyimpl(maxOrNull)) {
            return null;
        }
        short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(maxOrNull, 0);
        int lastIndex = n.getLastIndex(maxOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM8329getMh2AYeg2 = UShortArray.m8329getMh2AYeg(maxOrNull, i10);
                if (Intrinsics.compare(sM8329getMh2AYeg & 65535, 65535 & sM8329getMh2AYeg2) < 0) {
                    sM8329getMh2AYeg = sM8329getMh2AYeg2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UShort.m8315boximpl(sM8329getMh2AYeg);
    }

    /* JADX INFO: renamed from: maxOrThrow-U, reason: not valid java name */
    public static final int m8466maxOrThrowU(@NotNull int[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        if (UIntArray.m8282isEmptyimpl(max)) {
            throw new NoSuchElementException();
        }
        int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(max, 0);
        int lastIndex = n.getLastIndex(max);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM8279getpVg5ArA2 = UIntArray.m8279getpVg5ArA(max, i10);
                if (Integer.compare(iM8279getpVg5ArA ^ Integer.MIN_VALUE, iM8279getpVg5ArA2 ^ Integer.MIN_VALUE) < 0) {
                    iM8279getpVg5ArA = iM8279getpVg5ArA2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return iM8279getpVg5ArA;
    }

    @Nullable
    /* JADX INFO: renamed from: maxWithOrNull-XMRcp5o, reason: not valid java name */
    public static final UByte m8469maxWithOrNullXMRcp5o(@NotNull byte[] maxWithOrNull, @NotNull Comparator<? super UByte> comparator) {
        Intrinsics.checkNotNullParameter(maxWithOrNull, "$this$maxWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UByteArray.m8257isEmptyimpl(maxWithOrNull)) {
            return null;
        }
        byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(maxWithOrNull, 0);
        int lastIndex = n.getLastIndex(maxWithOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM8254getw2LRezQ2 = UByteArray.m8254getw2LRezQ(maxWithOrNull, i10);
                if (comparator.compare(UByte.m8240boximpl(bM8254getw2LRezQ), UByte.m8240boximpl(bM8254getw2LRezQ2)) < 0) {
                    bM8254getw2LRezQ = bM8254getw2LRezQ2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UByte.m8240boximpl(bM8254getw2LRezQ);
    }

    @Nullable
    /* JADX INFO: renamed from: maxWithOrNull-YmdZ_VM, reason: not valid java name */
    public static final UInt m8470maxWithOrNullYmdZ_VM(@NotNull int[] maxWithOrNull, @NotNull Comparator<? super UInt> comparator) {
        Intrinsics.checkNotNullParameter(maxWithOrNull, "$this$maxWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UIntArray.m8282isEmptyimpl(maxWithOrNull)) {
            return null;
        }
        int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(maxWithOrNull, 0);
        int lastIndex = n.getLastIndex(maxWithOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM8279getpVg5ArA2 = UIntArray.m8279getpVg5ArA(maxWithOrNull, i10);
                if (comparator.compare(UInt.m8265boximpl(iM8279getpVg5ArA), UInt.m8265boximpl(iM8279getpVg5ArA2)) < 0) {
                    iM8279getpVg5ArA = iM8279getpVg5ArA2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UInt.m8265boximpl(iM8279getpVg5ArA);
    }

    @Nullable
    /* JADX INFO: renamed from: maxWithOrNull-eOHTfZs, reason: not valid java name */
    public static final UShort m8471maxWithOrNulleOHTfZs(@NotNull short[] maxWithOrNull, @NotNull Comparator<? super UShort> comparator) {
        Intrinsics.checkNotNullParameter(maxWithOrNull, "$this$maxWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UShortArray.m8332isEmptyimpl(maxWithOrNull)) {
            return null;
        }
        short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(maxWithOrNull, 0);
        int lastIndex = n.getLastIndex(maxWithOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM8329getMh2AYeg2 = UShortArray.m8329getMh2AYeg(maxWithOrNull, i10);
                if (comparator.compare(UShort.m8315boximpl(sM8329getMh2AYeg), UShort.m8315boximpl(sM8329getMh2AYeg2)) < 0) {
                    sM8329getMh2AYeg = sM8329getMh2AYeg2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UShort.m8315boximpl(sM8329getMh2AYeg);
    }

    @Nullable
    /* JADX INFO: renamed from: maxWithOrNull-zrEWJaI, reason: not valid java name */
    public static final ULong m8472maxWithOrNullzrEWJaI(@NotNull long[] maxWithOrNull, @NotNull Comparator<? super ULong> comparator) {
        Intrinsics.checkNotNullParameter(maxWithOrNull, "$this$maxWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (ULongArray.m8307isEmptyimpl(maxWithOrNull)) {
            return null;
        }
        long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(maxWithOrNull, 0);
        int lastIndex = n.getLastIndex(maxWithOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM8304getsVKNKU2 = ULongArray.m8304getsVKNKU(maxWithOrNull, i10);
                if (comparator.compare(ULong.m8290boximpl(jM8304getsVKNKU), ULong.m8290boximpl(jM8304getsVKNKU2)) < 0) {
                    jM8304getsVKNKU = jM8304getsVKNKU2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return ULong.m8290boximpl(jM8304getsVKNKU);
    }

    /* JADX INFO: renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final int m8474maxWithOrThrowU(@NotNull int[] maxWith, @NotNull Comparator<? super UInt> comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UIntArray.m8282isEmptyimpl(maxWith)) {
            throw new NoSuchElementException();
        }
        int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(maxWith, 0);
        int lastIndex = n.getLastIndex(maxWith);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM8279getpVg5ArA2 = UIntArray.m8279getpVg5ArA(maxWith, i10);
                if (comparator.compare(UInt.m8265boximpl(iM8279getpVg5ArA), UInt.m8265boximpl(iM8279getpVg5ArA2)) < 0) {
                    iM8279getpVg5ArA = iM8279getpVg5ArA2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return iM8279getpVg5ArA;
    }

    @Nullable
    /* JADX INFO: renamed from: minOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m8477minOrNullajY9A(@NotNull int[] minOrNull) {
        Intrinsics.checkNotNullParameter(minOrNull, "$this$minOrNull");
        if (UIntArray.m8282isEmptyimpl(minOrNull)) {
            return null;
        }
        int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(minOrNull, 0);
        int lastIndex = n.getLastIndex(minOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM8279getpVg5ArA2 = UIntArray.m8279getpVg5ArA(minOrNull, i10);
                if (Integer.compare(iM8279getpVg5ArA ^ Integer.MIN_VALUE, iM8279getpVg5ArA2 ^ Integer.MIN_VALUE) > 0) {
                    iM8279getpVg5ArA = iM8279getpVg5ArA2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UInt.m8265boximpl(iM8279getpVg5ArA);
    }

    @Nullable
    /* JADX INFO: renamed from: minOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m8478minOrNullGBYM_sE(@NotNull byte[] minOrNull) {
        Intrinsics.checkNotNullParameter(minOrNull, "$this$minOrNull");
        if (UByteArray.m8257isEmptyimpl(minOrNull)) {
            return null;
        }
        byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(minOrNull, 0);
        int lastIndex = n.getLastIndex(minOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM8254getw2LRezQ2 = UByteArray.m8254getw2LRezQ(minOrNull, i10);
                if (Intrinsics.compare(bM8254getw2LRezQ & 255, bM8254getw2LRezQ2 & 255) > 0) {
                    bM8254getw2LRezQ = bM8254getw2LRezQ2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UByte.m8240boximpl(bM8254getw2LRezQ);
    }

    @Nullable
    /* JADX INFO: renamed from: minOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m8479minOrNullQwZRm1k(@NotNull long[] minOrNull) {
        Intrinsics.checkNotNullParameter(minOrNull, "$this$minOrNull");
        if (ULongArray.m8307isEmptyimpl(minOrNull)) {
            return null;
        }
        long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(minOrNull, 0);
        int lastIndex = n.getLastIndex(minOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM8304getsVKNKU2 = ULongArray.m8304getsVKNKU(minOrNull, i10);
                if (Long.compare(jM8304getsVKNKU ^ Long.MIN_VALUE, jM8304getsVKNKU2 ^ Long.MIN_VALUE) > 0) {
                    jM8304getsVKNKU = jM8304getsVKNKU2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return ULong.m8290boximpl(jM8304getsVKNKU);
    }

    @Nullable
    /* JADX INFO: renamed from: minOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m8480minOrNullrL5Bavg(@NotNull short[] minOrNull) {
        Intrinsics.checkNotNullParameter(minOrNull, "$this$minOrNull");
        if (UShortArray.m8332isEmptyimpl(minOrNull)) {
            return null;
        }
        short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(minOrNull, 0);
        int lastIndex = n.getLastIndex(minOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM8329getMh2AYeg2 = UShortArray.m8329getMh2AYeg(minOrNull, i10);
                if (Intrinsics.compare(sM8329getMh2AYeg & 65535, 65535 & sM8329getMh2AYeg2) > 0) {
                    sM8329getMh2AYeg = sM8329getMh2AYeg2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UShort.m8315boximpl(sM8329getMh2AYeg);
    }

    /* JADX INFO: renamed from: minOrThrow-U, reason: not valid java name */
    public static final int m8482minOrThrowU(@NotNull int[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        if (UIntArray.m8282isEmptyimpl(min)) {
            throw new NoSuchElementException();
        }
        int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(min, 0);
        int lastIndex = n.getLastIndex(min);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM8279getpVg5ArA2 = UIntArray.m8279getpVg5ArA(min, i10);
                if (Integer.compare(iM8279getpVg5ArA ^ Integer.MIN_VALUE, iM8279getpVg5ArA2 ^ Integer.MIN_VALUE) > 0) {
                    iM8279getpVg5ArA = iM8279getpVg5ArA2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return iM8279getpVg5ArA;
    }

    @Nullable
    /* JADX INFO: renamed from: minWithOrNull-XMRcp5o, reason: not valid java name */
    public static final UByte m8485minWithOrNullXMRcp5o(@NotNull byte[] minWithOrNull, @NotNull Comparator<? super UByte> comparator) {
        Intrinsics.checkNotNullParameter(minWithOrNull, "$this$minWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UByteArray.m8257isEmptyimpl(minWithOrNull)) {
            return null;
        }
        byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(minWithOrNull, 0);
        int lastIndex = n.getLastIndex(minWithOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte bM8254getw2LRezQ2 = UByteArray.m8254getw2LRezQ(minWithOrNull, i10);
                if (comparator.compare(UByte.m8240boximpl(bM8254getw2LRezQ), UByte.m8240boximpl(bM8254getw2LRezQ2)) > 0) {
                    bM8254getw2LRezQ = bM8254getw2LRezQ2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UByte.m8240boximpl(bM8254getw2LRezQ);
    }

    @Nullable
    /* JADX INFO: renamed from: minWithOrNull-YmdZ_VM, reason: not valid java name */
    public static final UInt m8486minWithOrNullYmdZ_VM(@NotNull int[] minWithOrNull, @NotNull Comparator<? super UInt> comparator) {
        Intrinsics.checkNotNullParameter(minWithOrNull, "$this$minWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UIntArray.m8282isEmptyimpl(minWithOrNull)) {
            return null;
        }
        int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(minWithOrNull, 0);
        int lastIndex = n.getLastIndex(minWithOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM8279getpVg5ArA2 = UIntArray.m8279getpVg5ArA(minWithOrNull, i10);
                if (comparator.compare(UInt.m8265boximpl(iM8279getpVg5ArA), UInt.m8265boximpl(iM8279getpVg5ArA2)) > 0) {
                    iM8279getpVg5ArA = iM8279getpVg5ArA2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UInt.m8265boximpl(iM8279getpVg5ArA);
    }

    @Nullable
    /* JADX INFO: renamed from: minWithOrNull-eOHTfZs, reason: not valid java name */
    public static final UShort m8487minWithOrNulleOHTfZs(@NotNull short[] minWithOrNull, @NotNull Comparator<? super UShort> comparator) {
        Intrinsics.checkNotNullParameter(minWithOrNull, "$this$minWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UShortArray.m8332isEmptyimpl(minWithOrNull)) {
            return null;
        }
        short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(minWithOrNull, 0);
        int lastIndex = n.getLastIndex(minWithOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                short sM8329getMh2AYeg2 = UShortArray.m8329getMh2AYeg(minWithOrNull, i10);
                if (comparator.compare(UShort.m8315boximpl(sM8329getMh2AYeg), UShort.m8315boximpl(sM8329getMh2AYeg2)) > 0) {
                    sM8329getMh2AYeg = sM8329getMh2AYeg2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return UShort.m8315boximpl(sM8329getMh2AYeg);
    }

    @Nullable
    /* JADX INFO: renamed from: minWithOrNull-zrEWJaI, reason: not valid java name */
    public static final ULong m8488minWithOrNullzrEWJaI(@NotNull long[] minWithOrNull, @NotNull Comparator<? super ULong> comparator) {
        Intrinsics.checkNotNullParameter(minWithOrNull, "$this$minWithOrNull");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (ULongArray.m8307isEmptyimpl(minWithOrNull)) {
            return null;
        }
        long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(minWithOrNull, 0);
        int lastIndex = n.getLastIndex(minWithOrNull);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                long jM8304getsVKNKU2 = ULongArray.m8304getsVKNKU(minWithOrNull, i10);
                if (comparator.compare(ULong.m8290boximpl(jM8304getsVKNKU), ULong.m8290boximpl(jM8304getsVKNKU2)) > 0) {
                    jM8304getsVKNKU = jM8304getsVKNKU2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return ULong.m8290boximpl(jM8304getsVKNKU);
    }

    /* JADX INFO: renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final int m8490minWithOrThrowU(@NotNull int[] minWith, @NotNull Comparator<? super UInt> comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (UIntArray.m8282isEmptyimpl(minWith)) {
            throw new NoSuchElementException();
        }
        int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(minWith, 0);
        int lastIndex = n.getLastIndex(minWith);
        int i10 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM8279getpVg5ArA2 = UIntArray.m8279getpVg5ArA(minWith, i10);
                if (comparator.compare(UInt.m8265boximpl(iM8279getpVg5ArA), UInt.m8265boximpl(iM8279getpVg5ArA2)) > 0) {
                    iM8279getpVg5ArA = iM8279getpVg5ArA2;
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return iM8279getpVg5ArA;
    }

    @NotNull
    /* JADX INFO: renamed from: plus-CFIt9YE, reason: not valid java name */
    public static final int[] m8493plusCFIt9YE(@NotNull int[] plus, @NotNull Collection<UInt> elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM8280getSizeimpl = UIntArray.m8280getSizeimpl(plus);
        int[] iArrCopyOf = Arrays.copyOf(plus, UIntArray.m8280getSizeimpl(plus) + elements.size());
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        Iterator<UInt> it = elements.iterator();
        while (it.hasNext()) {
            iArrCopyOf[iM8280getSizeimpl] = it.next().m8271unboximpl();
            iM8280getSizeimpl++;
        }
        return UIntArray.m8274constructorimpl(iArrCopyOf);
    }

    @NotNull
    /* JADX INFO: renamed from: plus-kzHmqpY, reason: not valid java name */
    public static final long[] m8494pluskzHmqpY(@NotNull long[] plus, @NotNull Collection<ULong> elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM8305getSizeimpl = ULongArray.m8305getSizeimpl(plus);
        long[] jArrCopyOf = Arrays.copyOf(plus, ULongArray.m8305getSizeimpl(plus) + elements.size());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        Iterator<ULong> it = elements.iterator();
        while (it.hasNext()) {
            jArrCopyOf[iM8305getSizeimpl] = it.next().m8296unboximpl();
            iM8305getSizeimpl++;
        }
        return ULongArray.m8299constructorimpl(jArrCopyOf);
    }

    @NotNull
    /* JADX INFO: renamed from: plus-ojwP5H8, reason: not valid java name */
    public static final short[] m8495plusojwP5H8(@NotNull short[] plus, @NotNull Collection<UShort> elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM8330getSizeimpl = UShortArray.m8330getSizeimpl(plus);
        short[] sArrCopyOf = Arrays.copyOf(plus, UShortArray.m8330getSizeimpl(plus) + elements.size());
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        Iterator<UShort> it = elements.iterator();
        while (it.hasNext()) {
            sArrCopyOf[iM8330getSizeimpl] = it.next().m8321unboximpl();
            iM8330getSizeimpl++;
        }
        return UShortArray.m8324constructorimpl(sArrCopyOf);
    }

    @NotNull
    /* JADX INFO: renamed from: plus-xo_DsdI, reason: not valid java name */
    public static final byte[] m8496plusxo_DsdI(@NotNull byte[] plus, @NotNull Collection<UByte> elements) {
        Intrinsics.checkNotNullParameter(plus, "$this$plus");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int iM8255getSizeimpl = UByteArray.m8255getSizeimpl(plus);
        byte[] bArrCopyOf = Arrays.copyOf(plus, UByteArray.m8255getSizeimpl(plus) + elements.size());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        Iterator<UByte> it = elements.iterator();
        while (it.hasNext()) {
            bArrCopyOf[iM8255getSizeimpl] = it.next().m8246unboximpl();
            iM8255getSizeimpl++;
        }
        return UByteArray.m8249constructorimpl(bArrCopyOf);
    }

    /* JADX INFO: renamed from: random-2D5oskM, reason: not valid java name */
    public static final int m8497random2D5oskM(@NotNull int[] random, @NotNull Random random2) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        Intrinsics.checkNotNullParameter(random2, "random");
        if (UIntArray.m8282isEmptyimpl(random)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return UIntArray.m8279getpVg5ArA(random, random2.nextInt(UIntArray.m8280getSizeimpl(random)));
    }

    /* JADX INFO: renamed from: random-JzugnMA, reason: not valid java name */
    public static final long m8498randomJzugnMA(@NotNull long[] random, @NotNull Random random2) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        Intrinsics.checkNotNullParameter(random2, "random");
        if (ULongArray.m8307isEmptyimpl(random)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return ULongArray.m8304getsVKNKU(random, random2.nextInt(ULongArray.m8305getSizeimpl(random)));
    }

    /* JADX INFO: renamed from: random-oSF2wD8, reason: not valid java name */
    public static final byte m8499randomoSF2wD8(@NotNull byte[] random, @NotNull Random random2) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        Intrinsics.checkNotNullParameter(random2, "random");
        if (UByteArray.m8257isEmptyimpl(random)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return UByteArray.m8254getw2LRezQ(random, random2.nextInt(UByteArray.m8255getSizeimpl(random)));
    }

    /* JADX INFO: renamed from: random-s5X_as8, reason: not valid java name */
    public static final short m8500randoms5X_as8(@NotNull short[] random, @NotNull Random random2) {
        Intrinsics.checkNotNullParameter(random, "$this$random");
        Intrinsics.checkNotNullParameter(random2, "random");
        if (UShortArray.m8332isEmptyimpl(random)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return UShortArray.m8329getMh2AYeg(random, random2.nextInt(UShortArray.m8330getSizeimpl(random)));
    }

    @Nullable
    /* JADX INFO: renamed from: randomOrNull-2D5oskM, reason: not valid java name */
    public static final UInt m8501randomOrNull2D5oskM(@NotNull int[] randomOrNull, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        Intrinsics.checkNotNullParameter(random, "random");
        if (UIntArray.m8282isEmptyimpl(randomOrNull)) {
            return null;
        }
        return UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(randomOrNull, random.nextInt(UIntArray.m8280getSizeimpl(randomOrNull))));
    }

    @Nullable
    /* JADX INFO: renamed from: randomOrNull-JzugnMA, reason: not valid java name */
    public static final ULong m8502randomOrNullJzugnMA(@NotNull long[] randomOrNull, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        Intrinsics.checkNotNullParameter(random, "random");
        if (ULongArray.m8307isEmptyimpl(randomOrNull)) {
            return null;
        }
        return ULong.m8290boximpl(ULongArray.m8304getsVKNKU(randomOrNull, random.nextInt(ULongArray.m8305getSizeimpl(randomOrNull))));
    }

    @Nullable
    /* JADX INFO: renamed from: randomOrNull-oSF2wD8, reason: not valid java name */
    public static final UByte m8503randomOrNulloSF2wD8(@NotNull byte[] randomOrNull, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        Intrinsics.checkNotNullParameter(random, "random");
        if (UByteArray.m8257isEmptyimpl(randomOrNull)) {
            return null;
        }
        return UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(randomOrNull, random.nextInt(UByteArray.m8255getSizeimpl(randomOrNull))));
    }

    @Nullable
    /* JADX INFO: renamed from: randomOrNull-s5X_as8, reason: not valid java name */
    public static final UShort m8504randomOrNulls5X_as8(@NotNull short[] randomOrNull, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(randomOrNull, "$this$randomOrNull");
        Intrinsics.checkNotNullParameter(random, "random");
        if (UShortArray.m8332isEmptyimpl(randomOrNull)) {
            return null;
        }
        return UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(randomOrNull, random.nextInt(UShortArray.m8330getSizeimpl(randomOrNull))));
    }

    @NotNull
    /* JADX INFO: renamed from: reversed--ajY-9A, reason: not valid java name */
    public static final List<UInt> m8505reversedajY9A(@NotNull int[] reversed) {
        Intrinsics.checkNotNullParameter(reversed, "$this$reversed");
        if (UIntArray.m8282isEmptyimpl(reversed)) {
            return b0.emptyList();
        }
        List<UInt> mutableList = b0.toMutableList((Collection) UIntArray.m8272boximpl(reversed));
        b0.reverse(mutableList);
        return mutableList;
    }

    @NotNull
    /* JADX INFO: renamed from: reversed-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m8506reversedGBYM_sE(@NotNull byte[] reversed) {
        Intrinsics.checkNotNullParameter(reversed, "$this$reversed");
        if (UByteArray.m8257isEmptyimpl(reversed)) {
            return b0.emptyList();
        }
        List<UByte> mutableList = b0.toMutableList((Collection) UByteArray.m8247boximpl(reversed));
        b0.reverse(mutableList);
        return mutableList;
    }

    @NotNull
    /* JADX INFO: renamed from: reversed-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m8507reversedQwZRm1k(@NotNull long[] reversed) {
        Intrinsics.checkNotNullParameter(reversed, "$this$reversed");
        if (ULongArray.m8307isEmptyimpl(reversed)) {
            return b0.emptyList();
        }
        List<ULong> mutableList = b0.toMutableList((Collection) ULongArray.m8297boximpl(reversed));
        b0.reverse(mutableList);
        return mutableList;
    }

    @NotNull
    /* JADX INFO: renamed from: reversed-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m8508reversedrL5Bavg(@NotNull short[] reversed) {
        Intrinsics.checkNotNullParameter(reversed, "$this$reversed");
        if (UShortArray.m8332isEmptyimpl(reversed)) {
            return b0.emptyList();
        }
        List<UShort> mutableList = b0.toMutableList((Collection) UShortArray.m8322boximpl(reversed));
        b0.reverse(mutableList);
        return mutableList;
    }

    /* JADX INFO: renamed from: shuffle--ajY-9A, reason: not valid java name */
    public static final void m8509shuffleajY9A(@NotNull int[] shuffle) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        m8510shuffle2D5oskM(shuffle, Random.f77961a);
    }

    /* JADX INFO: renamed from: shuffle-2D5oskM, reason: not valid java name */
    public static final void m8510shuffle2D5oskM(@NotNull int[] shuffle, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        Intrinsics.checkNotNullParameter(random, "random");
        for (int lastIndex = n.getLastIndex(shuffle); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(shuffle, lastIndex);
            UIntArray.m8284setVXSXFK8(shuffle, lastIndex, UIntArray.m8279getpVg5ArA(shuffle, iNextInt));
            UIntArray.m8284setVXSXFK8(shuffle, iNextInt, iM8279getpVg5ArA);
        }
    }

    /* JADX INFO: renamed from: shuffle-GBYM_sE, reason: not valid java name */
    public static final void m8511shuffleGBYM_sE(@NotNull byte[] shuffle) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        m8514shuffleoSF2wD8(shuffle, Random.f77961a);
    }

    /* JADX INFO: renamed from: shuffle-JzugnMA, reason: not valid java name */
    public static final void m8512shuffleJzugnMA(@NotNull long[] shuffle, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        Intrinsics.checkNotNullParameter(random, "random");
        for (int lastIndex = n.getLastIndex(shuffle); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(shuffle, lastIndex);
            ULongArray.m8309setk8EXiF4(shuffle, lastIndex, ULongArray.m8304getsVKNKU(shuffle, iNextInt));
            ULongArray.m8309setk8EXiF4(shuffle, iNextInt, jM8304getsVKNKU);
        }
    }

    /* JADX INFO: renamed from: shuffle-QwZRm1k, reason: not valid java name */
    public static final void m8513shuffleQwZRm1k(@NotNull long[] shuffle) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        m8512shuffleJzugnMA(shuffle, Random.f77961a);
    }

    /* JADX INFO: renamed from: shuffle-oSF2wD8, reason: not valid java name */
    public static final void m8514shuffleoSF2wD8(@NotNull byte[] shuffle, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        Intrinsics.checkNotNullParameter(random, "random");
        for (int lastIndex = n.getLastIndex(shuffle); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(shuffle, lastIndex);
            UByteArray.m8259setVurrAj0(shuffle, lastIndex, UByteArray.m8254getw2LRezQ(shuffle, iNextInt));
            UByteArray.m8259setVurrAj0(shuffle, iNextInt, bM8254getw2LRezQ);
        }
    }

    /* JADX INFO: renamed from: shuffle-rL5Bavg, reason: not valid java name */
    public static final void m8515shufflerL5Bavg(@NotNull short[] shuffle) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        m8516shuffles5X_as8(shuffle, Random.f77961a);
    }

    /* JADX INFO: renamed from: shuffle-s5X_as8, reason: not valid java name */
    public static final void m8516shuffles5X_as8(@NotNull short[] shuffle, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(shuffle, "$this$shuffle");
        Intrinsics.checkNotNullParameter(random, "random");
        for (int lastIndex = n.getLastIndex(shuffle); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(shuffle, lastIndex);
            UShortArray.m8334set01HTLdE(shuffle, lastIndex, UShortArray.m8329getMh2AYeg(shuffle, iNextInt));
            UShortArray.m8334set01HTLdE(shuffle, iNextInt, sM8329getMh2AYeg);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: singleOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m8517singleOrNullajY9A(@NotNull int[] singleOrNull) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        if (UIntArray.m8280getSizeimpl(singleOrNull) == 1) {
            return UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(singleOrNull, 0));
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: singleOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m8518singleOrNullGBYM_sE(@NotNull byte[] singleOrNull) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        if (UByteArray.m8255getSizeimpl(singleOrNull) == 1) {
            return UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(singleOrNull, 0));
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: singleOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m8519singleOrNullQwZRm1k(@NotNull long[] singleOrNull) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        if (ULongArray.m8305getSizeimpl(singleOrNull) == 1) {
            return ULong.m8290boximpl(ULongArray.m8304getsVKNKU(singleOrNull, 0));
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: singleOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m8520singleOrNullrL5Bavg(@NotNull short[] singleOrNull) {
        Intrinsics.checkNotNullParameter(singleOrNull, "$this$singleOrNull");
        if (UShortArray.m8330getSizeimpl(singleOrNull) == 1) {
            return UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(singleOrNull, 0));
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: slice-F7u83W8, reason: not valid java name */
    public static final List<ULong> m8521sliceF7u83W8(@NotNull long[] slice, @NotNull Iterable<Integer> indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        int iCollectionSizeOrDefault = b0.collectionSizeOrDefault(indices, 10);
        if (iCollectionSizeOrDefault == 0) {
            return b0.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(ULong.m8290boximpl(ULongArray.m8304getsVKNKU(slice, it.next().intValue())));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: slice-HwE9HBo, reason: not valid java name */
    public static final List<UInt> m8522sliceHwE9HBo(@NotNull int[] slice, @NotNull Iterable<Integer> indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        int iCollectionSizeOrDefault = b0.collectionSizeOrDefault(indices, 10);
        if (iCollectionSizeOrDefault == 0) {
            return b0.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(slice, it.next().intValue())));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: slice-JGPC0-M, reason: not valid java name */
    public static final List<UShort> m8523sliceJGPC0M(@NotNull short[] slice, @NotNull Iterable<Integer> indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        int iCollectionSizeOrDefault = b0.collectionSizeOrDefault(indices, 10);
        if (iCollectionSizeOrDefault == 0) {
            return b0.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(slice, it.next().intValue())));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: slice-JQknh5Q, reason: not valid java name */
    public static final List<UByte> m8524sliceJQknh5Q(@NotNull byte[] slice, @NotNull Iterable<Integer> indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        int iCollectionSizeOrDefault = b0.collectionSizeOrDefault(indices, 10);
        if (iCollectionSizeOrDefault == 0) {
            return b0.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(slice, it.next().intValue())));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: slice-Q6IL4kU, reason: not valid java name */
    public static final List<UShort> m8525sliceQ6IL4kU(@NotNull short[] slice, @NotNull IntRange indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return indices.isEmpty() ? b0.emptyList() : UArraysKt___UArraysJvmKt.m8364asListrL5Bavg(UShortArray.m8324constructorimpl(n.copyOfRange(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1)));
    }

    @NotNull
    /* JADX INFO: renamed from: slice-ZRhS8yI, reason: not valid java name */
    public static final List<ULong> m8526sliceZRhS8yI(@NotNull long[] slice, @NotNull IntRange indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return indices.isEmpty() ? b0.emptyList() : UArraysKt___UArraysJvmKt.m8363asListQwZRm1k(ULongArray.m8299constructorimpl(n.copyOfRange(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1)));
    }

    @NotNull
    /* JADX INFO: renamed from: slice-c0bezYM, reason: not valid java name */
    public static final List<UByte> m8527slicec0bezYM(@NotNull byte[] slice, @NotNull IntRange indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return indices.isEmpty() ? b0.emptyList() : UArraysKt___UArraysJvmKt.m8362asListGBYM_sE(UByteArray.m8249constructorimpl(n.copyOfRange(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1)));
    }

    @NotNull
    /* JADX INFO: renamed from: slice-tAntMlw, reason: not valid java name */
    public static final List<UInt> m8528slicetAntMlw(@NotNull int[] slice, @NotNull IntRange indices) {
        Intrinsics.checkNotNullParameter(slice, "$this$slice");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return indices.isEmpty() ? b0.emptyList() : UArraysKt___UArraysJvmKt.m8361asListajY9A(UIntArray.m8274constructorimpl(n.copyOfRange(slice, indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1)));
    }

    @NotNull
    /* JADX INFO: renamed from: sliceArray-CFIt9YE, reason: not valid java name */
    public static final int[] m8529sliceArrayCFIt9YE(@NotNull int[] sliceArray, @NotNull Collection<Integer> indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return UIntArray.m8274constructorimpl(n.sliceArray(sliceArray, indices));
    }

    @NotNull
    /* JADX INFO: renamed from: sliceArray-Q6IL4kU, reason: not valid java name */
    public static final short[] m8530sliceArrayQ6IL4kU(@NotNull short[] sliceArray, @NotNull IntRange indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return UShortArray.m8324constructorimpl(n.sliceArray(sliceArray, indices));
    }

    @NotNull
    /* JADX INFO: renamed from: sliceArray-ZRhS8yI, reason: not valid java name */
    public static final long[] m8531sliceArrayZRhS8yI(@NotNull long[] sliceArray, @NotNull IntRange indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return ULongArray.m8299constructorimpl(n.sliceArray(sliceArray, indices));
    }

    @NotNull
    /* JADX INFO: renamed from: sliceArray-c0bezYM, reason: not valid java name */
    public static final byte[] m8532sliceArrayc0bezYM(@NotNull byte[] sliceArray, @NotNull IntRange indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return UByteArray.m8249constructorimpl(n.sliceArray(sliceArray, indices));
    }

    @NotNull
    /* JADX INFO: renamed from: sliceArray-kzHmqpY, reason: not valid java name */
    public static final long[] m8533sliceArraykzHmqpY(@NotNull long[] sliceArray, @NotNull Collection<Integer> indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return ULongArray.m8299constructorimpl(n.sliceArray(sliceArray, indices));
    }

    @NotNull
    /* JADX INFO: renamed from: sliceArray-ojwP5H8, reason: not valid java name */
    public static final short[] m8534sliceArrayojwP5H8(@NotNull short[] sliceArray, @NotNull Collection<Integer> indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return UShortArray.m8324constructorimpl(n.sliceArray(sliceArray, indices));
    }

    @NotNull
    /* JADX INFO: renamed from: sliceArray-tAntMlw, reason: not valid java name */
    public static final int[] m8535sliceArraytAntMlw(@NotNull int[] sliceArray, @NotNull IntRange indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return UIntArray.m8274constructorimpl(n.sliceArray(sliceArray, indices));
    }

    @NotNull
    /* JADX INFO: renamed from: sliceArray-xo_DsdI, reason: not valid java name */
    public static final byte[] m8536sliceArrayxo_DsdI(@NotNull byte[] sliceArray, @NotNull Collection<Integer> indices) {
        Intrinsics.checkNotNullParameter(sliceArray, "$this$sliceArray");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return UByteArray.m8249constructorimpl(n.sliceArray(sliceArray, indices));
    }

    /* JADX INFO: renamed from: sort--ajY-9A, reason: not valid java name */
    public static final void m8537sortajY9A(@NotNull int[] sort) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        if (UIntArray.m8280getSizeimpl(sort) > 1) {
            UArraySortingKt.m8359sortArrayoBK06Vg(sort, 0, UIntArray.m8280getSizeimpl(sort));
        }
    }

    /* JADX INFO: renamed from: sort--nroSd4, reason: not valid java name */
    public static final void m8538sortnroSd4(@NotNull long[] sort, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        kotlin.collections.d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, ULongArray.m8305getSizeimpl(sort));
        if (i10 < i11 - 1) {
            UArraySortingKt.m8356sortArraynroSd4(sort, i10, i11);
        }
    }

    /* JADX INFO: renamed from: sort--nroSd4$default, reason: not valid java name */
    public static /* synthetic */ void m8539sortnroSd4$default(long[] jArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = ULongArray.m8305getSizeimpl(jArr);
        }
        m8538sortnroSd4(jArr, i10, i11);
    }

    /* JADX INFO: renamed from: sort-4UcCI2c, reason: not valid java name */
    public static final void m8540sort4UcCI2c(@NotNull byte[] sort, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        kotlin.collections.d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, UByteArray.m8255getSizeimpl(sort));
        if (i10 < i11 - 1) {
            UArraySortingKt.m8357sortArray4UcCI2c(sort, i10, i11);
        }
    }

    /* JADX INFO: renamed from: sort-4UcCI2c$default, reason: not valid java name */
    public static /* synthetic */ void m8541sort4UcCI2c$default(byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = UByteArray.m8255getSizeimpl(bArr);
        }
        m8540sort4UcCI2c(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: sort-Aa5vz7o, reason: not valid java name */
    public static final void m8542sortAa5vz7o(@NotNull short[] sort, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        kotlin.collections.d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, UShortArray.m8330getSizeimpl(sort));
        if (i10 < i11 - 1) {
            UArraySortingKt.m8358sortArrayAa5vz7o(sort, i10, i11);
        }
    }

    /* JADX INFO: renamed from: sort-Aa5vz7o$default, reason: not valid java name */
    public static /* synthetic */ void m8543sortAa5vz7o$default(short[] sArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = UShortArray.m8330getSizeimpl(sArr);
        }
        m8542sortAa5vz7o(sArr, i10, i11);
    }

    /* JADX INFO: renamed from: sort-GBYM_sE, reason: not valid java name */
    public static final void m8544sortGBYM_sE(@NotNull byte[] sort) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        if (UByteArray.m8255getSizeimpl(sort) > 1) {
            UArraySortingKt.m8357sortArray4UcCI2c(sort, 0, UByteArray.m8255getSizeimpl(sort));
        }
    }

    /* JADX INFO: renamed from: sort-QwZRm1k, reason: not valid java name */
    public static final void m8545sortQwZRm1k(@NotNull long[] sort) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        if (ULongArray.m8305getSizeimpl(sort) > 1) {
            UArraySortingKt.m8356sortArraynroSd4(sort, 0, ULongArray.m8305getSizeimpl(sort));
        }
    }

    /* JADX INFO: renamed from: sort-oBK06Vg, reason: not valid java name */
    public static final void m8546sortoBK06Vg(@NotNull int[] sort, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        kotlin.collections.d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, UIntArray.m8280getSizeimpl(sort));
        if (i10 < i11 - 1) {
            UArraySortingKt.m8359sortArrayoBK06Vg(sort, i10, i11);
        }
    }

    /* JADX INFO: renamed from: sort-oBK06Vg$default, reason: not valid java name */
    public static /* synthetic */ void m8547sortoBK06Vg$default(int[] iArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = UIntArray.m8280getSizeimpl(iArr);
        }
        m8546sortoBK06Vg(iArr, i10, i11);
    }

    /* JADX INFO: renamed from: sort-rL5Bavg, reason: not valid java name */
    public static final void m8548sortrL5Bavg(@NotNull short[] sort) {
        Intrinsics.checkNotNullParameter(sort, "$this$sort");
        if (UShortArray.m8330getSizeimpl(sort) > 1) {
            UArraySortingKt.m8358sortArrayAa5vz7o(sort, 0, UShortArray.m8330getSizeimpl(sort));
        }
    }

    /* JADX INFO: renamed from: sortDescending--ajY-9A, reason: not valid java name */
    public static final void m8549sortDescendingajY9A(@NotNull int[] sortDescending) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        if (UIntArray.m8280getSizeimpl(sortDescending) > 1) {
            m8537sortajY9A(sortDescending);
            n.reverse(sortDescending);
        }
    }

    /* JADX INFO: renamed from: sortDescending--nroSd4, reason: not valid java name */
    public static final void m8550sortDescendingnroSd4(@NotNull long[] sortDescending, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        m8538sortnroSd4(sortDescending, i10, i11);
        n.reverse(sortDescending, i10, i11);
    }

    /* JADX INFO: renamed from: sortDescending-4UcCI2c, reason: not valid java name */
    public static final void m8551sortDescending4UcCI2c(@NotNull byte[] sortDescending, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        m8540sort4UcCI2c(sortDescending, i10, i11);
        n.reverse(sortDescending, i10, i11);
    }

    /* JADX INFO: renamed from: sortDescending-Aa5vz7o, reason: not valid java name */
    public static final void m8552sortDescendingAa5vz7o(@NotNull short[] sortDescending, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        m8542sortAa5vz7o(sortDescending, i10, i11);
        n.reverse(sortDescending, i10, i11);
    }

    /* JADX INFO: renamed from: sortDescending-GBYM_sE, reason: not valid java name */
    public static final void m8553sortDescendingGBYM_sE(@NotNull byte[] sortDescending) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        if (UByteArray.m8255getSizeimpl(sortDescending) > 1) {
            m8544sortGBYM_sE(sortDescending);
            n.reverse(sortDescending);
        }
    }

    /* JADX INFO: renamed from: sortDescending-QwZRm1k, reason: not valid java name */
    public static final void m8554sortDescendingQwZRm1k(@NotNull long[] sortDescending) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        if (ULongArray.m8305getSizeimpl(sortDescending) > 1) {
            m8545sortQwZRm1k(sortDescending);
            n.reverse(sortDescending);
        }
    }

    /* JADX INFO: renamed from: sortDescending-oBK06Vg, reason: not valid java name */
    public static final void m8555sortDescendingoBK06Vg(@NotNull int[] sortDescending, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        m8546sortoBK06Vg(sortDescending, i10, i11);
        n.reverse(sortDescending, i10, i11);
    }

    /* JADX INFO: renamed from: sortDescending-rL5Bavg, reason: not valid java name */
    public static final void m8556sortDescendingrL5Bavg(@NotNull short[] sortDescending) {
        Intrinsics.checkNotNullParameter(sortDescending, "$this$sortDescending");
        if (UShortArray.m8330getSizeimpl(sortDescending) > 1) {
            m8548sortrL5Bavg(sortDescending);
            n.reverse(sortDescending);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: sorted--ajY-9A, reason: not valid java name */
    public static final List<UInt> m8557sortedajY9A(@NotNull int[] sorted) {
        Intrinsics.checkNotNullParameter(sorted, "$this$sorted");
        int[] iArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int[] iArrM8274constructorimpl = UIntArray.m8274constructorimpl(iArrCopyOf);
        m8537sortajY9A(iArrM8274constructorimpl);
        return UArraysKt___UArraysJvmKt.m8361asListajY9A(iArrM8274constructorimpl);
    }

    @NotNull
    /* JADX INFO: renamed from: sorted-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m8558sortedGBYM_sE(@NotNull byte[] sorted) {
        Intrinsics.checkNotNullParameter(sorted, "$this$sorted");
        byte[] bArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArrM8249constructorimpl = UByteArray.m8249constructorimpl(bArrCopyOf);
        m8544sortGBYM_sE(bArrM8249constructorimpl);
        return UArraysKt___UArraysJvmKt.m8362asListGBYM_sE(bArrM8249constructorimpl);
    }

    @NotNull
    /* JADX INFO: renamed from: sorted-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m8559sortedQwZRm1k(@NotNull long[] sorted) {
        Intrinsics.checkNotNullParameter(sorted, "$this$sorted");
        long[] jArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        long[] jArrM8299constructorimpl = ULongArray.m8299constructorimpl(jArrCopyOf);
        m8545sortQwZRm1k(jArrM8299constructorimpl);
        return UArraysKt___UArraysJvmKt.m8363asListQwZRm1k(jArrM8299constructorimpl);
    }

    @NotNull
    /* JADX INFO: renamed from: sorted-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m8560sortedrL5Bavg(@NotNull short[] sorted) {
        Intrinsics.checkNotNullParameter(sorted, "$this$sorted");
        short[] sArrCopyOf = Arrays.copyOf(sorted, sorted.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        short[] sArrM8324constructorimpl = UShortArray.m8324constructorimpl(sArrCopyOf);
        m8548sortrL5Bavg(sArrM8324constructorimpl);
        return UArraysKt___UArraysJvmKt.m8364asListrL5Bavg(sArrM8324constructorimpl);
    }

    @NotNull
    /* JADX INFO: renamed from: sortedArray--ajY-9A, reason: not valid java name */
    public static final int[] m8561sortedArrayajY9A(@NotNull int[] sortedArray) {
        Intrinsics.checkNotNullParameter(sortedArray, "$this$sortedArray");
        if (UIntArray.m8282isEmptyimpl(sortedArray)) {
            return sortedArray;
        }
        int[] iArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int[] iArrM8274constructorimpl = UIntArray.m8274constructorimpl(iArrCopyOf);
        m8537sortajY9A(iArrM8274constructorimpl);
        return iArrM8274constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: sortedArray-GBYM_sE, reason: not valid java name */
    public static final byte[] m8562sortedArrayGBYM_sE(@NotNull byte[] sortedArray) {
        Intrinsics.checkNotNullParameter(sortedArray, "$this$sortedArray");
        if (UByteArray.m8257isEmptyimpl(sortedArray)) {
            return sortedArray;
        }
        byte[] bArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArrM8249constructorimpl = UByteArray.m8249constructorimpl(bArrCopyOf);
        m8544sortGBYM_sE(bArrM8249constructorimpl);
        return bArrM8249constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: sortedArray-QwZRm1k, reason: not valid java name */
    public static final long[] m8563sortedArrayQwZRm1k(@NotNull long[] sortedArray) {
        Intrinsics.checkNotNullParameter(sortedArray, "$this$sortedArray");
        if (ULongArray.m8307isEmptyimpl(sortedArray)) {
            return sortedArray;
        }
        long[] jArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        long[] jArrM8299constructorimpl = ULongArray.m8299constructorimpl(jArrCopyOf);
        m8545sortQwZRm1k(jArrM8299constructorimpl);
        return jArrM8299constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: sortedArray-rL5Bavg, reason: not valid java name */
    public static final short[] m8564sortedArrayrL5Bavg(@NotNull short[] sortedArray) {
        Intrinsics.checkNotNullParameter(sortedArray, "$this$sortedArray");
        if (UShortArray.m8332isEmptyimpl(sortedArray)) {
            return sortedArray;
        }
        short[] sArrCopyOf = Arrays.copyOf(sortedArray, sortedArray.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        short[] sArrM8324constructorimpl = UShortArray.m8324constructorimpl(sArrCopyOf);
        m8548sortrL5Bavg(sArrM8324constructorimpl);
        return sArrM8324constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: sortedArrayDescending--ajY-9A, reason: not valid java name */
    public static final int[] m8565sortedArrayDescendingajY9A(@NotNull int[] sortedArrayDescending) {
        Intrinsics.checkNotNullParameter(sortedArrayDescending, "$this$sortedArrayDescending");
        if (UIntArray.m8282isEmptyimpl(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        int[] iArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int[] iArrM8274constructorimpl = UIntArray.m8274constructorimpl(iArrCopyOf);
        m8549sortDescendingajY9A(iArrM8274constructorimpl);
        return iArrM8274constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: sortedArrayDescending-GBYM_sE, reason: not valid java name */
    public static final byte[] m8566sortedArrayDescendingGBYM_sE(@NotNull byte[] sortedArrayDescending) {
        Intrinsics.checkNotNullParameter(sortedArrayDescending, "$this$sortedArrayDescending");
        if (UByteArray.m8257isEmptyimpl(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        byte[] bArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArrM8249constructorimpl = UByteArray.m8249constructorimpl(bArrCopyOf);
        m8553sortDescendingGBYM_sE(bArrM8249constructorimpl);
        return bArrM8249constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: sortedArrayDescending-QwZRm1k, reason: not valid java name */
    public static final long[] m8567sortedArrayDescendingQwZRm1k(@NotNull long[] sortedArrayDescending) {
        Intrinsics.checkNotNullParameter(sortedArrayDescending, "$this$sortedArrayDescending");
        if (ULongArray.m8307isEmptyimpl(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        long[] jArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        long[] jArrM8299constructorimpl = ULongArray.m8299constructorimpl(jArrCopyOf);
        m8554sortDescendingQwZRm1k(jArrM8299constructorimpl);
        return jArrM8299constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: sortedArrayDescending-rL5Bavg, reason: not valid java name */
    public static final short[] m8568sortedArrayDescendingrL5Bavg(@NotNull short[] sortedArrayDescending) {
        Intrinsics.checkNotNullParameter(sortedArrayDescending, "$this$sortedArrayDescending");
        if (UShortArray.m8332isEmptyimpl(sortedArrayDescending)) {
            return sortedArrayDescending;
        }
        short[] sArrCopyOf = Arrays.copyOf(sortedArrayDescending, sortedArrayDescending.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        short[] sArrM8324constructorimpl = UShortArray.m8324constructorimpl(sArrCopyOf);
        m8556sortDescendingrL5Bavg(sArrM8324constructorimpl);
        return sArrM8324constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: sortedDescending--ajY-9A, reason: not valid java name */
    public static final List<UInt> m8569sortedDescendingajY9A(@NotNull int[] sortedDescending) {
        Intrinsics.checkNotNullParameter(sortedDescending, "$this$sortedDescending");
        int[] iArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int[] iArrM8274constructorimpl = UIntArray.m8274constructorimpl(iArrCopyOf);
        m8537sortajY9A(iArrM8274constructorimpl);
        return m8505reversedajY9A(iArrM8274constructorimpl);
    }

    @NotNull
    /* JADX INFO: renamed from: sortedDescending-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m8570sortedDescendingGBYM_sE(@NotNull byte[] sortedDescending) {
        Intrinsics.checkNotNullParameter(sortedDescending, "$this$sortedDescending");
        byte[] bArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArrM8249constructorimpl = UByteArray.m8249constructorimpl(bArrCopyOf);
        m8544sortGBYM_sE(bArrM8249constructorimpl);
        return m8506reversedGBYM_sE(bArrM8249constructorimpl);
    }

    @NotNull
    /* JADX INFO: renamed from: sortedDescending-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m8571sortedDescendingQwZRm1k(@NotNull long[] sortedDescending) {
        Intrinsics.checkNotNullParameter(sortedDescending, "$this$sortedDescending");
        long[] jArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        long[] jArrM8299constructorimpl = ULongArray.m8299constructorimpl(jArrCopyOf);
        m8545sortQwZRm1k(jArrM8299constructorimpl);
        return m8507reversedQwZRm1k(jArrM8299constructorimpl);
    }

    @NotNull
    /* JADX INFO: renamed from: sortedDescending-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m8572sortedDescendingrL5Bavg(@NotNull short[] sortedDescending) {
        Intrinsics.checkNotNullParameter(sortedDescending, "$this$sortedDescending");
        short[] sArrCopyOf = Arrays.copyOf(sortedDescending, sortedDescending.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        short[] sArrM8324constructorimpl = UShortArray.m8324constructorimpl(sArrCopyOf);
        m8548sortrL5Bavg(sArrM8324constructorimpl);
        return m8508reversedrL5Bavg(sArrM8324constructorimpl);
    }

    public static final int sumOfUByte(@NotNull UByte[] uByteArr) {
        Intrinsics.checkNotNullParameter(uByteArr, "<this>");
        int iM8266constructorimpl = 0;
        for (UByte uByte : uByteArr) {
            iM8266constructorimpl = UInt.m8266constructorimpl(iM8266constructorimpl + UInt.m8266constructorimpl(uByte.m8246unboximpl() & 255));
        }
        return iM8266constructorimpl;
    }

    public static final int sumOfUInt(@NotNull UInt[] uIntArr) {
        Intrinsics.checkNotNullParameter(uIntArr, "<this>");
        int iM8266constructorimpl = 0;
        for (UInt uInt : uIntArr) {
            iM8266constructorimpl = UInt.m8266constructorimpl(iM8266constructorimpl + uInt.m8271unboximpl());
        }
        return iM8266constructorimpl;
    }

    public static final long sumOfULong(@NotNull ULong[] uLongArr) {
        Intrinsics.checkNotNullParameter(uLongArr, "<this>");
        long jM8291constructorimpl = 0;
        for (ULong uLong : uLongArr) {
            jM8291constructorimpl = ULong.m8291constructorimpl(jM8291constructorimpl + uLong.m8296unboximpl());
        }
        return jM8291constructorimpl;
    }

    public static final int sumOfUShort(@NotNull UShort[] uShortArr) {
        Intrinsics.checkNotNullParameter(uShortArr, "<this>");
        int iM8266constructorimpl = 0;
        for (UShort uShort : uShortArr) {
            iM8266constructorimpl = UInt.m8266constructorimpl(iM8266constructorimpl + UInt.m8266constructorimpl(uShort.m8321unboximpl() & 65535));
        }
        return iM8266constructorimpl;
    }

    @NotNull
    /* JADX INFO: renamed from: take-PpDY95g, reason: not valid java name */
    public static final List<UByte> m8573takePpDY95g(@NotNull byte[] take, int i10) {
        Intrinsics.checkNotNullParameter(take, "$this$take");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return b0.emptyList();
        }
        if (i10 >= UByteArray.m8255getSizeimpl(take)) {
            return b0.toList(UByteArray.m8247boximpl(take));
        }
        if (i10 == 1) {
            return b0.listOf(UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(take, 0)));
        }
        ArrayList arrayList = new ArrayList(i10);
        int iM8255getSizeimpl = UByteArray.m8255getSizeimpl(take);
        int i11 = 0;
        for (int i12 = 0; i12 < iM8255getSizeimpl; i12++) {
            arrayList.add(UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(take, i12)));
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: take-nggk6HY, reason: not valid java name */
    public static final List<UShort> m8574takenggk6HY(@NotNull short[] take, int i10) {
        Intrinsics.checkNotNullParameter(take, "$this$take");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return b0.emptyList();
        }
        if (i10 >= UShortArray.m8330getSizeimpl(take)) {
            return b0.toList(UShortArray.m8322boximpl(take));
        }
        if (i10 == 1) {
            return b0.listOf(UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(take, 0)));
        }
        ArrayList arrayList = new ArrayList(i10);
        int iM8330getSizeimpl = UShortArray.m8330getSizeimpl(take);
        int i11 = 0;
        for (int i12 = 0; i12 < iM8330getSizeimpl; i12++) {
            arrayList.add(UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(take, i12)));
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: take-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m8575takeqFRl0hI(@NotNull int[] take, int i10) {
        Intrinsics.checkNotNullParameter(take, "$this$take");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return b0.emptyList();
        }
        if (i10 >= UIntArray.m8280getSizeimpl(take)) {
            return b0.toList(UIntArray.m8272boximpl(take));
        }
        if (i10 == 1) {
            return b0.listOf(UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(take, 0)));
        }
        ArrayList arrayList = new ArrayList(i10);
        int iM8280getSizeimpl = UIntArray.m8280getSizeimpl(take);
        int i11 = 0;
        for (int i12 = 0; i12 < iM8280getSizeimpl; i12++) {
            arrayList.add(UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(take, i12)));
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: take-r7IrZao, reason: not valid java name */
    public static final List<ULong> m8576taker7IrZao(@NotNull long[] take, int i10) {
        Intrinsics.checkNotNullParameter(take, "$this$take");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return b0.emptyList();
        }
        if (i10 >= ULongArray.m8305getSizeimpl(take)) {
            return b0.toList(ULongArray.m8297boximpl(take));
        }
        if (i10 == 1) {
            return b0.listOf(ULong.m8290boximpl(ULongArray.m8304getsVKNKU(take, 0)));
        }
        ArrayList arrayList = new ArrayList(i10);
        int iM8305getSizeimpl = ULongArray.m8305getSizeimpl(take);
        int i11 = 0;
        for (int i12 = 0; i12 < iM8305getSizeimpl; i12++) {
            arrayList.add(ULong.m8290boximpl(ULongArray.m8304getsVKNKU(take, i12)));
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: takeLast-PpDY95g, reason: not valid java name */
    public static final List<UByte> m8577takeLastPpDY95g(@NotNull byte[] takeLast, int i10) {
        Intrinsics.checkNotNullParameter(takeLast, "$this$takeLast");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return b0.emptyList();
        }
        int iM8255getSizeimpl = UByteArray.m8255getSizeimpl(takeLast);
        if (i10 >= iM8255getSizeimpl) {
            return b0.toList(UByteArray.m8247boximpl(takeLast));
        }
        if (i10 == 1) {
            return b0.listOf(UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(takeLast, iM8255getSizeimpl - 1)));
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = iM8255getSizeimpl - i10; i11 < iM8255getSizeimpl; i11++) {
            arrayList.add(UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(takeLast, i11)));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: takeLast-nggk6HY, reason: not valid java name */
    public static final List<UShort> m8578takeLastnggk6HY(@NotNull short[] takeLast, int i10) {
        Intrinsics.checkNotNullParameter(takeLast, "$this$takeLast");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return b0.emptyList();
        }
        int iM8330getSizeimpl = UShortArray.m8330getSizeimpl(takeLast);
        if (i10 >= iM8330getSizeimpl) {
            return b0.toList(UShortArray.m8322boximpl(takeLast));
        }
        if (i10 == 1) {
            return b0.listOf(UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(takeLast, iM8330getSizeimpl - 1)));
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = iM8330getSizeimpl - i10; i11 < iM8330getSizeimpl; i11++) {
            arrayList.add(UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(takeLast, i11)));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: takeLast-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m8579takeLastqFRl0hI(@NotNull int[] takeLast, int i10) {
        Intrinsics.checkNotNullParameter(takeLast, "$this$takeLast");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return b0.emptyList();
        }
        int iM8280getSizeimpl = UIntArray.m8280getSizeimpl(takeLast);
        if (i10 >= iM8280getSizeimpl) {
            return b0.toList(UIntArray.m8272boximpl(takeLast));
        }
        if (i10 == 1) {
            return b0.listOf(UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(takeLast, iM8280getSizeimpl - 1)));
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = iM8280getSizeimpl - i10; i11 < iM8280getSizeimpl; i11++) {
            arrayList.add(UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(takeLast, i11)));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: takeLast-r7IrZao, reason: not valid java name */
    public static final List<ULong> m8580takeLastr7IrZao(@NotNull long[] takeLast, int i10) {
        Intrinsics.checkNotNullParameter(takeLast, "$this$takeLast");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return b0.emptyList();
        }
        int iM8305getSizeimpl = ULongArray.m8305getSizeimpl(takeLast);
        if (i10 >= iM8305getSizeimpl) {
            return b0.toList(ULongArray.m8297boximpl(takeLast));
        }
        if (i10 == 1) {
            return b0.listOf(ULong.m8290boximpl(ULongArray.m8304getsVKNKU(takeLast, iM8305getSizeimpl - 1)));
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = iM8305getSizeimpl - i10; i11 < iM8305getSizeimpl; i11++) {
            arrayList.add(ULong.m8290boximpl(ULongArray.m8304getsVKNKU(takeLast, i11)));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: toTypedArray--ajY-9A, reason: not valid java name */
    public static final UInt[] m8581toTypedArrayajY9A(@NotNull int[] toTypedArray) {
        Intrinsics.checkNotNullParameter(toTypedArray, "$this$toTypedArray");
        int iM8280getSizeimpl = UIntArray.m8280getSizeimpl(toTypedArray);
        UInt[] uIntArr = new UInt[iM8280getSizeimpl];
        for (int i10 = 0; i10 < iM8280getSizeimpl; i10++) {
            uIntArr[i10] = UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(toTypedArray, i10));
        }
        return uIntArr;
    }

    @NotNull
    /* JADX INFO: renamed from: toTypedArray-GBYM_sE, reason: not valid java name */
    public static final UByte[] m8582toTypedArrayGBYM_sE(@NotNull byte[] toTypedArray) {
        Intrinsics.checkNotNullParameter(toTypedArray, "$this$toTypedArray");
        int iM8255getSizeimpl = UByteArray.m8255getSizeimpl(toTypedArray);
        UByte[] uByteArr = new UByte[iM8255getSizeimpl];
        for (int i10 = 0; i10 < iM8255getSizeimpl; i10++) {
            uByteArr[i10] = UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(toTypedArray, i10));
        }
        return uByteArr;
    }

    @NotNull
    /* JADX INFO: renamed from: toTypedArray-QwZRm1k, reason: not valid java name */
    public static final ULong[] m8583toTypedArrayQwZRm1k(@NotNull long[] toTypedArray) {
        Intrinsics.checkNotNullParameter(toTypedArray, "$this$toTypedArray");
        int iM8305getSizeimpl = ULongArray.m8305getSizeimpl(toTypedArray);
        ULong[] uLongArr = new ULong[iM8305getSizeimpl];
        for (int i10 = 0; i10 < iM8305getSizeimpl; i10++) {
            uLongArr[i10] = ULong.m8290boximpl(ULongArray.m8304getsVKNKU(toTypedArray, i10));
        }
        return uLongArr;
    }

    @NotNull
    /* JADX INFO: renamed from: toTypedArray-rL5Bavg, reason: not valid java name */
    public static final UShort[] m8584toTypedArrayrL5Bavg(@NotNull short[] toTypedArray) {
        Intrinsics.checkNotNullParameter(toTypedArray, "$this$toTypedArray");
        int iM8330getSizeimpl = UShortArray.m8330getSizeimpl(toTypedArray);
        UShort[] uShortArr = new UShort[iM8330getSizeimpl];
        for (int i10 = 0; i10 < iM8330getSizeimpl; i10++) {
            uShortArr[i10] = UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(toTypedArray, i10));
        }
        return uShortArr;
    }

    @NotNull
    public static final byte[] toUByteArray(@NotNull UByte[] uByteArr) {
        Intrinsics.checkNotNullParameter(uByteArr, "<this>");
        int length = uByteArr.length;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = uByteArr[i10].m8246unboximpl();
        }
        return UByteArray.m8249constructorimpl(bArr);
    }

    @NotNull
    public static final int[] toUIntArray(@NotNull UInt[] uIntArr) {
        Intrinsics.checkNotNullParameter(uIntArr, "<this>");
        int length = uIntArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = uIntArr[i10].m8271unboximpl();
        }
        return UIntArray.m8274constructorimpl(iArr);
    }

    @NotNull
    public static final long[] toULongArray(@NotNull ULong[] uLongArr) {
        Intrinsics.checkNotNullParameter(uLongArr, "<this>");
        int length = uLongArr.length;
        long[] jArr = new long[length];
        for (int i10 = 0; i10 < length; i10++) {
            jArr[i10] = uLongArr[i10].m8296unboximpl();
        }
        return ULongArray.m8299constructorimpl(jArr);
    }

    @NotNull
    public static final short[] toUShortArray(@NotNull UShort[] uShortArr) {
        Intrinsics.checkNotNullParameter(uShortArr, "<this>");
        int length = uShortArr.length;
        short[] sArr = new short[length];
        for (int i10 = 0; i10 < length; i10++) {
            sArr[i10] = uShortArr[i10].m8321unboximpl();
        }
        return UShortArray.m8324constructorimpl(sArr);
    }

    @NotNull
    /* JADX INFO: renamed from: withIndex--ajY-9A, reason: not valid java name */
    public static final Iterable<IndexedValue<UInt>> m8585withIndexajY9A(@NotNull final int[] withIndex) {
        Intrinsics.checkNotNullParameter(withIndex, "$this$withIndex");
        return new i0(new oc.a() { // from class: kotlin.collections.unsigned.b
            @Override // oc.a
            public final Object invoke() {
                return UArraysKt___UArraysKt.g(withIndex);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: withIndex-GBYM_sE, reason: not valid java name */
    public static final Iterable<IndexedValue<UByte>> m8586withIndexGBYM_sE(@NotNull final byte[] withIndex) {
        Intrinsics.checkNotNullParameter(withIndex, "$this$withIndex");
        return new i0(new oc.a() { // from class: kotlin.collections.unsigned.d
            @Override // oc.a
            public final Object invoke() {
                return UArraysKt___UArraysKt.e(withIndex);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: withIndex-QwZRm1k, reason: not valid java name */
    public static final Iterable<IndexedValue<ULong>> m8587withIndexQwZRm1k(@NotNull final long[] withIndex) {
        Intrinsics.checkNotNullParameter(withIndex, "$this$withIndex");
        return new i0(new oc.a() { // from class: kotlin.collections.unsigned.c
            @Override // oc.a
            public final Object invoke() {
                return UArraysKt___UArraysKt.f(withIndex);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: withIndex-rL5Bavg, reason: not valid java name */
    public static final Iterable<IndexedValue<UShort>> m8588withIndexrL5Bavg(@NotNull final short[] withIndex) {
        Intrinsics.checkNotNullParameter(withIndex, "$this$withIndex");
        return new i0(new oc.a() { // from class: kotlin.collections.unsigned.e
            @Override // oc.a
            public final Object invoke() {
                return UArraysKt___UArraysKt.h(withIndex);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: zip-C-E_24M, reason: not valid java name */
    public static final <R> List<Pair<UInt, R>> m8589zipCE_24M(@NotNull int[] zip, @NotNull R[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UIntArray.m8280getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(zip, i10);
            arrayList.add(TuplesKt.to(UInt.m8265boximpl(iM8279getpVg5ArA), other[i10]));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-F7u83W8, reason: not valid java name */
    public static final <R> List<Pair<ULong, R>> m8590zipF7u83W8(@NotNull long[] zip, @NotNull Iterable<? extends R> other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8305getSizeimpl = ULongArray.m8305getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(b0.collectionSizeOrDefault(other, 10), iM8305getSizeimpl));
        int i10 = 0;
        for (R r10 : other) {
            if (i10 >= iM8305getSizeimpl) {
                break;
            }
            arrayList.add(TuplesKt.to(ULong.m8290boximpl(ULongArray.m8304getsVKNKU(zip, i10)), r10));
            i10++;
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-HwE9HBo, reason: not valid java name */
    public static final <R> List<Pair<UInt, R>> m8591zipHwE9HBo(@NotNull int[] zip, @NotNull Iterable<? extends R> other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8280getSizeimpl = UIntArray.m8280getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(b0.collectionSizeOrDefault(other, 10), iM8280getSizeimpl));
        int i10 = 0;
        for (R r10 : other) {
            if (i10 >= iM8280getSizeimpl) {
                break;
            }
            arrayList.add(TuplesKt.to(UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(zip, i10)), r10));
            i10++;
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-JGPC0-M, reason: not valid java name */
    public static final <R> List<Pair<UShort, R>> m8592zipJGPC0M(@NotNull short[] zip, @NotNull Iterable<? extends R> other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8330getSizeimpl = UShortArray.m8330getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(b0.collectionSizeOrDefault(other, 10), iM8330getSizeimpl));
        int i10 = 0;
        for (R r10 : other) {
            if (i10 >= iM8330getSizeimpl) {
                break;
            }
            arrayList.add(TuplesKt.to(UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(zip, i10)), r10));
            i10++;
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-JQknh5Q, reason: not valid java name */
    public static final <R> List<Pair<UByte, R>> m8593zipJQknh5Q(@NotNull byte[] zip, @NotNull Iterable<? extends R> other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8255getSizeimpl = UByteArray.m8255getSizeimpl(zip);
        ArrayList arrayList = new ArrayList(Math.min(b0.collectionSizeOrDefault(other, 10), iM8255getSizeimpl));
        int i10 = 0;
        for (R r10 : other) {
            if (i10 >= iM8255getSizeimpl) {
                break;
            }
            arrayList.add(TuplesKt.to(UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(zip, i10)), r10));
            i10++;
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-ctEhBpI, reason: not valid java name */
    public static final List<Pair<UInt, UInt>> m8594zipctEhBpI(@NotNull int[] zip, @NotNull int[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UIntArray.m8280getSizeimpl(zip), UIntArray.m8280getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(TuplesKt.to(UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(zip, i10)), UInt.m8265boximpl(UIntArray.m8279getpVg5ArA(other, i10))));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-f7H3mmw, reason: not valid java name */
    public static final <R> List<Pair<ULong, R>> m8595zipf7H3mmw(@NotNull long[] zip, @NotNull R[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(ULongArray.m8305getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(zip, i10);
            arrayList.add(TuplesKt.to(ULong.m8290boximpl(jM8304getsVKNKU), other[i10]));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-kdPth3s, reason: not valid java name */
    public static final List<Pair<UByte, UByte>> m8596zipkdPth3s(@NotNull byte[] zip, @NotNull byte[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UByteArray.m8255getSizeimpl(zip), UByteArray.m8255getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(TuplesKt.to(UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(zip, i10)), UByte.m8240boximpl(UByteArray.m8254getw2LRezQ(other, i10))));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-mazbYpA, reason: not valid java name */
    public static final List<Pair<UShort, UShort>> m8597zipmazbYpA(@NotNull short[] zip, @NotNull short[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UShortArray.m8330getSizeimpl(zip), UShortArray.m8330getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(TuplesKt.to(UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(zip, i10)), UShort.m8315boximpl(UShortArray.m8329getMh2AYeg(other, i10))));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-nl983wc, reason: not valid java name */
    public static final <R> List<Pair<UByte, R>> m8598zipnl983wc(@NotNull byte[] zip, @NotNull R[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UByteArray.m8255getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(zip, i10);
            arrayList.add(TuplesKt.to(UByte.m8240boximpl(bM8254getw2LRezQ), other[i10]));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-uaTIQ5s, reason: not valid java name */
    public static final <R> List<Pair<UShort, R>> m8599zipuaTIQ5s(@NotNull short[] zip, @NotNull R[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(UShortArray.m8330getSizeimpl(zip), other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(zip, i10);
            arrayList.add(TuplesKt.to(UShort.m8315boximpl(sM8329getMh2AYeg), other[i10]));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: zip-us8wMrg, reason: not valid java name */
    public static final List<Pair<ULong, ULong>> m8600zipus8wMrg(@NotNull long[] zip, @NotNull long[] other) {
        Intrinsics.checkNotNullParameter(zip, "$this$zip");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(ULongArray.m8305getSizeimpl(zip), ULongArray.m8305getSizeimpl(other));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(TuplesKt.to(ULong.m8290boximpl(ULongArray.m8304getsVKNKU(zip, i10)), ULong.m8290boximpl(ULongArray.m8304getsVKNKU(other, i10))));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: maxOrThrow-U, reason: not valid java name */
    public static final long m8467maxOrThrowU(@NotNull long[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        if (!ULongArray.m8307isEmptyimpl(max)) {
            long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(max, 0);
            int lastIndex = n.getLastIndex(max);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM8304getsVKNKU2 = ULongArray.m8304getsVKNKU(max, i10);
                    if (Long.compare(jM8304getsVKNKU ^ Long.MIN_VALUE, jM8304getsVKNKU2 ^ Long.MIN_VALUE) < 0) {
                        jM8304getsVKNKU = jM8304getsVKNKU2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return jM8304getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final long m8475maxWithOrThrowU(@NotNull long[] maxWith, @NotNull Comparator<? super ULong> comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!ULongArray.m8307isEmptyimpl(maxWith)) {
            long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(maxWith, 0);
            int lastIndex = n.getLastIndex(maxWith);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM8304getsVKNKU2 = ULongArray.m8304getsVKNKU(maxWith, i10);
                    if (comparator.compare(ULong.m8290boximpl(jM8304getsVKNKU), ULong.m8290boximpl(jM8304getsVKNKU2)) < 0) {
                        jM8304getsVKNKU = jM8304getsVKNKU2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return jM8304getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: minOrThrow-U, reason: not valid java name */
    public static final long m8483minOrThrowU(@NotNull long[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        if (!ULongArray.m8307isEmptyimpl(min)) {
            long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(min, 0);
            int lastIndex = n.getLastIndex(min);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM8304getsVKNKU2 = ULongArray.m8304getsVKNKU(min, i10);
                    if (Long.compare(jM8304getsVKNKU ^ Long.MIN_VALUE, jM8304getsVKNKU2 ^ Long.MIN_VALUE) > 0) {
                        jM8304getsVKNKU = jM8304getsVKNKU2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return jM8304getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final long m8491minWithOrThrowU(@NotNull long[] minWith, @NotNull Comparator<? super ULong> comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!ULongArray.m8307isEmptyimpl(minWith)) {
            long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(minWith, 0);
            int lastIndex = n.getLastIndex(minWith);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM8304getsVKNKU2 = ULongArray.m8304getsVKNKU(minWith, i10);
                    if (comparator.compare(ULong.m8290boximpl(jM8304getsVKNKU), ULong.m8290boximpl(jM8304getsVKNKU2)) > 0) {
                        jM8304getsVKNKU = jM8304getsVKNKU2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return jM8304getsVKNKU;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: maxOrThrow-U, reason: not valid java name */
    public static final byte m8465maxOrThrowU(@NotNull byte[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        if (!UByteArray.m8257isEmptyimpl(max)) {
            byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(max, 0);
            int lastIndex = n.getLastIndex(max);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM8254getw2LRezQ2 = UByteArray.m8254getw2LRezQ(max, i10);
                    if (Intrinsics.compare(bM8254getw2LRezQ & 255, bM8254getw2LRezQ2 & 255) < 0) {
                        bM8254getw2LRezQ = bM8254getw2LRezQ2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return bM8254getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final byte m8473maxWithOrThrowU(@NotNull byte[] maxWith, @NotNull Comparator<? super UByte> comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!UByteArray.m8257isEmptyimpl(maxWith)) {
            byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(maxWith, 0);
            int lastIndex = n.getLastIndex(maxWith);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM8254getw2LRezQ2 = UByteArray.m8254getw2LRezQ(maxWith, i10);
                    if (comparator.compare(UByte.m8240boximpl(bM8254getw2LRezQ), UByte.m8240boximpl(bM8254getw2LRezQ2)) < 0) {
                        bM8254getw2LRezQ = bM8254getw2LRezQ2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return bM8254getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: minOrThrow-U, reason: not valid java name */
    public static final byte m8481minOrThrowU(@NotNull byte[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        if (!UByteArray.m8257isEmptyimpl(min)) {
            byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(min, 0);
            int lastIndex = n.getLastIndex(min);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM8254getw2LRezQ2 = UByteArray.m8254getw2LRezQ(min, i10);
                    if (Intrinsics.compare(bM8254getw2LRezQ & 255, bM8254getw2LRezQ2 & 255) > 0) {
                        bM8254getw2LRezQ = bM8254getw2LRezQ2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return bM8254getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final byte m8489minWithOrThrowU(@NotNull byte[] minWith, @NotNull Comparator<? super UByte> comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!UByteArray.m8257isEmptyimpl(minWith)) {
            byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(minWith, 0);
            int lastIndex = n.getLastIndex(minWith);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM8254getw2LRezQ2 = UByteArray.m8254getw2LRezQ(minWith, i10);
                    if (comparator.compare(UByte.m8240boximpl(bM8254getw2LRezQ), UByte.m8240boximpl(bM8254getw2LRezQ2)) > 0) {
                        bM8254getw2LRezQ = bM8254getw2LRezQ2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return bM8254getw2LRezQ;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: maxOrThrow-U, reason: not valid java name */
    public static final short m8468maxOrThrowU(@NotNull short[] max) {
        Intrinsics.checkNotNullParameter(max, "$this$max");
        if (!UShortArray.m8332isEmptyimpl(max)) {
            short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(max, 0);
            int lastIndex = n.getLastIndex(max);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM8329getMh2AYeg2 = UShortArray.m8329getMh2AYeg(max, i10);
                    if (Intrinsics.compare(sM8329getMh2AYeg & 65535, 65535 & sM8329getMh2AYeg2) < 0) {
                        sM8329getMh2AYeg = sM8329getMh2AYeg2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return sM8329getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final short m8476maxWithOrThrowU(@NotNull short[] maxWith, @NotNull Comparator<? super UShort> comparator) {
        Intrinsics.checkNotNullParameter(maxWith, "$this$maxWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!UShortArray.m8332isEmptyimpl(maxWith)) {
            short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(maxWith, 0);
            int lastIndex = n.getLastIndex(maxWith);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM8329getMh2AYeg2 = UShortArray.m8329getMh2AYeg(maxWith, i10);
                    if (comparator.compare(UShort.m8315boximpl(sM8329getMh2AYeg), UShort.m8315boximpl(sM8329getMh2AYeg2)) < 0) {
                        sM8329getMh2AYeg = sM8329getMh2AYeg2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return sM8329getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: minOrThrow-U, reason: not valid java name */
    public static final short m8484minOrThrowU(@NotNull short[] min) {
        Intrinsics.checkNotNullParameter(min, "$this$min");
        if (!UShortArray.m8332isEmptyimpl(min)) {
            short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(min, 0);
            int lastIndex = n.getLastIndex(min);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM8329getMh2AYeg2 = UShortArray.m8329getMh2AYeg(min, i10);
                    if (Intrinsics.compare(sM8329getMh2AYeg & 65535, 65535 & sM8329getMh2AYeg2) > 0) {
                        sM8329getMh2AYeg = sM8329getMh2AYeg2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return sM8329getMh2AYeg;
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final short m8492minWithOrThrowU(@NotNull short[] minWith, @NotNull Comparator<? super UShort> comparator) {
        Intrinsics.checkNotNullParameter(minWith, "$this$minWith");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!UShortArray.m8332isEmptyimpl(minWith)) {
            short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(minWith, 0);
            int lastIndex = n.getLastIndex(minWith);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM8329getMh2AYeg2 = UShortArray.m8329getMh2AYeg(minWith, i10);
                    if (comparator.compare(UShort.m8315boximpl(sM8329getMh2AYeg), UShort.m8315boximpl(sM8329getMh2AYeg2)) > 0) {
                        sM8329getMh2AYeg = sM8329getMh2AYeg2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            return sM8329getMh2AYeg;
        }
        throw new NoSuchElementException();
    }
}
