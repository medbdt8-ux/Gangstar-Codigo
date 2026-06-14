package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class Velocity {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long Zero = VelocityKt.Velocity(0.0f, 0.0f);
    private final long packedValue;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @Stable
        /* JADX INFO: renamed from: getZero-9UxMQ8M$annotations, reason: not valid java name */
        public static /* synthetic */ void m4300getZero9UxMQ8M$annotations() {
        }

        /* JADX INFO: renamed from: getZero-9UxMQ8M, reason: not valid java name */
        public final long m4301getZero9UxMQ8M() {
            return Velocity.Zero;
        }

        private Companion() {
        }
    }

    private /* synthetic */ Velocity(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Velocity m4281boximpl(long j10) {
        return new Velocity(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m4282component1impl(long j10) {
        return m4290getXimpl(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m4283component2impl(long j10) {
        return m4291getYimpl(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4284constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-OhffZ5M, reason: not valid java name */
    public static final long m4285copyOhffZ5M(long j10, float f10, float f11) {
        return VelocityKt.Velocity(f10, f11);
    }

    /* JADX INFO: renamed from: copy-OhffZ5M$default, reason: not valid java name */
    public static /* synthetic */ long m4286copyOhffZ5M$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m4290getXimpl(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m4291getYimpl(j10);
        }
        return m4285copyOhffZ5M(j10, f10, f11);
    }

    @Stable
    /* JADX INFO: renamed from: div-adjELrA, reason: not valid java name */
    public static final long m4287divadjELrA(long j10, float f10) {
        return VelocityKt.Velocity(m4290getXimpl(j10) / f10, m4291getYimpl(j10) / f10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4288equalsimpl(long j10, Object obj) {
        return (obj instanceof Velocity) && j10 == ((Velocity) obj).m4299unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4289equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    @Stable
    public static /* synthetic */ void getX$annotations() {
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final float m4290getXimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    @Stable
    public static /* synthetic */ void getY$annotations() {
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final float m4291getYimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4292hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    @Stable
    /* JADX INFO: renamed from: minus-AH228Gc, reason: not valid java name */
    public static final long m4293minusAH228Gc(long j10, long j11) {
        return VelocityKt.Velocity(m4290getXimpl(j10) - m4290getXimpl(j11), m4291getYimpl(j10) - m4291getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: plus-AH228Gc, reason: not valid java name */
    public static final long m4294plusAH228Gc(long j10, long j11) {
        return VelocityKt.Velocity(m4290getXimpl(j10) + m4290getXimpl(j11), m4291getYimpl(j10) + m4291getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: rem-adjELrA, reason: not valid java name */
    public static final long m4295remadjELrA(long j10, float f10) {
        return VelocityKt.Velocity(m4290getXimpl(j10) % f10, m4291getYimpl(j10) % f10);
    }

    @Stable
    /* JADX INFO: renamed from: times-adjELrA, reason: not valid java name */
    public static final long m4296timesadjELrA(long j10, float f10) {
        return VelocityKt.Velocity(m4290getXimpl(j10) * f10, m4291getYimpl(j10) * f10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4297toStringimpl(long j10) {
        return '(' + m4290getXimpl(j10) + ", " + m4291getYimpl(j10) + ") px/sec";
    }

    @Stable
    /* JADX INFO: renamed from: unaryMinus-9UxMQ8M, reason: not valid java name */
    public static final long m4298unaryMinus9UxMQ8M(long j10) {
        return VelocityKt.Velocity(-m4290getXimpl(j10), -m4291getYimpl(j10));
    }

    public boolean equals(Object obj) {
        return m4288equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m4292hashCodeimpl(this.packedValue);
    }

    @NotNull
    public String toString() {
        return m4297toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m4299unboximpl() {
        return this.packedValue;
    }
}
