package kotlinx.io.bytestring;

import java.util.Arrays;
import kotlin.UByteArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.m;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteStringKt {
    @NotNull
    public static final ByteString ByteString(@NotNull byte... bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return bytes.length == 0 ? ByteString.f79194c.getEMPTY$kotlinx_io_bytestring() : ByteString.f79194c.wrap$kotlinx_io_bytestring(bytes);
    }

    @NotNull
    /* JADX INFO: renamed from: ByteString-GBYM_sE, reason: not valid java name */
    public static final ByteString m8885ByteStringGBYM_sE(@NotNull byte... bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return UByteArray.m8257isEmptyimpl(bytes) ? ByteString.f79194c.getEMPTY$kotlinx_io_bytestring() : ByteString.f79194c.wrap$kotlinx_io_bytestring(bytes);
    }

    private static final boolean a(ByteString byteString, int i10, ByteString byteString2, int i11, int i12) {
        byte[] backingArrayReference = byteString.getBackingArrayReference();
        byte[] backingArrayReference2 = byteString2.getBackingArrayReference();
        for (int i13 = 0; i13 < i12; i13++) {
            if (backingArrayReference[i10 + i13] != backingArrayReference2[i11 + i13]) {
                return false;
            }
        }
        return true;
    }

    private static final boolean b(ByteString byteString, int i10, byte[] bArr, int i11, int i12) {
        byte[] backingArrayReference = byteString.getBackingArrayReference();
        for (int i13 = 0; i13 < i12; i13++) {
            if (backingArrayReference[i10 + i13] != bArr[i11 + i13]) {
                return false;
            }
        }
        return true;
    }

    static /* synthetic */ boolean c(ByteString byteString, int i10, ByteString byteString2, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = byteString2.getSize() - i11;
        }
        return a(byteString, i10, byteString2, i11, i12);
    }

    public static final boolean contentEquals(@NotNull ByteString byteString, @NotNull byte[] array) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(array, "array");
        return Arrays.equals(byteString.getBackingArrayReference(), array);
    }

    static /* synthetic */ boolean d(ByteString byteString, int i10, byte[] bArr, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = bArr.length - i11;
        }
        return b(byteString, i10, bArr, i11, i12);
    }

    @NotNull
    public static final String decodeToString(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        return j.decodeToString(byteString.getBackingArrayReference());
    }

    @NotNull
    public static final ByteString encodeToByteString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return ByteString.f79194c.wrap$kotlinx_io_bytestring(j.encodeToByteArray(str));
    }

    public static final boolean endsWith(@NotNull ByteString byteString, @NotNull byte[] byteArray) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        if (byteArray.length > byteString.getSize()) {
            return false;
        }
        return d(byteString, byteString.getSize() - byteArray.length, byteArray, 0, 0, 12, null);
    }

    @NotNull
    public static final IntRange getIndices(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        return m.until(0, byteString.getSize());
    }

    public static final int indexOf(@NotNull ByteString byteString, byte b10, int i10) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        byte[] backingArrayReference = byteString.getBackingArrayReference();
        int size = byteString.getSize();
        for (int iMax = Math.max(i10, 0); iMax < size; iMax++) {
            if (backingArrayReference[iMax] == b10) {
                return iMax;
            }
        }
        return -1;
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, byte b10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return indexOf(byteString, b10, i10);
    }

    public static final boolean isEmpty(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        return byteString.getSize() == 0;
    }

    public static final boolean isNotEmpty(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        return !isEmpty(byteString);
    }

    public static final int lastIndexOf(@NotNull ByteString byteString, byte b10, int i10) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        byte[] backingArrayReference = byteString.getBackingArrayReference();
        int size = byteString.getSize() - 1;
        int iMax = Math.max(0, i10);
        if (iMax > size) {
            return -1;
        }
        while (backingArrayReference[size] != b10) {
            if (size == iMax) {
                return -1;
            }
            size--;
        }
        return size;
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, byte b10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return lastIndexOf(byteString, b10, i10);
    }

    public static final boolean startsWith(@NotNull ByteString byteString, @NotNull byte[] byteArray) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        if (byteArray.length > byteString.getSize()) {
            return false;
        }
        return d(byteString, 0, byteArray, 0, 0, 12, null);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, ByteString byteString2, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return indexOf(byteString, byteString2, i10);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, ByteString byteString2, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return lastIndexOf(byteString, byteString2, i10);
    }

    public static final boolean endsWith(@NotNull ByteString byteString, @NotNull ByteString byteString2) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(byteString2, "byteString");
        if (byteString2.getSize() > byteString.getSize()) {
            return false;
        }
        return byteString2.getSize() == byteString.getSize() ? byteString.equals(byteString2) : c(byteString, byteString.getSize() - byteString2.getSize(), byteString2, 0, 0, 12, null);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, byte[] bArr, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return indexOf(byteString, bArr, i10);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, byte[] bArr, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return lastIndexOf(byteString, bArr, i10);
    }

    public static final boolean startsWith(@NotNull ByteString byteString, @NotNull ByteString byteString2) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(byteString2, "byteString");
        if (byteString2.getSize() > byteString.getSize()) {
            return false;
        }
        return byteString2.getSize() == byteString.getSize() ? byteString.equals(byteString2) : c(byteString, 0, byteString2, 0, 0, 12, null);
    }

    @NotNull
    public static final ByteString ByteString() {
        return ByteString.f79194c.getEMPTY$kotlinx_io_bytestring();
    }

    public static final int indexOf(@NotNull ByteString byteString, @NotNull ByteString byteString2, int i10) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(byteString2, "byteString");
        if (isEmpty(byteString2)) {
            return Math.max(Math.min(i10, byteString.getSize()), 0);
        }
        byte[] backingArrayReference = byteString.getBackingArrayReference();
        byte b10 = byteString2.get(0);
        int iMax = Math.max(i10, 0);
        int size = byteString.getSize() - byteString2.getSize();
        if (iMax > size) {
            return -1;
        }
        while (true) {
            if (backingArrayReference[iMax] == b10 && c(byteString, iMax, byteString2, 0, 0, 12, null)) {
                return iMax;
            }
            if (iMax == size) {
                return -1;
            }
            iMax++;
        }
    }

    public static final int lastIndexOf(@NotNull ByteString byteString, @NotNull ByteString byteString2, int i10) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(byteString2, "byteString");
        if (isEmpty(byteString2)) {
            return byteString.getSize();
        }
        int size = byteString.getSize() - byteString2.getSize();
        int iMax = Math.max(0, i10);
        if (iMax > size) {
            return -1;
        }
        while (!c(byteString, size, byteString2, 0, 0, 8, null)) {
            if (size == iMax) {
                return -1;
            }
            size--;
        }
        return size;
    }

    public static final int lastIndexOf(@NotNull ByteString byteString, @NotNull byte[] byteArray, int i10) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        if (byteArray.length == 0) {
            return byteString.getSize();
        }
        int size = byteString.getSize() - byteArray.length;
        int iMax = Math.max(0, i10);
        if (iMax > size) {
            return -1;
        }
        while (!d(byteString, size, byteArray, 0, 0, 8, null)) {
            if (size == iMax) {
                return -1;
            }
            size--;
        }
        return size;
    }

    public static final int indexOf(@NotNull ByteString byteString, @NotNull byte[] byteArray, int i10) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        if (byteArray.length == 0) {
            return Math.max(Math.min(i10, byteString.getSize()), 0);
        }
        byte[] backingArrayReference = byteString.getBackingArrayReference();
        byte b10 = byteArray[0];
        int iMax = Math.max(0, i10);
        int size = byteString.getSize() - byteArray.length;
        if (iMax > size) {
            return -1;
        }
        while (true) {
            if (backingArrayReference[iMax] == b10 && d(byteString, iMax, byteArray, 0, 0, 12, null)) {
                return iMax;
            }
            if (iMax == size) {
                return -1;
            }
            iMax++;
        }
    }
}
