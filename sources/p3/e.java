package p3;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final e f81534f = new e(f.f81540b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f81535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f81536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f81538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f81539e;

    private e(f fVar, int i10, int i11, int i12) {
        this.f81536b = fVar;
        this.f81535a = i10;
        this.f81537c = i11;
        this.f81538d = i12;
        this.f81539e = c(i11);
    }

    private static int c(int i10) {
        if (i10 > 62) {
            return 21;
        }
        if (i10 > 31) {
            return 20;
        }
        return i10 > 0 ? 10 : 0;
    }

    e a(int i10) {
        f fVarA = this.f81536b;
        int i11 = this.f81535a;
        int i12 = this.f81538d;
        if (i11 == 4 || i11 == 2) {
            int i13 = c.f81526d[i11][0];
            int i14 = 65535 & i13;
            int i15 = i13 >> 16;
            fVarA = fVarA.a(i14, i15);
            i12 += i15;
            i11 = 0;
        }
        int i16 = this.f81537c;
        e eVar = new e(fVarA, i11, i16 + 1, i12 + ((i16 == 0 || i16 == 31) ? 18 : i16 == 62 ? 9 : 8));
        return eVar.f81537c == 2078 ? eVar.d(i10 + 1) : eVar;
    }

    e b(int i10) {
        f fVarA;
        f fVar = j(4, 0).f81536b;
        int length = 3;
        if (i10 < 0) {
            fVarA = fVar.a(0, 3);
        } else {
            if (i10 > 999999) {
                throw new IllegalArgumentException("ECI code must be between 0 and 999999");
            }
            byte[] bytes = Integer.toString(i10).getBytes(StandardCharsets.ISO_8859_1);
            f fVarA2 = fVar.a(bytes.length, 3);
            for (byte b10 : bytes) {
                fVarA2 = fVarA2.a(b10 - 46, 4);
            }
            length = 3 + (bytes.length * 4);
            fVarA = fVarA2;
        }
        return new e(fVarA, this.f81535a, 0, this.f81538d + length);
    }

    e d(int i10) {
        int i11 = this.f81537c;
        return i11 == 0 ? this : new e(this.f81536b.b(i10 - i11, i11), this.f81535a, 0, this.f81538d);
    }

    int e() {
        return this.f81537c;
    }

    int f() {
        return this.f81538d;
    }

    int g() {
        return this.f81535a;
    }

    boolean h(e eVar) {
        int i10 = this.f81538d + (c.f81526d[this.f81535a][eVar.f81535a] >> 16);
        int i11 = this.f81537c;
        int i12 = eVar.f81537c;
        if (i11 < i12) {
            i10 += eVar.f81539e - this.f81539e;
        } else if (i11 > i12 && i12 > 0) {
            i10 += 10;
        }
        return i10 <= eVar.f81538d;
    }

    e i(int i10, int i11) {
        int i12 = this.f81538d;
        f fVarA = this.f81536b;
        int i13 = this.f81535a;
        if (i10 != i13) {
            int i14 = c.f81526d[i13][i10];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            fVarA = fVarA.a(i15, i16);
            i12 += i16;
        }
        int i17 = i10 == 2 ? 4 : 5;
        return new e(fVarA.a(i11, i17), i10, 0, i12 + i17);
    }

    e j(int i10, int i11) {
        f fVar = this.f81536b;
        int i12 = this.f81535a;
        int i13 = i12 == 2 ? 4 : 5;
        return new e(fVar.a(c.f81528f[i12][i10], i13).a(i11, 5), this.f81535a, 0, this.f81538d + i13 + 5);
    }

    r3.a k(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        for (f fVarC = d(bArr.length).f81536b; fVarC != null; fVarC = fVarC.c()) {
            arrayList.add(fVarC);
        }
        r3.a aVar = new r3.a();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((f) arrayList.get(size)).appendTo(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", c.f81525c[this.f81535a], Integer.valueOf(this.f81538d), Integer.valueOf(this.f81537c));
    }
}
