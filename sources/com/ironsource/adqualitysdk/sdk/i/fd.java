package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class fd extends el {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2044 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2045;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int[] f2046 = {-772584189, -1562627094, 1878610152, -2014110951, 1342514562, 594837672, 1005844476, -2012193760, -1202767845, 1389247073, 2054551642, 1489794824, 248208504, -1764675989, 1236456364, 47100855, -274659142, 848886517};

    public fd(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo6740() {
        int i10 = f2044 + 87;
        f2045 = i10 % 128;
        String strIntern = (i10 % 2 != 0 ? m6770(new int[]{-1772205218, -1323262812}, 4 >> (ViewConfiguration.getKeyRepeatDelay() << 73)) : m6770(new int[]{-1772205218, -1323262812}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 2)).intern();
        f2045 = (f2044 + 77) % 128;
        return strIntern;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0023, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r4 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r4 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        r1 = r1 + 7;
        com.ironsource.adqualitysdk.sdk.i.fd.f2045 = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if ((r1 % 2) != 0) goto L12;
     */
    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final boolean mo6751(int r4) {
        /*
            r3 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.fd.f2045
            int r0 = r0 + 39
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fd.f2044 = r1
            int r0 = r0 % 2
            r2 = 0
            if (r0 != 0) goto L13
            r0 = 28
            int r0 = r0 / r2
            if (r4 == 0) goto L23
            goto L15
        L13:
            if (r4 == 0) goto L23
        L15:
            int r1 = r1 + 7
            int r4 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.fd.f2045 = r4
            int r1 = r1 % 2
            if (r1 != 0) goto L21
            r4 = 1
            return r4
        L21:
            r4 = 0
            throw r4
        L23:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fd.mo6751(int):boolean");
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ﾒ */
    final boolean mo6753(Object obj, Object obj2) {
        int i10 = f2045;
        int i11 = (i10 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        f2044 = i11;
        if (obj != obj2) {
            f2044 = (i10 + 21) % 128;
            return true;
        }
        int i12 = i11 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f2045 = i12 % 128;
        if (i12 % 2 == 0) {
            return false;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ｋ */
    final boolean mo6752(String str, String str2) {
        int i10 = f2044 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f2045 = i10 % 128;
        if (i10 % 2 != 0) {
            str.equals(str2);
            throw null;
        }
        if (!str.equals(str2)) {
            return true;
        }
        f2044 = (f2045 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6770(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2046.clone();
                e.f1913 = 0;
                while (true) {
                    int i11 = e.f1913;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        char c10 = (char) (i12 >> 16);
                        cArr[0] = c10;
                        char c11 = (char) i12;
                        cArr[1] = c11;
                        char c12 = (char) (iArr[i11 + 1] >> 16);
                        cArr[2] = c12;
                        char c13 = (char) iArr[i11 + 1];
                        cArr[3] = c13;
                        e.f1915 = (c10 << 16) + c11;
                        e.f1912 = (c12 << 16) + c13;
                        e.m6722(iArr2);
                        for (int i13 = 0; i13 < 16; i13++) {
                            int i14 = e.f1915 ^ iArr2[i13];
                            e.f1915 = i14;
                            e.f1912 = e.m6723(i14) ^ e.f1912;
                            int i15 = e.f1915;
                            e.f1915 = e.f1912;
                            e.f1912 = i15;
                        }
                        int i16 = e.f1915;
                        e.f1915 = e.f1912;
                        e.f1912 = i16;
                        e.f1912 = i16 ^ iArr2[16];
                        e.f1915 ^= iArr2[17];
                        int i17 = e.f1913;
                        int i18 = e.f1915;
                        cArr[0] = (char) (i18 >>> 16);
                        cArr[1] = (char) i18;
                        int i19 = e.f1912;
                        cArr[2] = (char) (i19 >>> 16);
                        cArr[3] = (char) i19;
                        e.m6722(iArr2);
                        int i20 = e.f1913;
                        cArr2[i20 << 1] = cArr[0];
                        cArr2[(i20 << 1) + 1] = cArr[1];
                        cArr2[(i20 << 1) + 2] = cArr[2];
                        cArr2[(i20 << 1) + 3] = cArr[3];
                        e.f1913 = i20 + 2;
                    } else {
                        str = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
