package kotlin.collections;

import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UArraySortingKt {
    private static final int a(long[] jArr, int i10, int i11) {
        long jM8304getsVKNKU = ULongArray.m8304getsVKNKU(jArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (Long.compare(ULongArray.m8304getsVKNKU(jArr, i10) ^ Long.MIN_VALUE, jM8304getsVKNKU ^ Long.MIN_VALUE) < 0) {
                i10++;
            }
            while (Long.compare(ULongArray.m8304getsVKNKU(jArr, i11) ^ Long.MIN_VALUE, jM8304getsVKNKU ^ Long.MIN_VALUE) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                long jM8304getsVKNKU2 = ULongArray.m8304getsVKNKU(jArr, i10);
                ULongArray.m8309setk8EXiF4(jArr, i10, ULongArray.m8304getsVKNKU(jArr, i11));
                ULongArray.m8309setk8EXiF4(jArr, i11, jM8304getsVKNKU2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    private static final int b(byte[] bArr, int i10, int i11) {
        int i12;
        byte bM8254getw2LRezQ = UByteArray.m8254getw2LRezQ(bArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (true) {
                i12 = bM8254getw2LRezQ & 255;
                if (Intrinsics.compare(UByteArray.m8254getw2LRezQ(bArr, i10) & 255, i12) >= 0) {
                    break;
                }
                i10++;
            }
            while (Intrinsics.compare(UByteArray.m8254getw2LRezQ(bArr, i11) & 255, i12) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                byte bM8254getw2LRezQ2 = UByteArray.m8254getw2LRezQ(bArr, i10);
                UByteArray.m8259setVurrAj0(bArr, i10, UByteArray.m8254getw2LRezQ(bArr, i11));
                UByteArray.m8259setVurrAj0(bArr, i11, bM8254getw2LRezQ2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    private static final int c(short[] sArr, int i10, int i11) {
        int i12;
        short sM8329getMh2AYeg = UShortArray.m8329getMh2AYeg(sArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (true) {
                i12 = sM8329getMh2AYeg & 65535;
                if (Intrinsics.compare(UShortArray.m8329getMh2AYeg(sArr, i10) & 65535, i12) >= 0) {
                    break;
                }
                i10++;
            }
            while (Intrinsics.compare(UShortArray.m8329getMh2AYeg(sArr, i11) & 65535, i12) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                short sM8329getMh2AYeg2 = UShortArray.m8329getMh2AYeg(sArr, i10);
                UShortArray.m8334set01HTLdE(sArr, i10, UShortArray.m8329getMh2AYeg(sArr, i11));
                UShortArray.m8334set01HTLdE(sArr, i11, sM8329getMh2AYeg2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    private static final int d(int[] iArr, int i10, int i11) {
        int iM8279getpVg5ArA = UIntArray.m8279getpVg5ArA(iArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (Integer.compare(UIntArray.m8279getpVg5ArA(iArr, i10) ^ Integer.MIN_VALUE, iM8279getpVg5ArA ^ Integer.MIN_VALUE) < 0) {
                i10++;
            }
            while (Integer.compare(UIntArray.m8279getpVg5ArA(iArr, i11) ^ Integer.MIN_VALUE, iM8279getpVg5ArA ^ Integer.MIN_VALUE) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                int iM8279getpVg5ArA2 = UIntArray.m8279getpVg5ArA(iArr, i10);
                UIntArray.m8284setVXSXFK8(iArr, i10, UIntArray.m8279getpVg5ArA(iArr, i11));
                UIntArray.m8284setVXSXFK8(iArr, i11, iM8279getpVg5ArA2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    private static final void e(long[] jArr, int i10, int i11) {
        int iA = a(jArr, i10, i11);
        int i12 = iA - 1;
        if (i10 < i12) {
            e(jArr, i10, i12);
        }
        if (iA < i11) {
            e(jArr, iA, i11);
        }
    }

    private static final void f(byte[] bArr, int i10, int i11) {
        int iB = b(bArr, i10, i11);
        int i12 = iB - 1;
        if (i10 < i12) {
            f(bArr, i10, i12);
        }
        if (iB < i11) {
            f(bArr, iB, i11);
        }
    }

    private static final void g(short[] sArr, int i10, int i11) {
        int iC = c(sArr, i10, i11);
        int i12 = iC - 1;
        if (i10 < i12) {
            g(sArr, i10, i12);
        }
        if (iC < i11) {
            g(sArr, iC, i11);
        }
    }

    private static final void h(int[] iArr, int i10, int i11) {
        int iD = d(iArr, i10, i11);
        int i12 = iD - 1;
        if (i10 < i12) {
            h(iArr, i10, i12);
        }
        if (iD < i11) {
            h(iArr, iD, i11);
        }
    }

    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m8356sortArraynroSd4(@NotNull long[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        e(array, i10, i11 - 1);
    }

    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m8357sortArray4UcCI2c(@NotNull byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        f(array, i10, i11 - 1);
    }

    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m8358sortArrayAa5vz7o(@NotNull short[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        g(array, i10, i11 - 1);
    }

    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m8359sortArrayoBK06Vg(@NotNull int[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        h(array, i10, i11 - 1);
    }
}
