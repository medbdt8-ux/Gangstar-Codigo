package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.view.ViewConfiguration;
import com.moloco.sdk.publisher.Moloco;

/* JADX INFO: loaded from: classes7.dex */
public final class go extends gl {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2200 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2201 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f2202 = 59039;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2203 = 19812;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f2204 = 23171;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f2205 = 4974;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6813(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2203)) ^ ((c11 >>> 5) + f2205)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2202) ^ ((c12 + i12) ^ ((c12 << 4) + f2204))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bs bsVar = new bs(mo6789());
        int i10 = f2201 + 45;
        f2200 = i10 % 128;
        if (i10 % 2 != 0) {
            return bsVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2200 = (f2201 + 77) % 128;
        String strIntern = m6813("컶囗䟒矢礯历鏧䄕컶囗꣐壆띃纄赳\u18f6ﺵ腤蜳멏栂\ue8c0跽釥嬌粅\uf7e6㕱⥴翆꒙䀻", (ViewConfiguration.getFadingEdgeLength() >> 16) + 31).intern();
        f2201 = (f2200 + 39) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2200 = (f2201 + 75) % 128;
        String strIntern = m6813("礯历鏧䄕컶囗", 7 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern();
        f2200 = (f2201 + 71) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2200 + 53;
        f2201 = i10 % 128;
        if (i10 % 2 == 0) {
            return Moloco.class;
        }
        throw null;
    }
}
