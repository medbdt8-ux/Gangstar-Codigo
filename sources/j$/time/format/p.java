package j$.time.format;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
final class p extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final j$.time.i f77113h = j$.time.i.i0(2000, 1, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j$.time.i f77114g;

    /* synthetic */ p(j$.time.temporal.q qVar, j$.time.i iVar, int i10) {
        this(qVar, 2, 2, iVar, i10);
    }

    p(j$.time.temporal.q qVar, j$.time.i iVar) {
        this(qVar, 2, 2, iVar, 0);
        if (iVar == null) {
            long j10 = 0;
            if (!qVar.C().i(j10)) {
                throw new IllegalArgumentException("The base value must be within the range of the field");
            }
            if (j10 + j.f77088f[2] > 2147483647L) {
                throw new j$.time.c("Unable to add printer-parser as the range exceeds the capacity of an int");
            }
        }
    }

    private p(j$.time.temporal.q qVar, int i10, int i11, j$.time.i iVar, int i12) {
        super(qVar, i10, i11, G.NOT_NEGATIVE, i12);
        this.f77114g = iVar;
    }

    @Override // j$.time.format.j
    final long b(z zVar, long j10) {
        long jAbs = Math.abs(j10);
        j$.time.i iVar = this.f77114g;
        long jG = iVar != null ? j$.time.chrono.m.G(zVar.d()).t(iVar).g(this.f77089a) : 0;
        long[] jArr = j.f77088f;
        if (j10 >= jG) {
            long j11 = jArr[this.f77090b];
            if (j10 < jG + j11) {
                return jAbs % j11;
            }
        }
        return jAbs % jArr[this.f77091c];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [j$.time.format.o] */
    @Override // j$.time.format.j
    final int d(final w wVar, final long j10, final int i10, final int i11) {
        int iG;
        j$.time.i iVar = this.f77114g;
        if (iVar != null) {
            iG = wVar.h().t(iVar).g(this.f77089a);
            wVar.a(new Consumer() { // from class: j$.time.format.o
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f77108a.d(wVar, j10, i10, i11);
                }
            });
        } else {
            iG = 0;
        }
        int i12 = i11 - i10;
        int i13 = this.f77090b;
        if (i12 == i13 && j10 >= 0) {
            long j11 = j.f77088f[i13];
            long j12 = iG;
            long j13 = j12 - (j12 % j11);
            j10 = iG > 0 ? j13 + j10 : j13 - j10;
            if (j10 < j12) {
                j10 += j11;
            }
        }
        return wVar.o(this.f77089a, j10, i10, i11);
    }

    @Override // j$.time.format.j
    final j e() {
        if (this.f77093e == -1) {
            return this;
        }
        return new p(this.f77089a, this.f77090b, this.f77091c, this.f77114g, -1);
    }

    @Override // j$.time.format.j
    final j f(int i10) {
        int i11 = this.f77093e + i10;
        return new p(this.f77089a, this.f77090b, this.f77091c, this.f77114g, i11);
    }

    @Override // j$.time.format.j
    final boolean c(w wVar) {
        if (wVar.l()) {
            return super.c(wVar);
        }
        return false;
    }

    @Override // j$.time.format.j
    public final String toString() {
        j$.time.i iVar = this.f77114g;
        return "ReducedValue(" + this.f77089a + "," + this.f77090b + "," + this.f77091c + "," + (iVar != null ? iVar : 0) + ")";
    }
}
