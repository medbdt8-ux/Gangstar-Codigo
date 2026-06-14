package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;

/* JADX INFO: loaded from: classes7.dex */
public final class dz {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1888 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f1889 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f1890 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f1891 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1892 = -2095152159;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private d f1893;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f1894;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private int f1895;

    public enum d {
        f1908,
        f1911,
        f1909,
        f1910,
        f1907,
        f1903,
        f1905,
        f1906;


        /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
        private static int f1896 = 1;

        /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
        private static int f1897;

        /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
        private static int f1898;

        /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
        private static short[] f1899;

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private static byte[] f1900;

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private static int f1901;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f1904;

        static {
            m6720();
            int i10 = f1901 + 49;
            f1896 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }

        public static d valueOf(String str) {
            f1896 = (f1901 + 85) % 128;
            d dVar = (d) Enum.valueOf(d.class, str);
            f1901 = (f1896 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
            return dVar;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static d[] valuesCustom() {
            f1901 = (f1896 + 111) % 128;
            d[] dVarArr = (d[]) values().clone();
            int i10 = f1896 + 53;
            f1901 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 23 / 0;
            }
            return dVarArr;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        static void m6720() {
            f1904 = -9612851;
            f1898 = 4;
            f1897 = -1791310593;
            f1900 = new byte[]{3, 107, 124, 113, 119, -115, 115, 6, -88, -105, -98, -104, -112, -95, -92, -100, -106, 4, 119, 111, -121, 99, -127, 105, 117, 2, 54, 66, 52, 59, 62, 3, 66, 51, 55, 38, 59, 58, 2, Utf8.REPLACEMENT_BYTE, 80, 51, 76, 81, 3, 116, 99, 96, 100, 103, 116, 1, -116, -98, -127, -107};
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m6721(int i10, short s10, int i11, byte b10, int i12) {
            String string;
            synchronized (o.f2973) {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    int i13 = f1898;
                    int i14 = i12 + i13;
                    int i15 = i14 == -1 ? 1 : 0;
                    if (i15 != 0) {
                        byte[] bArr = f1900;
                        i14 = bArr != null ? (byte) (bArr[f1904 + i10] + i13) : (short) (f1899[f1904 + i10] + i13);
                    }
                    if (i14 > 0) {
                        o.f2975 = ((i10 + i14) - 2) + f1904 + i15;
                        o.f2977 = b10;
                        char c10 = (char) (i11 + f1897);
                        o.f2976 = c10;
                        sb2.append(c10);
                        o.f2978 = o.f2976;
                        o.f2974 = 1;
                        while (o.f2974 < i14) {
                            byte[] bArr2 = f1900;
                            if (bArr2 != null) {
                                int i16 = o.f2975;
                                o.f2975 = i16 - 1;
                                o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                            } else {
                                short[] sArr = f1899;
                                int i17 = o.f2975;
                                o.f2975 = i17 - 1;
                                o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                            }
                            sb2.append(o.f2976);
                            o.f2978 = o.f2976;
                            o.f2974++;
                        }
                    }
                    string = sb2.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return string;
        }
    }

    public dz(d dVar, String str, int i10) {
        this.f1893 = dVar;
        this.f1894 = str;
        this.f1895 = i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1893);
        sb2.append(m6706("ã", (char) (TextUtils.lastIndexOf("", '0') + 40855), "\u0000\u0000\u0000\u0000", (-1245170747) - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "쓪젳隵䆟").intern());
        sb2.append(this.f1894);
        String string = sb2.toString();
        f1889 = (f1888 + 95) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public final boolean m6707() {
        if (m6715() == d.f1908) {
            f1889 = (f1888 + 45) % 128;
            return true;
        }
        int i10 = f1889 + 51;
        f1888 = i10 % 128;
        if (i10 % 2 != 0) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public final boolean m6708() {
        if (m6715() != d.f1911) {
            f1888 = (f1889 + 93) % 128;
            return false;
        }
        int i10 = f1888 + 21;
        int i11 = i10 % 128;
        f1889 = i11;
        boolean z10 = i10 % 2 == 0;
        f1888 = (i11 + 97) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final boolean m6709() {
        int i10 = f1889 + 29;
        f1888 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 10 / 0;
            if (m6715() == d.f1909) {
                return true;
            }
        } else if (m6715() == d.f1909) {
            return true;
        }
        int i12 = f1889 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1888 = i12 % 128;
        if (i12 % 2 != 0) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean m6710() {
        int i10 = f1889 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f1888 = i10 % 128;
        if (i10 % 2 == 0) {
            m6715();
            d dVar = d.f1908;
            throw null;
        }
        if (m6715() == d.f1905) {
            return true;
        }
        f1888 = (f1889 + 85) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final boolean m6711() {
        int i10 = f1888 + 109;
        f1889 = i10 % 128;
        if (i10 % 2 != 0) {
            m6715();
            d dVar = d.f1908;
            throw null;
        }
        if (m6715() == d.f1906) {
            return true;
        }
        f1889 = (f1888 + 13) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final boolean m6712() {
        int i10 = f1889 + 39;
        f1888 = i10 % 128;
        if (i10 % 2 == 0) {
            m6715();
            d dVar = d.f1908;
            throw null;
        }
        if (m6715() == d.f1903) {
            f1889 = (f1888 + 13) % 128;
            return true;
        }
        f1889 = (f1888 + 101) % 128;
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (m6715() == com.ironsource.adqualitysdk.sdk.i.dz.d.f1907) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (m6715() == com.ironsource.adqualitysdk.sdk.i.dz.d.f1907) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.dz.f1888 = (com.ironsource.adqualitysdk.sdk.i.dz.f1889 + com.vungle.ads.internal.protos.Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
     */
    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m6713() {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.dz.f1888
            int r0 = r0 + 61
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dz.f1889 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L19
            com.ironsource.adqualitysdk.sdk.i.dz$d r0 = r4.m6715()
            com.ironsource.adqualitysdk.sdk.i.dz$d r2 = com.ironsource.adqualitysdk.sdk.i.dz.d.f1907
            r3 = 36
            int r3 = r3 / r1
            if (r0 != r2) goto L2b
            goto L21
        L19:
            com.ironsource.adqualitysdk.sdk.i.dz$d r0 = r4.m6715()
            com.ironsource.adqualitysdk.sdk.i.dz$d r2 = com.ironsource.adqualitysdk.sdk.i.dz.d.f1907
            if (r0 != r2) goto L2b
        L21:
            int r0 = com.ironsource.adqualitysdk.sdk.i.dz.f1889
            int r0 = r0 + 123
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dz.f1888 = r0
            r0 = 1
            return r0
        L2b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dz.m6713():boolean");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m6714() {
        String str;
        int i10 = f1889;
        int i11 = i10 + 91;
        f1888 = i11 % 128;
        if (i11 % 2 == 0) {
            str = this.f1894;
            int i12 = 22 / 0;
        } else {
            str = this.f1894;
        }
        int i13 = i10 + 23;
        f1888 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 2 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final d m6715() {
        int i10 = f1889 + 35;
        f1888 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1893;
        }
        int i11 = 84 / 0;
        return this.f1893;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m6717(String str) {
        int i10 = f1888 + 25;
        f1889 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f1894.equals(str);
            throw null;
        }
        boolean zEquals = this.f1894.equals(str);
        int i11 = f1888 + 99;
        f1889 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 8 / 0;
        }
        return zEquals;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m6718() {
        f1888 = (f1889 + 59) % 128;
        if (m6715() == d.f1910) {
            f1889 = (f1888 + 45) % 128;
            return true;
        }
        f1889 = (f1888 + 7) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final int m6719() {
        int i10 = f1888;
        int i11 = this.f1895;
        f1889 = (i10 + 3) % 128;
        return i11;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6706(String str, char c10, String str2, int i10, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.f2655) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr2.clone();
                cArr4[0] = (char) (c10 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i10));
                int length = cArr3.length;
                char[] cArr6 = new char[length];
                j.f2657 = 0;
                while (true) {
                    int i11 = j.f2657;
                    if (i11 < length) {
                        int i12 = (i11 + 2) % 4;
                        int i13 = (i11 + 3) % 4;
                        int i14 = cArr4[i11 % 4] * 32718;
                        char c11 = cArr5[i12];
                        char c12 = (char) ((i14 + c11) % 65535);
                        j.f2656 = c12;
                        cArr5[i13] = (char) (((cArr4[i13] * 32718) + c11) / 65535);
                        cArr4[i13] = c12;
                        int i15 = j.f2657;
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f1891) ^ ((long) f1892)) ^ ((long) f1890));
                        j.f2657 = i15 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m6716() {
        int i10 = f1889 + 75;
        f1888 = i10 % 128;
        if (i10 % 2 == 0) {
            m6718();
            throw null;
        }
        if (m6718() || m6713() || m6712()) {
            return true;
        }
        int i11 = f1888 + 7;
        f1889 = i11 % 128;
        if (i11 % 2 == 0) {
            return m6710();
        }
        m6710();
        throw null;
    }
}
