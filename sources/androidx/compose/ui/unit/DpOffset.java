package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class DpOffset {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long Unspecified;
    private static final long Zero;
    private final long packedValue;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-RKDOV3M, reason: not valid java name */
        public final long m4135getUnspecifiedRKDOV3M() {
            return DpOffset.Unspecified;
        }

        /* JADX INFO: renamed from: getZero-RKDOV3M, reason: not valid java name */
        public final long m4136getZeroRKDOV3M() {
            return DpOffset.Zero;
        }

        private Companion() {
        }
    }

    static {
        float f10 = 0;
        Zero = DpKt.m4086DpOffsetYgX7TsA(Dp.m4065constructorimpl(f10), Dp.m4065constructorimpl(f10));
        Dp.Companion companion = Dp.Companion;
        Unspecified = DpKt.m4086DpOffsetYgX7TsA(companion.m4085getUnspecifiedD9Ej5fM(), companion.m4085getUnspecifiedD9Ej5fM());
    }

    private /* synthetic */ DpOffset(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ DpOffset m4120boximpl(long j10) {
        return new DpOffset(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4121constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-tPigGR8, reason: not valid java name */
    public static final long m4122copytPigGR8(long j10, float f10, float f11) {
        return DpKt.m4086DpOffsetYgX7TsA(f10, f11);
    }

    /* JADX INFO: renamed from: copy-tPigGR8$default, reason: not valid java name */
    public static /* synthetic */ long m4123copytPigGR8$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m4126getXD9Ej5fM(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m4128getYD9Ej5fM(j10);
        }
        return m4122copytPigGR8(j10, f10, f11);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4124equalsimpl(long j10, Object obj) {
        return (obj instanceof DpOffset) && j10 == ((DpOffset) obj).m4134unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4125equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public static final float m4126getXD9Ej5fM(long j10) {
        if (j10 == Unspecified) {
            throw new IllegalStateException("DpOffset is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Dp.m4065constructorimpl(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    @Stable
    /* JADX INFO: renamed from: getX-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m4127getXD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public static final float m4128getYD9Ej5fM(long j10) {
        if (j10 == Unspecified) {
            throw new IllegalStateException("DpOffset is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Dp.m4065constructorimpl(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    @Stable
    /* JADX INFO: renamed from: getY-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m4129getYD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4130hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    @Stable
    /* JADX INFO: renamed from: minus-CB-Mgk4, reason: not valid java name */
    public static final long m4131minusCBMgk4(long j10, long j11) {
        return DpKt.m4086DpOffsetYgX7TsA(Dp.m4065constructorimpl(m4126getXD9Ej5fM(j10) - m4126getXD9Ej5fM(j11)), Dp.m4065constructorimpl(m4128getYD9Ej5fM(j10) - m4128getYD9Ej5fM(j11)));
    }

    @Stable
    /* JADX INFO: renamed from: plus-CB-Mgk4, reason: not valid java name */
    public static final long m4132plusCBMgk4(long j10, long j11) {
        return DpKt.m4086DpOffsetYgX7TsA(Dp.m4065constructorimpl(m4126getXD9Ej5fM(j10) + m4126getXD9Ej5fM(j11)), Dp.m4065constructorimpl(m4128getYD9Ej5fM(j10) + m4128getYD9Ej5fM(j11)));
    }

    @Stable
    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4133toStringimpl(long j10) {
        if (j10 == Companion.m4135getUnspecifiedRKDOV3M()) {
            return "DpOffset.Unspecified";
        }
        return '(' + ((Object) Dp.m4076toStringimpl(m4126getXD9Ej5fM(j10))) + ", " + ((Object) Dp.m4076toStringimpl(m4128getYD9Ej5fM(j10))) + ')';
    }

    public boolean equals(Object obj) {
        return m4124equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m4130hashCodeimpl(this.packedValue);
    }

    @Stable
    @NotNull
    public String toString() {
        return m4133toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m4134unboximpl() {
        return this.packedValue;
    }
}
