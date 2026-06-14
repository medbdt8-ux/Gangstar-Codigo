package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Stable
@ExperimentalFoundationApi
public interface LazyLayoutMeasureScope extends MeasureScope {
    @NotNull
    /* JADX INFO: renamed from: measure-0kLqBqw, reason: not valid java name */
    Placeable[] mo670measure0kLqBqw(int i10, long j10);

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    default float mo348toDpGaN1DYA(long j10) {
        if (TextUnitType.m4274equalsimpl0(TextUnit.m4245getTypeUIouoOA(j10), TextUnitType.Companion.m4279getSpUIouoOA())) {
            return Dp.m4065constructorimpl(TextUnit.m4246getValueimpl(j10) * getFontScale());
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo350toDpu2uoSUM(int i10) {
        return Dp.m4065constructorimpl(i10 / getDensity());
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo351toDpSizekrfVVM(long j10) {
        return j10 != Size.Companion.m1672getUnspecifiedNHjbRc() ? DpKt.m4087DpSizeYgX7TsA(mo349toDpu2uoSUM(Size.m1664getWidthimpl(j10)), mo349toDpu2uoSUM(Size.m1661getHeightimpl(j10))) : DpSize.Companion.m4172getUnspecifiedMYxV2XQ();
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo354toSizeXkaWNTQ(long j10) {
        return j10 != DpSize.Companion.m4172getUnspecifiedMYxV2XQ() ? SizeKt.Size(mo353toPx0680j_4(DpSize.m4163getWidthD9Ej5fM(j10)), mo353toPx0680j_4(DpSize.m4161getHeightD9Ej5fM(j10))) : Size.Companion.m1672getUnspecifiedNHjbRc();
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toSp-0xMU5do */
    default long mo355toSp0xMU5do(float f10) {
        return TextUnitKt.getSp(f10 / getFontScale());
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo356toSpkPz2Gy4(float f10) {
        return TextUnitKt.getSp(f10 / (getFontScale() * getDensity()));
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo357toSpkPz2Gy4(int i10) {
        return TextUnitKt.getSp(i10 / (getFontScale() * getDensity()));
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo349toDpu2uoSUM(float f10) {
        return Dp.m4065constructorimpl(f10 / getDensity());
    }
}
