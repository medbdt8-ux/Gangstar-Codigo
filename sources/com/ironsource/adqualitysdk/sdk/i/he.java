package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes7.dex */
public final class he extends gx<View.OnClickListener> implements View.OnClickListener {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2286 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2287 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f2288 = 53389;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f2289 = 57229;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2290 = 59632;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f2291 = 4988;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private b f2292;

    public interface b {
        /* JADX INFO: renamed from: ﻐ */
        void mo6421(he heVar, View view);
    }

    public he(View.OnClickListener onClickListener, b bVar) {
        super(onClickListener);
        this.f2292 = bVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6835(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2290)) ^ ((c11 >>> 5) + f2291)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2289) ^ ((c12 + i12) ^ ((c12 << 4) + f2288))));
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

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = f2286 + 5;
        f2287 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                this.f2292.mo6421(this, view);
                int i11 = 44 / 0;
            } else {
                this.f2292.mo6421(this, view);
            }
        } catch (Throwable th) {
            jz.m7384(m6835("岪둴뜽\ue7fbᕪ硲᤹꯸\uf637쭗䫆㲜탎쑚䘢ย쏭戽◣\u187e郖鏋◣\u187e", 25 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), m6835("㫥曏뻷⥐ᦀ붻絲ᣵ䗦ၱ⻃췄륥㈫\u20c3\ue01dⷢ\uee55忖࿇ᬾ稪謷⺒Ⴖ썢滄䳨", TextUtils.lastIndexOf("", '0', 0, 0) + 29).intern(), th, false);
        }
        if (mo5358() != null) {
            f2287 = (f2286 + 7) % 128;
            mo5358().onClick(view);
            f2286 = (f2287 + 109) % 128;
        }
    }
}
