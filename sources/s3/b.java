package s3;

/* JADX INFO: loaded from: classes7.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f82410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f82411b;

    b(a aVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f82410a = aVar;
        int length = iArr.length;
        int i10 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f82411b = iArr;
            return;
        }
        while (i10 < length && iArr[i10] == 0) {
            i10++;
        }
        if (i10 == length) {
            this.f82411b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i10];
        this.f82411b = iArr2;
        System.arraycopy(iArr, i10, iArr2, 0, iArr2.length);
    }

    b a(b bVar) {
        if (!this.f82410a.equals(bVar.f82410a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (g()) {
            return bVar;
        }
        if (bVar.g()) {
            return this;
        }
        int[] iArr = this.f82411b;
        int[] iArr2 = bVar.f82411b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i10 = length; i10 < iArr.length; i10++) {
            iArr3[i10] = a.a(iArr2[i10 - length], iArr[i10]);
        }
        return new b(this.f82410a, iArr3);
    }

    b[] b(b bVar) {
        if (!this.f82410a.equals(bVar.f82410a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (bVar.g()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        b bVarE = this.f82410a.e();
        int iF = this.f82410a.f(bVar.d(bVar.f()));
        b bVarA = this;
        while (bVarA.f() >= bVar.f() && !bVarA.g()) {
            int iF2 = bVarA.f() - bVar.f();
            int iH = this.f82410a.h(bVarA.d(bVarA.f()), iF);
            b bVarJ = bVar.j(iF2, iH);
            bVarE = bVarE.a(this.f82410a.b(iF2, iH));
            bVarA = bVarA.a(bVarJ);
        }
        return new b[]{bVarE, bVarA};
    }

    int c(int i10) {
        if (i10 == 0) {
            return d(0);
        }
        if (i10 == 1) {
            int iA = 0;
            for (int i11 : this.f82411b) {
                iA = a.a(iA, i11);
            }
            return iA;
        }
        int[] iArr = this.f82411b;
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i12 = 1; i12 < length; i12++) {
            iA2 = a.a(this.f82410a.h(i10, iA2), this.f82411b[i12]);
        }
        return iA2;
    }

    int d(int i10) {
        return this.f82411b[(r0.length - 1) - i10];
    }

    int[] e() {
        return this.f82411b;
    }

    int f() {
        return this.f82411b.length - 1;
    }

    boolean g() {
        return this.f82411b[0] == 0;
    }

    b h(int i10) {
        if (i10 == 0) {
            return this.f82410a.e();
        }
        if (i10 == 1) {
            return this;
        }
        int length = this.f82411b.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = this.f82410a.h(this.f82411b[i11], i10);
        }
        return new b(this.f82410a, iArr);
    }

    b i(b bVar) {
        if (!this.f82410a.equals(bVar.f82410a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (g() || bVar.g()) {
            return this.f82410a.e();
        }
        int[] iArr = this.f82411b;
        int length = iArr.length;
        int[] iArr2 = bVar.f82411b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            for (int i12 = 0; i12 < length2; i12++) {
                int i13 = i10 + i12;
                iArr3[i13] = a.a(iArr3[i13], this.f82410a.h(i11, iArr2[i12]));
            }
        }
        return new b(this.f82410a, iArr3);
    }

    b j(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f82410a.e();
        }
        int length = this.f82411b.length;
        int[] iArr = new int[i10 + length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.f82410a.h(this.f82411b[i12], i11);
        }
        return new b(this.f82410a, iArr);
    }

    public String toString() {
        if (g()) {
            return "0";
        }
        StringBuilder sb2 = new StringBuilder(f() * 8);
        for (int iF = f(); iF >= 0; iF--) {
            int iD = d(iF);
            if (iD != 0) {
                if (iD < 0) {
                    if (iF == f()) {
                        sb2.append("-");
                    } else {
                        sb2.append(" - ");
                    }
                    iD = -iD;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iF == 0 || iD != 1) {
                    int iG = this.f82410a.g(iD);
                    if (iG == 0) {
                        sb2.append('1');
                    } else if (iG == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(iG);
                    }
                }
                if (iF != 0) {
                    if (iF == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iF);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
