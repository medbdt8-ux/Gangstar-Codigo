package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes7.dex */
final class e extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f30709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f30710d;

    e(r3.a aVar, String str, String str2) {
        super(aVar);
        this.f30709c = str2;
        this.f30710d = str;
    }

    private void i(StringBuilder sb2, int i10) {
        int iF = a().f(i10, 16);
        if (iF == 38400) {
            return;
        }
        sb2.append('(');
        sb2.append(this.f30709c);
        sb2.append(')');
        int i11 = iF % 32;
        int i12 = iF / 32;
        int i13 = (i12 % 12) + 1;
        int i14 = i12 / 12;
        if (i14 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i14);
        if (i13 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i13);
        if (i11 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i11);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.i
    protected void f(StringBuilder sb2, int i10) {
        sb2.append('(');
        sb2.append(this.f30710d);
        sb2.append(i10 / 100000);
        sb2.append(')');
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.i
    protected int g(int i10) {
        return i10 % 100000;
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder
    public String parseInformation() throws NotFoundException {
        if (b().getSize() != 84) {
            throw NotFoundException.getNotFoundInstance();
        }
        StringBuilder sb2 = new StringBuilder();
        d(sb2, 8);
        h(sb2, 48, 20);
        i(sb2, 68);
        return sb2.toString();
    }
}
