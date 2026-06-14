package com.google.zxing.oned;

import com.google.zxing.ReaderException;

/* JADX INFO: loaded from: classes7.dex */
final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f30698c = {1, 1, 2};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f30699a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f30700b = new q();

    r() {
    }

    com.google.zxing.f a(int i10, r3.a aVar, int i11) {
        int[] iArrI = s.i(aVar, i11, false, f30698c);
        try {
            return this.f30700b.b(i10, aVar, iArrI);
        } catch (ReaderException unused) {
            return this.f30699a.b(i10, aVar, iArrI);
        }
    }
}
