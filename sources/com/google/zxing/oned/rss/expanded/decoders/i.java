package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes7.dex */
abstract class i extends h {
    i(r3.a aVar) {
        super(aVar);
    }

    protected abstract void f(StringBuilder sb2, int i10);

    protected abstract int g(int i10);

    final void h(StringBuilder sb2, int i10, int i11) {
        int iF = a().f(i10, i11);
        f(sb2, iF);
        int iG = g(iF);
        int i12 = 100000;
        for (int i13 = 0; i13 < 5; i13++) {
            if (iG / i12 == 0) {
                sb2.append('0');
            }
            i12 /= 10;
        }
        sb2.append(iG);
    }
}
