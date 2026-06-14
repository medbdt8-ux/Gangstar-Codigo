package j$.time.temporal;

import com.tapjoy.TapjoyCacheKt;
import j$.time.Duration;

/* JADX INFO: loaded from: classes2.dex */
public enum ChronoUnit implements t {
    NANOS("Nanos", Duration.C(1)),
    MICROS("Micros", Duration.C(1000)),
    MILLIS("Millis", Duration.C(1000000)),
    SECONDS("Seconds", Duration.K(1)),
    MINUTES("Minutes", Duration.K(60)),
    HOURS("Hours", Duration.K(3600)),
    HALF_DAYS("HalfDays", Duration.K(43200)),
    DAYS("Days", Duration.K(TapjoyCacheKt.DEFAULT_TIME_TO_LIVE)),
    WEEKS("Weeks", Duration.K(604800)),
    MONTHS("Months", Duration.K(2629746)),
    YEARS("Years", Duration.K(31556952)),
    DECADES("Decades", Duration.K(315569520)),
    CENTURIES("Centuries", Duration.K(3155695200L)),
    MILLENNIA("Millennia", Duration.K(31556952000L)),
    ERAS("Eras", Duration.K(31556952000000000L)),
    FOREVER("Forever", Duration.V(Long.MAX_VALUE, 999999999));


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Duration f77189b;

    ChronoUnit(String str, Duration duration) {
        this.f77188a = str;
        this.f77189b = duration;
    }

    public Duration getDuration() {
        return this.f77189b;
    }

    @Override // j$.time.temporal.t
    public final l p(l lVar, long j10) {
        return lVar.l(j10, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f77188a;
    }
}
