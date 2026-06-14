package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

/* JADX INFO: loaded from: classes7.dex */
final class n extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30718c;

    n(int i10, int i11, int i12) throws FormatException {
        super(i10);
        if (i11 < 0 || i11 > 10 || i12 < 0 || i12 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.f30717b = i11;
        this.f30718c = i12;
    }

    int b() {
        return this.f30717b;
    }

    int c() {
        return this.f30718c;
    }

    boolean d() {
        return this.f30717b == 10;
    }

    boolean e() {
        return this.f30718c == 10;
    }
}
