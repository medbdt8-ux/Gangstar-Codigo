package kotlin.text;

import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.KotlinNothingValueException;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexFormat;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HexExtensionsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f78206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f78207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f78208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f78209d;

    static {
        int[] iArr = new int[256];
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            iArr[i11] = "0123456789abcdef".charAt(i11 & 15) | ("0123456789abcdef".charAt(i11 >> 4) << '\b');
        }
        f78206a = iArr;
        int[] iArr2 = new int[256];
        for (int i12 = 0; i12 < 256; i12++) {
            iArr2[i12] = "0123456789ABCDEF".charAt(i12 & 15) | ("0123456789ABCDEF".charAt(i12 >> 4) << '\b');
        }
        f78207b = iArr2;
        int[] iArr3 = new int[256];
        for (int i13 = 0; i13 < 256; i13++) {
            iArr3[i13] = -1;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i14)] = i15;
            i14++;
            i15++;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i16)] = i17;
            i16++;
            i17++;
        }
        f78208c = iArr3;
        long[] jArr = new long[256];
        for (int i18 = 0; i18 < 256; i18++) {
            jArr[i18] = -1;
        }
        int i19 = 0;
        int i20 = 0;
        while (i19 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i19)] = i20;
            i19++;
            i20++;
        }
        int i21 = 0;
        while (i10 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i10)] = i21;
            i10++;
            i21++;
        }
        f78209d = jArr;
    }

    private static final String A(long j10, HexFormat.NumberHexFormat numberHexFormat, String str, int i10) {
        if ((i10 & 3) != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i11 = i10 >> 2;
        int minLength = numberHexFormat.getMinLength();
        int iCoerceAtLeast = kotlin.ranges.m.coerceAtLeast(minLength - i11, 0);
        String prefix = numberHexFormat.getPrefix();
        String suffix = numberHexFormat.getSuffix();
        boolean removeLeadingZeros = numberHexFormat.getRemoveLeadingZeros();
        int iB = b(((long) prefix.length()) + ((long) iCoerceAtLeast) + ((long) i11) + ((long) suffix.length()));
        char[] cArr = new char[iB];
        int iZ = z(prefix, cArr, 0);
        if (iCoerceAtLeast > 0) {
            int i12 = iCoerceAtLeast + iZ;
            kotlin.collections.n.fill(cArr, str.charAt(0), iZ, i12);
            iZ = i12;
        }
        int i13 = i10;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 -= 4;
            int i15 = (int) ((j10 >> i13) & 15);
            removeLeadingZeros = removeLeadingZeros && i15 == 0 && (i13 >> 2) >= minLength;
            if (!removeLeadingZeros) {
                cArr[iZ] = str.charAt(i15);
                iZ++;
            }
        }
        int iZ2 = z(suffix, cArr, iZ);
        return iZ2 == iB ? j.concatToString(cArr) : StringsKt__StringsJVMKt.concatToString$default(cArr, 0, iZ2, 1, null);
    }

    private static final String B(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        return bytesHexFormat.getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib() ? D(bArr, i10, i11, bytesHexFormat, iArr) : C(bArr, i10, i11, bytesHexFormat, iArr);
    }

    private static final String C(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        String bytePrefix = bytesHexFormat.getBytePrefix();
        String byteSuffix = bytesHexFormat.getByteSuffix();
        String byteSeparator = bytesHexFormat.getByteSeparator();
        char[] cArr = new char[i(i11 - i10, byteSeparator.length(), bytePrefix.length(), byteSuffix.length())];
        int iG = g(bArr, i10, bytePrefix, byteSuffix, iArr, cArr, 0);
        while (true) {
            i10++;
            if (i10 >= i11) {
                return j.concatToString(cArr);
            }
            iG = g(bArr, i10, bytePrefix, byteSuffix, iArr, cArr, z(byteSeparator, cArr, iG));
        }
    }

    private static final String D(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        int length = bytesHexFormat.getByteSeparator().length();
        if (length > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 - i10;
        int iH = 0;
        if (length == 0) {
            char[] cArr = new char[b(((long) i12) * 2)];
            while (i10 < i11) {
                iH = h(bArr, i10, iArr, cArr, iH);
                i10++;
            }
            return j.concatToString(cArr);
        }
        char[] cArr2 = new char[b((((long) i12) * 3) - 1)];
        char cCharAt = bytesHexFormat.getByteSeparator().charAt(0);
        int iH2 = h(bArr, i10, iArr, cArr2, 0);
        for (int i13 = i10 + 1; i13 < i11; i13++) {
            cArr2[iH2] = cCharAt;
            iH2 = h(bArr, i13, iArr, cArr2, iH2 + 1);
        }
        return j.concatToString(cArr2);
    }

    private static final String E(byte[] bArr, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat, int[] iArr) {
        int i12;
        int i13;
        int bytesPerLine = bytesHexFormat.getBytesPerLine();
        int bytesPerGroup = bytesHexFormat.getBytesPerGroup();
        String bytePrefix = bytesHexFormat.getBytePrefix();
        String byteSuffix = bytesHexFormat.getByteSuffix();
        String byteSeparator = bytesHexFormat.getByteSeparator();
        String groupSeparator = bytesHexFormat.getGroupSeparator();
        int i14 = formattedStringLength(i11 - i10, bytesPerLine, bytesPerGroup, groupSeparator.length(), byteSeparator.length(), bytePrefix.length(), byteSuffix.length());
        char[] cArr = new char[i14];
        int iZ = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = i10; i17 < i11; i17++) {
            if (i15 == bytesPerLine) {
                cArr[iZ] = '\n';
                iZ++;
                i12 = 0;
                i13 = 0;
            } else if (i16 == bytesPerGroup) {
                iZ = z(groupSeparator, cArr, iZ);
                i12 = i15;
                i13 = 0;
            } else {
                i12 = i15;
                i13 = i16;
            }
            if (i13 != 0) {
                iZ = z(byteSeparator, cArr, iZ);
            }
            iZ = g(bArr, i17, bytePrefix, byteSuffix, iArr, cArr, iZ);
            i16 = i13 + 1;
            i15 = i12 + 1;
        }
        if (iZ == i14) {
            return j.concatToString(cArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    private static final long F(long j10, long j11, int i10) {
        if (j10 <= 0 || j11 <= 0) {
            return 0L;
        }
        long j12 = i10;
        return (j10 + j12) / (j11 + j12);
    }

    private static final long a(long j10, int i10, int i11) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j11 = i10;
        return (j10 * j11) + (((long) i11) * (j11 - 1));
    }

    private static final int b(long j10) {
        if (0 <= j10 && j10 <= 2147483647L) {
            return (int) j10;
        }
        throw new IllegalArgumentException("The resulting string length is too big: " + ((Object) ULong.m8295toStringimpl(ULong.m8291constructorimpl(j10))));
    }

    private static final int c(String str, int i10, int i11) {
        if (str.charAt(i10) == '\r') {
            int i12 = i10 + 1;
            return (i12 >= i11 || str.charAt(i12) != '\n') ? i12 : i10 + 2;
        }
        if (str.charAt(i10) == '\n') {
            return i10 + 1;
        }
        throw new NumberFormatException("Expected a new line at index " + i10 + ", but was " + str.charAt(i10));
    }

    private static final void d(String str, int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if (i13 < 1) {
            w(str, i10, i11, "at least", 1);
        } else if (i13 > i12) {
            f(str, i10, (i13 + i10) - i12);
        }
    }

    private static final void e(String str, int i10, int i11, String str2, String str3, boolean z10, int i12) {
        if ((i11 - i10) - str2.length() <= str3.length()) {
            x(str, i10, i11, str2, str3);
        }
        if (str2.length() != 0) {
            int length = str2.length();
            for (int i13 = 0; i13 < length; i13++) {
                if (!CharsKt__CharKt.equals(str2.charAt(i13), str.charAt(i10 + i13), z10)) {
                    y(str, i10, i11, str2, "prefix");
                }
            }
            i10 += str2.length();
        }
        int length2 = i11 - str3.length();
        if (str3.length() != 0) {
            int length3 = str3.length();
            for (int i14 = 0; i14 < length3; i14++) {
                if (!CharsKt__CharKt.equals(str3.charAt(i14), str.charAt(length2 + i14), z10)) {
                    y(str, length2, i11, str3, DynamicLink.Builder.KEY_SUFFIX);
                }
            }
        }
        d(str, i10, length2, i12);
    }

    private static final void f(String str, int i10, int i11) {
        while (i10 < i11) {
            if (str.charAt(i10) != '0') {
                throw new NumberFormatException("Expected the hexadecimal digit '0' at index " + i10 + ", but was '" + str.charAt(i10) + "'.\nThe result won't fit the type being parsed.");
            }
            i10++;
        }
    }

    public static final int formattedStringLength(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i17 = i10 - 1;
        int i18 = i17 / i11;
        int i19 = (i11 - 1) / i12;
        int i20 = i10 % i11;
        if (i20 != 0) {
            i11 = i20;
        }
        int i21 = (i19 * i18) + ((i11 - 1) / i12);
        return b(((long) i18) + (((long) i21) * ((long) i13)) + (((long) ((i17 - i18) - i21)) * ((long) i14)) + (((long) i10) * (((long) i15) + 2 + ((long) i16))));
    }

    private static final int g(byte[] bArr, int i10, String str, String str2, int[] iArr, char[] cArr, int i11) {
        return z(str2, cArr, h(bArr, i10, iArr, cArr, z(str, cArr, i11)));
    }

    @NotNull
    public static final int[] getBYTE_TO_LOWER_CASE_HEX_DIGITS() {
        return f78206a;
    }

    private static final int h(byte[] bArr, int i10, int[] iArr, char[] cArr, int i11) {
        int i12 = iArr[bArr[i10] & 255];
        cArr[i11] = (char) (i12 >> 8);
        cArr[i11 + 1] = (char) (i12 & 255);
        return i11 + 2;
    }

    public static final byte hexToByte(@NotNull String str, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return j(str, 0, str.length(), format);
    }

    public static /* synthetic */ byte hexToByte$default(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return hexToByte(str, hexFormat);
    }

    @NotNull
    public static final byte[] hexToByteArray(@NotNull String str, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return k(str, 0, str.length(), format);
    }

    public static /* synthetic */ byte[] hexToByteArray$default(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return hexToByteArray(str, hexFormat);
    }

    public static final int hexToInt(@NotNull String str, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return hexToInt(str, 0, str.length(), format);
    }

    public static /* synthetic */ int hexToInt$default(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return hexToInt(str, hexFormat);
    }

    public static final long hexToLong(@NotNull String str, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return hexToLong(str, 0, str.length(), format);
    }

    public static /* synthetic */ long hexToLong$default(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return hexToLong(str, hexFormat);
    }

    public static final short hexToShort(@NotNull String str, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return r(str, 0, str.length(), format);
    }

    public static /* synthetic */ short hexToShort$default(String str, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return hexToShort(str, hexFormat);
    }

    private static final int i(int i10, int i11, int i12, int i13) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j10 = i11;
        return b((((long) i10) * (((((long) i12) + 2) + ((long) i13)) + j10)) - j10);
    }

    private static final byte j(String str, int i10, int i11, HexFormat hexFormat) {
        return (byte) p(str, i10, i11, hexFormat, 2);
    }

    private static final byte[] k(String str, int i10, int i11, HexFormat hexFormat) {
        byte[] bArrL;
        kotlin.collections.d.Companion.checkBoundsIndexes$kotlin_stdlib(i10, i11, str.length());
        if (i10 == i11) {
            return new byte[0];
        }
        HexFormat.BytesHexFormat bytes = hexFormat.getBytes();
        return (!bytes.getNoLineAndGroupSeparator$kotlin_stdlib() || (bArrL = l(str, i10, i11, bytes)) == null) ? o(str, i10, i11, bytes) : bArrL;
    }

    private static final byte[] l(String str, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat) {
        return bytesHexFormat.getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib() ? n(str, i10, i11, bytesHexFormat) : m(str, i10, i11, bytesHexFormat);
    }

    private static final byte[] m(String str, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat) {
        String bytePrefix = bytesHexFormat.getBytePrefix();
        String byteSuffix = bytesHexFormat.getByteSuffix();
        String byteSeparator = bytesHexFormat.getByteSeparator();
        long length = byteSeparator.length();
        long length2 = ((long) bytePrefix.length()) + 2 + ((long) byteSuffix.length()) + length;
        long j10 = i11 - i10;
        int i12 = (int) ((j10 + length) / length2);
        if ((((long) i12) * length2) - length != j10) {
            return null;
        }
        boolean ignoreCase$kotlin_stdlib = bytesHexFormat.getIgnoreCase$kotlin_stdlib();
        byte[] bArr = new byte[i12];
        if (bytePrefix.length() != 0) {
            int length3 = bytePrefix.length();
            for (int i13 = 0; i13 < length3; i13++) {
                if (!CharsKt__CharKt.equals(bytePrefix.charAt(i13), str.charAt(i10 + i13), ignoreCase$kotlin_stdlib)) {
                    y(str, i10, i11, bytePrefix, "byte prefix");
                }
            }
            i10 += bytePrefix.length();
        }
        String str2 = byteSuffix + byteSeparator + bytePrefix;
        int i14 = i12 - 1;
        for (int i15 = 0; i15 < i14; i15++) {
            bArr[i15] = s(str, i10);
            i10 += 2;
            if (str2.length() != 0) {
                int length4 = str2.length();
                for (int i16 = 0; i16 < length4; i16++) {
                    if (!CharsKt__CharKt.equals(str2.charAt(i16), str.charAt(i10 + i16), ignoreCase$kotlin_stdlib)) {
                        y(str, i10, i11, str2, "byte suffix + byte separator + byte prefix");
                    }
                }
                i10 += str2.length();
            }
        }
        bArr[i14] = s(str, i10);
        int i17 = i10 + 2;
        if (byteSuffix.length() != 0) {
            int length5 = byteSuffix.length();
            for (int i18 = 0; i18 < length5; i18++) {
                if (!CharsKt__CharKt.equals(byteSuffix.charAt(i18), str.charAt(i17 + i18), ignoreCase$kotlin_stdlib)) {
                    y(str, i17, i11, byteSuffix, "byte suffix");
                }
            }
        }
        return bArr;
    }

    private static final byte[] n(String str, int i10, int i11, HexFormat.BytesHexFormat bytesHexFormat) {
        int length = bytesHexFormat.getByteSeparator().length();
        if (length > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 - i10;
        int i13 = 2;
        if (length == 0) {
            if ((i12 & 1) != 0) {
                return null;
            }
            int i14 = i12 >> 1;
            byte[] bArr = new byte[i14];
            int i15 = 0;
            for (int i16 = 0; i16 < i14; i16++) {
                bArr[i16] = s(str, i15);
                i15 += 2;
            }
            return bArr;
        }
        if (i12 % 3 != 2) {
            return null;
        }
        int i17 = (i12 / 3) + 1;
        byte[] bArr2 = new byte[i17];
        char cCharAt = bytesHexFormat.getByteSeparator().charAt(0);
        bArr2[0] = s(str, 0);
        for (int i18 = 1; i18 < i17; i18++) {
            if (str.charAt(i13) != cCharAt) {
                String byteSeparator = bytesHexFormat.getByteSeparator();
                boolean ignoreCase$kotlin_stdlib = bytesHexFormat.getIgnoreCase$kotlin_stdlib();
                if (byteSeparator.length() != 0) {
                    int length2 = byteSeparator.length();
                    for (int i19 = 0; i19 < length2; i19++) {
                        if (!CharsKt__CharKt.equals(byteSeparator.charAt(i19), str.charAt(i13 + i19), ignoreCase$kotlin_stdlib)) {
                            y(str, i13, i11, byteSeparator, "byte separator");
                        }
                    }
                    byteSeparator.length();
                }
            }
            bArr2[i18] = s(str, i13 + 1);
            i13 += 3;
        }
        return bArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final byte[] o(java.lang.String r18, int r19, int r20, kotlin.text.HexFormat.BytesHexFormat r21) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.HexExtensionsKt.o(java.lang.String, int, int, kotlin.text.HexFormat$BytesHexFormat):byte[]");
    }

    private static final int p(String str, int i10, int i11, HexFormat hexFormat, int i12) {
        kotlin.collections.d.Companion.checkBoundsIndexes$kotlin_stdlib(i10, i11, str.length());
        HexFormat.NumberHexFormat number = hexFormat.getNumber();
        if (number.isDigitsOnly$kotlin_stdlib()) {
            d(str, i10, i11, i12);
            return t(str, i10, i11);
        }
        String prefix = number.getPrefix();
        String suffix = number.getSuffix();
        e(str, i10, i11, prefix, suffix, number.getIgnoreCase$kotlin_stdlib(), i12);
        return t(str, i10 + prefix.length(), i11 - suffix.length());
    }

    public static final int parsedByteArrayMaxSize(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        long jA;
        int i17;
        int i18;
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j10 = ((long) i15) + 2 + ((long) i16);
        long jA2 = a(j10, i12, i14);
        if (i11 <= i12) {
            jA = a(j10, i11, i14);
        } else {
            jA = a(jA2, i11 / i12, i13);
            int i19 = i11 % i12;
            if (i19 != 0) {
                jA = jA + ((long) i13) + a(j10, i19, i14);
            }
        }
        long j11 = i10;
        long jF = F(j11, jA, 1);
        long j12 = j11 - ((jA + 1) * jF);
        long jF2 = F(j12, jA2, i13);
        long j13 = j12 - ((jA2 + ((long) i13)) * jF2);
        long jF3 = F(j13, j10, i14);
        if (j13 - ((j10 + ((long) i14)) * jF3) > 0) {
            i18 = i11;
            i17 = 1;
        } else {
            i17 = 0;
            i18 = i11;
        }
        return (int) ((jF * ((long) i18)) + (jF2 * ((long) i12)) + jF3 + ((long) i17));
    }

    private static final long q(String str, int i10, int i11, HexFormat hexFormat, int i12) {
        kotlin.collections.d.Companion.checkBoundsIndexes$kotlin_stdlib(i10, i11, str.length());
        HexFormat.NumberHexFormat number = hexFormat.getNumber();
        if (number.isDigitsOnly$kotlin_stdlib()) {
            d(str, i10, i11, i12);
            return u(str, i10, i11);
        }
        String prefix = number.getPrefix();
        String suffix = number.getSuffix();
        e(str, i10, i11, prefix, suffix, number.getIgnoreCase$kotlin_stdlib(), i12);
        return u(str, i10 + prefix.length(), i11 - suffix.length());
    }

    private static final short r(String str, int i10, int i11, HexFormat hexFormat) {
        return (short) p(str, i10, i11, hexFormat, 4);
    }

    private static final byte s(String str, int i10) {
        int[] iArr;
        int i11;
        int i12;
        char cCharAt = str.charAt(i10);
        if ((cCharAt >>> '\b') != 0 || (i11 = (iArr = f78208c)[cCharAt]) < 0) {
            v(str, i10);
            throw new KotlinNothingValueException();
        }
        int i13 = i10 + 1;
        char cCharAt2 = str.charAt(i13);
        if ((cCharAt2 >>> '\b') == 0 && (i12 = iArr[cCharAt2]) >= 0) {
            return (byte) ((i11 << 4) | i12);
        }
        v(str, i13);
        throw new KotlinNothingValueException();
    }

    private static final int t(String str, int i10, int i11) {
        int i12;
        int i13 = 0;
        while (i10 < i11) {
            int i14 = i13 << 4;
            char cCharAt = str.charAt(i10);
            if ((cCharAt >>> '\b') != 0 || (i12 = f78208c[cCharAt]) < 0) {
                v(str, i10);
                throw new KotlinNothingValueException();
            }
            i13 = i14 | i12;
            i10++;
        }
        return i13;
    }

    @NotNull
    public static final String toHexString(@NotNull byte[] bArr, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return toHexString(bArr, 0, bArr.length, format);
    }

    public static /* synthetic */ String toHexString$default(byte[] bArr, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return toHexString(bArr, hexFormat);
    }

    private static final long u(String str, int i10, int i11) {
        long j10 = 0;
        while (i10 < i11) {
            long j11 = j10 << 4;
            char cCharAt = str.charAt(i10);
            if ((cCharAt >>> '\b') == 0) {
                long j12 = f78209d[cCharAt];
                if (j12 >= 0) {
                    j10 = j11 | j12;
                    i10++;
                }
            }
            v(str, i10);
            throw new KotlinNothingValueException();
        }
        return j10;
    }

    private static final Void v(String str, int i10) {
        throw new NumberFormatException("Expected a hexadecimal digit at index " + i10 + ", but was " + str.charAt(i10));
    }

    private static final void w(String str, int i10, int i11, String str2, int i12) {
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str2 + ' ' + i12 + " hexadecimal digits at index " + i10 + ", but was \"" + strSubstring + "\" of length " + (i11 - i10));
    }

    private static final void x(String str, int i10, int i11, String str2, String str3) {
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected a hexadecimal number with prefix \"" + str2 + "\" and suffix \"" + str3 + "\", but was " + strSubstring);
    }

    private static final void y(String str, int i10, int i11, String str2, String str3) {
        int iCoerceAtMost = kotlin.ranges.m.coerceAtMost(str2.length() + i10, i11);
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i10, iCoerceAtMost);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str3 + " \"" + str2 + "\" at index " + i10 + ", but was " + strSubstring);
    }

    private static final int z(String str, char[] cArr, int i10) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                int length2 = str.length();
                Intrinsics.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
                str.getChars(0, length2, cArr, i10);
            } else {
                cArr[i10] = str.charAt(0);
            }
        }
        return i10 + str.length();
    }

    public static final int hexToInt(@NotNull String str, int i10, int i11, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return p(str, i10, i11, format, 8);
    }

    public static final long hexToLong(@NotNull String str, int i10, int i11, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return q(str, i10, i11, format, 16);
    }

    @NotNull
    public static final String toHexString(@NotNull byte[] bArr, int i10, int i11, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        kotlin.collections.d.Companion.checkBoundsIndexes$kotlin_stdlib(i10, i11, bArr.length);
        if (i10 == i11) {
            return "";
        }
        int[] iArr = format.getUpperCase() ? f78207b : f78206a;
        HexFormat.BytesHexFormat bytes = format.getBytes();
        return bytes.getNoLineAndGroupSeparator$kotlin_stdlib() ? B(bArr, i10, i11, bytes, iArr) : E(bArr, i10, i11, bytes, iArr);
    }

    public static /* synthetic */ int hexToInt$default(String str, int i10, int i11, HexFormat hexFormat, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return hexToInt(str, i10, i11, hexFormat);
    }

    public static /* synthetic */ long hexToLong$default(String str, int i10, int i11, HexFormat hexFormat, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return hexToLong(str, i10, i11, hexFormat);
    }

    public static /* synthetic */ String toHexString$default(byte[] bArr, int i10, int i11, HexFormat hexFormat, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        if ((i12 & 4) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return toHexString(bArr, i10, i11, hexFormat);
    }

    public static /* synthetic */ String toHexString$default(byte b10, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return toHexString(b10, hexFormat);
    }

    public static /* synthetic */ String toHexString$default(short s10, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return toHexString(s10, hexFormat);
    }

    @NotNull
    public static final String toHexString(byte b10, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        String str = format.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        HexFormat.NumberHexFormat number = format.getNumber();
        if (number.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] cArr = {str.charAt((b10 >> 4) & 15), str.charAt(b10 & 15)};
            if (number.getRemoveLeadingZeros()) {
                return StringsKt__StringsJVMKt.concatToString$default(cArr, kotlin.ranges.m.coerceAtMost((Integer.numberOfLeadingZeros(b10 & 255) - 24) >> 2, 1), 0, 2, null);
            }
            return j.concatToString(cArr);
        }
        return A(b10, number, str, 8);
    }

    public static /* synthetic */ String toHexString$default(int i10, HexFormat hexFormat, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return toHexString(i10, hexFormat);
    }

    public static /* synthetic */ String toHexString$default(long j10, HexFormat hexFormat, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hexFormat = HexFormat.f78210d.getDefault();
        }
        return toHexString(j10, hexFormat);
    }

    @NotNull
    public static final String toHexString(short s10, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        String str = format.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        HexFormat.NumberHexFormat number = format.getNumber();
        if (number.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] cArr = {str.charAt((s10 >> 12) & 15), str.charAt((s10 >> 8) & 15), str.charAt((s10 >> 4) & 15), str.charAt(s10 & 15)};
            if (number.getRemoveLeadingZeros()) {
                return StringsKt__StringsJVMKt.concatToString$default(cArr, kotlin.ranges.m.coerceAtMost((Integer.numberOfLeadingZeros(s10 & 65535) - 16) >> 2, 3), 0, 2, null);
            }
            return j.concatToString(cArr);
        }
        return A(s10, number, str, 16);
    }

    @NotNull
    public static final String toHexString(int i10, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        String str = format.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        HexFormat.NumberHexFormat number = format.getNumber();
        if (number.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] cArr = {str.charAt((i10 >> 28) & 15), str.charAt((i10 >> 24) & 15), str.charAt((i10 >> 20) & 15), str.charAt((i10 >> 16) & 15), str.charAt((i10 >> 12) & 15), str.charAt((i10 >> 8) & 15), str.charAt((i10 >> 4) & 15), str.charAt(i10 & 15)};
            if (number.getRemoveLeadingZeros()) {
                return StringsKt__StringsJVMKt.concatToString$default(cArr, kotlin.ranges.m.coerceAtMost(Integer.numberOfLeadingZeros(i10) >> 2, 7), 0, 2, null);
            }
            return j.concatToString(cArr);
        }
        return A(i10, number, str, 32);
    }

    @NotNull
    public static final String toHexString(long j10, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        String str = format.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        HexFormat.NumberHexFormat number = format.getNumber();
        if (number.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] cArr = {str.charAt((int) ((j10 >> 60) & 15)), str.charAt((int) ((j10 >> 56) & 15)), str.charAt((int) ((j10 >> 52) & 15)), str.charAt((int) ((j10 >> 48) & 15)), str.charAt((int) ((j10 >> 44) & 15)), str.charAt((int) ((j10 >> 40) & 15)), str.charAt((int) ((j10 >> 36) & 15)), str.charAt((int) ((j10 >> 32) & 15)), str.charAt((int) ((j10 >> 28) & 15)), str.charAt((int) ((j10 >> 24) & 15)), str.charAt((int) ((j10 >> 20) & 15)), str.charAt((int) ((j10 >> 16) & 15)), str.charAt((int) ((j10 >> 12) & 15)), str.charAt((int) ((j10 >> 8) & 15)), str.charAt((int) ((j10 >> 4) & 15)), str.charAt((int) (15 & j10))};
            if (number.getRemoveLeadingZeros()) {
                return StringsKt__StringsJVMKt.concatToString$default(cArr, kotlin.ranges.m.coerceAtMost(Long.numberOfLeadingZeros(j10) >> 2, 15), 0, 2, null);
            }
            return j.concatToString(cArr);
        }
        return A(j10, number, str, 64);
    }
}
