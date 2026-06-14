package kotlin.text;

import kotlin.KotlinNothingValueException;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UStringsKt {
    @NotNull
    /* JADX INFO: renamed from: toString-JSWoG40, reason: not valid java name */
    public static final String m8687toStringJSWoG40(long j10, int i10) {
        return UnsignedKt.ulongToString(j10, b.checkRadix(i10));
    }

    @NotNull
    /* JADX INFO: renamed from: toString-LxnNnR4, reason: not valid java name */
    public static final String m8688toStringLxnNnR4(byte b10, int i10) {
        String string = Integer.toString(b10 & 255, b.checkRadix(i10));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-V7xB4Y4, reason: not valid java name */
    public static final String m8689toStringV7xB4Y4(int i10, int i11) {
        return UnsignedKt.ulongToString(((long) i10) & 4294967295L, b.checkRadix(i11));
    }

    @NotNull
    /* JADX INFO: renamed from: toString-olVBNx4, reason: not valid java name */
    public static final String m8690toStringolVBNx4(short s10, int i10) {
        String string = Integer.toString(s10 & 65535, b.checkRadix(i10));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final byte toUByte(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UByte uByteOrNull = toUByteOrNull(str);
        if (uByteOrNull != null) {
            return uByteOrNull.m8246unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    @Nullable
    public static final UByte toUByteOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toUByteOrNull(str, 10);
    }

    public static final int toUInt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntOrNull = toUIntOrNull(str);
        if (uIntOrNull != null) {
            return uIntOrNull.m8271unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    @Nullable
    public static final UInt toUIntOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toUIntOrNull(str, 10);
    }

    public static final long toULong(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ULong uLongOrNull = toULongOrNull(str);
        if (uLongOrNull != null) {
            return uLongOrNull.m8296unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    @Nullable
    public static final ULong toULongOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toULongOrNull(str, 10);
    }

    public static final short toUShort(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UShort uShortOrNull = toUShortOrNull(str);
        if (uShortOrNull != null) {
            return uShortOrNull.m8321unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    @Nullable
    public static final UShort toUShortOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toUShortOrNull(str, 10);
    }

    public static final byte toUByte(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UByte uByteOrNull = toUByteOrNull(str, i10);
        if (uByteOrNull != null) {
            return uByteOrNull.m8246unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    @Nullable
    public static final UByte toUByteOrNull(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntOrNull = toUIntOrNull(str, i10);
        if (uIntOrNull == null) {
            return null;
        }
        int iM8271unboximpl = uIntOrNull.m8271unboximpl();
        if (Integer.compare(iM8271unboximpl ^ Integer.MIN_VALUE, UInt.m8266constructorimpl(255) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return UByte.m8240boximpl(UByte.m8241constructorimpl((byte) iM8271unboximpl));
    }

    public static final int toUInt(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntOrNull = toUIntOrNull(str, i10);
        if (uIntOrNull != null) {
            return uIntOrNull.m8271unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    @Nullable
    public static final UInt toUIntOrNull(@NotNull String str, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(str, "<this>");
        b.checkRadix(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        int iM8266constructorimpl = UInt.m8266constructorimpl(i10);
        int iA = 119304647;
        while (i11 < length) {
            int iDigitOf = CharsKt__CharJVMKt.digitOf(str.charAt(i11), i10);
            if (iDigitOf < 0) {
                return null;
            }
            if (Integer.compare(i12 ^ Integer.MIN_VALUE, iA ^ Integer.MIN_VALUE) > 0) {
                if (iA == 119304647) {
                    iA = a0.a(-1, iM8266constructorimpl);
                    if (Integer.compare(i12 ^ Integer.MIN_VALUE, iA ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            int iM8266constructorimpl2 = UInt.m8266constructorimpl(i12 * iM8266constructorimpl);
            int iM8266constructorimpl3 = UInt.m8266constructorimpl(UInt.m8266constructorimpl(iDigitOf) + iM8266constructorimpl2);
            if (Integer.compare(iM8266constructorimpl3 ^ Integer.MIN_VALUE, iM8266constructorimpl2 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i11++;
            i12 = iM8266constructorimpl3;
        }
        return UInt.m8265boximpl(i12);
    }

    public static final long toULong(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ULong uLongOrNull = toULongOrNull(str, i10);
        if (uLongOrNull != null) {
            return uLongOrNull.m8296unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    @Nullable
    public static final ULong toULongOrNull(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        b.checkRadix(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jM8291constructorimpl = ULong.m8291constructorimpl(i10);
        long j10 = 0;
        long jA = 512409557603043100L;
        while (i11 < length) {
            int iDigitOf = CharsKt__CharJVMKt.digitOf(str.charAt(i11), i10);
            if (iDigitOf < 0) {
                return null;
            }
            if (Long.compare(j10 ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                if (jA == 512409557603043100L) {
                    jA = z.a(-1L, jM8291constructorimpl);
                    if (Long.compare(j10 ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long jM8291constructorimpl2 = ULong.m8291constructorimpl(j10 * jM8291constructorimpl);
            long jM8291constructorimpl3 = ULong.m8291constructorimpl(ULong.m8291constructorimpl(((long) UInt.m8266constructorimpl(iDigitOf)) & 4294967295L) + jM8291constructorimpl2);
            if (Long.compare(jM8291constructorimpl3 ^ Long.MIN_VALUE, jM8291constructorimpl2 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i11++;
            j10 = jM8291constructorimpl3;
        }
        return ULong.m8290boximpl(j10);
    }

    public static final short toUShort(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UShort uShortOrNull = toUShortOrNull(str, i10);
        if (uShortOrNull != null) {
            return uShortOrNull.m8321unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    @Nullable
    public static final UShort toUShortOrNull(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntOrNull = toUIntOrNull(str, i10);
        if (uIntOrNull == null) {
            return null;
        }
        int iM8271unboximpl = uIntOrNull.m8271unboximpl();
        if (Integer.compare(iM8271unboximpl ^ Integer.MIN_VALUE, UInt.m8266constructorimpl(65535) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return UShort.m8315boximpl(UShort.m8316constructorimpl((short) iM8271unboximpl));
    }
}
