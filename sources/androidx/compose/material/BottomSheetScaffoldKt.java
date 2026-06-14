package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.math.b;
import oc.a;
import oc.l;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class BottomSheetScaffoldKt {
    private static final float FabSpacing = Dp.m4065constructorimpl(16);

    /* JADX WARN: Removed duplicated region for block: B:100:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:378:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0136  */
    @androidx.compose.runtime.Composable
    @androidx.compose.material.ExperimentalMaterialApi
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][_]]")
    /* JADX INFO: renamed from: BottomSheetScaffold-bGncdBI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m969BottomSheetScaffoldbGncdBI(@org.jetbrains.annotations.NotNull final oc.q r45, @org.jetbrains.annotations.Nullable androidx.compose.ui.Modifier r46, @org.jetbrains.annotations.Nullable androidx.compose.material.BottomSheetScaffoldState r47, @org.jetbrains.annotations.Nullable oc.p r48, @org.jetbrains.annotations.Nullable oc.q r49, @org.jetbrains.annotations.Nullable oc.p r50, int r51, boolean r52, @org.jetbrains.annotations.Nullable androidx.compose.ui.graphics.Shape r53, float r54, long r55, long r57, float r59, @org.jetbrains.annotations.Nullable oc.q r60, boolean r61, @org.jetbrains.annotations.Nullable androidx.compose.ui.graphics.Shape r62, float r63, long r64, long r66, long r68, long r70, long r72, @org.jetbrains.annotations.NotNull final oc.q r74, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r75, final int r76, final int r77, final int r78, final int r79) {
        /*
            Method dump skipped, instruction units count: 1682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.BottomSheetScaffoldKt.m969BottomSheetScaffoldbGncdBI(oc.q, androidx.compose.ui.Modifier, androidx.compose.material.BottomSheetScaffoldState, oc.p, oc.q, oc.p, int, boolean, androidx.compose.ui.graphics.Shape, float, long, long, float, oc.q, boolean, androidx.compose.ui.graphics.Shape, float, long, long, long, long, long, oc.q, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_][androidx.compose.ui.UiComposable][_]]")
    /* JADX INFO: renamed from: BottomSheetScaffoldLayout-KCBPh4w, reason: not valid java name */
    public static final void m970BottomSheetScaffoldLayoutKCBPh4w(final p pVar, final q qVar, final q qVar2, final p pVar2, final p pVar3, final float f10, final int i10, final State<Float> state, final BottomSheetState bottomSheetState, Composer composer, final int i11) {
        int i12;
        Composer composerStartRestartGroup = composer.startRestartGroup(499725572);
        int i13 = (i11 & 14) == 0 ? (composerStartRestartGroup.changed(pVar) ? 4 : 2) | i11 : i11;
        if ((i11 & 112) == 0) {
            i13 |= composerStartRestartGroup.changed(qVar) ? 32 : 16;
        }
        if ((i11 & 896) == 0) {
            i13 |= composerStartRestartGroup.changed(qVar2) ? 256 : 128;
        }
        if ((i11 & 7168) == 0) {
            i13 |= composerStartRestartGroup.changed(pVar2) ? 2048 : 1024;
        }
        if ((57344 & i11) == 0) {
            i13 |= composerStartRestartGroup.changed(pVar3) ? 16384 : 8192;
        }
        if ((458752 & i11) == 0) {
            i13 |= composerStartRestartGroup.changed(f10) ? 131072 : 65536;
        }
        if ((3670016 & i11) == 0) {
            i13 |= composerStartRestartGroup.changed(i10) ? 1048576 : 524288;
        }
        if ((29360128 & i11) == 0) {
            i13 |= composerStartRestartGroup.changed(state) ? 8388608 : 4194304;
        }
        if ((234881024 & i11) == 0) {
            i13 |= composerStartRestartGroup.changed(bottomSheetState) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        final int i14 = i13;
        if ((i14 & 191739611) == 38347922 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            Object[] objArr = {qVar2, state, pVar, qVar, Dp.m4063boximpl(f10), pVar2, FabPosition.m1115boximpl(i10), pVar3, bottomSheetState};
            composerStartRestartGroup.startReplaceableGroup(-568225417);
            boolean zChanged = false;
            for (int i15 = 0; i15 < 9; i15++) {
                zChanged |= composerStartRestartGroup.changed(objArr[i15]);
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                i12 = 0;
                objRememberedValue = new p() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1

                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[BottomSheetValue.values().length];
                            iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                            iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // oc.p
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m977invoke0kLqBqw((SubcomposeMeasureScope) obj, ((Constraints) obj2).m4027unboximpl());
                    }

                    @NotNull
                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final MeasureResult m977invoke0kLqBqw(@NotNull SubcomposeMeasureScope SubcomposeLayout, long j10) {
                        Placeable placeableMo3327measureBRTryo0;
                        int height;
                        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                        int iM4021getMaxWidthimpl = Constraints.m4021getMaxWidthimpl(j10);
                        final int iM4020getMaxHeightimpl = Constraints.m4020getMaxHeightimpl(j10);
                        long jM4012copyZbe2FdA$default = Constraints.m4012copyZbe2FdA$default(j10, 0, 0, 0, 0, 10, null);
                        BottomSheetScaffoldLayoutSlot bottomSheetScaffoldLayoutSlot = BottomSheetScaffoldLayoutSlot.Sheet;
                        final q qVar3 = qVar2;
                        final int i16 = i14;
                        final Placeable placeableMo3327measureBRTryo02 = SubcomposeLayout.subcompose(bottomSheetScaffoldLayoutSlot, ComposableLambdaKt.composableLambdaInstance(520491296, true, new p() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$sheetPlaceable$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // oc.p
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return m.f77947a;
                            }

                            @Composable
                            public final void invoke(@Nullable Composer composer2, int i17) {
                                if ((i17 & 11) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                } else {
                                    qVar3.invoke(Integer.valueOf(iM4020getMaxHeightimpl), composer2, Integer.valueOf((i16 >> 3) & 112));
                                }
                            }
                        })).get(0).mo3327measureBRTryo0(jM4012copyZbe2FdA$default);
                        final int iRoundToInt = b.roundToInt(state.getValue().floatValue());
                        final p pVar4 = pVar;
                        if (pVar4 != null) {
                            final int i17 = i14;
                            placeableMo3327measureBRTryo0 = SubcomposeLayout.subcompose(BottomSheetScaffoldLayoutSlot.TopBar, ComposableLambdaKt.composableLambdaInstance(1988456983, true, new p() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$topBarPlaceable$1$1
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
                                public final void invoke(@Nullable Composer composer2, int i18) {
                                    if ((i18 & 11) == 2 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                    } else {
                                        pVar4.invoke(composer2, Integer.valueOf(i17 & 14));
                                    }
                                }
                            })).get(0).mo3327measureBRTryo0(jM4012copyZbe2FdA$default);
                        } else {
                            placeableMo3327measureBRTryo0 = null;
                        }
                        int height2 = placeableMo3327measureBRTryo0 != null ? placeableMo3327measureBRTryo0.getHeight() : 0;
                        long jM4012copyZbe2FdA$default2 = Constraints.m4012copyZbe2FdA$default(jM4012copyZbe2FdA$default, 0, 0, 0, iM4020getMaxHeightimpl - height2, 7, null);
                        BottomSheetScaffoldLayoutSlot bottomSheetScaffoldLayoutSlot2 = BottomSheetScaffoldLayoutSlot.Body;
                        final q qVar4 = qVar;
                        final float f11 = f10;
                        final int i18 = i14;
                        final Placeable placeableMo3327measureBRTryo03 = SubcomposeLayout.subcompose(bottomSheetScaffoldLayoutSlot2, ComposableLambdaKt.composableLambdaInstance(1466287989, true, new p() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$bodyPlaceable$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // oc.p
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return m.f77947a;
                            }

                            @Composable
                            public final void invoke(@Nullable Composer composer2, int i19) {
                                if ((i19 & 11) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                } else {
                                    qVar4.invoke(PaddingKt.m455PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, f11, 7, null), composer2, Integer.valueOf(i18 & 112));
                                }
                            }
                        })).get(0).mo3327measureBRTryo0(jM4012copyZbe2FdA$default2);
                        p pVar5 = pVar2;
                        final Placeable placeableMo3327measureBRTryo04 = pVar5 != null ? SubcomposeLayout.subcompose(BottomSheetScaffoldLayoutSlot.Fab, pVar5).get(0).mo3327measureBRTryo0(jM4012copyZbe2FdA$default) : null;
                        int width = placeableMo3327measureBRTryo04 != null ? placeableMo3327measureBRTryo04.getWidth() : 0;
                        int height3 = placeableMo3327measureBRTryo04 != null ? placeableMo3327measureBRTryo04.getHeight() : 0;
                        final int iMo347roundToPx0680j_4 = FabPosition.m1118equalsimpl0(i10, FabPosition.Companion.m1122getCenter5ygKITE()) ? (iM4021getMaxWidthimpl - width) / 2 : (iM4021getMaxWidthimpl - width) - SubcomposeLayout.mo347roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing);
                        int i19 = height3 / 2;
                        final int iMo347roundToPx0680j_42 = SubcomposeLayout.mo353toPx0680j_4(f10) < ((float) i19) ? (iRoundToInt - height3) - SubcomposeLayout.mo347roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing) : iRoundToInt - i19;
                        final Placeable placeableMo3327measureBRTryo05 = SubcomposeLayout.subcompose(BottomSheetScaffoldLayoutSlot.Snackbar, pVar3).get(0).mo3327measureBRTryo0(jM4012copyZbe2FdA$default);
                        final int width2 = (iM4021getMaxWidthimpl - placeableMo3327measureBRTryo05.getWidth()) / 2;
                        int i20 = WhenMappings.$EnumSwitchMapping$0[bottomSheetState.getCurrentValue().ordinal()];
                        if (i20 == 1) {
                            height = iMo347roundToPx0680j_42 - placeableMo3327measureBRTryo05.getHeight();
                        } else {
                            if (i20 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            height = iM4020getMaxHeightimpl - placeableMo3327measureBRTryo05.getHeight();
                        }
                        final int i21 = height2;
                        final Placeable placeable = placeableMo3327measureBRTryo0;
                        final int i22 = height;
                        return MeasureScope.layout$default(SubcomposeLayout, iM4021getMaxWidthimpl, iM4020getMaxHeightimpl, null, new l() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // oc.l
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Placeable.PlacementScope) obj);
                                return m.f77947a;
                            }

                            public final void invoke(@NotNull Placeable.PlacementScope layout) {
                                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                Placeable.PlacementScope.placeRelative$default(layout, placeableMo3327measureBRTryo03, 0, i21, 0.0f, 4, null);
                                Placeable placeable2 = placeable;
                                if (placeable2 != null) {
                                    Placeable.PlacementScope.placeRelative$default(layout, placeable2, 0, 0, 0.0f, 4, null);
                                }
                                Placeable.PlacementScope.placeRelative$default(layout, placeableMo3327measureBRTryo02, 0, iRoundToInt, 0.0f, 4, null);
                                Placeable placeable3 = placeableMo3327measureBRTryo04;
                                if (placeable3 != null) {
                                    Placeable.PlacementScope.placeRelative$default(layout, placeable3, iMo347roundToPx0680j_4, iMo347roundToPx0680j_42, 0.0f, 4, null);
                                }
                                Placeable.PlacementScope.placeRelative$default(layout, placeableMo3327measureBRTryo05, width2, i22, 0.0f, 4, null);
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                i12 = 0;
            }
            composerStartRestartGroup.endReplaceableGroup();
            SubcomposeLayoutKt.SubcomposeLayout(null, (p) objRememberedValue, composerStartRestartGroup, i12, 1);
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return m.f77947a;
            }

            public final void invoke(@Nullable Composer composer2, int i16) {
                BottomSheetScaffoldKt.m970BottomSheetScaffoldLayoutKCBPh4w(pVar, qVar, qVar2, pVar2, pVar3, f10, i10, state, bottomSheetState, composer2, i11 | 1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: BottomSheetScaffold_bGncdBI$lambda-4, reason: not valid java name */
    public static final Float m971BottomSheetScaffold_bGncdBI$lambda4(MutableState<Float> mutableState) {
        return mutableState.getValue();
    }

    @Composable
    @ExperimentalMaterialApi
    @NotNull
    public static final BottomSheetScaffoldState rememberBottomSheetScaffoldState(@Nullable DrawerState drawerState, @Nullable BottomSheetState bottomSheetState, @Nullable SnackbarHostState snackbarHostState, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(-1353009744);
        if ((i11 & 1) != 0) {
            drawerState = DrawerKt.rememberDrawerState(DrawerValue.Closed, null, composer, 6, 2);
        }
        if ((i11 & 2) != 0) {
            bottomSheetState = rememberBottomSheetState(BottomSheetValue.Collapsed, null, null, composer, 6, 6);
        }
        if ((i11 & 4) != 0) {
            composer.startReplaceableGroup(-492369756);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new SnackbarHostState();
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            snackbarHostState = (SnackbarHostState) objRememberedValue;
        }
        composer.startReplaceableGroup(1618982084);
        boolean zChanged = composer.changed(drawerState) | composer.changed(bottomSheetState) | composer.changed(snackbarHostState);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new BottomSheetScaffoldState(drawerState, bottomSheetState, snackbarHostState);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        BottomSheetScaffoldState bottomSheetScaffoldState = (BottomSheetScaffoldState) objRememberedValue2;
        composer.endReplaceableGroup();
        return bottomSheetScaffoldState;
    }

    @Composable
    @ExperimentalMaterialApi
    @NotNull
    public static final BottomSheetState rememberBottomSheetState(@NotNull final BottomSheetValue initialValue, @Nullable final AnimationSpec<Float> animationSpec, @Nullable final l lVar, @Nullable Composer composer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        composer.startReplaceableGroup(1808153344);
        if ((i11 & 2) != 0) {
            animationSpec = SwipeableDefaults.INSTANCE.getAnimationSpec();
        }
        if ((i11 & 4) != 0) {
            lVar = new l() { // from class: androidx.compose.material.BottomSheetScaffoldKt.rememberBottomSheetState.1
                @Override // oc.l
                @NotNull
                public final Boolean invoke(@NotNull BottomSheetValue it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            };
        }
        BottomSheetState bottomSheetState = (BottomSheetState) RememberSaveableKt.m1473rememberSaveable(new Object[]{animationSpec}, (Saver) BottomSheetState.Companion.Saver(animationSpec, lVar), (String) null, new a() { // from class: androidx.compose.material.BottomSheetScaffoldKt.rememberBottomSheetState.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final BottomSheetState invoke() {
                return new BottomSheetState(initialValue, animationSpec, lVar);
            }
        }, composer, 72, 4);
        composer.endReplaceableGroup();
        return bottomSheetState;
    }
}
