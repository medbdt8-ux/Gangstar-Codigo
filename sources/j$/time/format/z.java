package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.InterfaceC4092b;
import j$.time.temporal.TemporalAccessor;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TemporalAccessor f77149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DateTimeFormatter f77150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f77151c;

    z(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        j$.time.chrono.m mVarB = dateTimeFormatter.b();
        if (mVarB != null) {
            j$.time.chrono.m mVar = (j$.time.chrono.m) temporalAccessor.a(j$.time.temporal.r.a());
            ZoneId zoneId = (ZoneId) temporalAccessor.a(j$.time.temporal.r.g());
            InterfaceC4092b interfaceC4092bT = null;
            mVarB = Objects.equals(mVarB, mVar) ? null : mVarB;
            if (mVarB != null) {
                j$.time.chrono.m mVar2 = mVarB != null ? mVarB : mVar;
                if (mVarB != null) {
                    if (temporalAccessor.d(j$.time.temporal.a.EPOCH_DAY)) {
                        interfaceC4092bT = mVar2.t(temporalAccessor);
                    } else if (mVarB != j$.time.chrono.t.f77032d || mVar != null) {
                        for (j$.time.temporal.a aVar : j$.time.temporal.a.values()) {
                            if (aVar.W() && temporalAccessor.d(aVar)) {
                                throw new j$.time.c("Unable to apply override chronology '" + mVarB + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + temporalAccessor);
                            }
                        }
                    }
                }
                temporalAccessor = new y(interfaceC4092bT, temporalAccessor, mVar2, zoneId);
            }
        }
        this.f77149a = temporalAccessor;
        this.f77150b = dateTimeFormatter;
    }

    final TemporalAccessor d() {
        return this.f77149a;
    }

    final Locale c() {
        return this.f77150b.d();
    }

    final D b() {
        return this.f77150b.c();
    }

    final void g() {
        this.f77151c++;
    }

    final void a() {
        this.f77151c--;
    }

    final Object f(j$.time.temporal.s sVar) {
        TemporalAccessor temporalAccessor = this.f77149a;
        Object objA = temporalAccessor.a(sVar);
        if (objA != null || this.f77151c != 0) {
            return objA;
        }
        throw new j$.time.c("Unable to extract " + sVar + " from temporal " + temporalAccessor);
    }

    final Long e(j$.time.temporal.q qVar) {
        int i10 = this.f77151c;
        TemporalAccessor temporalAccessor = this.f77149a;
        if (i10 <= 0 || temporalAccessor.d(qVar)) {
            return Long.valueOf(temporalAccessor.e(qVar));
        }
        return null;
    }

    public final String toString() {
        return this.f77149a.toString();
    }
}
