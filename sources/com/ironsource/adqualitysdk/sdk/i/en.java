package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;

/* JADX INFO: loaded from: classes7.dex */
public final class en extends eb {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1981 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f1982 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f1983 = 351;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1984 = 53198;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f1985 = 57494;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f1986 = 3347;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f1987;

    public en(String str, dm dmVar) {
        super(dmVar);
        this.f1987 = dy.m6705(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            f1981 = (f1982 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            return true;
        }
        if (obj != null && en.class == obj.getClass()) {
            return this.f1987.equals(((en) obj).f1987);
        }
        int i10 = f1982 + 103;
        f1981 = i10 % 128;
        if (i10 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final int hashCode() {
        String str = this.f1987;
        if (str != null) {
            int iHashCode = str.hashCode();
            f1981 = (f1982 + 77) % 128;
            return iHashCode;
        }
        int i10 = f1982 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f1981 = i10 % 128;
        if (i10 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public final String toString() {
        int i10 = f1981 + 13;
        f1982 = i10 % 128;
        if (i10 % 2 != 0) {
            m6756();
            throw null;
        }
        String strM6756 = m6756();
        int i11 = f1981 + 83;
        f1982 = i11 % 128;
        if (i11 % 2 == 0) {
            return strM6756;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m6756() {
        int i10 = (f1981 + 75) % 128;
        f1982 = i10;
        String str = this.f1987;
        f1981 = (i10 + 111) % 128;
        return str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        try {
            dq dqVar = new dq(dsVar.m6686(m6756()));
            int i10 = f1981 + 45;
            f1982 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 30 / 0;
            }
            return dqVar;
        } catch (Exception e10) {
            du duVarM6281 = cqVar.m6281(m6756());
            if (duVarM6281 != null) {
                return new dq(duVarM6281);
            }
            String strM6274 = cqVar.m6274();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6755("閬觜\ue5cb䮻催導譪⠐㎡ꧣㄗ\ue10e왨㐎퐱앮쉶Ⲗݜ褡ᤅ鱚ⱃỎ뫻к梒ᩦ", 28 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern());
            sb2.append(this);
            sb2.append(m6732());
            co.m6212(strM6274, sb2.toString(), e10);
            dq dqVar2 = new dq(null);
            int i12 = f1981 + 49;
            f1982 = i12 % 128;
            if (i12 % 2 == 0) {
                return dqVar2;
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6755(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f1986)) ^ ((c11 >>> 5) + f1983)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f1985) ^ ((c12 + i12) ^ ((c12 << 4) + f1984))));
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
}
