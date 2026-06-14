package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends t {
    @Override // com.google.zxing.oned.n
    protected Collection c() {
        return Collections.singleton(BarcodeFormat.EAN_8);
    }

    @Override // com.google.zxing.oned.n
    public boolean[] encode(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + s.m(str);
            } catch (FormatException e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            if (length != 8) {
                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got " + length);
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
        boolean[] zArr = new boolean[67];
        int iA = n.a(zArr, 0, s.f30729d, true);
        for (int i10 = 0; i10 <= 3; i10++) {
            iA += n.a(zArr, iA, s.f30732g[Character.digit(str.charAt(i10), 10)], false);
        }
        int iA2 = iA + n.a(zArr, iA, s.f30730e, false);
        for (int i11 = 4; i11 <= 7; i11++) {
            iA2 += n.a(zArr, iA2, s.f30732g[Character.digit(str.charAt(i11), 10)], true);
        }
        n.a(zArr, iA2, s.f30729d, true);
        return zArr;
    }
}
