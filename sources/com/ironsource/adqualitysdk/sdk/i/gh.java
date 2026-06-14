package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ExpandableListView;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public abstract class gh extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2161 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f2162 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2163 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2164 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f2165 = 46876;

    public static class b extends gh {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int f2166 = 54;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f2167 = 1;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f2168;

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻛ */
        public final String mo6788() {
            int i10 = f2168 + 57;
            f2167 = i10 % 128;
            String strIntern = (i10 % 2 == 0 ? m6804("\u0015\u0006\r\uffd0\u0003\u0012\u000b\uffd0\u000b\u0010\u000b\u0016\uffd0\ufff2￣￩\ufff5\u0006\r\u0005\u0011\u000f\uffd0\u0004\u001b\u0016\u0007\u0006\u0003\u0010\u0005\u0007\uffd0\u0015\u0006\r\uffd0\u0011\u0012\u0007\u0010\u0003\u0006", 113 - (Process.myTid() >>> 22), true, 75 >> View.MeasureSpec.makeMeasureSpec(0, 1), ExpandableListView.getPackedPositionChild(1L) * 22143) : m6804("\u0015\u0006\r\uffd0\u0003\u0012\u000b\uffd0\u000b\u0010\u000b\u0016\uffd0\ufff2￣￩\ufff5\u0006\r\u0005\u0011\u000f\uffd0\u0004\u001b\u0016\u0007\u0006\u0003\u0010\u0005\u0007\uffd0\u0015\u0006\r\uffd0\u0011\u0012\u0007\u0010\u0003\u0006", 43 - (Process.myTid() >> 22), false, View.MeasureSpec.makeMeasureSpec(0, 0) + 19, ExpandableListView.getPackedPositionChild(0L) + 149)).intern();
            int i11 = f2167 + 89;
            f2168 = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 58 / 0;
            }
            return strIntern;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﾒ */
        public final Class mo6790() {
            int i10 = f2168 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
            int i11 = i10 % 128;
            f2167 = i11;
            if (i10 % 2 == 0) {
                throw null;
            }
            f2168 = (i11 + 75) % 128;
            return PAGSdk.class;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m6804(String str, int i10, boolean z10, int i11, int i12) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (com.ironsource.adqualitysdk.sdk.i.b.f640) {
                try {
                    char[] cArr2 = new char[i10];
                    com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                    while (true) {
                        int i13 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                        if (i13 >= i10) {
                            break;
                        }
                        com.ironsource.adqualitysdk.sdk.i.b.f643 = cArr[i13];
                        cArr2[com.ironsource.adqualitysdk.sdk.i.b.f641] = (char) (com.ironsource.adqualitysdk.sdk.i.b.f643 + i12);
                        int i14 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                        cArr2[i14] = (char) (cArr2[i14] - f2166);
                        com.ironsource.adqualitysdk.sdk.i.b.f641 = i14 + 1;
                    }
                    if (i11 > 0) {
                        com.ironsource.adqualitysdk.sdk.i.b.f642 = i11;
                        char[] cArr3 = new char[i10];
                        System.arraycopy(cArr2, 0, cArr3, 0, i10);
                        int i15 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                        System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                        int i16 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                        System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                    }
                    if (z10) {
                        char[] cArr4 = new char[i10];
                        com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                        while (true) {
                            int i17 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                            if (i17 >= i10) {
                                break;
                            }
                            cArr4[i17] = cArr2[(i10 - i17) - 1];
                            com.ironsource.adqualitysdk.sdk.i.b.f641 = i17 + 1;
                        }
                        cArr2 = cArr4;
                    }
                    str2 = new String(cArr2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }
    }

    public static class c extends gh {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f2169 = 1;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static long f2170 = -933453335492078473L;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f2171;

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻛ */
        public final String mo6788() {
            int i10 = f2171 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f2169 = i10 % 128;
            String strIntern = m6805("吔墫䵼牀曙歱ᠱ\u0cf7ㆋ♝⫧\udfa5챶\uf14e\ue5ce\uea6e鼬莺낎ꕎꧮ庶䍴瀆擌楨Ḳʸ㞷⑤⣌\uddbe쉄\uf700ﯚ", i10 % 2 == 0 ? KeyEvent.getDeadChar(0, 1) + 1626 : 3251 - KeyEvent.getDeadChar(0, 0)).intern();
            int i11 = f2169 + 13;
            f2171 = i11 % 128;
            if (i11 % 2 == 0) {
                return strIntern;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﾒ */
        public final Class mo6790() {
            int i10 = f2169 + 109;
            f2171 = i10 % 128;
            if (i10 % 2 == 0) {
                return TTAdSdk.class;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m6805(String str, int i10) {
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
                            cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2170);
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
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6803(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f2162) ^ ((long) f2164)) ^ ((long) f2165));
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

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bi biVar = new bi(mo6789());
        f2161 = (f2163 + 67) % 128;
        return biVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int i10 = f2163 + 79;
        f2161 = i10 % 128;
        return (i10 % 2 != 0 ? m6803("뾸怒\uefe7\ue08c疹폔ተ듀艑", (char) TextUtils.getTrimmedLength(""), "\u0000\u0000\u0000\u0000", (-720074634) >>> (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "盱ᒈ뇕賡") : m6803("뾸怒\uefe7\ue08c疹폔ተ듀艑", (char) TextUtils.getTrimmedLength(""), "\u0000\u0000\u0000\u0000", (-720074634) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "盱ᒈ뇕賡")).intern();
    }
}
