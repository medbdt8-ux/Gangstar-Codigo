package androidx.compose.material;

import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutIdParentData;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.a;
import oc.l;
import oc.p;
import oc.q;
import oc.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldImplKt {
    public static final int AnimationDuration = 150;

    @NotNull
    private static final Modifier IconDefaultSizeModifier;

    @NotNull
    public static final String LabelId = "Label";

    @NotNull
    public static final String LeadingId = "Leading";
    private static final int PlaceholderAnimationDelayOrDuration = 67;
    private static final int PlaceholderAnimationDuration = 83;

    @NotNull
    public static final String PlaceholderId = "Hint";

    @NotNull
    public static final String TextFieldId = "TextField";

    @NotNull
    public static final String TrailingId = "Trailing";
    private static final long ZeroConstraints = ConstraintsKt.Constraints(0, 0, 0, 0);
    private static final float TextFieldPadding = Dp.m4065constructorimpl(16);
    private static final float HorizontalIconPadding = Dp.m4065constructorimpl(12);

    static {
        float f10 = 48;
        IconDefaultSizeModifier = SizeKt.m483defaultMinSizeVpY3zN4(Modifier.Companion, Dp.m4065constructorimpl(f10), Dp.m4065constructorimpl(f10));
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public static final void CommonDecorationBox(@NotNull final TextFieldType type, @NotNull final String value, @NotNull final p innerTextField, @NotNull final VisualTransformation visualTransformation, @Nullable final p pVar, @Nullable p pVar2, @Nullable p pVar3, @Nullable p pVar4, boolean z10, boolean z11, boolean z12, @NotNull final InteractionSource interactionSource, @NotNull final PaddingValues contentPadding, @NotNull final TextFieldColors colors, @Nullable p pVar5, @Nullable Composer composer, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        Composer composer2;
        final p pVar6;
        final p pVar7;
        final p pVar8;
        final boolean z13;
        final boolean z14;
        final boolean z15;
        final p pVar9;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
        Intrinsics.checkNotNullParameter(visualTransformation, "visualTransformation");
        Intrinsics.checkNotNullParameter(interactionSource, "interactionSource");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Composer composerStartRestartGroup = composer.startRestartGroup(-712568069);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 14) == 0) {
            i13 = (composerStartRestartGroup.changed(type) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 112) == 0) {
            i13 |= composerStartRestartGroup.changed(value) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= RendererCapabilities.MODE_SUPPORT_MASK;
        } else if ((i10 & 896) == 0) {
            i13 |= composerStartRestartGroup.changed(innerTextField) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i13 |= 3072;
        } else if ((i10 & 7168) == 0) {
            i13 |= composerStartRestartGroup.changed(visualTransformation) ? 2048 : 1024;
        }
        if ((i12 & 16) != 0) {
            i13 |= 24576;
        } else if ((57344 & i10) == 0) {
            i13 |= composerStartRestartGroup.changed(pVar) ? 16384 : 8192;
        }
        int i15 = i12 & 32;
        if (i15 != 0) {
            i13 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i10 & 458752) == 0) {
            i13 |= composerStartRestartGroup.changed(pVar2) ? 131072 : 65536;
        }
        int i16 = i12 & 64;
        if (i16 != 0) {
            i13 |= 1572864;
        } else if ((i10 & 3670016) == 0) {
            i13 |= composerStartRestartGroup.changed(pVar3) ? 1048576 : 524288;
        }
        int i17 = i12 & 128;
        if (i17 != 0) {
            i13 |= 12582912;
        } else if ((i10 & 29360128) == 0) {
            i13 |= composerStartRestartGroup.changed(pVar4) ? 8388608 : 4194304;
        }
        int i18 = i12 & 256;
        if (i18 != 0) {
            i13 |= 100663296;
        } else if ((i10 & 234881024) == 0) {
            i13 |= composerStartRestartGroup.changed(z10) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        int i19 = i12 & 512;
        if (i19 != 0) {
            i13 |= 805306368;
        } else if ((i10 & 1879048192) == 0) {
            i13 |= composerStartRestartGroup.changed(z11) ? 536870912 : 268435456;
        }
        final int i20 = i13;
        int i21 = i12 & 1024;
        if (i21 != 0) {
            i14 = i11 | 6;
        } else if ((i11 & 14) == 0) {
            i14 = i11 | (composerStartRestartGroup.changed(z12) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i12 & 2048) != 0) {
            i14 |= 48;
        } else if ((i11 & 112) == 0) {
            i14 |= composerStartRestartGroup.changed(interactionSource) ? 32 : 16;
        }
        int i22 = i14;
        if ((i12 & 4096) != 0) {
            i22 |= RendererCapabilities.MODE_SUPPORT_MASK;
        } else if ((i11 & 896) == 0) {
            i22 |= composerStartRestartGroup.changed(contentPadding) ? 256 : 128;
        }
        if ((i12 & 8192) != 0) {
            i22 |= 3072;
        } else if ((i11 & 7168) == 0) {
            i22 |= composerStartRestartGroup.changed(colors) ? 2048 : 1024;
        }
        int i23 = i12 & 16384;
        if (i23 != 0) {
            i22 |= 24576;
        } else if ((i11 & 57344) == 0) {
            i22 |= composerStartRestartGroup.changed(pVar5) ? 16384 : 8192;
        }
        if ((i20 & 1533916891) == 306783378 && (46811 & i22) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            pVar6 = pVar2;
            pVar7 = pVar3;
            pVar8 = pVar4;
            z13 = z10;
            z14 = z11;
            z15 = z12;
            pVar9 = pVar5;
            composer2 = composerStartRestartGroup;
        } else {
            p pVar10 = i15 != 0 ? null : pVar2;
            p pVar11 = i16 != 0 ? null : pVar3;
            p pVar12 = i17 != 0 ? null : pVar4;
            boolean z16 = i18 != 0 ? false : z10;
            boolean z17 = i19 != 0 ? true : z11;
            boolean z18 = i21 != 0 ? false : z12;
            p pVar13 = i23 != 0 ? null : pVar5;
            composerStartRestartGroup.startReplaceableGroup(511388516);
            boolean zChanged = composerStartRestartGroup.changed(value) | composerStartRestartGroup.changed(visualTransformation);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = visualTransformation.filter(new AnnotatedString(value, null, null, 6, null));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final String text = ((TransformedText) objRememberedValue).getText().getText();
            InputPhase inputPhase = FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, (i22 >> 3) & 14).getValue().booleanValue() ? InputPhase.Focused : text.length() == 0 ? InputPhase.UnfocusedEmpty : InputPhase.UnfocusedNotEmpty;
            final boolean z19 = z17;
            final boolean z20 = z18;
            final int i24 = i22;
            q qVar = new q() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$labelColor$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // oc.q
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return Color.m1821boximpl(m1296invokeXeAY9LY((InputPhase) obj, (Composer) obj2, ((Number) obj3).intValue()));
                }

                @Composable
                /* JADX INFO: renamed from: invoke-XeAY9LY, reason: not valid java name */
                public final long m1296invokeXeAY9LY(@NotNull InputPhase it, @Nullable Composer composer3, int i25) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    composer3.startReplaceableGroup(697243846);
                    TextFieldColors textFieldColors = colors;
                    boolean z21 = z19;
                    boolean z22 = it == InputPhase.UnfocusedEmpty ? false : z20;
                    InteractionSource interactionSource2 = interactionSource;
                    int i26 = (i20 >> 27) & 14;
                    int i27 = i24;
                    long jM1841unboximpl = textFieldColors.labelColor(z21, z22, interactionSource2, composer3, i26 | ((i27 << 3) & 896) | (i27 & 7168)).getValue().m1841unboximpl();
                    composer3.endReplaceableGroup();
                    return jM1841unboximpl;
                }
            };
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Typography typography = materialTheme.getTypography(composerStartRestartGroup, 6);
            TextStyle subtitle1 = typography.getSubtitle1();
            TextStyle caption = typography.getCaption();
            long jM3729getColor0d7_KjU = subtitle1.m3729getColor0d7_KjU();
            Color.Companion companion = Color.Companion;
            boolean z21 = (Color.m1832equalsimpl0(jM3729getColor0d7_KjU, companion.m1867getUnspecified0d7_KjU()) && !Color.m1832equalsimpl0(caption.m3729getColor0d7_KjU(), companion.m1867getUnspecified0d7_KjU())) || (!Color.m1832equalsimpl0(subtitle1.m3729getColor0d7_KjU(), companion.m1867getUnspecified0d7_KjU()) && Color.m1832equalsimpl0(caption.m3729getColor0d7_KjU(), companion.m1867getUnspecified0d7_KjU()));
            TextFieldTransitionScope textFieldTransitionScope = TextFieldTransitionScope.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(2129141006);
            long jM3729getColor0d7_KjU2 = materialTheme.getTypography(composerStartRestartGroup, 6).getCaption().m3729getColor0d7_KjU();
            if (z21 && jM3729getColor0d7_KjU2 == companion.m1867getUnspecified0d7_KjU()) {
                jM3729getColor0d7_KjU2 = ((Color) qVar.invoke(inputPhase, composerStartRestartGroup, 0)).m1841unboximpl();
            }
            long j10 = jM3729getColor0d7_KjU2;
            composerStartRestartGroup.endReplaceableGroup();
            long jM3729getColor0d7_KjU3 = materialTheme.getTypography(composerStartRestartGroup, 6).getSubtitle1().m3729getColor0d7_KjU();
            if (z21 && jM3729getColor0d7_KjU3 == companion.m1867getUnspecified0d7_KjU()) {
                jM3729getColor0d7_KjU3 = ((Color) qVar.invoke(inputPhase, composerStartRestartGroup, 0)).m1841unboximpl();
            }
            final p pVar14 = pVar10;
            final boolean z22 = z18;
            final int i25 = i22;
            final boolean z23 = z17;
            final p pVar15 = pVar11;
            final p pVar16 = pVar12;
            final boolean z24 = z16;
            final boolean z25 = z21;
            final p pVar17 = pVar13;
            composer2 = composerStartRestartGroup;
            textFieldTransitionScope.m1305TransitionDTcfvLk(inputPhase, j10, jM3729getColor0d7_KjU3, qVar, pVar != null, ComposableLambdaKt.composableLambda(composer2, 341865432, true, new t() { // from class: androidx.compose.material.TextFieldImplKt.CommonDecorationBox.3

                /* JADX INFO: renamed from: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[TextFieldType.values().length];
                        iArr[TextFieldType.Filled.ordinal()] = 1;
                        iArr[TextFieldType.Outlined.ordinal()] = 2;
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(6);
                }

                @Override // oc.t
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    m1294invokeRIQooxk(((Number) obj).floatValue(), ((Color) obj2).m1841unboximpl(), ((Color) obj3).m1841unboximpl(), ((Number) obj4).floatValue(), (Composer) obj5, ((Number) obj6).intValue());
                    return m.f77947a;
                }

                /* JADX WARN: Type inference failed for: r14v0 */
                /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r14v4 */
                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                @Composable
                /* JADX INFO: renamed from: invoke-RIQooxk, reason: not valid java name */
                public final void m1294invokeRIQooxk(final float f10, final long j11, final long j12, final float f11, @Nullable Composer composer3, int i26) {
                    int i27;
                    ?? r14;
                    ComposableLambda composableLambda;
                    ComposableLambda composableLambda2;
                    final long jM1841unboximpl;
                    final long jM1841unboximpl2;
                    if ((i26 & 14) == 0) {
                        i27 = (composer3.changed(f10) ? 4 : 2) | i26;
                    } else {
                        i27 = i26;
                    }
                    if ((i26 & 112) == 0) {
                        i27 |= composer3.changed(j11) ? 32 : 16;
                    }
                    if ((i26 & 896) == 0) {
                        i27 |= composer3.changed(j12) ? 256 : 128;
                    }
                    if ((i26 & 7168) == 0) {
                        i27 |= composer3.changed(f11) ? 2048 : 1024;
                    }
                    final int i28 = i27;
                    if ((46811 & i28) == 9362 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    final p pVar18 = pVar;
                    if (pVar18 != null) {
                        final boolean z26 = z25;
                        r14 = 1;
                        composableLambda = ComposableLambdaKt.composableLambda(composer3, 362863774, true, new p() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // oc.p
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return m.f77947a;
                            }

                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                            @Composable
                            public final void invoke(@Nullable Composer composer4, int i29) {
                                if ((i29 & 11) == 2 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
                                TextStyle textStyleLerp = TextStyleKt.lerp(materialTheme2.getTypography(composer4, 6).getSubtitle1(), materialTheme2.getTypography(composer4, 6).getCaption(), f10);
                                TextFieldImplKt.m1293DecorationeuL9pac(j12, z26 ? textStyleLerp.m3724copyHL5avdY((262111 & 1) != 0 ? textStyleLerp.spanStyle.m3686getColor0d7_KjU() : j11, (262111 & 2) != 0 ? textStyleLerp.spanStyle.m3687getFontSizeXSAIIZE() : 0L, (262111 & 4) != 0 ? textStyleLerp.spanStyle.getFontWeight() : null, (262111 & 8) != 0 ? textStyleLerp.spanStyle.m3688getFontStyle4Lr2A7w() : null, (262111 & 16) != 0 ? textStyleLerp.spanStyle.m3689getFontSynthesisZQGJjVo() : null, (262111 & 32) != 0 ? textStyleLerp.spanStyle.getFontFamily() : null, (262111 & 64) != 0 ? textStyleLerp.spanStyle.getFontFeatureSettings() : null, (262111 & 128) != 0 ? textStyleLerp.spanStyle.m3690getLetterSpacingXSAIIZE() : 0L, (262111 & 256) != 0 ? textStyleLerp.spanStyle.m3685getBaselineShift5SSeXJ0() : null, (262111 & 512) != 0 ? textStyleLerp.spanStyle.getTextGeometricTransform() : null, (262111 & 1024) != 0 ? textStyleLerp.spanStyle.getLocaleList() : null, (262111 & 2048) != 0 ? textStyleLerp.spanStyle.m3684getBackground0d7_KjU() : 0L, (262111 & 4096) != 0 ? textStyleLerp.spanStyle.getTextDecoration() : null, (262111 & 8192) != 0 ? textStyleLerp.spanStyle.getShadow() : null, (262111 & 16384) != 0 ? textStyleLerp.paragraphStyle.m3647getTextAlignbuA522U() : null, (262111 & 32768) != 0 ? textStyleLerp.paragraphStyle.m3648getTextDirectionmmuk1to() : null, (262111 & 65536) != 0 ? textStyleLerp.paragraphStyle.m3646getLineHeightXSAIIZE() : 0L, (262111 & 131072) != 0 ? textStyleLerp.paragraphStyle.getTextIndent() : null) : textStyleLerp, null, pVar18, composer4, ((i28 >> 6) & 14) | RendererCapabilities.MODE_SUPPORT_MASK, 0);
                            }
                        });
                    } else {
                        r14 = 1;
                        composableLambda = null;
                    }
                    if (pVar14 == null || text.length() != 0) {
                        composableLambda2 = null;
                    } else {
                        final TextFieldColors textFieldColors = colors;
                        final boolean z27 = z23;
                        final int i29 = i20;
                        final int i30 = i25;
                        final p pVar19 = pVar14;
                        composableLambda2 = ComposableLambdaKt.composableLambda(composer3, 1120552650, r14, new q() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // oc.q
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return m.f77947a;
                            }

                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                            @Composable
                            public final void invoke(@NotNull Modifier modifier, @Nullable Composer composer4, int i31) {
                                Intrinsics.checkNotNullParameter(modifier, "modifier");
                                if ((i31 & 14) == 0) {
                                    i31 |= composer4.changed(modifier) ? 4 : 2;
                                }
                                if ((i31 & 91) == 18 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                Modifier modifierAlpha = AlphaKt.alpha(modifier, f11);
                                TextFieldColors textFieldColors2 = textFieldColors;
                                boolean z28 = z27;
                                int i32 = i29;
                                int i33 = i30;
                                p pVar20 = pVar19;
                                composer4.startReplaceableGroup(733328855);
                                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, composer4, 0);
                                composer4.startReplaceableGroup(-1323940314);
                                Density density = (Density) composer4.consume(CompositionLocalsKt.getLocalDensity());
                                LayoutDirection layoutDirection = (LayoutDirection) composer4.consume(CompositionLocalsKt.getLocalLayoutDirection());
                                ViewConfiguration viewConfiguration = (ViewConfiguration) composer4.consume(CompositionLocalsKt.getLocalViewConfiguration());
                                ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                                a constructor = companion2.getConstructor();
                                q qVarMaterializerOf = LayoutKt.materializerOf(modifierAlpha);
                                if (composer4.getApplier() == null) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor);
                                } else {
                                    composer4.useNode();
                                }
                                composer4.disableReusing();
                                Composer composerM1380constructorimpl = Updater.m1380constructorimpl(composer4);
                                Updater.m1387setimpl(composerM1380constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                                Updater.m1387setimpl(composerM1380constructorimpl, density, companion2.getSetDensity());
                                Updater.m1387setimpl(composerM1380constructorimpl, layoutDirection, companion2.getSetLayoutDirection());
                                Updater.m1387setimpl(composerM1380constructorimpl, viewConfiguration, companion2.getSetViewConfiguration());
                                composer4.enableReusing();
                                qVarMaterializerOf.invoke(SkippableUpdater.m1369boximpl(SkippableUpdater.m1370constructorimpl(composer4)), composer4, 0);
                                composer4.startReplaceableGroup(2058660585);
                                composer4.startReplaceableGroup(-2137368960);
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                composer4.startReplaceableGroup(1188063364);
                                TextFieldImplKt.m1293DecorationeuL9pac(textFieldColors2.placeholderColor(z28, composer4, ((i32 >> 27) & 14) | ((i33 >> 6) & 112)).getValue().m1841unboximpl(), MaterialTheme.INSTANCE.getTypography(composer4, 6).getSubtitle1(), null, pVar20, composer4, (i32 >> 6) & 7168, 4);
                                composer4.endReplaceableGroup();
                                composer4.endReplaceableGroup();
                                composer4.endReplaceableGroup();
                                composer4.endNode();
                                composer4.endReplaceableGroup();
                                composer4.endReplaceableGroup();
                            }
                        });
                    }
                    final String strM1234getString4foXLRw = Strings_androidKt.m1234getString4foXLRw(Strings.Companion.m1229getDefaultErrorMessageUdPEhr4(), composer3, 6);
                    Modifier.Companion companion2 = Modifier.Companion;
                    Object objValueOf = Boolean.valueOf(z22);
                    final boolean z28 = z22;
                    composer3.startReplaceableGroup(511388516);
                    boolean zChanged2 = composer3.changed(objValueOf) | composer3.changed(strM1234getString4foXLRw);
                    Object objRememberedValue2 = composer3.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        objRememberedValue2 = new l() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decorationBoxModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // oc.l
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((SemanticsPropertyReceiver) obj);
                                return m.f77947a;
                            }

                            public final void invoke(@NotNull SemanticsPropertyReceiver semantics) {
                                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                if (z28) {
                                    SemanticsPropertiesKt.error(semantics, strM1234getString4foXLRw);
                                }
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    }
                    composer3.endReplaceableGroup();
                    Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(companion2, false, (l) objRememberedValue2, r14, null);
                    if (colors instanceof TextFieldColorsWithIcons) {
                        composer3.startReplaceableGroup(-1083197894);
                        TextFieldColorsWithIcons textFieldColorsWithIcons = (TextFieldColorsWithIcons) colors;
                        boolean z29 = z23;
                        boolean z30 = z22;
                        InteractionSource interactionSource2 = interactionSource;
                        int i31 = (i20 >> 27) & 14;
                        int i32 = i25;
                        jM1841unboximpl = textFieldColorsWithIcons.leadingIconColor(z29, z30, interactionSource2, composer3, ((i32 << 3) & 896) | i31 | ((i32 << 3) & 112)).getValue().m1841unboximpl();
                        composer3.endReplaceableGroup();
                    } else {
                        composer3.startReplaceableGroup(-1083197798);
                        TextFieldColors textFieldColors2 = colors;
                        boolean z31 = z23;
                        boolean z32 = z22;
                        int i33 = (i20 >> 27) & 14;
                        int i34 = i25;
                        jM1841unboximpl = textFieldColors2.leadingIconColor(z31, z32, composer3, i33 | ((i34 << 3) & 112) | ((i34 >> 3) & 896)).getValue().m1841unboximpl();
                        composer3.endReplaceableGroup();
                    }
                    final p pVar20 = pVar15;
                    ComposableLambda composableLambda3 = pVar20 != null ? ComposableLambdaKt.composableLambda(composer3, 1505327088, r14, new p() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // oc.p
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return m.f77947a;
                        }

                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                        @Composable
                        public final void invoke(@Nullable Composer composer4, int i35) {
                            if ((i35 & 11) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                            } else {
                                TextFieldImplKt.m1293DecorationeuL9pac(jM1841unboximpl, null, null, pVar20, composer4, 0, 6);
                            }
                        }
                    }) : null;
                    if (colors instanceof TextFieldColorsWithIcons) {
                        composer3.startReplaceableGroup(-1083197452);
                        TextFieldColorsWithIcons textFieldColorsWithIcons2 = (TextFieldColorsWithIcons) colors;
                        boolean z33 = z23;
                        boolean z34 = z22;
                        InteractionSource interactionSource3 = interactionSource;
                        int i35 = (i20 >> 27) & 14;
                        int i36 = i25;
                        jM1841unboximpl2 = textFieldColorsWithIcons2.trailingIconColor(z33, z34, interactionSource3, composer3, ((i36 << 3) & 896) | i35 | ((i36 << 3) & 112)).getValue().m1841unboximpl();
                        composer3.endReplaceableGroup();
                    } else {
                        composer3.startReplaceableGroup(-1083197355);
                        TextFieldColors textFieldColors3 = colors;
                        boolean z35 = z23;
                        boolean z36 = z22;
                        int i37 = (i20 >> 27) & 14;
                        int i38 = i25;
                        jM1841unboximpl2 = textFieldColors3.trailingIconColor(z35, z36, composer3, i37 | ((i38 << 3) & 112) | ((i38 >> 3) & 896)).getValue().m1841unboximpl();
                        composer3.endReplaceableGroup();
                    }
                    final p pVar21 = pVar16;
                    ComposableLambda composableLambda4 = pVar21 != null ? ComposableLambdaKt.composableLambda(composer3, -1894727196, r14, new p() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // oc.p
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return m.f77947a;
                        }

                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                        @Composable
                        public final void invoke(@Nullable Composer composer4, int i39) {
                            if ((i39 & 11) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                            } else {
                                TextFieldImplKt.m1293DecorationeuL9pac(jM1841unboximpl2, null, null, pVar21, composer4, 0, 6);
                            }
                        }
                    }) : null;
                    int i39 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    if (i39 == r14) {
                        composer3.startReplaceableGroup(-1083197019);
                        p pVar22 = innerTextField;
                        boolean z37 = z24;
                        PaddingValues paddingValues = contentPadding;
                        int i40 = i20;
                        TextFieldKt.TextFieldLayout(modifierSemantics$default, pVar22, composableLambda, composableLambda2, composableLambda3, composableLambda4, z37, f10, paddingValues, composer3, ((i40 >> 6) & 3670016) | ((i40 >> 3) & 112) | ((i28 << 21) & 29360128) | ((i25 << 18) & 234881024));
                        composer3.endReplaceableGroup();
                        m mVar = m.f77947a;
                        return;
                    }
                    if (i39 != 2) {
                        composer3.startReplaceableGroup(-1083194976);
                        composer3.endReplaceableGroup();
                        m mVar2 = m.f77947a;
                        return;
                    }
                    composer3.startReplaceableGroup(-1083196463);
                    composer3.startReplaceableGroup(-492369756);
                    Object objRememberedValue3 = composer3.rememberedValue();
                    Composer.Companion companion3 = Composer.Companion;
                    if (objRememberedValue3 == companion3.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Size.m1652boximpl(Size.Companion.m1673getZeroNHjbRc()), null, 2, null);
                        composer3.updateRememberedValue(objRememberedValue3);
                    }
                    composer3.endReplaceableGroup();
                    final MutableState mutableState = (MutableState) objRememberedValue3;
                    final PaddingValues paddingValues2 = contentPadding;
                    final p pVar23 = pVar17;
                    final int i41 = i25;
                    ComposableLambda composableLambda5 = ComposableLambdaKt.composableLambda(composer3, 139886979, r14, new p() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$drawBorder$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // oc.p
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return m.f77947a;
                        }

                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                        @Composable
                        public final void invoke(@Nullable Composer composer4, int i42) {
                            if ((i42 & 11) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            Modifier modifierM1171outlineCutout12SF9DM = OutlinedTextFieldKt.m1171outlineCutout12SF9DM(LayoutIdKt.layoutId(Modifier.Companion, OutlinedTextFieldKt.BorderId), mutableState.getValue().m1669unboximpl(), paddingValues2);
                            p pVar24 = pVar23;
                            int i43 = i41;
                            composer4.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), true, composer4, 48);
                            composer4.startReplaceableGroup(-1323940314);
                            Density density = (Density) composer4.consume(CompositionLocalsKt.getLocalDensity());
                            LayoutDirection layoutDirection = (LayoutDirection) composer4.consume(CompositionLocalsKt.getLocalLayoutDirection());
                            ViewConfiguration viewConfiguration = (ViewConfiguration) composer4.consume(CompositionLocalsKt.getLocalViewConfiguration());
                            ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
                            a constructor = companion4.getConstructor();
                            q qVarMaterializerOf = LayoutKt.materializerOf(modifierM1171outlineCutout12SF9DM);
                            if (composer4.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor);
                            } else {
                                composer4.useNode();
                            }
                            composer4.disableReusing();
                            Composer composerM1380constructorimpl = Updater.m1380constructorimpl(composer4);
                            Updater.m1387setimpl(composerM1380constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                            Updater.m1387setimpl(composerM1380constructorimpl, density, companion4.getSetDensity());
                            Updater.m1387setimpl(composerM1380constructorimpl, layoutDirection, companion4.getSetLayoutDirection());
                            Updater.m1387setimpl(composerM1380constructorimpl, viewConfiguration, companion4.getSetViewConfiguration());
                            composer4.enableReusing();
                            qVarMaterializerOf.invoke(SkippableUpdater.m1369boximpl(SkippableUpdater.m1370constructorimpl(composer4)), composer4, 0);
                            composer4.startReplaceableGroup(2058660585);
                            composer4.startReplaceableGroup(-2137368960);
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            composer4.startReplaceableGroup(1029492925);
                            if (pVar24 != null) {
                                pVar24.invoke(composer4, Integer.valueOf((i43 >> 12) & 14));
                            }
                            composer4.endReplaceableGroup();
                            composer4.endReplaceableGroup();
                            composer4.endReplaceableGroup();
                            composer4.endNode();
                            composer4.endReplaceableGroup();
                            composer4.endReplaceableGroup();
                        }
                    });
                    p pVar24 = innerTextField;
                    boolean z38 = z24;
                    Object objValueOf2 = Float.valueOf(f10);
                    composer3.startReplaceableGroup(511388516);
                    boolean zChanged3 = composer3.changed(objValueOf2) | composer3.changed(mutableState);
                    Object objRememberedValue4 = composer3.rememberedValue();
                    if (zChanged3 || objRememberedValue4 == companion3.getEmpty()) {
                        objRememberedValue4 = new l() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // oc.l
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m1295invokeuvyYCjk(((Size) obj).m1669unboximpl());
                                return m.f77947a;
                            }

                            /* JADX INFO: renamed from: invoke-uvyYCjk, reason: not valid java name */
                            public final void m1295invokeuvyYCjk(long j13) {
                                float fM1664getWidthimpl = Size.m1664getWidthimpl(j13) * f10;
                                float fM1661getHeightimpl = Size.m1661getHeightimpl(j13) * f10;
                                if (Size.m1664getWidthimpl(mutableState.getValue().m1669unboximpl()) == fM1664getWidthimpl && Size.m1661getHeightimpl(mutableState.getValue().m1669unboximpl()) == fM1661getHeightimpl) {
                                    return;
                                }
                                mutableState.setValue(Size.m1652boximpl(androidx.compose.ui.geometry.SizeKt.Size(fM1664getWidthimpl, fM1661getHeightimpl)));
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue4);
                    }
                    composer3.endReplaceableGroup();
                    l lVar = (l) objRememberedValue4;
                    PaddingValues paddingValues3 = contentPadding;
                    int i42 = i20;
                    OutlinedTextFieldKt.OutlinedTextFieldLayout(modifierSemantics$default, pVar24, composableLambda2, composableLambda, composableLambda3, composableLambda4, z38, f10, lVar, composableLambda5, paddingValues3, composer3, ((i42 >> 6) & 3670016) | ((i42 >> 3) & 112) | 805306368 | ((i28 << 21) & 29360128), (i25 >> 6) & 14);
                    composer3.endReplaceableGroup();
                    m mVar3 = m.f77947a;
                }
            }), composer2, 1769472);
            pVar6 = pVar10;
            pVar7 = pVar11;
            pVar8 = pVar12;
            z13 = z16;
            z14 = z17;
            z15 = z18;
            pVar9 = pVar13;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: androidx.compose.material.TextFieldImplKt.CommonDecorationBox.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return m.f77947a;
            }

            public final void invoke(@Nullable Composer composer3, int i26) {
                TextFieldImplKt.CommonDecorationBox(type, value, innerTextField, visualTransformation, pVar, pVar6, pVar7, pVar8, z13, z14, z15, interactionSource, contentPadding, colors, pVar9, composer3, i10 | 1, i11, i12);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.Composable
    @androidx.compose.runtime.ComposableOpenTarget(index = 0)
    /* JADX INFO: renamed from: Decoration-euL9pac, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1293DecorationeuL9pac(final long r15, @org.jetbrains.annotations.Nullable androidx.compose.ui.text.TextStyle r17, @org.jetbrains.annotations.Nullable java.lang.Float r18, @org.jetbrains.annotations.NotNull final oc.p r19, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r20, final int r21, final int r22) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TextFieldImplKt.m1293DecorationeuL9pac(long, androidx.compose.ui.text.TextStyle, java.lang.Float, oc.p, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final float getHorizontalIconPadding() {
        return HorizontalIconPadding;
    }

    @NotNull
    public static final Modifier getIconDefaultSizeModifier() {
        return IconDefaultSizeModifier;
    }

    @Nullable
    public static final Object getLayoutId(@NotNull IntrinsicMeasurable intrinsicMeasurable) {
        Intrinsics.checkNotNullParameter(intrinsicMeasurable, "<this>");
        Object parentData = intrinsicMeasurable.getParentData();
        LayoutIdParentData layoutIdParentData = parentData instanceof LayoutIdParentData ? (LayoutIdParentData) parentData : null;
        if (layoutIdParentData != null) {
            return layoutIdParentData.getLayoutId();
        }
        return null;
    }

    public static final float getTextFieldPadding() {
        return TextFieldPadding;
    }

    public static final long getZeroConstraints() {
        return ZeroConstraints;
    }

    public static final int heightOrZero(@Nullable Placeable placeable) {
        if (placeable != null) {
            return placeable.getHeight();
        }
        return 0;
    }

    public static final int widthOrZero(@Nullable Placeable placeable) {
        if (placeable != null) {
            return placeable.getWidth();
        }
        return 0;
    }
}
