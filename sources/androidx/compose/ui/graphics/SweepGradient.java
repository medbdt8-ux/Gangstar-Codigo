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
public final class SweepGradient extends ShaderBrush {
    private final long center;

    @NotNull
    private final List<Color> colors;

    @Nullable
    private final List<Float> stops;

    public /* synthetic */ SweepGradient(long j10, List list, List list2, kotlin.jvm.internal.l lVar) {
        this(j10, list, list2);
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    @NotNull
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo1800createShaderuvyYCjk(long j10) {
        long jOffset;
        if (OffsetKt.m1616isUnspecifiedk4lQ0M(this.center)) {
            jOffset = SizeKt.m1674getCenteruvyYCjk(j10);
        } else {
            jOffset = OffsetKt.Offset(Offset.m1595getXimpl(this.center) == Float.POSITIVE_INFINITY ? Size.m1664getWidthimpl(j10) : Offset.m1595getXimpl(this.center), Offset.m1596getYimpl(this.center) == Float.POSITIVE_INFINITY ? Size.m1661getHeightimpl(j10) : Offset.m1596getYimpl(this.center));
        }
        return ShaderKt.m2109SweepGradientShader9KIMszo(jOffset, this.colors, this.stops);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SweepGradient)) {
            return false;
        }
        SweepGradient sweepGradient = (SweepGradient) obj;
        return Offset.m1592equalsimpl0(this.center, sweepGradient.center) && Intrinsics.areEqual(this.colors, sweepGradient.colors) && Intrinsics.areEqual(this.stops, sweepGradient.stops);
    }

    public int hashCode() {
        int iM1597hashCodeimpl = ((Offset.m1597hashCodeimpl(this.center) * 31) + this.colors.hashCode()) * 31;
        List<Float> list = this.stops;
        return iM1597hashCodeimpl + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str;
        if (OffsetKt.m1614isSpecifiedk4lQ0M(this.center)) {
            str = "center=" + ((Object) Offset.m1603toStringimpl(this.center)) + ", ";
        } else {
            str = "";
        }
        return "SweepGradient(" + str + "colors=" + this.colors + ", stops=" + this.stops + ')';
    }

    public /* synthetic */ SweepGradient(long j10, List list, List list2, int i10, kotlin.jvm.internal.l lVar) {
        this(j10, list, (i10 & 4) != 0 ? null : list2, null);
    }

    private SweepGradient(long j10, List<Color> list, List<Float> list2) {
        this.center = j10;
        this.colors = list;
        this.stops = list2;
    }
}
