package j$.time.temporal;

import j$.time.ZoneId;
import j$.time.ZoneOffset;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements s, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77209a;

    public /* synthetic */ o(int i10) {
        this.f77209a = i10;
    }

    @Override // j$.time.temporal.m
    public l b(l lVar) {
        a aVar = a.DAY_OF_MONTH;
        return lVar.h(lVar.k(aVar).d(), aVar);
    }

    @Override // j$.time.temporal.s
    public Object i(TemporalAccessor temporalAccessor) {
        switch (this.f77209a) {
            case 1:
                return (ZoneId) temporalAccessor.a(r.f77210a);
            case 2:
                return (j$.time.chrono.m) temporalAccessor.a(r.f77211b);
            case 3:
                return (t) temporalAccessor.a(r.f77212c);
            case 4:
                a aVar = a.OFFSET_SECONDS;
                if (temporalAccessor.d(aVar)) {
                    return ZoneOffset.h0(temporalAccessor.g(aVar));
                }
                return null;
            case 5:
                ZoneId zoneId = (ZoneId) temporalAccessor.a(r.f77210a);
                return zoneId != null ? zoneId : (ZoneId) temporalAccessor.a(r.f77213d);
            case 6:
                a aVar2 = a.EPOCH_DAY;
                if (temporalAccessor.d(aVar2)) {
                    return j$.time.i.k0(temporalAccessor.e(aVar2));
                }
                return null;
            default:
                a aVar3 = a.NANO_OF_DAY;
                if (temporalAccessor.d(aVar3)) {
                    return j$.time.l.f0(temporalAccessor.e(aVar3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f77209a) {
            case 1:
                return "ZoneId";
            case 2:
                return "Chronology";
            case 3:
                return "Precision";
            case 4:
                return "ZoneOffset";
            case 5:
                return "Zone";
            case 6:
                return "LocalDate";
            case 7:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
