package j$.time.format;

import androidx.work.WorkRequest;
import com.applovin.shadow.okhttp3.internal.connection.RealConnection;

/* JADX INFO: loaded from: classes2.dex */
class j implements InterfaceC4107f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final long[] f77088f = {0, 10, 100, 1000, WorkRequest.MIN_BACKOFF_MILLIS, 100000, 1000000, 10000000, 100000000, 1000000000, RealConnection.IDLE_CONNECTION_HEALTHY_NS};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j$.time.temporal.q f77089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f77090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f77091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G f77092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f77093e;

    long b(z zVar, long j10) {
        return j10;
    }

    j(j$.time.temporal.q qVar, int i10, int i11, G g10) {
        this.f77089a = qVar;
        this.f77090b = i10;
        this.f77091c = i11;
        this.f77092d = g10;
        this.f77093e = 0;
    }

    protected j(j$.time.temporal.q qVar, int i10, int i11, G g10, int i12) {
        this.f77089a = qVar;
        this.f77090b = i10;
        this.f77091c = i11;
        this.f77092d = g10;
        this.f77093e = i12;
    }

    j e() {
        if (this.f77093e == -1) {
            return this;
        }
        return new j(this.f77089a, this.f77090b, this.f77091c, this.f77092d, -1);
    }

    j f(int i10) {
        int i11 = this.f77093e + i10;
        return new j(this.f77089a, this.f77090b, this.f77091c, this.f77092d, i11);
    }

    @Override // j$.time.format.InterfaceC4107f
    public boolean p(z zVar, StringBuilder sb2) {
        j$.time.temporal.q qVar = this.f77089a;
        Long lE = zVar.e(qVar);
        if (lE == null) {
            return false;
        }
        long jB = b(zVar, lE.longValue());
        D dB = zVar.b();
        String string = jB == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jB));
        int length = string.length();
        int i10 = this.f77091c;
        if (length > i10) {
            throw new j$.time.c("Field " + qVar + " cannot be printed as the value " + jB + " exceeds the maximum print width of " + i10);
        }
        dB.getClass();
        int i11 = this.f77090b;
        G g10 = this.f77092d;
        if (jB >= 0) {
            int i12 = AbstractC4104c.f77081a[g10.ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    sb2.append('+');
                }
            } else if (i11 < 19 && jB >= f77088f[i11]) {
                sb2.append('+');
            }
        } else {
            int i13 = AbstractC4104c.f77081a[g10.ordinal()];
            if (i13 == 1 || i13 == 2 || i13 == 3) {
                sb2.append('-');
            } else if (i13 == 4) {
                throw new j$.time.c("Field " + qVar + " cannot be printed as the value " + jB + " cannot be negative according to the SignStyle");
            }
        }
        for (int i14 = 0; i14 < i11 - string.length(); i14++) {
            sb2.append('0');
        }
        sb2.append(string);
        return true;
    }

    boolean c(w wVar) {
        int i10 = this.f77093e;
        return i10 == -1 || (i10 > 0 && this.f77090b == this.f77091c && this.f77092d == G.NOT_NEGATIVE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x014d, code lost:
    
        return ~(r4 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x014e, code lost:
    
        if (r0 <= r8) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0151, code lost:
    
        return ~r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0152, code lost:
    
        if (r1 == null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x015a, code lost:
    
        if (r1.bitLength() <= 63) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x015c, code lost:
    
        r1 = r1.divide(java.math.BigInteger.TEN);
        r5 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0170, code lost:
    
        return d(r21, r1.longValue(), r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0179, code lost:
    
        return d(r21, r2, r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0101, code lost:
    
        r5 = r13;
        r1 = r16;
        r9 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010c, code lost:
    
        if (r0 == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x010e, code lost:
    
        if (r1 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0116, code lost:
    
        if (r1.equals(java.math.BigInteger.ZERO) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011c, code lost:
    
        if (r21.l() == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0121, code lost:
    
        return ~(r4 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0122, code lost:
    
        r1 = r1.negate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0126, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x012d, code lost:
    
        if (r9 != 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0133, code lost:
    
        if (r21.l() == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0137, code lost:
    
        return ~(r4 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0138, code lost:
    
        r2 = -r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x013c, code lost:
    
        if (r7 != j$.time.format.G.EXCEEDS_PAD) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0142, code lost:
    
        if (r21.l() == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0144, code lost:
    
        r0 = r5 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0146, code lost:
    
        if (r2 == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0148, code lost:
    
        if (r0 > r8) goto L84;
     */
    @Override // j$.time.format.InterfaceC4107f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int r(j$.time.format.w r21, java.lang.CharSequence r22, int r23) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.j.r(j$.time.format.w, java.lang.CharSequence, int):int");
    }

    int d(w wVar, long j10, int i10, int i11) {
        return wVar.o(this.f77089a, j10, i10, i11);
    }

    public String toString() {
        int i10 = this.f77091c;
        j$.time.temporal.q qVar = this.f77089a;
        G g10 = this.f77092d;
        int i11 = this.f77090b;
        if (i11 == 1 && i10 == 19 && g10 == G.NORMAL) {
            return "Value(" + qVar + ")";
        }
        if (i11 == i10 && g10 == G.NOT_NEGATIVE) {
            return "Value(" + qVar + "," + i11 + ")";
        }
        return "Value(" + qVar + "," + i11 + "," + i10 + "," + g10 + ")";
    }
}
