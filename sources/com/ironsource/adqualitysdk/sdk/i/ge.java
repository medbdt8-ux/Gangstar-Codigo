package com.ironsource.adqualitysdk.sdk.i;

import android.view.MotionEvent;
import android.widget.ExpandableListView;
import com.fyber.FairBid;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class ge extends gl {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2145 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f2146 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f2147 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f2148 = {387, 399, 397, 334, 390, 409, 386, 389, 402, 358, 385, 393, 354, 388};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2149 = 288;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2150;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bn bnVar = new bn(mo6789());
        int i10 = f2145 + 109;
        f2150 = i10 % 128;
        if (i10 % 2 == 0) {
            return bnVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2145 = (f2150 + 3) % 128;
        String strIntern = m6800(null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), null, "\u008e\u008c\u008d\u0089\u008c\u008b\u008a\u0084\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
        int i10 = f2150 + 27;
        f2145 = i10 % 128;
        if (i10 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2150 + 89;
        f2145 = i10 % 128;
        String strIntern = m6800(null, i10 % 2 == 0 ? 6164 % MotionEvent.axisFromString("") : MotionEvent.axisFromString("") + 128, null, "\u008e\u008c\u0087\u0089\u008c\u008b\u0085").intern();
        int i11 = f2145 + 3;
        f2150 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 5 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2145;
        f2150 = (i10 + 69) % 128;
        int i11 = i10 + 25;
        f2150 = i11 % 128;
        if (i11 % 2 == 0) {
            return FairBid.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6800(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.f2969) {
            try {
                char[] cArr2 = f2148;
                int i11 = f2149;
                if (f2146) {
                    int length = bArr.length;
                    m.f2968 = length;
                    char[] cArr3 = new char[length];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i12 = m.f2970;
                        int i13 = m.f2968 - 1;
                        int i14 = m.f2970;
                        cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                        m.f2970 = i14 + 1;
                    }
                    return new String(cArr3);
                }
                if (f2147) {
                    int length2 = cArr.length;
                    m.f2968 = length2;
                    char[] cArr4 = new char[length2];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i15 = m.f2970;
                        int i16 = m.f2968 - 1;
                        int i17 = m.f2970;
                        cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                        m.f2970 = i17 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                m.f2968 = length3;
                char[] cArr5 = new char[length3];
                m.f2970 = 0;
                while (m.f2970 < m.f2968) {
                    int i18 = m.f2970;
                    int i19 = m.f2968 - 1;
                    int i20 = m.f2970;
                    cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                    m.f2970 = i20 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
