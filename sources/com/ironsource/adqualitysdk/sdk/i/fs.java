package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes7.dex */
public class fs extends fo {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2091 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f2092 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2093 = 254551646;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f2094;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2095;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private eb f2096;

    public fs(eb ebVar) {
        this.f2096 = ebVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6783(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f2094) ^ ((long) f2093)) ^ ((long) f2092));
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

    public boolean equals(Object obj) {
        int i10 = (f2095 + 97) % 128;
        f2091 = i10;
        if (this == obj) {
            f2095 = (i10 + 111) % 128;
            return true;
        }
        if (obj != null) {
            int i11 = i10 + 9;
            f2095 = i11 % 128;
            if (i11 % 2 != 0) {
                obj.getClass();
                throw null;
            }
            if (getClass() == obj.getClass()) {
                eb ebVar = this.f2096;
                eb ebVar2 = ((fs) obj).f2096;
                return ebVar != null ? ebVar.equals(ebVar2) : ebVar2 == null;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = f2095;
        int i11 = i10 + 103;
        int i12 = i11 % 128;
        f2091 = i12;
        if (i11 % 2 == 0) {
            throw null;
        }
        eb ebVar = this.f2096;
        if (ebVar != null) {
            f2095 = (i12 + 21) % 128;
            return ebVar.hashCode();
        }
        int i13 = i10 + 103;
        f2091 = i13 % 128;
        if (i13 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public String toString() {
        int i10 = f2095 + 43;
        f2091 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (this.f2096 == null) {
            return m6783("뮫", (char) (29413 - Color.argb(0, 0, 0, 0)), "\u0000\u0000\u0000\u0000", View.resolveSize(0, 0) + 1469890302, "ﺫ鲾\ue557筲").intern();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f2096);
        sb2.append(m6783("뮫", (char) (View.resolveSizeAndState(0, 0, 0) + 29413), "\u0000\u0000\u0000\u0000", 1469890302 - (ViewConfiguration.getJumpTapTimeout() >> 16), "ﺫ鲾\ue557筲").intern());
        String string = sb2.toString();
        int i11 = f2095 + 89;
        f2091 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 33 / 0;
        }
        return string;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fo
    /* JADX INFO: renamed from: ﻐ */
    public dq mo6772(ds dsVar, cq cqVar) {
        int i10 = f2095 + 21;
        f2091 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        eb ebVar = this.f2096;
        if (ebVar == null) {
            return new dq(null);
        }
        dq dqVarM6731 = ebVar.m6731(dsVar, cqVar);
        int i11 = f2091 + 77;
        f2095 = i11 % 128;
        if (i11 % 2 == 0) {
            return dqVarM6731;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final eb m6784() {
        int i10 = f2091;
        eb ebVar = this.f2096;
        int i11 = i10 + 77;
        f2095 = i11 % 128;
        if (i11 % 2 == 0) {
            return ebVar;
        }
        throw null;
    }
}
