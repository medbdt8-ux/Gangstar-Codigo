package coil.compose;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.ContentScale;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.m;
import oc.l;
import oc.p;
import oc.q;
import oc.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SingletonSubcomposeAsyncImageKt {
    @Composable
    /* JADX INFO: renamed from: SubcomposeAsyncImage-10Xjiaw, reason: not valid java name */
    public static final void m4425SubcomposeAsyncImage10Xjiaw(@Nullable final Object obj, @Nullable final String str, @Nullable Modifier modifier, @Nullable l lVar, @Nullable l lVar2, @Nullable Alignment alignment, @Nullable ContentScale contentScale, float f10, @Nullable ColorFilter colorFilter, int i10, @NotNull final q qVar, @Nullable Composer composer, final int i11, final int i12, final int i13) {
        l defaultTransform;
        int i14;
        int iM2327getDefaultFilterQualityfv9h1I;
        Composer composerStartRestartGroup = composer.startRestartGroup(1571662781);
        final Modifier modifier2 = (i13 & 4) != 0 ? Modifier.Companion : modifier;
        if ((i13 & 8) != 0) {
            i14 = i11 & (-7169);
            defaultTransform = AsyncImagePainter.f5359q.getDefaultTransform();
        } else {
            defaultTransform = lVar;
            i14 = i11;
        }
        l lVar3 = (i13 & 16) != 0 ? null : lVar2;
        Alignment center = (i13 & 32) != 0 ? Alignment.Companion.getCenter() : alignment;
        ContentScale fit = (i13 & 64) != 0 ? ContentScale.Companion.getFit() : contentScale;
        float f11 = (i13 & 128) != 0 ? 1.0f : f10;
        ColorFilter colorFilter2 = (i13 & 256) != 0 ? null : colorFilter;
        if ((i13 & 512) != 0) {
            i14 &= -1879048193;
            iM2327getDefaultFilterQualityfv9h1I = DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I();
        } else {
            iM2327getDefaultFilterQualityfv9h1I = i10;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1571662781, i14, i12, "coil.compose.SubcomposeAsyncImage (SingletonSubcomposeAsyncImage.kt:100)");
        }
        int i15 = i14 << 3;
        SubcomposeAsyncImageKt.m4428SubcomposeAsyncImagesKDTAoQ(obj, str, ImageLoaderProvidableCompositionLocal.getCurrent(LocalImageLoaderKt.getLocalImageLoader(), composerStartRestartGroup, 6), modifier2, defaultTransform, lVar3, center, fit, f11, colorFilter2, iM2327getDefaultFilterQualityfv9h1I, qVar, composerStartRestartGroup, (i14 & 112) | IronSourceError.ERROR_NO_INTERNET_CONNECTION | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (3670016 & i15) | (29360128 & i15) | (234881024 & i15) | (i15 & 1879048192), ((i14 >> 27) & 14) | ((i12 << 3) & 112), 0);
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
        final int i16 = iM2327getDefaultFilterQualityfv9h1I;
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: coil.compose.SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((Composer) obj2, ((Number) obj3).intValue());
                return m.f77947a;
            }

            public final void invoke(@Nullable Composer composer2, int i17) {
                SingletonSubcomposeAsyncImageKt.m4425SubcomposeAsyncImage10Xjiaw(obj, str, modifier2, lVar4, lVar5, alignment2, contentScale2, f12, colorFilter3, i16, qVar, composer2, i11 | 1, i12, i13);
            }
        });
    }

    @Composable
    /* JADX INFO: renamed from: SubcomposeAsyncImage-ylYTKUw, reason: not valid java name */
    public static final void m4426SubcomposeAsyncImageylYTKUw(@Nullable final Object obj, @Nullable final String str, @Nullable Modifier modifier, @Nullable r rVar, @Nullable r rVar2, @Nullable r rVar3, @Nullable l lVar, @Nullable l lVar2, @Nullable l lVar3, @Nullable Alignment alignment, @Nullable ContentScale contentScale, float f10, @Nullable ColorFilter colorFilter, int i10, @Nullable Composer composer, final int i11, final int i12, final int i13) {
        int iM2327getDefaultFilterQualityfv9h1I;
        int i14;
        Composer composerStartRestartGroup = composer.startRestartGroup(1047090393);
        final Modifier modifier2 = (i13 & 4) != 0 ? Modifier.Companion : modifier;
        r rVar4 = (i13 & 8) != 0 ? null : rVar;
        r rVar5 = (i13 & 16) != 0 ? null : rVar2;
        r rVar6 = (i13 & 32) != 0 ? null : rVar3;
        l lVar4 = (i13 & 64) != 0 ? null : lVar;
        l lVar5 = (i13 & 128) != 0 ? null : lVar2;
        l lVar6 = (i13 & 256) != 0 ? null : lVar3;
        Alignment center = (i13 & 512) != 0 ? Alignment.Companion.getCenter() : alignment;
        ContentScale fit = (i13 & 1024) != 0 ? ContentScale.Companion.getFit() : contentScale;
        float f11 = (i13 & 2048) != 0 ? 1.0f : f10;
        ColorFilter colorFilter2 = (i13 & 4096) != 0 ? null : colorFilter;
        if ((i13 & 8192) != 0) {
            i14 = i12 & (-7169);
            iM2327getDefaultFilterQualityfv9h1I = DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I();
        } else {
            iM2327getDefaultFilterQualityfv9h1I = i10;
            i14 = i12;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1047090393, i11, i14, "coil.compose.SubcomposeAsyncImage (SingletonSubcomposeAsyncImage.kt:43)");
        }
        int i15 = i11 << 3;
        int i16 = i14 << 3;
        SubcomposeAsyncImageKt.m4427SubcomposeAsyncImageQ4Kwu38(obj, str, ImageLoaderProvidableCompositionLocal.getCurrent(LocalImageLoaderKt.getLocalImageLoader(), composerStartRestartGroup, 6), modifier2, rVar4, rVar5, rVar6, lVar4, lVar5, lVar6, center, fit, f11, colorFilter2, iM2327getDefaultFilterQualityfv9h1I, composerStartRestartGroup, (i11 & 112) | IronSourceError.ERROR_NO_INTERNET_CONNECTION | (i15 & 7168) | (i15 & 57344) | (i15 & 458752) | (i15 & 3670016) | (i15 & 29360128) | (i15 & 234881024) | (i15 & 1879048192), ((i11 >> 27) & 14) | (i16 & 112) | (i16 & 896) | (i16 & 7168) | (i16 & 57344), 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final r rVar7 = rVar4;
        final r rVar8 = rVar5;
        final r rVar9 = rVar6;
        final l lVar7 = lVar4;
        final l lVar8 = lVar5;
        final l lVar9 = lVar6;
        final Alignment alignment2 = center;
        final ContentScale contentScale2 = fit;
        final float f12 = f11;
        final ColorFilter colorFilter3 = colorFilter2;
        final int i17 = iM2327getDefaultFilterQualityfv9h1I;
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: coil.compose.SingletonSubcomposeAsyncImageKt$SubcomposeAsyncImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((Composer) obj2, ((Number) obj3).intValue());
                return m.f77947a;
            }

            public final void invoke(@Nullable Composer composer2, int i18) {
                SingletonSubcomposeAsyncImageKt.m4426SubcomposeAsyncImageylYTKUw(obj, str, modifier2, rVar7, rVar8, rVar9, lVar7, lVar8, lVar9, alignment2, contentScale2, f12, colorFilter3, i17, composer2, i11 | 1, i12, i13);
            }
        });
    }
}
