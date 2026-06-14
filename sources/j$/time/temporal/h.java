package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: loaded from: classes2.dex */
enum h implements t {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77197a;

    static {
        Duration duration = Duration.ZERO;
    }

    h(String str) {
        this.f77197a = str;
    }

    @Override // j$.time.temporal.t
    public final l p(l lVar, long j10) {
        int i10 = b.f77193a[ordinal()];
        if (i10 == 1) {
            return lVar.h(Math.addExact(lVar.g(r0), j10), i.f77200c);
        }
        if (i10 == 2) {
            return lVar.l(j10 / 4, ChronoUnit.YEARS).l((j10 % 4) * 3, ChronoUnit.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f77197a;
    }
}
