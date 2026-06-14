package j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: renamed from: j$.time.format.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C4108g extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f77085g;

    C4108g(j$.time.temporal.a aVar, int i10, int i11, boolean z10) {
        this(aVar, i10, i11, z10, 0);
        Objects.requireNonNull(aVar, "field");
        if (!aVar.C().g()) {
            throw new IllegalArgumentException("Field must have a fixed set of values: " + aVar);
        }
        if (i10 < 0 || i10 > 9) {
            throw new IllegalArgumentException("Minimum width must be from 0 to 9 inclusive but was " + i10);
        }
        if (i11 < 1 || i11 > 9) {
            throw new IllegalArgumentException("Maximum width must be from 1 to 9 inclusive but was " + i11);
        }
        if (i11 >= i10) {
            return;
        }
        throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i11 + " < " + i10);
    }

    C4108g(j$.time.temporal.q qVar, int i10, int i11, boolean z10, int i12) {
        super(qVar, i10, i11, G.NOT_NEGATIVE, i12);
        this.f77085g = z10;
    }

    @Override // j$.time.format.j
    final j e() {
        if (this.f77093e == -1) {
            return this;
        }
        return new C4108g(this.f77089a, this.f77090b, this.f77091c, this.f77085g, -1);
    }

    @Override // j$.time.format.j
    final j f(int i10) {
        return new C4108g(this.f77089a, this.f77090b, this.f77091c, this.f77085g, this.f77093e + i10);
    }

    @Override // j$.time.format.j
    final boolean c(w wVar) {
        return wVar.l() && this.f77090b == this.f77091c && !this.f77085g;
    }

    @Override // j$.time.format.j, j$.time.format.InterfaceC4107f
    public final boolean p(z zVar, StringBuilder sb2) {
        j$.time.temporal.q qVar = this.f77089a;
        Long lE = zVar.e(qVar);
        if (lE == null) {
            return false;
        }
        D dB = zVar.b();
        long jLongValue = lE.longValue();
        j$.time.temporal.v vVarC = qVar.C();
        vVarC.b(jLongValue, qVar);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(vVarC.e());
        BigDecimal bigDecimalAdd = BigDecimal.valueOf(vVarC.d()).subtract(bigDecimalValueOf).add(BigDecimal.ONE);
        BigDecimal bigDecimalSubtract = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal bigDecimalDivide = bigDecimalSubtract.divide(bigDecimalAdd, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (bigDecimalDivide.compareTo(bigDecimal) != 0) {
            bigDecimal = bigDecimalDivide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalDivide.stripTrailingZeros();
        }
        int iScale = bigDecimal.scale();
        boolean z10 = this.f77085g;
        int i10 = this.f77090b;
        if (iScale != 0) {
            String strSubstring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i10), this.f77091c), roundingMode).toPlainString().substring(2);
            dB.getClass();
            if (z10) {
                sb2.append('.');
            }
            sb2.append(strSubstring);
            return true;
        }
        if (i10 <= 0) {
            return true;
        }
        if (z10) {
            dB.getClass();
            sb2.append('.');
        }
        for (int i11 = 0; i11 < i10; i11++) {
            dB.getClass();
            sb2.append('0');
        }
        return true;
    }

    @Override // j$.time.format.j, j$.time.format.InterfaceC4107f
    public final int r(w wVar, CharSequence charSequence, int i10) {
        int i11 = (wVar.l() || c(wVar)) ? this.f77090b : 0;
        int i12 = (wVar.l() || c(wVar)) ? this.f77091c : 9;
        int length = charSequence.length();
        if (i10 == length) {
            return i11 > 0 ? ~i10 : i10;
        }
        if (this.f77085g) {
            char cCharAt = charSequence.charAt(i10);
            wVar.g().getClass();
            if (cCharAt != '.') {
                return i11 > 0 ? ~i10 : i10;
            }
            i10++;
        }
        int i13 = i10;
        int i14 = i11 + i13;
        if (i14 > length) {
            return ~i13;
        }
        int iMin = Math.min(i12 + i13, length);
        int i15 = 0;
        int i16 = i13;
        while (true) {
            if (i16 >= iMin) {
                break;
            }
            int i17 = i16 + 1;
            int iA = wVar.g().a(charSequence.charAt(i16));
            if (iA >= 0) {
                i15 = (i15 * 10) + iA;
                i16 = i17;
            } else if (i17 < i14) {
                return ~i13;
            }
        }
        BigDecimal bigDecimalMovePointLeft = new BigDecimal(i15).movePointLeft(i16 - i13);
        j$.time.temporal.v vVarC = this.f77089a.C();
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(vVarC.e());
        return wVar.o(this.f77089a, bigDecimalMovePointLeft.multiply(BigDecimal.valueOf(vVarC.d()).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact(), i13, i16);
    }

    @Override // j$.time.format.j
    public final String toString() {
        return "Fraction(" + this.f77089a + "," + this.f77090b + "," + this.f77091c + (this.f77085g ? ",DecimalPoint" : "") + ")";
    }
}
