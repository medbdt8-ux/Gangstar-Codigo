package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.UiComposable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.a;
import oc.l;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ScaffoldKt {

    @NotNull
    private static final ProvidableCompositionLocal<FabPlacement> LocalFabPlacement = CompositionLocalKt.staticCompositionLocalOf(new a() { // from class: androidx.compose.material.ScaffoldKt$LocalFabPlacement$1
        @Override // oc.a
        @Nullable
        public final FabPlacement invoke() {
            return null;
        }
    });
    private static final float FabSpacing = Dp.m4065constructorimpl(16);

    /* JADX WARN: Removed duplicated region for block: B:108:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013d  */
    @androidx.compose.runtime.Composable
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: Scaffold-27mzLpw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1203Scaffold27mzLpw(@org.jetbrains.annotations.Nullable androidx.compose.ui.Modifier r40, @org.jetbrains.annotations.Nullable androidx.compose.material.ScaffoldState r41, @org.jetbrains.annotations.Nullable oc.p r42, @org.jetbrains.annotations.Nullable oc.p r43, @org.jetbrains.annotations.Nullable oc.q r44, @org.jetbrains.annotations.Nullable oc.p r45, int r46, boolean r47, @org.jetbrains.annotations.Nullable oc.q r48, boolean r49, @org.jetbrains.annotations.Nullable androidx.compose.ui.graphics.Shape r50, float r51, long r52, long r54, long r56, long r58, long r60, @org.jetbrains.annotations.NotNull final oc.q r62, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r63, final int r64, final int r65, final int r66) {
        /*
            Method dump skipped, instruction units count: 1255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ScaffoldKt.m1203Scaffold27mzLpw(androidx.compose.ui.Modifier, androidx.compose.material.ScaffoldState, oc.p, oc.p, oc.q, oc.p, int, boolean, oc.q, boolean, androidx.compose.ui.graphics.Shape, float, long, long, long, long, long, oc.q, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @UiComposable
    /* JADX INFO: renamed from: ScaffoldLayout-MDYNRJg, reason: not valid java name */
    public static final void m1204ScaffoldLayoutMDYNRJg(final boolean z10, final int i10, final p pVar, final q qVar, final p pVar2, final p pVar3, final p pVar4, Composer composer, final int i11) {
        int i12;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1401632215);
        int i13 = (i11 & 14) == 0 ? (composerStartRestartGroup.changed(z10) ? 4 : 2) | i11 : i11;
        if ((i11 & 112) == 0) {
            i13 |= composerStartRestartGroup.changed(i10) ? 32 : 16;
        }
        if ((i11 & 896) == 0) {
            i13 |= composerStartRestartGroup.changed(pVar) ? 256 : 128;
        }
        if ((i11 & 7168) == 0) {
            i13 |= composerStartRestartGroup.changed(qVar) ? 2048 : 1024;
        }
        if ((57344 & i11) == 0) {
            i13 |= composerStartRestartGroup.changed(pVar2) ? 16384 : 8192;
        }
        if ((458752 & i11) == 0) {
            i13 |= composerStartRestartGroup.changed(pVar3) ? 131072 : 65536;
        }
        if ((3670016 & i11) == 0) {
            i13 |= composerStartRestartGroup.changed(pVar4) ? 1048576 : 524288;
        }
        final int i14 = i13;
        if ((i14 & 2995931) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            Object[] objArr = {pVar, pVar2, pVar3, FabPosition.m1115boximpl(i10), Boolean.valueOf(z10), pVar4, qVar};
            composerStartRestartGroup.startReplaceableGroup(-568225417);
            boolean zChanged = false;
            for (int i15 = 0; i15 < 7; i15++) {
                zChanged |= composerStartRestartGroup.changed(objArr[i15]);
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                i12 = 0;
                objRememberedValue = new p() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // oc.p
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m1206invoke0kLqBqw((SubcomposeMeasureScope) obj, ((Constraints) obj2).m4027unboximpl());
                    }

                    @NotNull
                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final MeasureResult m1206invoke0kLqBqw(@NotNull final SubcomposeMeasureScope SubcomposeLayout, long j10) {
                        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                        final int iM4021getMaxWidthimpl = Constraints.m4021getMaxWidthimpl(j10);
                        final int iM4020getMaxHeightimpl = Constraints.m4020getMaxHeightimpl(j10);
                        final long jM4012copyZbe2FdA$default = Constraints.m4012copyZbe2FdA$default(j10, 0, 0, 0, 0, 10, null);
                        final p pVar5 = pVar;
                        final p pVar6 = pVar2;
                        final p pVar7 = pVar3;
                        final int i16 = i10;
                        final boolean z11 = z10;
                        final p pVar8 = pVar4;
                        final int i17 = i14;
                        final q qVar2 = qVar;
                        return MeasureScope.layout$default(SubcomposeLayout, iM4021getMaxWidthimpl, iM4020getMaxHeightimpl, null, new l() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$1$1.1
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
                                Object obj;
                                Object obj2;
                                final FabPlacement fabPlacement;
                                Object obj3;
                                Integer numValueOf;
                                int height;
                                int iMo347roundToPx0680j_4;
                                int height2;
                                Object obj4;
                                Object obj5;
                                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                List<Measurable> listSubcompose = SubcomposeLayout.subcompose(ScaffoldLayoutContent.TopBar, pVar5);
                                long j11 = jM4012copyZbe2FdA$default;
                                ArrayList arrayList = new ArrayList(listSubcompose.size());
                                int size = listSubcompose.size();
                                for (int i18 = 0; i18 < size; i18++) {
                                    arrayList.add(listSubcompose.get(i18).mo3327measureBRTryo0(j11));
                                }
                                if (arrayList.isEmpty()) {
                                    obj = null;
                                } else {
                                    obj = arrayList.get(0);
                                    int height3 = ((Placeable) obj).getHeight();
                                    int lastIndex = b0.getLastIndex(arrayList);
                                    if (1 <= lastIndex) {
                                        int i19 = 1;
                                        while (true) {
                                            Object obj6 = arrayList.get(i19);
                                            int height4 = ((Placeable) obj6).getHeight();
                                            if (height3 < height4) {
                                                obj = obj6;
                                                height3 = height4;
                                            }
                                            if (i19 == lastIndex) {
                                                break;
                                            } else {
                                                i19++;
                                            }
                                        }
                                    }
                                }
                                Placeable placeable = (Placeable) obj;
                                int height5 = placeable != null ? placeable.getHeight() : 0;
                                List<Measurable> listSubcompose2 = SubcomposeLayout.subcompose(ScaffoldLayoutContent.Snackbar, pVar6);
                                long j12 = jM4012copyZbe2FdA$default;
                                ArrayList arrayList2 = new ArrayList(listSubcompose2.size());
                                int size2 = listSubcompose2.size();
                                for (int i20 = 0; i20 < size2; i20++) {
                                    arrayList2.add(listSubcompose2.get(i20).mo3327measureBRTryo0(j12));
                                }
                                if (arrayList2.isEmpty()) {
                                    obj2 = null;
                                } else {
                                    obj2 = arrayList2.get(0);
                                    int height6 = ((Placeable) obj2).getHeight();
                                    int lastIndex2 = b0.getLastIndex(arrayList2);
                                    if (1 <= lastIndex2) {
                                        int i21 = 1;
                                        while (true) {
                                            Object obj7 = arrayList2.get(i21);
                                            int height7 = ((Placeable) obj7).getHeight();
                                            if (height6 < height7) {
                                                obj2 = obj7;
                                                height6 = height7;
                                            }
                                            if (i21 == lastIndex2) {
                                                break;
                                            } else {
                                                i21++;
                                            }
                                        }
                                    }
                                }
                                Placeable placeable2 = (Placeable) obj2;
                                int height8 = placeable2 != null ? placeable2.getHeight() : 0;
                                List<Measurable> listSubcompose3 = SubcomposeLayout.subcompose(ScaffoldLayoutContent.Fab, pVar7);
                                long j13 = jM4012copyZbe2FdA$default;
                                ArrayList arrayList3 = new ArrayList();
                                Iterator<T> it = listSubcompose3.iterator();
                                while (it.hasNext()) {
                                    Placeable placeableMo3327measureBRTryo0 = ((Measurable) it.next()).mo3327measureBRTryo0(j13);
                                    if (placeableMo3327measureBRTryo0.getHeight() == 0 || placeableMo3327measureBRTryo0.getWidth() == 0) {
                                        placeableMo3327measureBRTryo0 = null;
                                    }
                                    if (placeableMo3327measureBRTryo0 != null) {
                                        arrayList3.add(placeableMo3327measureBRTryo0);
                                    }
                                }
                                if (arrayList3.isEmpty()) {
                                    fabPlacement = null;
                                } else {
                                    if (arrayList3.isEmpty()) {
                                        obj4 = null;
                                    } else {
                                        obj4 = arrayList3.get(0);
                                        int width = ((Placeable) obj4).getWidth();
                                        int lastIndex3 = b0.getLastIndex(arrayList3);
                                        if (1 <= lastIndex3) {
                                            int i22 = 1;
                                            while (true) {
                                                Object obj8 = arrayList3.get(i22);
                                                int width2 = ((Placeable) obj8).getWidth();
                                                if (width < width2) {
                                                    obj4 = obj8;
                                                    width = width2;
                                                }
                                                if (i22 == lastIndex3) {
                                                    break;
                                                } else {
                                                    i22++;
                                                }
                                            }
                                        }
                                    }
                                    Intrinsics.checkNotNull(obj4);
                                    int width3 = ((Placeable) obj4).getWidth();
                                    if (arrayList3.isEmpty()) {
                                        obj5 = null;
                                    } else {
                                        obj5 = arrayList3.get(0);
                                        int height9 = ((Placeable) obj5).getHeight();
                                        int lastIndex4 = b0.getLastIndex(arrayList3);
                                        if (1 <= lastIndex4) {
                                            int i23 = 1;
                                            while (true) {
                                                Object obj9 = arrayList3.get(i23);
                                                int height10 = ((Placeable) obj9).getHeight();
                                                if (height9 < height10) {
                                                    height9 = height10;
                                                    obj5 = obj9;
                                                }
                                                if (i23 == lastIndex4) {
                                                    break;
                                                } else {
                                                    i23++;
                                                }
                                            }
                                        }
                                    }
                                    Intrinsics.checkNotNull(obj5);
                                    fabPlacement = new FabPlacement(z11, FabPosition.m1118equalsimpl0(i16, FabPosition.Companion.m1123getEnd5ygKITE()) ? SubcomposeLayout.getLayoutDirection() == LayoutDirection.Ltr ? (iM4021getMaxWidthimpl - SubcomposeLayout.mo347roundToPx0680j_4(ScaffoldKt.FabSpacing)) - width3 : SubcomposeLayout.mo347roundToPx0680j_4(ScaffoldKt.FabSpacing) : (iM4021getMaxWidthimpl - width3) / 2, width3, ((Placeable) obj5).getHeight());
                                }
                                SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeLayout;
                                ScaffoldLayoutContent scaffoldLayoutContent = ScaffoldLayoutContent.BottomBar;
                                final p pVar9 = pVar8;
                                final int i24 = i17;
                                List<Measurable> listSubcompose4 = subcomposeMeasureScope.subcompose(scaffoldLayoutContent, ComposableLambdaKt.composableLambdaInstance(1529070963, true, new p() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$1$1$1$bottomBarPlaceables$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // oc.p
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj10, Object obj11) {
                                        invoke((Composer) obj10, ((Number) obj11).intValue());
                                        return m.f77947a;
                                    }

                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                    @Composable
                                    public final void invoke(@Nullable Composer composer2, int i25) {
                                        if ((i25 & 11) == 2 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                        } else {
                                            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ScaffoldKt.getLocalFabPlacement().provides(fabPlacement)}, pVar9, composer2, ((i24 >> 15) & 112) | 8);
                                        }
                                    }
                                }));
                                long j14 = jM4012copyZbe2FdA$default;
                                ArrayList arrayList4 = new ArrayList(listSubcompose4.size());
                                int size3 = listSubcompose4.size();
                                for (int i25 = 0; i25 < size3; i25++) {
                                    arrayList4.add(listSubcompose4.get(i25).mo3327measureBRTryo0(j14));
                                }
                                if (arrayList4.isEmpty()) {
                                    obj3 = null;
                                } else {
                                    obj3 = arrayList4.get(0);
                                    int height11 = ((Placeable) obj3).getHeight();
                                    int lastIndex5 = b0.getLastIndex(arrayList4);
                                    if (1 <= lastIndex5) {
                                        int i26 = 1;
                                        while (true) {
                                            Object obj10 = arrayList4.get(i26);
                                            int height12 = ((Placeable) obj10).getHeight();
                                            if (height11 < height12) {
                                                obj3 = obj10;
                                                height11 = height12;
                                            }
                                            if (i26 == lastIndex5) {
                                                break;
                                            } else {
                                                i26++;
                                            }
                                        }
                                    }
                                }
                                Placeable placeable3 = (Placeable) obj3;
                                final int height13 = placeable3 != null ? placeable3.getHeight() : 0;
                                if (fabPlacement != null) {
                                    SubcomposeMeasureScope subcomposeMeasureScope2 = SubcomposeLayout;
                                    boolean z12 = z11;
                                    if (height13 == 0) {
                                        height = fabPlacement.getHeight();
                                        iMo347roundToPx0680j_4 = subcomposeMeasureScope2.mo347roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                    } else if (z12) {
                                        height2 = height13 + (fabPlacement.getHeight() / 2);
                                        numValueOf = Integer.valueOf(height2);
                                    } else {
                                        height = fabPlacement.getHeight() + height13;
                                        iMo347roundToPx0680j_4 = subcomposeMeasureScope2.mo347roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                    }
                                    height2 = height + iMo347roundToPx0680j_4;
                                    numValueOf = Integer.valueOf(height2);
                                } else {
                                    numValueOf = null;
                                }
                                int iIntValue = height8 != 0 ? height8 + (numValueOf != null ? numValueOf.intValue() : height13) : 0;
                                int i27 = iM4020getMaxHeightimpl - height5;
                                final SubcomposeMeasureScope subcomposeMeasureScope3 = SubcomposeLayout;
                                ScaffoldLayoutContent scaffoldLayoutContent2 = ScaffoldLayoutContent.MainContent;
                                final q qVar3 = qVar2;
                                final int i28 = i17;
                                List<Measurable> listSubcompose5 = subcomposeMeasureScope3.subcompose(scaffoldLayoutContent2, ComposableLambdaKt.composableLambdaInstance(-1132241596, true, new p() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$1$1$1$bodyContentPlaceables$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // oc.p
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj11, Object obj12) {
                                        invoke((Composer) obj11, ((Number) obj12).intValue());
                                        return m.f77947a;
                                    }

                                    @Composable
                                    public final void invoke(@Nullable Composer composer2, int i29) {
                                        if ((i29 & 11) == 2 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                        } else {
                                            qVar3.invoke(PaddingKt.m455PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, subcomposeMeasureScope3.mo350toDpu2uoSUM(height13), 7, null), composer2, Integer.valueOf((i28 >> 6) & 112));
                                        }
                                    }
                                }));
                                long j15 = jM4012copyZbe2FdA$default;
                                ArrayList arrayList5 = new ArrayList(listSubcompose5.size());
                                int size4 = listSubcompose5.size();
                                int i29 = 0;
                                while (i29 < size4) {
                                    arrayList5.add(listSubcompose5.get(i29).mo3327measureBRTryo0(Constraints.m4012copyZbe2FdA$default(j15, 0, 0, 0, i27, 7, null)));
                                    i29++;
                                    listSubcompose5 = listSubcompose5;
                                    j15 = j15;
                                }
                                int size5 = arrayList5.size();
                                int i30 = 0;
                                while (i30 < size5) {
                                    Placeable.PlacementScope.place$default(layout, (Placeable) arrayList5.get(i30), 0, height5, 0.0f, 4, null);
                                    i30++;
                                    arrayList4 = arrayList4;
                                    arrayList5 = arrayList5;
                                }
                                ArrayList arrayList6 = arrayList4;
                                int size6 = arrayList.size();
                                for (int i31 = 0; i31 < size6; i31++) {
                                    Placeable.PlacementScope.place$default(layout, (Placeable) arrayList.get(i31), 0, 0, 0.0f, 4, null);
                                }
                                int i32 = iM4020getMaxHeightimpl;
                                int size7 = arrayList2.size();
                                for (int i33 = 0; i33 < size7; i33++) {
                                    Placeable.PlacementScope.place$default(layout, (Placeable) arrayList2.get(i33), 0, i32 - iIntValue, 0.0f, 4, null);
                                }
                                int i34 = iM4020getMaxHeightimpl;
                                int size8 = arrayList6.size();
                                for (int i35 = 0; i35 < size8; i35++) {
                                    Placeable.PlacementScope.place$default(layout, (Placeable) arrayList6.get(i35), 0, i34 - height13, 0.0f, 4, null);
                                }
                                if (fabPlacement != null) {
                                    int i36 = iM4020getMaxHeightimpl;
                                    int size9 = arrayList3.size();
                                    for (int i37 = 0; i37 < size9; i37++) {
                                        Placeable placeable4 = (Placeable) arrayList3.get(i37);
                                        int left = fabPlacement.getLeft();
                                        Intrinsics.checkNotNull(numValueOf);
                                        Placeable.PlacementScope.place$default(layout, placeable4, left, i36 - numValueOf.intValue(), 0.0f, 4, null);
                                    }
                                    m mVar = m.f77947a;
                                }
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
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$2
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
                ScaffoldKt.m1204ScaffoldLayoutMDYNRJg(z10, i10, pVar, qVar, pVar2, pVar3, pVar4, composer2, i11 | 1);
            }
        });
    }

    @NotNull
    public static final ProvidableCompositionLocal<FabPlacement> getLocalFabPlacement() {
        return LocalFabPlacement;
    }

    @Composable
    @NotNull
    public static final ScaffoldState rememberScaffoldState(@Nullable DrawerState drawerState, @Nullable SnackbarHostState snackbarHostState, @Nullable Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(1569641925);
        if ((i11 & 1) != 0) {
            drawerState = DrawerKt.rememberDrawerState(DrawerValue.Closed, null, composer, 6, 2);
        }
        if ((i11 & 2) != 0) {
            composer.startReplaceableGroup(-492369756);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new SnackbarHostState();
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            snackbarHostState = (SnackbarHostState) objRememberedValue;
        }
        composer.startReplaceableGroup(-492369756);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new ScaffoldState(drawerState, snackbarHostState);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        ScaffoldState scaffoldState = (ScaffoldState) objRememberedValue2;
        composer.endReplaceableGroup();
        return scaffoldState;
    }
}
