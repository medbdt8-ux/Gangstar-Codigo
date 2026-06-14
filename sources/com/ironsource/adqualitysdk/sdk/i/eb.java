package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class eb {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1921 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f1922 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1923 = 196;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f1924 = {240, 228, 230, 293, 312, 305, 297, 300, 307, 296};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean f1925 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f1926 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private dm f1927;

    public eb(dm dmVar) {
        this.f1927 = dmVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static String m6730(Object[] objArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = objArr.length;
        f1921 = (f1922 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        boolean z10 = true;
        int i10 = 0;
        while (i10 < length) {
            Object obj = objArr[i10];
            if (!z10) {
                sb2.append(m6729(null, Color.rgb(0, 0, 0) + 16777343, null, "\u0082\u0081").intern());
            }
            if (obj instanceof String) {
                f1922 = (f1921 + 111) % 128;
                sb2.append(m6729(null, 127 - KeyEvent.getDeadChar(0, 0), null, "\u0083").intern());
                sb2.append(obj);
                sb2.append(m6729(null, View.MeasureSpec.getMode(0) + 127, null, "\u0083").intern());
            } else {
                sb2.append(obj);
            }
            i10++;
            z10 = false;
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final dq m6731(ds dsVar, cq cqVar) {
        dq dqVarMo6701;
        eb ebVar = this;
        while (true) {
            dqVarMo6701 = ebVar.mo6701(dsVar, cqVar);
            if (dqVarMo6701 == null || (!(dqVarMo6701.m6629() instanceof eb))) {
                break;
            }
            f1921 = (f1922 + 45) % 128;
            ebVar = (eb) dqVarMo6701.m6629();
            f1921 = (f1922 + 17) % 128;
        }
        int i10 = f1922 + 99;
        f1921 = i10 % 128;
        if (i10 % 2 != 0) {
            return dqVarMo6701;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0047, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r4.f1927 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r4.f1927 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r0 = new java.lang.StringBuilder();
        r0.append(m6729(null, android.text.TextUtils.lastIndexOf("", '0', 0) + 128, null, "\u0082\u008a\u0089\u0088\u0085\u0087\u0086\u0082\u0085\u0084\u0082").intern());
        r0.append(r4.f1927);
        r0 = r0.toString();
        com.ironsource.adqualitysdk.sdk.i.eb.f1921 = (com.ironsource.adqualitysdk.sdk.i.eb.f1922 + 39) % 128;
     */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m6732() {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.eb.f1921
            int r0 = r0 + 107
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.eb.f1922 = r1
            int r0 = r0 % 2
            java.lang.String r1 = ""
            r2 = 0
            if (r0 == 0) goto L17
            com.ironsource.adqualitysdk.sdk.i.dm r0 = r4.f1927
            r3 = 89
            int r3 = r3 / r2
            if (r0 == 0) goto L48
            goto L1b
        L17:
            com.ironsource.adqualitysdk.sdk.i.dm r0 = r4.f1927
            if (r0 == 0) goto L48
        L1b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r3 = 48
            int r1 = android.text.TextUtils.lastIndexOf(r1, r3, r2)
            int r1 = r1 + 128
            java.lang.String r2 = "\u0082\u008a\u0089\u0088\u0085\u0087\u0086\u0082\u0085\u0084\u0082"
            r3 = 0
            java.lang.String r1 = m6729(r3, r1, r3, r2)
            java.lang.String r1 = r1.intern()
            r0.append(r1)
            com.ironsource.adqualitysdk.sdk.i.dm r1 = r4.f1927
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r1 = com.ironsource.adqualitysdk.sdk.i.eb.f1922
            int r1 = r1 + 39
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.eb.f1921 = r1
            return r0
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.eb.m6732():java.lang.String");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final int m6733() {
        dm dmVar = this.f1927;
        if (dmVar != null) {
            f1922 = (f1921 + 59) % 128;
            return dmVar.m6600();
        }
        f1922 = (f1921 + 79) % 128;
        return -1;
    }

    /* JADX INFO: renamed from: ﾒ */
    public abstract dq mo6701(ds dsVar, cq cqVar);

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6729(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f1924;
                int i11 = f1923;
                if (f1926) {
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
                if (f1925) {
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
