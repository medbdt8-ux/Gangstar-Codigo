package coil.compose;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import coil.ImageLoader;
import coil.request.ImageRequest;
import coil.size.Dimensions;
import coil.size.Size;
import coil.size.SizeResolvers;
import coil.size.a;
import coil.size.e;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AsyncImageKt {
    @Composable
    /* JADX INFO: renamed from: AsyncImage-MvsnxeU, reason: not valid java name */
    public static final void m4399AsyncImageMvsnxeU(@Nullable final Object obj, @Nullable final String str, @NotNull final ImageLoader imageLoader, @Nullable Modifier modifier, @Nullable l lVar, @Nullable l lVar2, @Nullable Alignment alignment, @Nullable ContentScale contentScale, float f10, @Nullable ColorFilter colorFilter, int i10, @Nullable Composer composer, final int i11, final int i12, final int i13) {
        final int iM2327getDefaultFilterQualityfv9h1I;
        int i14;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2030202961);
        final Modifier modifier2 = (i13 & 8) != 0 ? Modifier.Companion : modifier;
        final l defaultTransform = (i13 & 16) != 0 ? AsyncImagePainter.f5359q.getDefaultTransform() : lVar;
        final l lVar3 = (i13 & 32) != 0 ? null : lVar2;
        final Alignment center = (i13 & 64) != 0 ? Alignment.Companion.getCenter() : alignment;
        final ContentScale fit = (i13 & 128) != 0 ? ContentScale.Companion.getFit() : contentScale;
        final float f11 = (i13 & 256) != 0 ? 1.0f : f10;
        final ColorFilter colorFilter2 = (i13 & 512) != 0 ? null : colorFilter;
        if ((i13 & 1024) != 0) {
            i14 = i12 & (-15);
            iM2327getDefaultFilterQualityfv9h1I = DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I();
        } else {
            iM2327getDefaultFilterQualityfv9h1I = i10;
            i14 = i12;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2030202961, i11, i14, "coil.compose.AsyncImage (AsyncImage.kt:116)");
        }
        ImageRequest imageRequestUpdateRequest = updateRequest(UtilsKt.requestOf(obj, composerStartRestartGroup, 8), fit, composerStartRestartGroup, 8 | ((i11 >> 18) & 112));
        int i15 = i11 >> 6;
        int i16 = i11 >> 9;
        int i17 = i16 & 57344;
        l lVar4 = defaultTransform;
        l lVar5 = lVar3;
        ContentScale contentScale2 = fit;
        int i18 = iM2327getDefaultFilterQualityfv9h1I;
        AsyncImagePainter asyncImagePainterM4406rememberAsyncImagePainter5jETZwI = AsyncImagePainterKt.m4406rememberAsyncImagePainter5jETZwI(imageRequestUpdateRequest, imageLoader, lVar4, lVar5, contentScale2, i18, composerStartRestartGroup, ((i14 << 15) & 458752) | (i15 & 7168) | (i15 & 896) | 72 | i17, 0);
        e sizeResolver = imageRequestUpdateRequest.getSizeResolver();
        Content(sizeResolver instanceof ConstraintsSizeResolver ? modifier2.then((Modifier) sizeResolver) : modifier2, asyncImagePainterM4406rememberAsyncImagePainter5jETZwI, str, center, fit, f11, colorFilter2, composerStartRestartGroup, (i16 & 7168) | ((i11 << 3) & 896) | i17 | (i16 & 458752) | (3670016 & i16));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: coil.compose.AsyncImageKt$AsyncImage$2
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
                AsyncImageKt.m4399AsyncImageMvsnxeU(obj, str, imageLoader, modifier2, defaultTransform, lVar3, center, fit, f11, colorFilter2, iM2327getDefaultFilterQualityfv9h1I, composer2, i11 | 1, i12, i13);
            }
        });
    }

    @Composable
    /* JADX INFO: renamed from: AsyncImage-Q4Kwu38, reason: not valid java name */
    public static final void m4400AsyncImageQ4Kwu38(@Nullable final Object obj, @Nullable final String str, @NotNull final ImageLoader imageLoader, @Nullable Modifier modifier, @Nullable Painter painter, @Nullable Painter painter2, @Nullable Painter painter3, @Nullable l lVar, @Nullable l lVar2, @Nullable l lVar3, @Nullable Alignment alignment, @Nullable ContentScale contentScale, float f10, @Nullable ColorFilter colorFilter, int i10, @Nullable Composer composer, final int i11, final int i12, final int i13) {
        final Painter painter4;
        int i14;
        int iM2327getDefaultFilterQualityfv9h1I;
        int i15;
        Composer composerStartRestartGroup = composer.startRestartGroup(-245964807);
        final Modifier modifier2 = (i13 & 8) != 0 ? Modifier.Companion : modifier;
        final Painter painter5 = (i13 & 16) != 0 ? null : painter;
        final Painter painter6 = (i13 & 32) != 0 ? null : painter2;
        if ((i13 & 64) != 0) {
            i14 = i11 & (-3670017);
            painter4 = painter6;
        } else {
            painter4 = painter3;
            i14 = i11;
        }
        final l lVar4 = (i13 & 128) != 0 ? null : lVar;
        final l lVar5 = (i13 & 256) != 0 ? null : lVar2;
        final l lVar6 = (i13 & 512) != 0 ? null : lVar3;
        final Alignment center = (i13 & 1024) != 0 ? Alignment.Companion.getCenter() : alignment;
        final ContentScale fit = (i13 & 2048) != 0 ? ContentScale.Companion.getFit() : contentScale;
        final float f11 = (i13 & 4096) != 0 ? 1.0f : f10;
        final ColorFilter colorFilter2 = (i13 & 8192) != 0 ? null : colorFilter;
        if ((i13 & 16384) != 0) {
            iM2327getDefaultFilterQualityfv9h1I = DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I();
            i15 = i12 & (-57345);
        } else {
            iM2327getDefaultFilterQualityfv9h1I = i10;
            i15 = i12;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-245964807, i14, i15, "coil.compose.AsyncImage (AsyncImage.kt:62)");
        }
        l lVarTransformOf = UtilsKt.transformOf(painter5, painter6, painter4);
        l lVarOnStateOf = UtilsKt.onStateOf(lVar4, lVar5, lVar6);
        int i16 = (i14 & 112) | IronSourceError.ERROR_NO_INTERNET_CONNECTION | (i14 & 7168);
        int i17 = i15 << 18;
        m4399AsyncImageMvsnxeU(obj, str, imageLoader, modifier2, lVarTransformOf, lVarOnStateOf, center, fit, f11, colorFilter2, iM2327getDefaultFilterQualityfv9h1I, composerStartRestartGroup, i16 | (3670016 & i17) | (29360128 & i17) | (234881024 & i17) | (i17 & 1879048192), (i15 >> 12) & 14, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final int i18 = iM2327getDefaultFilterQualityfv9h1I;
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: coil.compose.AsyncImageKt$AsyncImage$1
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
                AsyncImageKt.m4400AsyncImageQ4Kwu38(obj, str, imageLoader, modifier2, painter5, painter6, painter4, lVar4, lVar5, lVar6, center, fit, f11, colorFilter2, i18, composer2, i11 | 1, i12, i13);
            }
        });
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void Content(@NotNull final Modifier modifier, @NotNull final Painter painter, @Nullable final String str, @NotNull final Alignment alignment, @NotNull final ContentScale contentScale, final float f10, @Nullable final ColorFilter colorFilter, @Nullable Composer composer, final int i10) {
        Composer composerStartRestartGroup = composer.startRestartGroup(10290533);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(10290533, i10, -1, "coil.compose.Content (AsyncImage.kt:154)");
        }
        Modifier modifierThen = ClipKt.clipToBounds(a(modifier, str)).then(new ContentPainterModifier(painter, alignment, contentScale, f10, colorFilter));
        AnonymousClass1 anonymousClass1 = new MeasurePolicy() { // from class: coil.compose.AsyncImageKt.Content.1
            @Override // androidx.compose.ui.layout.MeasurePolicy
            @NotNull
            /* JADX INFO: renamed from: measure-3p2s80s */
            public final MeasureResult mo40measure3p2s80s(@NotNull MeasureScope measureScope, @NotNull List<? extends Measurable> list, long j10) {
                return MeasureScope.layout$default(measureScope, Constraints.m4023getMinWidthimpl(j10), Constraints.m4022getMinHeightimpl(j10), null, new l() { // from class: coil.compose.AsyncImageKt$Content$1$measure$1
                    public final void invoke(@NotNull Placeable.PlacementScope placementScope) {
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Placeable.PlacementScope) obj);
                        return m.f77947a;
                    }
                }, 4, null);
            }
        };
        composerStartRestartGroup.startReplaceableGroup(544976794);
        Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
        LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalViewConfiguration());
        Modifier modifierMaterialize = ComposedModifierKt.materialize(composerStartRestartGroup, modifierThen);
        ComposeUiNode.Companion companion = ComposeUiNode.Companion;
        final oc.a constructor = companion.getConstructor();
        composerStartRestartGroup.startReplaceableGroup(1405779621);
        if (composerStartRestartGroup.getApplier() == null) {
            ComposablesKt.invalidApplier();
        }
        composerStartRestartGroup.startReusableNode();
        if (composerStartRestartGroup.getInserting()) {
            composerStartRestartGroup.createNode(new oc.a() { // from class: coil.compose.AsyncImageKt$Content$$inlined$Layout$1
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.ComposeUiNode, java.lang.Object] */
                @Override // oc.a
                @NotNull
                public final ComposeUiNode invoke() {
                    return constructor.invoke();
                }
            });
        } else {
            composerStartRestartGroup.useNode();
        }
        composerStartRestartGroup.disableReusing();
        Composer composerM1380constructorimpl = Updater.m1380constructorimpl(composerStartRestartGroup);
        Updater.m1387setimpl(composerM1380constructorimpl, anonymousClass1, companion.getSetMeasurePolicy());
        Updater.m1387setimpl(composerM1380constructorimpl, density, companion.getSetDensity());
        Updater.m1387setimpl(composerM1380constructorimpl, layoutDirection, companion.getSetLayoutDirection());
        Updater.m1387setimpl(composerM1380constructorimpl, viewConfiguration, companion.getSetViewConfiguration());
        Updater.m1387setimpl(composerM1380constructorimpl, modifierMaterialize, companion.getSetModifier());
        composerStartRestartGroup.enableReusing();
        composerStartRestartGroup.endNode();
        composerStartRestartGroup.endReplaceableGroup();
        composerStartRestartGroup.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: coil.compose.AsyncImageKt.Content.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return m.f77947a;
            }

            public final void invoke(@Nullable Composer composer2, int i11) {
                AsyncImageKt.Content(modifier, painter, str, alignment, contentScale, f10, colorFilter, composer2, i10 | 1);
            }
        });
    }

    private static final Modifier a(Modifier modifier, final String str) {
        return str != null ? SemanticsModifierKt.semantics$default(modifier, false, new l() { // from class: coil.compose.AsyncImageKt$contentDescription$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SemanticsPropertyReceiver) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull SemanticsPropertyReceiver semanticsPropertyReceiver) {
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
                SemanticsPropertiesKt.m3624setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m3613getImageo7Vup1c());
            }
        }, 1, null) : modifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Size b(long j10) {
        if (Constraints.m4025isZeroimpl(j10)) {
            return null;
        }
        return new Size(Constraints.m4017getHasBoundedWidthimpl(j10) ? Dimensions.Dimension(Constraints.m4021getMaxWidthimpl(j10)) : a.b.f5821a, Constraints.m4016getHasBoundedHeightimpl(j10) ? Dimensions.Dimension(Constraints.m4020getMaxHeightimpl(j10)) : a.b.f5821a);
    }

    @Composable
    @NotNull
    public static final ImageRequest updateRequest(@NotNull ImageRequest imageRequest, @NotNull ContentScale contentScale, @Nullable Composer composer, int i10) {
        e eVarCreate;
        composer.startReplaceableGroup(402368983);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(402368983, i10, -1, "coil.compose.updateRequest (AsyncImage.kt:181)");
        }
        if (imageRequest.getDefined().getSizeResolver() == null) {
            if (Intrinsics.areEqual(contentScale, ContentScale.Companion.getNone())) {
                eVarCreate = SizeResolvers.create(Size.f5813d);
            } else {
                composer.startReplaceableGroup(-492369756);
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new ConstraintsSizeResolver();
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceableGroup();
                eVarCreate = (e) objRememberedValue;
            }
            imageRequest = ImageRequest.newBuilder$default(imageRequest, null, 1, null).size(eVarCreate).build();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return imageRequest;
    }
}
