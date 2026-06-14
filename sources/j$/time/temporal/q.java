package j$.time.temporal;

import j$.time.format.F;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public interface q {
    v C();

    v K(TemporalAccessor temporalAccessor);

    boolean W();

    boolean Z(TemporalAccessor temporalAccessor);

    l p(l lVar, long j10);

    long r(TemporalAccessor temporalAccessor);

    default TemporalAccessor V(HashMap map, TemporalAccessor temporalAccessor, F f10) {
        return null;
    }
}
