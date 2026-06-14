package kotlin.io.encoding;

import kotlin.collections.n;

/* JADX INFO: loaded from: classes10.dex */
public final class Base64Kt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f77810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f77811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f77812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f77813d;

    static {
        byte[] bArr = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        f77810a = bArr;
        int[] iArr = new int[256];
        int i10 = 0;
        n.fill$default(iArr, -1, 0, 0, 6, (Object) null);
        iArr[61] = -2;
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            iArr[bArr[i11]] = i12;
            i11++;
            i12++;
        }
        f77811b = iArr;
        byte[] bArr2 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        f77812c = bArr2;
        int[] iArr2 = new int[256];
        n.fill$default(iArr2, -1, 0, 0, 6, (Object) null);
        iArr2[61] = -2;
        int length2 = bArr2.length;
        int i13 = 0;
        while (i10 < length2) {
            iArr2[bArr2[i10]] = i13;
            i10++;
            i13++;
        }
        f77813d = iArr2;
    }

    public static final boolean isInMimeAlphabet(int i10) {
        if (i10 >= 0) {
            int[] iArr = f77811b;
            if (i10 < iArr.length && iArr[i10] != -1) {
                return true;
            }
        }
        return false;
    }
}
