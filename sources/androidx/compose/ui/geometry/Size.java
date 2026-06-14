package androidx.compose.ui.geometry;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class Size {
    private final long packedValue;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long Zero = SizeKt.Size(0.0f, 0.0f);
    private static final long Unspecified = SizeKt.Size(Float.NaN, Float.NaN);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @Stable
        /* JADX INFO: renamed from: getUnspecified-NH-jbRc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1670getUnspecifiedNHjbRc$annotations() {
        }

        @Stable
        /* JADX INFO: renamed from: getZero-NH-jbRc$annotations, reason: not valid java name */
        public static /* synthetic */ void m1671getZeroNHjbRc$annotations() {
        }

        /* JADX INFO: renamed from: getUnspecified-NH-jbRc, reason: not valid java name */
        public final long m1672getUnspecifiedNHjbRc() {
            return Size.Unspecified;
        }

        /* JADX INFO: renamed from: getZero-NH-jbRc, reason: not valid java name */
        public final long m1673getZeroNHjbRc() {
            return Size.Zero;
        }

        private Companion() {
        }
    }

    private /* synthetic */ Size(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Size m1652boximpl(long j10) {
        return new Size(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m1653component1impl(long j10) {
        return m1664getWidthimpl(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m1654component2impl(long j10) {
        return m1661getHeightimpl(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1655constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-xjbvk4A, reason: not valid java name */
    public static final long m1656copyxjbvk4A(long j10, float f10, float f11) {
        return SizeKt.Size(f10, f11);
    }

    /* JADX INFO: renamed from: copy-xjbvk4A$default, reason: not valid java name */
    public static /* synthetic */ long m1657copyxjbvk4A$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m1664getWidthimpl(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m1661getHeightimpl(j10);
        }
        return m1656copyxjbvk4A(j10, f10, f11);
    }

    @Stable
    /* JADX INFO: renamed from: div-7Ah8Wj8, reason: not valid java name */
    public static final long m1658div7Ah8Wj8(long j10, float f10) {
        return SizeKt.Size(m1664getWidthimpl(j10) / f10, m1661getHeightimpl(j10) / f10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1659equalsimpl(long j10, Object obj) {
        return (obj instanceof Size) && j10 == ((Size) obj).m1669unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1660equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    @Stable
    public static /* synthetic */ void getHeight$annotations() {
    }

    /* JADX INFO: renamed from: getHeight-impl, reason: not valid java name */
    public static final float m1661getHeightimpl(long j10) {
        if (j10 == Unspecified) {
            throw new IllegalStateException("Size is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    @Stable
    public static /* synthetic */ void getMaxDimension$annotations() {
    }

    /* JADX INFO: renamed from: getMaxDimension-impl, reason: not valid java name */
    public static final float m1662getMaxDimensionimpl(long j10) {
        return Math.max(Math.abs(m1664getWidthimpl(j10)), Math.abs(m1661getHeightimpl(j10)));
    }

    @Stable
    public static /* synthetic */ void getMinDimension$annotations() {
    }

    /* JADX INFO: renamed from: getMinDimension-impl, reason: not valid java name */
    public static final float m1663getMinDimensionimpl(long j10) {
        return Math.min(Math.abs(m1664getWidthimpl(j10)), Math.abs(m1661getHeightimpl(j10)));
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    @Stable
    public static /* synthetic */ void getWidth$annotations() {
    }

    /* JADX INFO: renamed from: getWidth-impl, reason: not valid java name */
    public static final float m1664getWidthimpl(long j10) {
        if (j10 == Unspecified) {
            throw new IllegalStateException("Size is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1665hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    @Stable
    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static final boolean m1666isEmptyimpl(long j10) {
        return m1664getWidthimpl(j10) <= 0.0f || m1661getHeightimpl(j10) <= 0.0f;
    }

    @Stable
    /* JADX INFO: renamed from: times-7Ah8Wj8, reason: not valid java name */
    public static final long m1667times7Ah8Wj8(long j10, float f10) {
        return SizeKt.Size(m1664getWidthimpl(j10) * f10, m1661getHeightimpl(j10) * f10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1668toStringimpl(long j10) {
        if (j10 == Companion.m1672getUnspecifiedNHjbRc()) {
            return "Size.Unspecified";
        }
        return "Size(" + GeometryUtilsKt.toStringAsFixed(m1664getWidthimpl(j10), 1) + ", " + GeometryUtilsKt.toStringAsFixed(m1661getHeightimpl(j10), 1) + ')';
    }

    public boolean equals(Object obj) {
        return m1659equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m1665hashCodeimpl(this.packedValue);
    }

    @NotNull
    public String toString() {
        return m1668toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m1669unboximpl() {
        return this.packedValue;
    }
}
