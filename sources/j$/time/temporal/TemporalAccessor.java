package j$.time.temporal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface TemporalAccessor {
    boolean d(q qVar);

    long e(q qVar);

    default v k(q qVar) {
        if (!(qVar instanceof a)) {
            Objects.requireNonNull(qVar, "field");
            return qVar.K(this);
        }
        if (d(qVar)) {
            return ((a) qVar).C();
        }
        throw new u(j$.time.d.a("Unsupported field: ", qVar));
    }

    default int g(q qVar) {
        v vVarK = k(qVar);
        if (!vVarK.h()) {
            throw new u("Invalid field " + qVar + " for get() method, use getLong() instead");
        }
        long jE = e(qVar);
        if (vVarK.i(jE)) {
            return (int) jE;
        }
        throw new j$.time.c("Invalid value for " + qVar + " (valid values " + vVarK + "): " + jE);
    }

    default Object a(s sVar) {
        if (sVar == r.f77210a || sVar == r.f77211b || sVar == r.f77212c) {
            return null;
        }
        return sVar.i(this);
    }
}
