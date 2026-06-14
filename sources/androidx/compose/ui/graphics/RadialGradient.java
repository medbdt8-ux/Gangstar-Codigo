package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class RadialGradient extends ShaderBrush {
    private final long center;

    @NotNull
    private final List<Color> colors;
    private final float radius;

    @Nullable
    private final List<Float> stops;
    private final int tileMode;

    public /* synthetic */ RadialGradient(List list, List list2, long j10, float f10, int i10, kotlin.jvm.internal.l lVar) {
        this(list, list2, j10, f10, i10);
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    @NotNull
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo1800createShaderuvyYCjk(long j10) {
        float fM1664getWidthimpl;
        float fM1661getHeightimpl;
        if (OffsetKt.m1616isUnspecifiedk4lQ0M(this.center)) {
            long jM1674getCenteruvyYCjk = SizeKt.m1674getCenteruvyYCjk(j10);
            fM1664getWidthimpl = Offset.m1595getXimpl(jM1674getCenteruvyYCjk);
            fM1661getHeightimpl = Offset.m1596getYimpl(jM1674getCenteruvyYCjk);
        } else {
            fM1664getWidthimpl = Offset.m1595getXimpl(this.center) == Float.POSITIVE_INFINITY ? Size.m1664getWidthimpl(j10) : Offset.m1595getXimpl(this.center);
            fM1661getHeightimpl = Offset.m1596getYimpl(this.center) == Float.POSITIVE_INFINITY ? Size.m1661getHeightimpl(j10) : Offset.m1596getYimpl(this.center);
        }
        List<Color> list = this.colors;
        List<Float> list2 = this.stops;
        long jOffset = OffsetKt.Offset(fM1664getWidthimpl, fM1661getHeightimpl);
        float f10 = this.radius;
        return ShaderKt.m2107RadialGradientShader8uybcMk(jOffset, f10 == Float.POSITIVE_INFINITY ? Size.m1663getMinDimensionimpl(j10) / 2 : f10, list, list2, this.tileMode);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadialGradient)) {
            return false;
        }
        RadialGradient radialGradient = (RadialGradient) obj;
        return Intrinsics.areEqual(this.colors, radialGradient.colors) && Intrinsics.areEqual(this.stops, radialGradient.stops) && Offset.m1592equalsimpl0(this.center, radialGradient.center) && this.radius == radialGradient.radius && TileMode.m2151equalsimpl0(this.tileMode, radialGradient.tileMode);
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo1779getIntrinsicSizeNHjbRc() {
        float f10 = this.radius;
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            return Size.Companion.m1672getUnspecifiedNHjbRc();
        }
        float f11 = this.radius;
        float f12 = 2;
        return SizeKt.Size(f11 * f12, f11 * f12);
    }

    public int hashCode() {
        int iHashCode = this.colors.hashCode() * 31;
        List<Float> list = this.stops;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + Offset.m1597hashCodeimpl(this.center)) * 31) + Float.hashCode(this.radius)) * 31) + TileMode.m2152hashCodeimpl(this.tileMode);
    }

    @NotNull
    public String toString() {
        String str;
        String str2 = "";
        if (OffsetKt.m1614isSpecifiedk4lQ0M(this.center)) {
            str = "center=" + ((Object) Offset.m1603toStringimpl(this.center)) + ", ";
        } else {
            str = "";
        }
        float f10 = this.radius;
        if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
            str2 = "radius=" + this.radius + ", ";
        }
        return "RadialGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str + str2 + "tileMode=" + ((Object) TileMode.m2153toStringimpl(this.tileMode)) + ')';
    }

    public /* synthetic */ RadialGradient(List list, List list2, long j10, float f10, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(list, (i11 & 2) != 0 ? null : list2, j10, f10, (i11 & 16) != 0 ? TileMode.Companion.m2155getClamp3opZhB0() : i10, null);
    }

    private RadialGradient(List<Color> list, List<Float> list2, long j10, float f10, int i10) {
        this.colors = list;
        this.stops = list2;
        this.center = j10;
        this.radius = f10;
        this.tileMode = i10;
    }
}
