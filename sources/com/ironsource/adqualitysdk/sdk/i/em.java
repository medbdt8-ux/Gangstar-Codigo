package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes7.dex */
public abstract class em extends el {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f1980 = 4507914566512412603L;

    public em(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6754(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f1980);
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

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ｋ */
    final boolean mo6752(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6754("߸\udfbd뜛軠晈㷌ᗱ\ued09쓬鱉珍䮷⌝\ufae5툹", 55399 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern());
        sb2.append(str);
        sb2.append(m6754("ޛ鬍㹻텚瓇", 40152 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
        sb2.append(str2);
        throw new RuntimeException(sb2.toString());
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.el
    /* JADX INFO: renamed from: ﾒ */
    final boolean mo6753(Object obj, Object obj2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6754("߸\udfbd뜛軠晈㷌ᗱ\ued09쓬鱉珍䮷⌝\ufae5툹", (ViewConfiguration.getPressedStateDuration() >> 16) + 55399).intern());
        sb2.append(obj);
        sb2.append(m6754("ޛ鬍㹻텚瓇", 40151 - TextUtils.indexOf("", "", 0, 0)).intern());
        sb2.append(obj2);
        throw new RuntimeException(sb2.toString());
    }
}
