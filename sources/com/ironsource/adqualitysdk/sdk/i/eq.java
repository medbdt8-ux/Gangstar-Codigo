package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.view.View;
import android.view.ViewConfiguration;
import io.bidmachine.protobuf.ErrorReason;

/* JADX INFO: loaded from: classes7.dex */
public final class eq extends em {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f1995 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1997;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f1994 = {46395, 16778};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f1996 = 8246048245581083826L;

    public eq(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo6740() {
        int iCombineMeasuredStates;
        char cAlpha;
        int i10;
        int i11 = f1995 + 45;
        f1997 = i11 % 128;
        if (i11 % 2 != 0) {
            iCombineMeasuredStates = View.combineMeasuredStates(1, 0);
            cAlpha = (char) (46341 % Color.alpha(1));
            i10 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
        } else {
            iCombineMeasuredStates = View.combineMeasuredStates(0, 0);
            cAlpha = (char) (46341 - Color.alpha(0));
            i10 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1;
        }
        return m6759(iCombineMeasuredStates, cAlpha, i10).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ｋ */
    final boolean mo6751(int i10) {
        int i11 = f1995;
        int i12 = i11 + 85;
        f1997 = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
        if (i10 >= 0) {
            return true;
        }
        f1997 = (i11 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6759(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1994[i10 + i12]) ^ (((long) i12) * f1996)) ^ ((long) c10));
                        d.f1647 = i12 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
