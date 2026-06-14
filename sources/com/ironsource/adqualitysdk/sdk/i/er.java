package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;

/* JADX INFO: loaded from: classes7.dex */
public final class er extends el {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f1998 = 1142987686339786787L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1999 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2000 = 1;

    public er(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo6740() {
        f2000 = (f1999 + 49) % 128;
        String strIntern = m6760("렞ẵ", 42667 - (Process.myPid() >> 22)).intern();
        f1999 = (f2000 + 51) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ｋ */
    final boolean mo6751(int i10) {
        int i11 = f1999;
        f2000 = (i11 + 99) % 128;
        if (i10 != 0) {
            return false;
        }
        int i12 = i11 + 77;
        f2000 = i12 % 128;
        if (i12 % 2 != 0) {
            return true;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ﾒ */
    final boolean mo6753(Object obj, Object obj2) {
        if (obj == obj2) {
            f2000 = (f1999 + 29) % 128;
            return true;
        }
        int i10 = f1999 + 87;
        f2000 = i10 % 128;
        if (i10 % 2 != 0) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6760(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.f2026) {
            try {
                f.f2028 = i10;
                char[] cArr2 = new char[cArr.length];
                f.f2027 = 0;
                while (true) {
                    int i11 = f.f2027;
                    if (i11 < cArr.length) {
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f1998);
                        f.f2027++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ｋ */
    final boolean mo6752(String str, String str2) {
        f1999 = (f2000 + 61) % 128;
        boolean zEquals = str.equals(str2);
        f2000 = (f1999 + 69) % 128;
        return zEquals;
    }
}
