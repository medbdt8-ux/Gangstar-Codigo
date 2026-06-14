package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.drawable.Drawable;
import android.text.AndroidCharacter;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.qq.e.comm.managers.GDTAdSdk;

/* JADX INFO: loaded from: classes7.dex */
public final class ha extends gl {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2263 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f2264 = {'c', 56439, 47197, 37990, 28689, 19465, 10430, 1229, 57582, 48315, 39071, 30053, 20813, 11542, 2365, 58633, 49646, 40441, 31191, 21933, 12690, 3467, 59966, 50799, 41476, 32268, 23089, 14060, 4851, 61148, 51899, 31377, 42648, 49851, 61134, 2784, 14067, 20993};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f2265 = 7272734496055548952L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2266;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        cd cdVar = new cd(mo6789());
        int i10 = f2263 + 31;
        f2266 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 69 / 0;
        }
        return cdVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        int edgeSlop;
        char cAxisFromString;
        int i10;
        int i11 = f2266 + 29;
        f2263 = i11 % 128;
        if (i11 % 2 == 0) {
            edgeSlop = ViewConfiguration.getEdgeSlop() / 97;
            MotionEvent.axisFromString("");
            cAxisFromString = (char) 0;
            i10 = 39 >> (TypedValue.complexToFraction(0, 0.0f, 2.0f) > 2.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 2.0f) == 2.0f ? 0 : -1));
        } else {
            edgeSlop = ViewConfiguration.getEdgeSlop() >> 16;
            cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
            i10 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 31;
        }
        return m6829(edgeSlop, cAxisFromString, i10).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        int iResolveOpacity;
        char mirror;
        int touchSlop;
        int i10 = f2266 + 63;
        f2263 = i10 % 128;
        if (i10 % 2 == 0) {
            iResolveOpacity = Drawable.resolveOpacity(0, 1) * 67;
            mirror = (char) (AndroidCharacter.getMirror('W') + 22082);
            touchSlop = 32 >> (ViewConfiguration.getTouchSlop() / 24);
        } else {
            iResolveOpacity = Drawable.resolveOpacity(0, 0) + 31;
            mirror = (char) (AndroidCharacter.getMirror('0') + 31413);
            touchSlop = 7 - (ViewConfiguration.getTouchSlop() >> 8);
        }
        return m6829(iResolveOpacity, mirror, touchSlop).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2263 + 77;
        f2266 = i10 % 128;
        if (i10 % 2 == 0) {
            return GDTAdSdk.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6829(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f2264[i10 + i12]) ^ (((long) i12) * f2265)) ^ ((long) c10));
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
