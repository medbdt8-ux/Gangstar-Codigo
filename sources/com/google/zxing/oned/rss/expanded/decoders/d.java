package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes7.dex */
final class d extends h {
    d(r3.a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder
    public String parseInformation() throws NotFoundException, FormatException {
        if (b().getSize() < 48) {
            throw NotFoundException.getNotFoundInstance();
        }
        StringBuilder sb2 = new StringBuilder();
        d(sb2, 8);
        int iF = a().f(48, 2);
        sb2.append("(393");
        sb2.append(iF);
        sb2.append(')');
        int iF2 = a().f(50, 10);
        if (iF2 / 100 == 0) {
            sb2.append('0');
        }
        if (iF2 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(iF2);
        sb2.append(a().c(60, null).b());
        return sb2.toString();
    }
}
