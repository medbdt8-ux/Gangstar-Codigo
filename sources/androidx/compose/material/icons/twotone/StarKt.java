package androidx.compose.material.icons.twotone;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class StarKt {

    @Nullable
    private static ImageVector _star;

    @NotNull
    public static final ImageVector getStar(@NotNull Icons.TwoTone twoTone) {
        Intrinsics.checkNotNullParameter(twoTone, "<this>");
        ImageVector imageVector = _star;
        if (imageVector != null) {
            Intrinsics.checkNotNull(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("TwoTone.Star", Dp.m4065constructorimpl(24.0f), Dp.m4065constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, 96, (l) null);
        int defaultFillType = VectorKt.getDefaultFillType();
        Color.Companion companion = Color.Companion;
        SolidColor solidColor = new SolidColor(companion.m1857getBlack0d7_KjU(), null);
        StrokeCap.Companion companion2 = StrokeCap.Companion;
        int iM2135getButtKaPHkGw = companion2.m2135getButtKaPHkGw();
        StrokeJoin.Companion companion3 = StrokeJoin.Companion;
        int iM2145getBevelLxFBmk8 = companion3.m2145getBevelLxFBmk8();
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(12.0f, 15.4f);
        pathBuilder.lineToRelative(-3.76f, 2.27f);
        pathBuilder.lineToRelative(1.0f, -4.28f);
        pathBuilder.lineToRelative(-3.32f, -2.88f);
        pathBuilder.lineToRelative(4.38f, -0.38f);
        pathBuilder.lineToRelative(1.7f, -4.03f);
        pathBuilder.lineToRelative(1.71f, 4.04f);
        pathBuilder.lineToRelative(4.38f, 0.38f);
        pathBuilder.lineToRelative(-3.32f, 2.88f);
        pathBuilder.lineToRelative(1.0f, 4.28f);
        pathBuilder.close();
        builder.m2407addPathoIyEayM(pathBuilder.getNodes(), (14336 & 2) != 0 ? VectorKt.getDefaultFillType() : defaultFillType, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : solidColor, (14336 & 16) != 0 ? 1.0f : 0.3f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 0.3f, (14336 & 128) != 0 ? 0.0f : 1.0f, (14336 & 256) != 0 ? VectorKt.getDefaultStrokeLineCap() : iM2135getButtKaPHkGw, (14336 & 512) != 0 ? VectorKt.getDefaultStrokeLineJoin() : iM2145getBevelLxFBmk8, (14336 & 1024) != 0 ? 4.0f : 1.0f, (14336 & 2048) != 0 ? 0.0f : 0.0f, (14336 & 4096) == 0 ? 0.0f : 1.0f, (14336 & 8192) == 0 ? 0.0f : 0.0f);
        int defaultFillType2 = VectorKt.getDefaultFillType();
        SolidColor solidColor2 = new SolidColor(companion.m1857getBlack0d7_KjU(), null);
        int iM2135getButtKaPHkGw2 = companion2.m2135getButtKaPHkGw();
        int iM2145getBevelLxFBmk82 = companion3.m2145getBevelLxFBmk8();
        PathBuilder pathBuilder2 = new PathBuilder();
        pathBuilder2.moveTo(22.0f, 9.24f);
        pathBuilder2.lineToRelative(-7.19f, -0.62f);
        pathBuilder2.lineTo(12.0f, 2.0f);
        pathBuilder2.lineTo(9.19f, 8.63f);
        pathBuilder2.lineTo(2.0f, 9.24f);
        pathBuilder2.lineToRelative(5.46f, 4.73f);
        pathBuilder2.lineTo(5.82f, 21.0f);
        pathBuilder2.lineTo(12.0f, 17.27f);
        pathBuilder2.lineTo(18.18f, 21.0f);
        pathBuilder2.lineToRelative(-1.63f, -7.03f);
        pathBuilder2.lineTo(22.0f, 9.24f);
        pathBuilder2.close();
        pathBuilder2.moveTo(12.0f, 15.4f);
        pathBuilder2.lineToRelative(-3.76f, 2.27f);
        pathBuilder2.lineToRelative(1.0f, -4.28f);
        pathBuilder2.lineToRelative(-3.32f, -2.88f);
        pathBuilder2.lineToRelative(4.38f, -0.38f);
        pathBuilder2.lineTo(12.0f, 6.1f);
        pathBuilder2.lineToRelative(1.71f, 4.04f);
        pathBuilder2.lineToRelative(4.38f, 0.38f);
        pathBuilder2.lineToRelative(-3.32f, 2.88f);
        pathBuilder2.lineToRelative(1.0f, 4.28f);
        pathBuilder2.lineTo(12.0f, 15.4f);
        pathBuilder2.close();
        ImageVector imageVectorBuild = builder.m2407addPathoIyEayM(pathBuilder2.getNodes(), (14336 & 2) != 0 ? VectorKt.getDefaultFillType() : defaultFillType2, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : solidColor2, (14336 & 16) != 0 ? 1.0f : 1.0f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 1.0f, (14336 & 128) != 0 ? 0.0f : 1.0f, (14336 & 256) != 0 ? VectorKt.getDefaultStrokeLineCap() : iM2135getButtKaPHkGw2, (14336 & 512) != 0 ? VectorKt.getDefaultStrokeLineJoin() : iM2145getBevelLxFBmk82, (14336 & 1024) != 0 ? 4.0f : 1.0f, (14336 & 2048) != 0 ? 0.0f : 0.0f, (14336 & 4096) == 0 ? 0.0f : 1.0f, (14336 & 8192) == 0 ? 0.0f : 0.0f).build();
        _star = imageVectorBuild;
        Intrinsics.checkNotNull(imageVectorBuild);
        return imageVectorBuild;
    }
}
