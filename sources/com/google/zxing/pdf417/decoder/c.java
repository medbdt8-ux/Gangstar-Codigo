package com.google.zxing.pdf417.decoder;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes7.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BitMatrix f30757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ResultPoint f30758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ResultPoint f30759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ResultPoint f30760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ResultPoint f30761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f30762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f30763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f30764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f30765i;

    c(BitMatrix bitMatrix, ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3, ResultPoint resultPoint4) throws NotFoundException {
        boolean z10 = resultPoint == null || resultPoint2 == null;
        boolean z11 = resultPoint3 == null || resultPoint4 == null;
        if (z10 && z11) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z10) {
            resultPoint = new ResultPoint(0.0f, resultPoint3.getY());
            resultPoint2 = new ResultPoint(0.0f, resultPoint4.getY());
        } else if (z11) {
            resultPoint3 = new ResultPoint(bitMatrix.getWidth() - 1, resultPoint.getY());
            resultPoint4 = new ResultPoint(bitMatrix.getWidth() - 1, resultPoint2.getY());
        }
        this.f30757a = bitMatrix;
        this.f30758b = resultPoint;
        this.f30759c = resultPoint2;
        this.f30760d = resultPoint3;
        this.f30761e = resultPoint4;
        this.f30762f = (int) Math.min(resultPoint.getX(), resultPoint2.getX());
        this.f30763g = (int) Math.max(resultPoint3.getX(), resultPoint4.getX());
        this.f30764h = (int) Math.min(resultPoint.getY(), resultPoint3.getY());
        this.f30765i = (int) Math.max(resultPoint2.getY(), resultPoint4.getY());
    }

    static c j(c cVar, c cVar2) {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new c(cVar.f30757a, cVar.f30758b, cVar.f30759c, cVar2.f30760d, cVar2.f30761e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    com.google.zxing.pdf417.decoder.c a(int r13, int r14, boolean r15) {
        /*
            r12 = this;
            com.google.zxing.ResultPoint r0 = r12.f30758b
            com.google.zxing.ResultPoint r1 = r12.f30759c
            com.google.zxing.ResultPoint r2 = r12.f30760d
            com.google.zxing.ResultPoint r3 = r12.f30761e
            if (r13 <= 0) goto L2a
            if (r15 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r2
        Lf:
            float r5 = r4.getY()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L18
            r5 = 0
        L18:
            com.google.zxing.ResultPoint r13 = new com.google.zxing.ResultPoint
            float r4 = r4.getX()
            float r5 = (float) r5
            r13.<init>(r4, r5)
            if (r15 == 0) goto L27
            r8 = r13
        L25:
            r10 = r2
            goto L2c
        L27:
            r10 = r13
            r8 = r0
            goto L2c
        L2a:
            r8 = r0
            goto L25
        L2c:
            if (r14 <= 0) goto L5d
            if (r15 == 0) goto L33
            com.google.zxing.ResultPoint r13 = r12.f30759c
            goto L35
        L33:
            com.google.zxing.ResultPoint r13 = r12.f30761e
        L35:
            float r0 = r13.getY()
            int r0 = (int) r0
            int r0 = r0 + r14
            com.google.zxing.common.BitMatrix r14 = r12.f30757a
            int r14 = r14.getHeight()
            if (r0 < r14) goto L4b
            com.google.zxing.common.BitMatrix r14 = r12.f30757a
            int r14 = r14.getHeight()
            int r0 = r14 + (-1)
        L4b:
            com.google.zxing.ResultPoint r14 = new com.google.zxing.ResultPoint
            float r13 = r13.getX()
            float r0 = (float) r0
            r14.<init>(r13, r0)
            if (r15 == 0) goto L5a
            r9 = r14
        L58:
            r11 = r3
            goto L5f
        L5a:
            r11 = r14
            r9 = r1
            goto L5f
        L5d:
            r9 = r1
            goto L58
        L5f:
            com.google.zxing.pdf417.decoder.c r13 = new com.google.zxing.pdf417.decoder.c
            com.google.zxing.common.BitMatrix r7 = r12.f30757a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.c.a(int, int, boolean):com.google.zxing.pdf417.decoder.c");
    }

    ResultPoint b() {
        return this.f30759c;
    }

    ResultPoint c() {
        return this.f30761e;
    }

    int d() {
        return this.f30763g;
    }

    int e() {
        return this.f30765i;
    }

    int f() {
        return this.f30762f;
    }

    int g() {
        return this.f30764h;
    }

    ResultPoint h() {
        return this.f30758b;
    }

    ResultPoint i() {
        return this.f30760d;
    }

    c(c cVar) {
        this.f30757a = cVar.f30757a;
        this.f30758b = cVar.f30758b;
        this.f30759c = cVar.f30759c;
        this.f30760d = cVar.f30760d;
        this.f30761e = cVar.f30761e;
        this.f30762f = cVar.f30762f;
        this.f30763g = cVar.f30763g;
        this.f30764h = cVar.f30764h;
        this.f30765i = cVar.f30765i;
    }
}
