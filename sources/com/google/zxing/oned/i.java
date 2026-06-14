package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends t {
    @Override // com.google.zxing.oned.n
    protected Collection c() {
        return Collections.singleton(BarcodeFormat.EAN_13);
    }

    @Override // com.google.zxing.oned.n
    public boolean[] encode(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + s.m(str);
            } catch (FormatException e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            if (length != 13) {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got " + length);
            }
            try {
                if (!s.e(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        n.b(str);
        int i10 = h.f30684j[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iA = n.a(zArr, 0, s.f30729d, true);
        for (int i11 = 1; i11 <= 6; i11++) {
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (((i10 >> (6 - i11)) & 1) == 1) {
                iDigit += 10;
            }
            iA += n.a(zArr, iA, s.f30733h[iDigit], false);
        }
        int iA2 = iA + n.a(zArr, iA, s.f30730e, false);
        for (int i12 = 7; i12 <= 12; i12++) {
            iA2 += n.a(zArr, iA2, s.f30732g[Character.digit(str.charAt(i12), 10)], true);
        }
        n.a(zArr, iA2, s.f30729d, true);
        return zArr;
    }
}
