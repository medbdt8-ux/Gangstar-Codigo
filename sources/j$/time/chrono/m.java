package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface m extends Comparable {
    InterfaceC4092b A(int i10, int i11);

    List D();

    boolean E(long j10);

    InterfaceC4092b H(int i10, int i11, int i12);

    InterfaceC4092b N();

    n Q(int i10);

    InterfaceC4092b S(Map map, j$.time.format.F f10);

    String U();

    j$.time.temporal.v X(j$.time.temporal.a aVar);

    boolean equals(Object obj);

    int hashCode();

    InterfaceC4092b q(long j10);

    String s();

    InterfaceC4092b t(TemporalAccessor temporalAccessor);

    String toString();

    int w(n nVar, int i10);

    InterfaceC4100j y(Instant instant, ZoneId zoneId);

    static m G(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        m mVar = (m) temporalAccessor.a(j$.time.temporal.r.a());
        t tVar = t.f77032d;
        if (mVar != null) {
            return mVar;
        }
        Objects.requireNonNull(tVar, "defaultObj");
        return tVar;
    }

    default InterfaceC4095e x(LocalDateTime localDateTime) {
        try {
            return t(localDateTime).M(j$.time.l.K(localDateTime));
        } catch (j$.time.c e10) {
            throw new j$.time.c("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + LocalDateTime.class, e10);
        }
    }
}
