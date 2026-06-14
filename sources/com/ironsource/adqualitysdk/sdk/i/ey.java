package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import com.ironsource.D5;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class ey extends eo {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2017 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f2018 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f2019 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f2020 = {D5.T};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2021 = 24;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2022;

    public ey(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6765(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f2020;
                int i11 = f2021;
                if (f2019) {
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
                if (f2018) {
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

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo6740() {
        int i10 = f2022 + 1;
        f2017 = i10 % 128;
        String strIntern = (i10 % 2 == 0 ? m6765(null, 30 % (ViewConfiguration.getScrollFriction() > 1.0f ? 1 : (ViewConfiguration.getScrollFriction() == 1.0f ? 0 : -1)), null, "\u0081") : m6765(null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, null, "\u0081")).intern();
        f2022 = (f2017 + 95) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eo
    /* JADX INFO: renamed from: ﾇ */
    public final Number mo6757(Number number, Number number2) {
        if ((number instanceof Double) || (number2 instanceof Double)) {
            Double dValueOf = Double.valueOf(number.doubleValue() % number2.doubleValue());
            f2017 = (f2022 + 95) % 128;
            return dValueOf;
        }
        if (!(number instanceof Long)) {
            f2017 = (f2022 + 7) % 128;
            if (!(number2 instanceof Long)) {
                return Integer.valueOf(number.intValue() % number2.intValue());
            }
        }
        return Long.valueOf(number.longValue() % number2.longValue());
    }
}
