package s3;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f82412a;

    public c(a aVar) {
        this.f82412a = aVar;
    }

    private int[] a(b bVar) throws ReedSolomonException {
        int iF = bVar.f();
        if (iF == 1) {
            return new int[]{bVar.d(1)};
        }
        int[] iArr = new int[iF];
        int i10 = 0;
        for (int i11 = 1; i11 < this.f82412a.getSize() && i10 < iF; i11++) {
            if (bVar.c(i11) == 0) {
                iArr[i10] = this.f82412a.f(i11);
                i10++;
            }
        }
        if (i10 == iF) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    private int[] b(b bVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            int iF = this.f82412a.f(iArr[i10]);
            int iH = 1;
            for (int i11 = 0; i11 < length; i11++) {
                if (i10 != i11) {
                    int iH2 = this.f82412a.h(iArr[i11], iF);
                    iH = this.f82412a.h(iH, (iH2 & 1) == 0 ? iH2 | 1 : iH2 & (-2));
                }
            }
            iArr2[i10] = this.f82412a.h(bVar.c(iF), this.f82412a.f(iH));
            if (this.f82412a.getGeneratorBase() != 0) {
                iArr2[i10] = this.f82412a.h(iArr2[i10], iF);
            }
        }
        return iArr2;
    }

    private b[] c(b bVar, b bVar2, int i10) throws ReedSolomonException {
        if (bVar.f() < bVar2.f()) {
            bVar2 = bVar;
            bVar = bVar2;
        }
        b bVarE = this.f82412a.e();
        b bVarD = this.f82412a.d();
        do {
            b bVar3 = bVar2;
            bVar2 = bVar;
            bVar = bVar3;
            b bVar4 = bVarD;
            b bVar5 = bVarE;
            bVarE = bVar4;
            if (bVar.f() * 2 < i10) {
                int iD = bVarE.d(0);
                if (iD == 0) {
                    throw new ReedSolomonException("sigmaTilde(0) was zero");
                }
                int iF = this.f82412a.f(iD);
                return new b[]{bVarE.h(iF), bVar.h(iF)};
            }
            if (bVar.g()) {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
            b bVarE2 = this.f82412a.e();
            int iF2 = this.f82412a.f(bVar.d(bVar.f()));
            while (bVar2.f() >= bVar.f() && !bVar2.g()) {
                int iF3 = bVar2.f() - bVar.f();
                int iH = this.f82412a.h(bVar2.d(bVar2.f()), iF2);
                bVarE2 = bVarE2.a(this.f82412a.b(iF3, iH));
                bVar2 = bVar2.a(bVar.j(iF3, iH));
            }
            bVarD = bVarE2.i(bVarE).a(bVar5);
        } while (bVar2.f() < bVar.f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + bVar2 + ", rLast: " + bVar);
    }

    public void decode(int[] iArr, int i10) throws ReedSolomonException {
        decodeWithECCount(iArr, i10);
    }

    public int decodeWithECCount(int[] iArr, int i10) throws ReedSolomonException {
        b bVar = new b(this.f82412a, iArr);
        int[] iArr2 = new int[i10];
        boolean z10 = true;
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar = this.f82412a;
            int iC = bVar.c(aVar.c(aVar.getGeneratorBase() + i11));
            iArr2[(i10 - 1) - i11] = iC;
            if (iC != 0) {
                z10 = false;
            }
        }
        if (z10) {
            return 0;
        }
        b[] bVarArrC = c(this.f82412a.b(i10, 1), new b(this.f82412a, iArr2), i10);
        b bVar2 = bVarArrC[0];
        b bVar3 = bVarArrC[1];
        int[] iArrA = a(bVar2);
        int[] iArrB = b(bVar3, iArrA);
        for (int i12 = 0; i12 < iArrA.length; i12++) {
            int length = (iArr.length - 1) - this.f82412a.g(iArrA[i12]);
            if (length < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[length] = a.a(iArr[length], iArrB[i12]);
        }
        return iArrA.length;
    }
}
