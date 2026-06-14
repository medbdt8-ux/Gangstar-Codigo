package j$.time.format;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class r implements InterfaceC4107f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j$.time.temporal.q f77116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f77117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f77118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile j f77119d;

    r(j$.time.temporal.q qVar, H h10, C c10) {
        this.f77116a = qVar;
        this.f77117b = h10;
        this.f77118c = c10;
    }

    @Override // j$.time.format.InterfaceC4107f
    public final boolean p(z zVar, StringBuilder sb2) {
        String strE;
        Long lE = zVar.e(this.f77116a);
        if (lE == null) {
            return false;
        }
        j$.time.chrono.m mVar = (j$.time.chrono.m) zVar.d().a(j$.time.temporal.r.a());
        if (mVar == null || mVar == j$.time.chrono.t.f77032d) {
            strE = this.f77118c.e(this.f77116a, lE.longValue(), this.f77117b, zVar.c());
        } else {
            strE = this.f77118c.d(mVar, this.f77116a, lE.longValue(), this.f77117b, zVar.c());
        }
        if (strE != null) {
            sb2.append(strE);
            return true;
        }
        if (this.f77119d == null) {
            this.f77119d = new j(this.f77116a, 1, 19, G.NORMAL);
        }
        return this.f77119d.p(zVar, sb2);
    }

    @Override // j$.time.format.InterfaceC4107f
    public final int r(w wVar, CharSequence charSequence, int i10) {
        Iterator itG;
        int length = charSequence.length();
        if (i10 < 0 || i10 > length) {
            throw new IndexOutOfBoundsException();
        }
        H h10 = wVar.l() ? this.f77117b : null;
        j$.time.chrono.m mVarH = wVar.h();
        C c10 = this.f77118c;
        j$.time.temporal.q qVar = this.f77116a;
        if (mVarH == null || mVarH == j$.time.chrono.t.f77032d) {
            itG = c10.g(qVar, h10, wVar.i());
        } else {
            itG = c10.f(mVarH, qVar, h10, wVar.i());
        }
        if (itG != null) {
            while (itG.hasNext()) {
                Map.Entry entry = (Map.Entry) itG.next();
                String str = (String) entry.getKey();
                if (wVar.s(str, 0, charSequence, i10, str.length())) {
                    return wVar.o(this.f77116a, ((Long) entry.getValue()).longValue(), i10, str.length() + i10);
                }
            }
            if (qVar == j$.time.temporal.a.ERA && !wVar.l()) {
                Iterator it = mVarH.D().iterator();
                while (it.hasNext()) {
                    String string = ((j$.time.chrono.n) it.next()).toString();
                    if (wVar.s(string, 0, charSequence, i10, string.length())) {
                        return wVar.o(this.f77116a, r1.p(), i10, string.length() + i10);
                    }
                }
            }
            if (wVar.l()) {
                return ~i10;
            }
        }
        if (this.f77119d == null) {
            this.f77119d = new j(this.f77116a, 1, 19, G.NORMAL);
        }
        return this.f77119d.r(wVar, charSequence, i10);
    }

    public final String toString() {
        H h10 = H.FULL;
        j$.time.temporal.q qVar = this.f77116a;
        H h11 = this.f77117b;
        if (h11 == h10) {
            return "Text(" + qVar + ")";
        }
        return "Text(" + qVar + "," + h11 + ")";
    }
}
