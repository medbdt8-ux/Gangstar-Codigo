package coil.compose;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.m;
import oc.l;
import oc.p;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SingletonAsyncImageKt {
    @Composable
    /* JADX INFO: renamed from: AsyncImage-3HmZ8SU, reason: not valid java name */
    public static final void m4421AsyncImage3HmZ8SU(@Nullable final Object obj, @Nullable final String str, @Nullable Modifier modifier, @Nullable l lVar, @Nullable l lVar2, @Nullable Alignment alignment, @Nullable ContentScale contentScale, float f10, @Nullable ColorFilter colorFilter, int i10, @Nullable Composer composer, final int i11, final int i12) {
        l defaultTransform;
        int i13;
        int iM2327getDefaultFilterQualityfv9h1I;
        Composer composerStartRestartGroup = composer.startRestartGroup(-941517612);
        final Modifier modifier2 = (i12 & 4) != 0 ? Modifier.Companion : modifier;
        if ((i12 & 8) != 0) {
            i13 = i11 & (-7169);
            defaultTransform = AsyncImagePainter.f5359q.getDefaultTransform();
        } else {
            defaultTransform = lVar;
            i13 = i11;
        }
        l lVar3 = (i12 & 16) != 0 ? null : lVar2;
        Alignment center = (i12 & 32) != 0 ? Alignment.Companion.getCenter() : alignment;
        ContentScale fit = (i12 & 64) != 0 ? ContentScale.Companion.getFit() : contentScale;
        float f11 = (i12 & 128) != 0 ? 1.0f : f10;
        ColorFilter colorFilter2 = (i12 & 256) != 0 ? null : colorFilter;
        if ((i12 & 512) != 0) {
            i13 &= -1879048193;
            iM2327getDefaultFilterQualityfv9h1I = DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I();
        } else {
            iM2327getDefaultFilterQualityfv9h1I = i10;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-941517612, i13, -1, "coil.compose.AsyncImage (SingletonAsyncImage.kt:99)");
        }
        int i14 = i13 << 3;
        AsyncImageKt.m4399AsyncImageMvsnxeU(obj, str, ImageLoaderProvidableCompositionLocal.getCurrent(LocalImageLoaderKt.getLocalImageLoader(), composerStartRestartGroup, 6), modifier2, defaultTransform, lVar3, center, fit, f11, colorFilter2, iM2327getDefaultFilterQualityfv9h1I, composerStartRestartGroup, (i13 & 112) | IronSourceError.ERROR_NO_INTERNET_CONNECTION | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (3670016 & i14) | (29360128 & i14) | (234881024 & i14) | (i14 & 1879048192), (i13 >> 27) & 14, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final l lVar4 = defaultTransform;
        final l lVar5 = lVar3;
        final Alignment alignment2 = center;
        final ContentScale contentScale2 = fit;
        final float f12 = f11;
        final ColorFilter colorFilter3 = colorFilter2;
        final int i15 = iM2327getDefaultFilterQualityfv9h1I;
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: coil.compose.SingletonAsyncImageKt$AsyncImage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((Composer) obj2, ((Number) obj3).intValue());
                return m.f77947a;
            }

            public final void invoke(@Nullable Composer composer2, int i16) {
                SingletonAsyncImageKt.m4421AsyncImage3HmZ8SU(obj, str, modifier2, lVar4, lVar5, alignment2, contentScale2, f12, colorFilter3, i15, composer2, i11 | 1, i12);
            }
        });
    }

    @Composable
    /* JADX INFO: renamed from: AsyncImage-ylYTKUw, reason: not valid java name */
    public static final void m4422AsyncImageylYTKUw(@Nullable final Object obj, @Nullable final String str, @Nullable Modifier modifier, @Nullable Painter painter, @Nullable Painter painter2, @Nullable Painter painter3, @Nullable l lVar, @Nullable l lVar2, @Nullable l lVar3, @Nullable Alignment alignment, @Nullable ContentScale contentScale, float f10, @Nullable ColorFilter colorFilter, int i10, @Nullable Composer composer, final int i11, final int i12, final int i13) {
        Painter painter4;
        int i14;
        int iM2327getDefaultFilterQualityfv9h1I;
        int i15;
        Composer composerStartRestartGroup = composer.startRestartGroup(2027616330);
        final Modifier modifier2 = (i13 & 4) != 0 ? Modifier.Companion : modifier;
        Painter painter5 = (i13 & 8) != 0 ? null : painter;
        Painter painter6 = (i13 & 16) != 0 ? null : painter2;
        if ((i13 & 32) != 0) {
            i14 = i11 & (-458753);
            painter4 = painter6;
        } else {
            painter4 = painter3;
            i14 = i11;
        }
        l lVar4 = (i13 & 64) != 0 ? null : lVar;
        l lVar5 = (i13 & 128) != 0 ? null : lVar2;
        l lVar6 = (i13 & 256) != 0 ? null : lVar3;
        Alignment center = (i13 & 512) != 0 ? Alignment.Companion.getCenter() : alignment;
        ContentScale fit = (i13 & 1024) != 0 ? ContentScale.Companion.getFit() : contentScale;
        float f11 = (i13 & 2048) != 0 ? 1.0f : f10;
        ColorFilter colorFilter2 = (i13 & 4096) != 0 ? null : colorFilter;
        if ((i13 & 8192) != 0) {
            i15 = i12 & (-7169);
            iM2327getDefaultFilterQualityfv9h1I = DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I();
        } else {
            iM2327getDefaultFilterQualityfv9h1I = i10;
            i15 = i12;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2027616330, i14, i15, "coil.compose.AsyncImage (SingletonAsyncImage.kt:43)");
        }
        int i16 = i14 << 3;
        int i17 = i15 << 3;
        AsyncImageKt.m4400AsyncImageQ4Kwu38(obj, str, ImageLoaderProvidableCompositionLocal.getCurrent(LocalImageLoaderKt.getLocalImageLoader(), composerStartRestartGroup, 6), modifier2, painter5, painter6, painter4, lVar4, lVar5, lVar6, center, fit, f11, colorFilter2, iM2327getDefaultFilterQualityfv9h1I, composerStartRestartGroup, (i14 & 112) | 2392584 | (i16 & 7168) | (29360128 & i16) | (234881024 & i16) | (1879048192 & i16), ((i14 >> 27) & 14) | (i17 & 112) | (i17 & 896) | (i17 & 7168) | (i17 & 57344), 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final Painter painter7 = painter5;
        final Painter painter8 = painter6;
        final Painter painter9 = painter4;
        final l lVar7 = lVar4;
        final l lVar8 = lVar5;
        final l lVar9 = lVar6;
        final Alignment alignment2 = center;
        final ContentScale contentScale2 = fit;
        final float f12 = f11;
        final ColorFilter colorFilter3 = colorFilter2;
        final int i18 = iM2327getDefaultFilterQualityfv9h1I;
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: coil.compose.SingletonAsyncImageKt$AsyncImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((Composer) obj2, ((Number) obj3).intValue());
                return m.f77947a;
            }

            public final void invoke(@Nullable Composer composer2, int i19) {
                SingletonAsyncImageKt.m4422AsyncImageylYTKUw(obj, str, modifier2, painter7, painter8, painter9, lVar7, lVar8, lVar9, alignment2, contentScale2, f12, colorFilter3, i18, composer2, i11 | 1, i12, i13);
            }
        });
    }
}
