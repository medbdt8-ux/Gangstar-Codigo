package coil.compose;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SingletonAsyncImagePainterKt {
    @Composable
    @NotNull
    /* JADX INFO: renamed from: rememberAsyncImagePainter-19ie5dc, reason: not valid java name */
    public static final AsyncImagePainter m4423rememberAsyncImagePainter19ie5dc(@Nullable Object obj, @Nullable l lVar, @Nullable l lVar2, @Nullable ContentScale contentScale, int i10, @Nullable Composer composer, int i11, int i12) {
        composer.startReplaceableGroup(-1494234083);
        l defaultTransform = (i12 & 2) != 0 ? AsyncImagePainter.f5359q.getDefaultTransform() : lVar;
        l lVar3 = (i12 & 4) != 0 ? null : lVar2;
        ContentScale fit = (i12 & 8) != 0 ? ContentScale.Companion.getFit() : contentScale;
        int iM2327getDefaultFilterQualityfv9h1I = (i12 & 16) != 0 ? DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I() : i10;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1494234083, i11, -1, "coil.compose.rememberAsyncImagePainter (SingletonAsyncImagePainter.kt:91)");
        }
        int i13 = i11 << 3;
        AsyncImagePainter asyncImagePainterM4406rememberAsyncImagePainter5jETZwI = AsyncImagePainterKt.m4406rememberAsyncImagePainter5jETZwI(obj, ImageLoaderProvidableCompositionLocal.getCurrent(LocalImageLoaderKt.getLocalImageLoader(), composer, 6), defaultTransform, lVar3, fit, iM2327getDefaultFilterQualityfv9h1I, composer, (i13 & 896) | 72 | (i13 & 7168) | (57344 & i13) | (i13 & 458752), 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return asyncImagePainterM4406rememberAsyncImagePainter5jETZwI;
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: rememberAsyncImagePainter-MqR-F_0, reason: not valid java name */
    public static final AsyncImagePainter m4424rememberAsyncImagePainterMqRF_0(@Nullable Object obj, @Nullable Painter painter, @Nullable Painter painter2, @Nullable Painter painter3, @Nullable l lVar, @Nullable l lVar2, @Nullable l lVar3, @Nullable ContentScale contentScale, int i10, @Nullable Composer composer, int i11, int i12) {
        composer.startReplaceableGroup(533921043);
        Painter painter4 = (i12 & 2) != 0 ? null : painter;
        Painter painter5 = (i12 & 4) != 0 ? null : painter2;
        Painter painter6 = (i12 & 8) != 0 ? painter5 : painter3;
        l lVar4 = (i12 & 16) != 0 ? null : lVar;
        l lVar5 = (i12 & 32) != 0 ? null : lVar2;
        l lVar6 = (i12 & 64) != 0 ? null : lVar3;
        ContentScale fit = (i12 & 128) != 0 ? ContentScale.Companion.getFit() : contentScale;
        int iM2327getDefaultFilterQualityfv9h1I = (i12 & 256) != 0 ? DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I() : i10;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(533921043, i11, -1, "coil.compose.rememberAsyncImagePainter (SingletonAsyncImagePainter.kt:44)");
        }
        int i13 = i11 << 3;
        AsyncImagePainter asyncImagePainterM4405rememberAsyncImagePainter3HmZ8SU = AsyncImagePainterKt.m4405rememberAsyncImagePainter3HmZ8SU(obj, ImageLoaderProvidableCompositionLocal.getCurrent(LocalImageLoaderKt.getLocalImageLoader(), composer, 6), painter4, painter5, painter6, lVar4, lVar5, lVar6, fit, iM2327getDefaultFilterQualityfv9h1I, composer, (458752 & i13) | 37448 | (3670016 & i13) | (29360128 & i13) | (234881024 & i13) | (i13 & 1879048192), 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return asyncImagePainterM4405rememberAsyncImagePainter3HmZ8SU;
    }
}
