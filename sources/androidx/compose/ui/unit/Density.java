package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public interface Density {

    public static final class DefaultImpls {
        @Stable
        public static /* synthetic */ void getDensity$annotations() {
        }

        @Stable
        public static /* synthetic */ void getFontScale$annotations() {
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m4051roundToPxR2X_6o(@NotNull Density density, long j10) {
            return Density.super.mo346roundToPxR2X_6o(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m4052roundToPx0680j_4(@NotNull Density density, float f10) {
            return Density.super.mo347roundToPx0680j_4(f10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m4053toDpGaN1DYA(@NotNull Density density, long j10) {
            return Density.super.mo348toDpGaN1DYA(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m4055toDpu2uoSUM(@NotNull Density density, int i10) {
            return Density.super.mo350toDpu2uoSUM(i10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m4056toDpSizekrfVVM(@NotNull Density density, long j10) {
            return Density.super.mo351toDpSizekrfVVM(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m4057toPxR2X_6o(@NotNull Density density, long j10) {
            return Density.super.mo352toPxR2X_6o(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m4058toPx0680j_4(@NotNull Density density, float f10) {
            return Density.super.mo353toPx0680j_4(f10);
        }

        @Stable
        @Deprecated
        @NotNull
        public static Rect toRect(@NotNull Density density, @NotNull DpRect receiver) {
            Intrinsics.checkNotNullParameter(receiver, "receiver");
            return Density.super.toRect(receiver);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m4059toSizeXkaWNTQ(@NotNull Density density, long j10) {
            return Density.super.mo354toSizeXkaWNTQ(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m4060toSp0xMU5do(@NotNull Density density, float f10) {
            return Density.super.mo355toSp0xMU5do(f10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m4062toSpkPz2Gy4(@NotNull Density density, int i10) {
            return Density.super.mo357toSpkPz2Gy4(i10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m4054toDpu2uoSUM(@NotNull Density density, float f10) {
            return Density.super.mo349toDpu2uoSUM(f10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m4061toSpkPz2Gy4(@NotNull Density density, float f10) {
            return Density.super.mo356toSpkPz2Gy4(f10);
        }
    }

    float getDensity();

    float getFontScale();

    @Stable
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    default int mo346roundToPxR2X_6o(long j10) {
        return b.roundToInt(mo352toPxR2X_6o(j10));
    }

    @Stable
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    default int mo347roundToPx0680j_4(float f10) {
        float fMo353toPx0680j_4 = mo353toPx0680j_4(f10);
        if (Float.isInfinite(fMo353toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return b.roundToInt(fMo353toPx0680j_4);
    }

    @Stable
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    default float mo348toDpGaN1DYA(long j10) {
        if (TextUnitType.m4274equalsimpl0(TextUnit.m4245getTypeUIouoOA(j10), TextUnitType.Companion.m4279getSpUIouoOA())) {
            return Dp.m4065constructorimpl(TextUnit.m4246getValueimpl(j10) * getFontScale());
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo350toDpu2uoSUM(int i10) {
        return Dp.m4065constructorimpl(i10 / getDensity());
    }

    @Stable
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo351toDpSizekrfVVM(long j10) {
        return j10 != Size.Companion.m1672getUnspecifiedNHjbRc() ? DpKt.m4087DpSizeYgX7TsA(mo349toDpu2uoSUM(Size.m1664getWidthimpl(j10)), mo349toDpu2uoSUM(Size.m1661getHeightimpl(j10))) : DpSize.Companion.m4172getUnspecifiedMYxV2XQ();
    }

    @Stable
    /* JADX INFO: renamed from: toPx--R2X_6o */
    default float mo352toPxR2X_6o(long j10) {
        if (TextUnitType.m4274equalsimpl0(TextUnit.m4245getTypeUIouoOA(j10), TextUnitType.Companion.m4279getSpUIouoOA())) {
            return TextUnit.m4246getValueimpl(j10) * getFontScale() * getDensity();
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Stable
    /* JADX INFO: renamed from: toPx-0680j_4 */
    default float mo353toPx0680j_4(float f10) {
        return f10 * getDensity();
    }

    @Stable
    @NotNull
    default Rect toRect(@NotNull DpRect dpRect) {
        Intrinsics.checkNotNullParameter(dpRect, "<this>");
        return new Rect(mo353toPx0680j_4(dpRect.m4148getLeftD9Ej5fM()), mo353toPx0680j_4(dpRect.m4150getTopD9Ej5fM()), mo353toPx0680j_4(dpRect.m4149getRightD9Ej5fM()), mo353toPx0680j_4(dpRect.m4147getBottomD9Ej5fM()));
    }

    @Stable
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo354toSizeXkaWNTQ(long j10) {
        return j10 != DpSize.Companion.m4172getUnspecifiedMYxV2XQ() ? SizeKt.Size(mo353toPx0680j_4(DpSize.m4163getWidthD9Ej5fM(j10)), mo353toPx0680j_4(DpSize.m4161getHeightD9Ej5fM(j10))) : Size.Companion.m1672getUnspecifiedNHjbRc();
    }

    @Stable
    /* JADX INFO: renamed from: toSp-0xMU5do */
    default long mo355toSp0xMU5do(float f10) {
        return TextUnitKt.getSp(f10 / getFontScale());
    }

    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo357toSpkPz2Gy4(int i10) {
        return TextUnitKt.getSp(i10 / (getFontScale() * getDensity()));
    }

    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo356toSpkPz2Gy4(float f10) {
        return TextUnitKt.getSp(f10 / (getFontScale() * getDensity()));
    }

    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo349toDpu2uoSUM(float f10) {
        return Dp.m4065constructorimpl(f10 / getDensity());
    }
}
