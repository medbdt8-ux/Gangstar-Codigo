package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import io.bidmachine.protobuf.ErrorReason;
import net.pubnative.lite.sdk.HyBid;

/* JADX INFO: loaded from: classes7.dex */
public final class gw extends gl {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2241 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2242 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f2243 = -3979038585467776564L;

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        bz bzVar = new bz(mo6789());
        int i10 = f2241 + 89;
        f2242 = i10 % 128;
        if (i10 % 2 != 0) {
            return bzVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2241 = (f2242 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        String strIntern = m6823("톢嬊쓾下אּ撖\uee7cᯗ蒵ฃ믻Ⓕ긍\udba5䕊츨箈\ue57a溔鮦Ԕ軸㯠ꔡ\u2efd塥씫亙", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 35492).intern();
        int i10 = f2241 + 101;
        f2242 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 21 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2241 = (f2242 + 5) % 128;
        String strIntern = m6823("톼臘肐\ua87f珑᪣∟췣镑", (ViewConfiguration.getFadingEdgeLength() >> 16) + 10399).intern();
        int i10 = f2242 + 25;
        f2241 = i10 % 128;
        if (i10 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = (f2242 + 109) % 128;
        f2241 = i10;
        int i11 = i10 + 47;
        f2242 = i11 % 128;
        if (i11 % 2 != 0) {
            return HyBid.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6823(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2243);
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
