package j$.time.temporal;

import j$.time.format.F;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
enum j implements q {
    JULIAN_DAY("JulianDay", 2440588),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", 40587),
    RATA_DIE("RataDie", 719163);

    private static final long serialVersionUID = -7501623920830201812L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient String f77203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient v f77204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient long f77205c;

    @Override // j$.time.temporal.q
    public final boolean W() {
        return true;
    }

    static {
        ChronoUnit chronoUnit = ChronoUnit.NANOS;
    }

    j(String str, long j10) {
        this.f77203a = str;
        this.f77204b = v.j((-365243219162L) + j10, 365241780471L + j10);
        this.f77205c = j10;
    }

    @Override // j$.time.temporal.q
    public final v C() {
        return this.f77204b;
    }

    @Override // j$.time.temporal.q
    public final v K(TemporalAccessor temporalAccessor) {
        if (!temporalAccessor.d(a.EPOCH_DAY)) {
            throw new j$.time.c("Unsupported field: " + this);
        }
        return this.f77204b;
    }

    @Override // j$.time.temporal.q
    public final boolean Z(TemporalAccessor temporalAccessor) {
        return temporalAccessor.d(a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final long r(TemporalAccessor temporalAccessor) {
        return temporalAccessor.e(a.EPOCH_DAY) + this.f77205c;
    }

    @Override // j$.time.temporal.q
    public final l p(l lVar, long j10) {
        if (!this.f77204b.i(j10)) {
            throw new j$.time.c("Invalid value: " + this.f77203a + " " + j10);
        }
        return lVar.h(Math.subtractExact(j10, this.f77205c), a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final TemporalAccessor V(HashMap map, TemporalAccessor temporalAccessor, F f10) {
        long jLongValue = ((Long) map.remove(this)).longValue();
        j$.time.chrono.m mVarG = j$.time.chrono.m.G(temporalAccessor);
        F f11 = F.LENIENT;
        long j10 = this.f77205c;
        if (f10 == f11) {
            return mVarG.q(Math.subtractExact(jLongValue, j10));
        }
        this.f77204b.b(jLongValue, this);
        return mVarG.q(jLongValue - j10);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f77203a;
    }
}
