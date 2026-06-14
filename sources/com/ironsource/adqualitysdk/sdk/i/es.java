package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;

/* JADX INFO: loaded from: classes7.dex */
public final class es extends em {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2001 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2002 = 91;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2003;

    public es(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6761(String str, int i10, boolean z10, int i11, int i12) {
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
                    cArr2[i14] = (char) (cArr2[i14] - f2002);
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

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo6740() {
        String strM6761;
        int i10 = f2001 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f2003 = i10 % 128;
        if (i10 % 2 != 0) {
            ViewConfiguration.getJumpTapTimeout();
            strM6761 = m6761("\u0000", 0, false, 1 % (ViewConfiguration.getTouchSlop() >>> ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE), 10849 >> (KeyEvent.getMaxKeyCode() + 27));
        } else {
            strM6761 = m6761("\u0000", (ViewConfiguration.getJumpTapTimeout() >> 16) + 1, true, (ViewConfiguration.getTouchSlop() >> 8) + 1, (KeyEvent.getMaxKeyCode() >> 16) + 153);
        }
        return strM6761.intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ｋ */
    final boolean mo6751(int i10) {
        int i11 = (f2001 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        f2003 = i11;
        if (i10 <= 0) {
            return false;
        }
        f2001 = (i11 + 45) % 128;
        return true;
    }
}
