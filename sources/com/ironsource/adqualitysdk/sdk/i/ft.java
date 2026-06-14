package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.drawable.Drawable;
import android.view.ViewConfiguration;
import com.google.android.gms.ads.MobileAds;
import com.ironsource.adqualitysdk.sdk.i.ba;

/* JADX INFO: loaded from: classes7.dex */
public final class ft extends gl {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2097 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f2098 = 6392249388275632696L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2099;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static boolean m6785() {
        int i10 = f2097 + 25;
        f2099 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                Prode.m4831();
                throw null;
            }
            if (!Prode.m4831()) {
                Class.forName(m6786("\ua6f8ᴘ瀹ꚛ靏搤塚撖蹿깯䴆㷿\uf754욅ᘧਙ\udc36ᦤ｛\ue337ԑツ쟧롟櫵䯳郇酹叜戓禧榮뢽딲䋚䚱\ue197챎⬀ῖ쥾\ue76f", Drawable.resolveOpacity(0, 0)).intern());
                return true;
            }
            int i11 = f2097 + 75;
            f2099 = i11 % 128;
            if (i11 % 2 == 0) {
                return true;
            }
            throw null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6786(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2098, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2098));
                        h.f2262++;
                    } else {
                        str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final bg mo6787() {
        int i10 = f2099 + 39;
        f2097 = i10 % 128;
        if (i10 % 2 == 0) {
            m6785();
            throw null;
        }
        if (m6785()) {
            return new ba.a(mo6789());
        }
        ba baVar = new ba(mo6789());
        f2099 = (f2097 + 21) % 128;
        return baVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String mo6788() {
        int i10 = f2097 + 73;
        f2099 = i10 % 128;
        return m6786("\udb5dꔦ屇\udb3e⽱䡚冂켄\uf3daᙑ慸陭諱纻㩙ꆋꆓꆚ팥䢥碴裺\ueb99Ꮝᝐ\uf3cd벹㫫\u2e79\uda2d嗙숧씒ജ溾\ued26鰸瑟ݓ둙", i10 % 2 != 0 ? ViewConfiguration.getScrollBarSize() >>> 52 : ViewConfiguration.getScrollBarSize() >> 8).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String mo6789() {
        int i10 = f2099 + 47;
        f2097 = i10 % 128;
        String strIntern = m6786("캬孓झ컍턏ᴀ缙\ue1de\ue62e", i10 % 2 == 0 ? ViewConfiguration.getFadingEdgeLength() * 36 : ViewConfiguration.getFadingEdgeLength() >> 16).intern();
        int i11 = f2097 + 89;
        f2099 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 78 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Class mo6790() {
        int i10 = f2097 + 35;
        f2099 = i10 % 128;
        if (i10 % 2 == 0) {
            return MobileAds.class;
        }
        throw null;
    }
}
