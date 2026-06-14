package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class fm extends fo {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2065 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2066 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2067 = 169;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6775(String str, int i10, boolean z10, int i11, int i12) {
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
                    cArr2[i14] = (char) (cArr2[i14] - f2067);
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

    public final String toString() {
        f2065 = (f2066 + 31) % 128;
        String strIntern = m6775("\u0007\u0002\r\u0007\b￼ￔ\ufffe\u000e", Drawable.resolveOpacity(0, 0) + 9, true, 5 - ((byte) KeyEvent.getModifierMetaStateMask()), 272 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern();
        f2065 = (f2066 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fo
    /* JADX INFO: renamed from: ﻐ */
    public final dq mo6772(ds dsVar, cq cqVar) {
        dq dqVar = new dq(null);
        dqVar.m6625();
        f2066 = (f2065 + 75) % 128;
        return dqVar;
    }
}
