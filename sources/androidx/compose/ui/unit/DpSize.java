package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class DpSize {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long Unspecified;
    private static final long Zero;
    private final long packedValue;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-MYxV2XQ, reason: not valid java name */
        public final long m4172getUnspecifiedMYxV2XQ() {
            return DpSize.Unspecified;
        }

        /* JADX INFO: renamed from: getZero-MYxV2XQ, reason: not valid java name */
        public final long m4173getZeroMYxV2XQ() {
            return DpSize.Zero;
        }

        private Companion() {
        }
    }

    static {
        float f10 = 0;
        Zero = DpKt.m4087DpSizeYgX7TsA(Dp.m4065constructorimpl(f10), Dp.m4065constructorimpl(f10));
        Dp.Companion companion = Dp.Companion;
        Unspecified = DpKt.m4087DpSizeYgX7TsA(companion.m4085getUnspecifiedD9Ej5fM(), companion.m4085getUnspecifiedD9Ej5fM());
    }

    private /* synthetic */ DpSize(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ DpSize m4151boximpl(long j10) {
        return new DpSize(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public static final float m4152component1D9Ej5fM(long j10) {
        return m4163getWidthD9Ej5fM(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public static final float m4153component2D9Ej5fM(long j10) {
        return m4161getHeightD9Ej5fM(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4154constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-DwJknco, reason: not valid java name */
    public static final long m4155copyDwJknco(long j10, float f10, float f11) {
        return DpKt.m4087DpSizeYgX7TsA(f10, f11);
    }

    /* JADX INFO: renamed from: copy-DwJknco$default, reason: not valid java name */
    public static /* synthetic */ long m4156copyDwJknco$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m4163getWidthD9Ej5fM(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m4161getHeightD9Ej5fM(j10);
        }
        return m4155copyDwJknco(j10, f10, f11);
    }

    @Stable
    /* JADX INFO: renamed from: div-Gh9hcWk, reason: not valid java name */
    public static final long m4158divGh9hcWk(long j10, int i10) {
        float f10 = i10;
        return DpKt.m4087DpSizeYgX7TsA(Dp.m4065constructorimpl(m4163getWidthD9Ej5fM(j10) / f10), Dp.m4065constructorimpl(m4161getHeightD9Ej5fM(j10) / f10));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4159equalsimpl(long j10, Object obj) {
        return (obj instanceof DpSize) && j10 == ((DpSize) obj).m4171unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4160equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public static final float m4161getHeightD9Ej5fM(long j10) {
        if (j10 == Unspecified) {
            throw new IllegalStateException("DpSize is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Dp.m4065constructorimpl(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    @Stable
    /* JADX INFO: renamed from: getHeight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m4162getHeightD9Ej5fM$annotations() {
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public static final float m4163getWidthD9Ej5fM(long j10) {
        if (j10 == Unspecified) {
            throw new IllegalStateException("DpSize is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Dp.m4065constructorimpl(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    @Stable
    /* JADX INFO: renamed from: getWidth-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m4164getWidthD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4165hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    @Stable
    /* JADX INFO: renamed from: minus-e_xh8Ic, reason: not valid java name */
    public static final long m4166minuse_xh8Ic(long j10, long j11) {
        return DpKt.m4087DpSizeYgX7TsA(Dp.m4065constructorimpl(m4163getWidthD9Ej5fM(j10) - m4163getWidthD9Ej5fM(j11)), Dp.m4065constructorimpl(m4161getHeightD9Ej5fM(j10) - m4161getHeightD9Ej5fM(j11)));
    }

    @Stable
    /* JADX INFO: renamed from: plus-e_xh8Ic, reason: not valid java name */
    public static final long m4167pluse_xh8Ic(long j10, long j11) {
        return DpKt.m4087DpSizeYgX7TsA(Dp.m4065constructorimpl(m4163getWidthD9Ej5fM(j10) + m4163getWidthD9Ej5fM(j11)), Dp.m4065constructorimpl(m4161getHeightD9Ej5fM(j10) + m4161getHeightD9Ej5fM(j11)));
    }

    @Stable
    /* JADX INFO: renamed from: times-Gh9hcWk, reason: not valid java name */
    public static final long m4169timesGh9hcWk(long j10, int i10) {
        float f10 = i10;
        return DpKt.m4087DpSizeYgX7TsA(Dp.m4065constructorimpl(m4163getWidthD9Ej5fM(j10) * f10), Dp.m4065constructorimpl(m4161getHeightD9Ej5fM(j10) * f10));
    }

    @Stable
    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4170toStringimpl(long j10) {
        if (j10 == Companion.m4172getUnspecifiedMYxV2XQ()) {
            return "DpSize.Unspecified";
        }
        return ((Object) Dp.m4076toStringimpl(m4163getWidthD9Ej5fM(j10))) + " x " + ((Object) Dp.m4076toStringimpl(m4161getHeightD9Ej5fM(j10)));
    }

    public boolean equals(Object obj) {
        return m4159equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m4165hashCodeimpl(this.packedValue);
    }

    @Stable
    @NotNull
    public String toString() {
        return m4170toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m4171unboximpl() {
        return this.packedValue;
    }

    @Stable
    /* JADX INFO: renamed from: div-Gh9hcWk, reason: not valid java name */
    public static final long m4157divGh9hcWk(long j10, float f10) {
        return DpKt.m4087DpSizeYgX7TsA(Dp.m4065constructorimpl(m4163getWidthD9Ej5fM(j10) / f10), Dp.m4065constructorimpl(m4161getHeightD9Ej5fM(j10) / f10));
    }

    @Stable
    /* JADX INFO: renamed from: times-Gh9hcWk, reason: not valid java name */
    public static final long m4168timesGh9hcWk(long j10, float f10) {
        return DpKt.m4087DpSizeYgX7TsA(Dp.m4065constructorimpl(m4163getWidthD9Ej5fM(j10) * f10), Dp.m4065constructorimpl(m4161getHeightD9Ej5fM(j10) * f10));
    }
}
