package j$.time.chrono;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.tapjoy.TapjoyCacheKt;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;
import java.util.Objects;

/* JADX INFO: renamed from: j$.time.chrono.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4095e extends j$.time.temporal.l, j$.time.temporal.m, Comparable {
    InterfaceC4100j I(ZoneId zoneId);

    j$.time.l n();

    InterfaceC4092b o();

    default m f() {
        return o().f();
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    default InterfaceC4095e c(long j10, ChronoUnit chronoUnit) {
        return C4097g.r(f(), super.c(j10, chronoUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.g() || sVar == j$.time.temporal.r.f() || sVar == j$.time.temporal.r.d()) {
            return null;
        }
        if (sVar == j$.time.temporal.r.c()) {
            return n();
        }
        if (sVar == j$.time.temporal.r.a()) {
            return f();
        }
        if (sVar == j$.time.temporal.r.e()) {
            return ChronoUnit.NANOS;
        }
        return sVar.i(this);
    }

    @Override // j$.time.temporal.m
    default j$.time.temporal.l b(j$.time.temporal.l lVar) {
        return lVar.h(o().v(), j$.time.temporal.a.EPOCH_DAY).h(n().n0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default long b0(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        return ((o().v() * TapjoyCacheKt.DEFAULT_TIME_TO_LIVE) + ((long) n().o0())) - ((long) zoneOffset.e0());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a0 */
    default int compareTo(InterfaceC4095e interfaceC4095e) {
        int iCompareTo = o().compareTo(interfaceC4095e.o());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = n().compareTo(interfaceC4095e.n());
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        return ((AbstractC4091a) f()).s().compareTo(interfaceC4095e.f().s());
    }
}
