package e7;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes9.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f54502a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f54503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        byte[] f54504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f54505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f54506d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f54507e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f54508f;

        private b() {
        }
    }

    private int a(int i10, int i11) {
        int i12 = i10 - Integer.MIN_VALUE;
        int i13 = i11 - Integer.MIN_VALUE;
        if (i12 < i13) {
            return -1;
        }
        return i12 == i13 ? 0 : 1;
    }

    private int b(b bVar) {
        if (bVar.f54504b != null) {
            return bVar.f54505c - bVar.f54506d;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    private void c(byte[] bArr, int i10, int i11, b bVar) {
        byte b10;
        if (bVar.f54507e) {
            return;
        }
        ?? r32 = 1;
        if (i11 < 0) {
            bVar.f54507e = true;
        }
        int i12 = 0;
        int i13 = i10;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            int i14 = i13 + 1;
            byte b11 = bArr[i13];
            if (b11 == 61) {
                bVar.f54507e = r32;
                break;
            }
            byte[] bArrE = e(7, bVar);
            if (b11 >= 0) {
                byte[] bArr2 = f54502a;
                if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                    int i15 = (bVar.f54508f + r32) % 8;
                    bVar.f54508f = i15;
                    bVar.f54503a = (bVar.f54503a << 5) + ((long) b10);
                    if (i15 == 0) {
                        int i16 = bVar.f54505c;
                        int i17 = i16 + 1;
                        bVar.f54505c = i17;
                        bArrE[i16] = (byte) ((r12 >> 32) & 255);
                        int i18 = i16 + 2;
                        bVar.f54505c = i18;
                        bArrE[i17] = (byte) ((r12 >> 24) & 255);
                        int i19 = i16 + 3;
                        bVar.f54505c = i19;
                        bArrE[i18] = (byte) ((r12 >> 16) & 255);
                        int i20 = i16 + 4;
                        bVar.f54505c = i20;
                        bArrE[i19] = (byte) ((r12 >> 8) & 255);
                        bVar.f54505c = i16 + 5;
                        bArrE[i20] = (byte) (r12 & 255);
                    }
                }
            }
            i12++;
            i13 = i14;
            r32 = 1;
        }
        if (!bVar.f54507e || bVar.f54508f <= 0) {
            return;
        }
        byte[] bArrE2 = e(7, bVar);
        switch (bVar.f54508f) {
            case 1:
            case 2:
                int i21 = bVar.f54505c;
                bVar.f54505c = i21 + 1;
                bArrE2[i21] = (byte) ((bVar.f54503a >> 2) & 255);
                return;
            case 3:
                int i22 = bVar.f54505c;
                bVar.f54505c = i22 + 1;
                bArrE2[i22] = (byte) ((bVar.f54503a >> 7) & 255);
                return;
            case 4:
                bVar.f54503a = bVar.f54503a >> 4;
                int i23 = bVar.f54505c;
                int i24 = i23 + 1;
                bVar.f54505c = i24;
                bArrE2[i23] = (byte) ((r5 >> 12) & 255);
                bVar.f54505c = i23 + 2;
                bArrE2[i24] = (byte) (r3 & 255);
                return;
            case 5:
                bVar.f54503a = bVar.f54503a >> 1;
                int i25 = bVar.f54505c;
                int i26 = i25 + 1;
                bVar.f54505c = i26;
                bArrE2[i25] = (byte) ((r3 >> 17) & 255);
                int i27 = i25 + 2;
                bVar.f54505c = i27;
                bArrE2[i26] = (byte) ((r3 >> 9) & 255);
                bVar.f54505c = i25 + 3;
                bArrE2[i27] = (byte) (r9 & 255);
                return;
            case 6:
                bVar.f54503a = bVar.f54503a >> 6;
                int i28 = bVar.f54505c;
                int i29 = i28 + 1;
                bVar.f54505c = i29;
                bArrE2[i28] = (byte) ((r3 >> 22) & 255);
                int i30 = i28 + 2;
                bVar.f54505c = i30;
                bArrE2[i29] = (byte) ((r3 >> 14) & 255);
                bVar.f54505c = i28 + 3;
                bArrE2[i30] = (byte) (r9 & 255);
                return;
            case 7:
                bVar.f54503a = bVar.f54503a >> 3;
                int i31 = bVar.f54505c;
                int i32 = i31 + 1;
                bVar.f54505c = i32;
                bArrE2[i31] = (byte) ((r9 >> 27) & 255);
                int i33 = i31 + 2;
                bVar.f54505c = i33;
                bArrE2[i32] = (byte) ((r9 >> 19) & 255);
                int i34 = i31 + 3;
                bVar.f54505c = i34;
                bArrE2[i33] = (byte) ((r9 >> 11) & 255);
                bVar.f54505c = i31 + 4;
                bArrE2[i34] = (byte) (r5 & 255);
                return;
            default:
                throw new IllegalStateException("Impossible modulus " + bVar.f54508f);
        }
    }

    private void d(byte[] bArr, int i10, b bVar) {
        if (bVar.f54504b != null) {
            int iMin = Math.min(b(bVar), i10);
            System.arraycopy(bVar.f54504b, bVar.f54506d, bArr, 0, iMin);
            int i11 = bVar.f54506d + iMin;
            bVar.f54506d = i11;
            if (i11 >= bVar.f54505c) {
                bVar.f54504b = null;
            }
        }
    }

    private byte[] e(int i10, b bVar) {
        byte[] bArr = bVar.f54504b;
        if (bArr == null) {
            bVar.f54504b = new byte[Math.max(i10, 8192)];
            bVar.f54505c = 0;
            bVar.f54506d = 0;
        } else {
            int i11 = bVar.f54505c + i10;
            if (i11 - bArr.length > 0) {
                return f(bVar, i11);
            }
        }
        return bVar.f54504b;
    }

    private byte[] f(b bVar, int i10) {
        int length = bVar.f54504b.length * 2;
        if (a(length, i10) < 0) {
            length = i10;
        }
        if (a(length, 2147483639) > 0) {
            length = Math.max(i10, 2147483639);
        }
        byte[] bArr = new byte[length];
        byte[] bArr2 = bVar.f54504b;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        bVar.f54504b = bArr;
        return bArr;
    }

    @NonNull
    public String decode(@NonNull String str) {
        return decode(str.getBytes(Charset.forName("UTF-8")));
    }

    @NonNull
    public String decode(@Nullable byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new String(bArr);
        }
        b bVar = new b();
        c(bArr, 0, bArr.length, bVar);
        c(bArr, 0, -1, bVar);
        int i10 = bVar.f54505c;
        byte[] bArr2 = new byte[i10];
        d(bArr2, i10, bVar);
        return new String(bArr2);
    }
}
