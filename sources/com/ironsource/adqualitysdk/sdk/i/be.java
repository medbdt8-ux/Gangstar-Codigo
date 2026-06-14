package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class be extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f762 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f763 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f764 = 178;

    public be(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﱟ */
    public final boolean mo5393() {
        int i10 = f762 + 85;
        f763 = i10 % 128;
        if (i10 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        int i10 = f762 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f763 = i10 % 128;
        String strIntern = (i10 % 2 != 0 ? m5394("\ufffb\b\uffff\ufffe\uffff\u0006￼", 56 >> (ViewConfiguration.getPressedStateDuration() / 89), true, 3 % (Process.myPid() << 93), 28081 / (ViewConfiguration.getPressedStateDuration() >>> 64)) : m5394("\ufffb\b\uffff\ufffe\uffff\u0006￼", 7 - (ViewConfiguration.getPressedStateDuration() >> 16), true, (Process.myPid() >> 22) + 3, (ViewConfiguration.getPressedStateDuration() >> 16) + 248)).intern();
        f763 = (f762 + 53) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        f763 = (f762 + 47) % 128;
        return map;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    final Class mo5351(String str) {
        int i10 = (f763 + 19) % 128;
        f762 = i10;
        f763 = (i10 + 29) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5394(String str, int i10, boolean z10, int i11, int i12) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.f640) {
            try {
                char[] cArr2 = new char[i10];
                b.f641 = 0;
                while (true) {
                    int i13 = b.f641;
                    if (i13 >= i10) {
                        break;
                    }
                    b.f643 = cArr[i13];
                    cArr2[b.f641] = (char) (b.f643 + i12);
                    int i14 = b.f641;
                    cArr2[i14] = (char) (cArr2[i14] - f764);
                    b.f641 = i14 + 1;
                }
                if (i11 > 0) {
                    b.f642 = i11;
                    char[] cArr3 = new char[i10];
                    System.arraycopy(cArr2, 0, cArr3, 0, i10);
                    int i15 = b.f642;
                    System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                    int i16 = b.f642;
                    System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                }
                if (z10) {
                    char[] cArr4 = new char[i10];
                    b.f641 = 0;
                    while (true) {
                        int i17 = b.f641;
                        if (i17 >= i10) {
                            break;
                        }
                        cArr4[i17] = cArr2[(i10 - i17) - 1];
                        b.f641 = i17 + 1;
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
