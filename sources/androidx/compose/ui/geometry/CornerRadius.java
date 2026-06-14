package androidx.compose.ui.geometry;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class CornerRadius {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long Zero = CornerRadiusKt.CornerRadius$default(0.0f, 0.0f, 2, null);
    private final long packedValue;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @Stable
        /* JADX INFO: renamed from: getZero-kKHJgLs$annotations, reason: not valid java name */
        public static /* synthetic */ void m1579getZerokKHJgLs$annotations() {
        }

        /* JADX INFO: renamed from: getZero-kKHJgLs, reason: not valid java name */
        public final long m1580getZerokKHJgLs() {
            return CornerRadius.Zero;
        }

        private Companion() {
        }
    }

    private /* synthetic */ CornerRadius(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ CornerRadius m1561boximpl(long j10) {
        return new CornerRadius(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m1562component1impl(long j10) {
        return m1570getXimpl(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m1563component2impl(long j10) {
        return m1571getYimpl(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1564constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-OHQCggk, reason: not valid java name */
    public static final long m1565copyOHQCggk(long j10, float f10, float f11) {
        return CornerRadiusKt.CornerRadius(f10, f11);
    }

    /* JADX INFO: renamed from: copy-OHQCggk$default, reason: not valid java name */
    public static /* synthetic */ long m1566copyOHQCggk$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m1570getXimpl(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m1571getYimpl(j10);
        }
        return m1565copyOHQCggk(j10, f10, f11);
    }

    @Stable
    /* JADX INFO: renamed from: div-Bz7bX_o, reason: not valid java name */
    public static final long m1567divBz7bX_o(long j10, float f10) {
        return CornerRadiusKt.CornerRadius(m1570getXimpl(j10) / f10, m1571getYimpl(j10) / f10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1568equalsimpl(long j10, Object obj) {
        return (obj instanceof CornerRadius) && j10 == ((CornerRadius) obj).m1578unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1569equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    @Stable
    public static /* synthetic */ void getX$annotations() {
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final float m1570getXimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    @Stable
    public static /* synthetic */ void getY$annotations() {
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final float m1571getYimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1572hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    @Stable
    /* JADX INFO: renamed from: minus-vF7b-mM, reason: not valid java name */
    public static final long m1573minusvF7bmM(long j10, long j11) {
        return CornerRadiusKt.CornerRadius(m1570getXimpl(j10) - m1570getXimpl(j11), m1571getYimpl(j10) - m1571getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: plus-vF7b-mM, reason: not valid java name */
    public static final long m1574plusvF7bmM(long j10, long j11) {
        return CornerRadiusKt.CornerRadius(m1570getXimpl(j10) + m1570getXimpl(j11), m1571getYimpl(j10) + m1571getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: times-Bz7bX_o, reason: not valid java name */
    public static final long m1575timesBz7bX_o(long j10, float f10) {
        return CornerRadiusKt.CornerRadius(m1570getXimpl(j10) * f10, m1571getYimpl(j10) * f10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1576toStringimpl(long j10) {
        if (m1570getXimpl(j10) == m1571getYimpl(j10)) {
            return "CornerRadius.circular(" + GeometryUtilsKt.toStringAsFixed(m1570getXimpl(j10), 1) + ')';
        }
        return "CornerRadius.elliptical(" + GeometryUtilsKt.toStringAsFixed(m1570getXimpl(j10), 1) + ", " + GeometryUtilsKt.toStringAsFixed(m1571getYimpl(j10), 1) + ')';
    }

    @Stable
    /* JADX INFO: renamed from: unaryMinus-kKHJgLs, reason: not valid java name */
    public static final long m1577unaryMinuskKHJgLs(long j10) {
        return CornerRadiusKt.CornerRadius(-m1570getXimpl(j10), -m1571getYimpl(j10));
    }

    public boolean equals(Object obj) {
        return m1568equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m1572hashCodeimpl(this.packedValue);
    }

    @NotNull
    public String toString() {
        return m1576toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m1578unboximpl() {
        return this.packedValue;
    }
}
