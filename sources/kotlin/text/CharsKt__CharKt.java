package kotlin.text;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public class CharsKt__CharKt extends CharsKt__CharJVMKt {
    public static final char digitToChar(int i10) {
        if (i10 >= 0 && i10 < 10) {
            return (char) (i10 + 48);
        }
        throw new IllegalArgumentException("Int " + i10 + " is not a decimal digit");
    }

    public static int digitToInt(char c10) {
        int iDigitOf = CharsKt__CharJVMKt.digitOf(c10, 10);
        if (iDigitOf >= 0) {
            return iDigitOf;
        }
        throw new IllegalArgumentException("Char " + c10 + " is not a decimal digit");
    }

    @Nullable
    public static final Integer digitToIntOrNull(char c10) {
        Integer numValueOf = Integer.valueOf(CharsKt__CharJVMKt.digitOf(c10, 10));
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    public static final boolean equals(char c10, char c11, boolean z10) {
        if (c10 == c11) {
            return true;
        }
        if (!z10) {
            return false;
        }
        char upperCase = Character.toUpperCase(c10);
        char upperCase2 = Character.toUpperCase(c11);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static /* synthetic */ boolean equals$default(char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return equals(c10, c11, z10);
    }

    public static boolean isSurrogate(char c10) {
        return 55296 <= c10 && c10 < 57344;
    }

    @NotNull
    public static String titlecase(char c10) {
        return _OneToManyTitlecaseMappingsKt.titlecaseImpl(c10);
    }

    public static final char digitToChar(int i10, int i11) {
        if (2 > i11 || i11 >= 37) {
            throw new IllegalArgumentException("Invalid radix: " + i11 + ". Valid radix values are in range 2..36");
        }
        if (i10 >= 0 && i10 < i11) {
            return (char) (i10 < 10 ? i10 + 48 : ((char) (i10 + 65)) - '\n');
        }
        throw new IllegalArgumentException("Digit " + i10 + " does not represent a valid digit in radix " + i11);
    }

    @Nullable
    public static final Integer digitToIntOrNull(char c10, int i10) {
        b.checkRadix(i10);
        Integer numValueOf = Integer.valueOf(CharsKt__CharJVMKt.digitOf(c10, i10));
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    public static final int digitToInt(char c10, int i10) {
        Integer numDigitToIntOrNull = digitToIntOrNull(c10, i10);
        if (numDigitToIntOrNull != null) {
            return numDigitToIntOrNull.intValue();
        }
        throw new IllegalArgumentException("Char " + c10 + " is not a digit in the given radix=" + i10);
    }
}
