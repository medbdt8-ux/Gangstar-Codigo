package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public abstract class it implements Runnable {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2577 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f2578 = 59819;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f2579 = 8299;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2580 = 3303;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2581 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f2582 = 49715;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7107(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2580)) ^ ((c11 >>> 5) + f2582)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2579) ^ ((c12 + i12) ^ ((c12 << 4) + f2578))));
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

    @Override // java.lang.Runnable
    public final void run() {
        f2577 = (f2581 + 63) % 128;
        try {
            mo4866();
            int i10 = f2581 + 73;
            f2577 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            try {
                mo5225(th);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public abstract void mo4866() throws Exception;

    /* JADX INFO: renamed from: ﾒ */
    public void mo5225(Throwable th) {
        String strIntern = m7107("꣨귂핺珐垰䁃삟깬笹ꖯ⒰匎畳㔭", 13 - TextUtils.lastIndexOf("", '0', 0, 0)).intern();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m7107("䂆䏺ᎈ\ue99b\ue371쌴걳ꩤ؊埮缹쨺繁썥ˠ榿", 15 - Color.green(0)).intern());
        sb2.append(getClass().getName());
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(m7107("峵ᇈ돏╎讇仺", 5 - ((byte) KeyEvent.getModifierMetaStateMask())).intern());
        sb3.append(getClass().getName());
        sb3.append(m7107("誒섞", 1 - (KeyEvent.getMaxKeyCode() >> 16)).intern());
        jz.m7379(strIntern, string, sb3.toString(), th);
        String strIntern2 = m7107("꣨귂핺珐垰䁃삟깬笹ꖯ⒰匎畳㔭", 14 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(m7107("䂆䏺ᎈ\ue99b\ue371쌴걳ꩤ؊埮缹쨺繁썥ˠ榿", (ViewConfiguration.getLongPressTimeout() >> 16) + 15).intern());
        sb4.append(getClass().getName());
        k.m7411(strIntern2, sb4.toString());
        k.m7410(m7107("꣨귂핺珐垰䁃삟깬笹ꖯ⒰匎畳㔭", 14 - (Process.myTid() >> 22)).intern(), m7107("\uf12d捦藛ჩÌ瑍五꤭", 8 - Color.argb(0, 0, 0, 0)).intern(), th);
        f2581 = (f2577 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
    }
}
