package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.n;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class LazyGridKt {
    /* JADX WARN: Removed duplicated region for block: B:107:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0131  */
    @androidx.compose.runtime.ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LazyGrid(@org.jetbrains.annotations.Nullable androidx.compose.ui.Modifier r32, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.lazy.grid.LazyGridState r33, @org.jetbrains.annotations.NotNull final oc.p r34, @org.jetbrains.annotations.Nullable androidx.compose.foundation.layout.PaddingValues r35, boolean r36, final boolean r37, @org.jetbrains.annotations.Nullable androidx.compose.foundation.gestures.FlingBehavior r38, final boolean r39, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.Arrangement.Vertical r40, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.Arrangement.Horizontal r41, @org.jetbrains.annotations.NotNull final oc.l r42, @org.jetbrains.annotations.Nullable androidx.compose.runtime.Composer r43, final int r44, final int r45, final int r46) {
        /*
            Method dump skipped, instruction units count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.grid.LazyGridState, oc.p, androidx.compose.foundation.layout.PaddingValues, boolean, boolean, androidx.compose.foundation.gestures.FlingBehavior, boolean, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, oc.l, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    public static final void ScrollPositionUpdater(final LazyGridItemProvider lazyGridItemProvider, final LazyGridState lazyGridState, Composer composer, final int i10) {
        int i11;
        Composer composerStartRestartGroup = composer.startRestartGroup(950944068);
        if ((i10 & 14) == 0) {
            i11 = (composerStartRestartGroup.changed(lazyGridItemProvider) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 112) == 0) {
            i11 |= composerStartRestartGroup.changed(lazyGridState) ? 32 : 16;
        }
        if ((i11 & 91) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else if (lazyGridItemProvider.getItemCount() > 0) {
            lazyGridState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyGridItemProvider);
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new p() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.ScrollPositionUpdater.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return m.f77947a;
            }

            public final void invoke(@Nullable Composer composer2, int i12) {
                LazyGridKt.ScrollPositionUpdater(lazyGridItemProvider, lazyGridState, composer2, i10 | 1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshOverscrollInfo(OverscrollEffect overscrollEffect, LazyGridMeasureResult lazyGridMeasureResult) {
        Object obj;
        LazyMeasuredItem[] items;
        boolean canScrollForward = lazyGridMeasureResult.getCanScrollForward();
        LazyMeasuredLine firstVisibleLine = lazyGridMeasureResult.getFirstVisibleLine();
        if (firstVisibleLine == null || (items = firstVisibleLine.getItems()) == null || (obj = (LazyMeasuredItem) n.firstOrNull(items)) == null) {
            obj = 0;
        }
        overscrollEffect.setEnabled(canScrollForward || (!Intrinsics.areEqual(obj, (Object) 0) || lazyGridMeasureResult.getFirstVisibleLineScrollOffset() != 0));
    }

    @Composable
    private static final p rememberLazyGridMeasurePolicy(final LazyGridItemProvider lazyGridItemProvider, final LazyGridState lazyGridState, final OverscrollEffect overscrollEffect, final p pVar, final PaddingValues paddingValues, final boolean z10, final boolean z11, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, final LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator, Composer composer, int i10, int i11) {
        composer.startReplaceableGroup(1958911962);
        Arrangement.Horizontal horizontal2 = (i11 & 128) != 0 ? null : horizontal;
        Arrangement.Vertical vertical2 = (i11 & 256) == 0 ? vertical : null;
        Object[] objArr = {lazyGridState, overscrollEffect, pVar, paddingValues, Boolean.valueOf(z10), Boolean.valueOf(z11), horizontal2, vertical2, lazyGridItemPlacementAnimator};
        composer.startReplaceableGroup(-568225417);
        boolean zChanged = false;
        for (int i12 = 0; i12 < 9; i12++) {
            zChanged |= composer.changed(objArr[i12]);
        }
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            final Arrangement.Vertical vertical3 = vertical2;
            final Arrangement.Horizontal horizontal3 = horizontal2;
            objRememberedValue = new p() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // oc.p
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m629invoke0kLqBqw((LazyLayoutMeasureScope) obj, ((Constraints) obj2).m4027unboximpl());
                }

                @NotNull
                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final LazyGridMeasureResult m629invoke0kLqBqw(@NotNull final LazyLayoutMeasureScope lazyLayoutMeasureScope, final long j10) {
                    float fMo409getSpacingD9Ej5fM;
                    float fMo409getSpacingD9Ej5fM2;
                    long jIntOffset;
                    int firstVisibleItemScrollOffset;
                    int iM645getLineIndexOfItem_Ze7BM;
                    Intrinsics.checkNotNullParameter(lazyLayoutMeasureScope, "$this$null");
                    CheckScrollableContainerConstraintsKt.m217checkScrollableContainerConstraintsK40F9xA(j10, z11 ? Orientation.Vertical : Orientation.Horizontal);
                    int iMo347roundToPx0680j_4 = z11 ? lazyLayoutMeasureScope.mo347roundToPx0680j_4(paddingValues.mo439calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo347roundToPx0680j_4(PaddingKt.calculateStartPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    int iMo347roundToPx0680j_42 = z11 ? lazyLayoutMeasureScope.mo347roundToPx0680j_4(paddingValues.mo440calculateRightPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo347roundToPx0680j_4(PaddingKt.calculateEndPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    int iMo347roundToPx0680j_43 = lazyLayoutMeasureScope.mo347roundToPx0680j_4(paddingValues.mo441calculateTopPaddingD9Ej5fM());
                    int iMo347roundToPx0680j_44 = lazyLayoutMeasureScope.mo347roundToPx0680j_4(paddingValues.mo438calculateBottomPaddingD9Ej5fM());
                    final int i13 = iMo347roundToPx0680j_43 + iMo347roundToPx0680j_44;
                    final int i14 = iMo347roundToPx0680j_4 + iMo347roundToPx0680j_42;
                    boolean z12 = z11;
                    int i15 = z12 ? i13 : i14;
                    int i16 = (!z12 || z10) ? (z12 && z10) ? iMo347roundToPx0680j_44 : (z12 || z10) ? iMo347roundToPx0680j_42 : iMo347roundToPx0680j_4 : iMo347roundToPx0680j_43;
                    final int i17 = i15 - i16;
                    long jM4037offsetNN6EwU = ConstraintsKt.m4037offsetNN6EwU(j10, -i14, -i13);
                    lazyGridState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyGridItemProvider);
                    final LazyGridSpanLayoutProvider spanLayoutProvider = lazyGridItemProvider.getSpanLayoutProvider();
                    final List list = (List) pVar.invoke(lazyLayoutMeasureScope, Constraints.m4009boximpl(j10));
                    spanLayoutProvider.setSlotsPerLine(list.size());
                    lazyGridState.setDensity$foundation_release(lazyLayoutMeasureScope);
                    lazyGridState.setSlotsPerLine$foundation_release(list.size());
                    if (z11) {
                        Arrangement.Vertical vertical4 = vertical3;
                        if (vertical4 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        fMo409getSpacingD9Ej5fM = vertical4.mo409getSpacingD9Ej5fM();
                    } else {
                        Arrangement.Horizontal horizontal4 = horizontal3;
                        if (horizontal4 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        fMo409getSpacingD9Ej5fM = horizontal4.mo409getSpacingD9Ej5fM();
                    }
                    int iMo347roundToPx0680j_45 = lazyLayoutMeasureScope.mo347roundToPx0680j_4(fMo409getSpacingD9Ej5fM);
                    if (z11) {
                        Arrangement.Horizontal horizontal5 = horizontal3;
                        fMo409getSpacingD9Ej5fM2 = horizontal5 != null ? horizontal5.mo409getSpacingD9Ej5fM() : Dp.m4065constructorimpl(0);
                    } else {
                        Arrangement.Vertical vertical5 = vertical3;
                        fMo409getSpacingD9Ej5fM2 = vertical5 != null ? vertical5.mo409getSpacingD9Ej5fM() : Dp.m4065constructorimpl(0);
                    }
                    final int iMo347roundToPx0680j_46 = lazyLayoutMeasureScope.mo347roundToPx0680j_4(fMo409getSpacingD9Ej5fM2);
                    int itemCount = lazyGridItemProvider.getItemCount();
                    int iM4020getMaxHeightimpl = z11 ? Constraints.m4020getMaxHeightimpl(j10) - i13 : Constraints.m4021getMaxWidthimpl(j10) - i14;
                    if (!z10 || iM4020getMaxHeightimpl > 0) {
                        jIntOffset = IntOffsetKt.IntOffset(iMo347roundToPx0680j_4, iMo347roundToPx0680j_43);
                    } else {
                        boolean z13 = z11;
                        if (!z13) {
                            iMo347roundToPx0680j_4 += iM4020getMaxHeightimpl;
                        }
                        if (z13) {
                            iMo347roundToPx0680j_43 += iM4020getMaxHeightimpl;
                        }
                        jIntOffset = IntOffsetKt.IntOffset(iMo347roundToPx0680j_4, iMo347roundToPx0680j_43);
                    }
                    final long j11 = jIntOffset;
                    LazyGridItemProvider lazyGridItemProvider2 = lazyGridItemProvider;
                    final boolean z14 = z11;
                    final boolean z15 = z10;
                    final LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator2 = lazyGridItemPlacementAnimator;
                    final int i18 = i16;
                    LazyMeasuredItemProvider lazyMeasuredItemProvider = new LazyMeasuredItemProvider(lazyGridItemProvider2, lazyLayoutMeasureScope, iMo347roundToPx0680j_45, new MeasuredItemFactory() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1
                        @Override // androidx.compose.foundation.lazy.grid.MeasuredItemFactory
                        @NotNull
                        /* JADX INFO: renamed from: createItem-PU_OBEw, reason: not valid java name */
                        public final LazyMeasuredItem mo631createItemPU_OBEw(int i19, @NotNull Object key, int i20, int i21, @NotNull Placeable[] placeables) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(placeables, "placeables");
                            return new LazyMeasuredItem(i19, key, z14, i20, i21, z15, lazyLayoutMeasureScope.getLayoutDirection(), i18, i17, placeables, lazyGridItemPlacementAnimator2, j11, null);
                        }
                    });
                    final boolean z16 = z11;
                    final LazyMeasuredLineProvider lazyMeasuredLineProvider = new LazyMeasuredLineProvider(z16, list, iMo347roundToPx0680j_46, itemCount, iMo347roundToPx0680j_45, lazyMeasuredItemProvider, spanLayoutProvider, new MeasuredLineFactory() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1
                        @Override // androidx.compose.foundation.lazy.grid.MeasuredLineFactory
                        @NotNull
                        /* JADX INFO: renamed from: createLine-H9FfpSk, reason: not valid java name */
                        public final LazyMeasuredLine mo632createLineH9FfpSk(int i19, @NotNull LazyMeasuredItem[] items, @NotNull List<GridItemSpan> spans, int i20) {
                            Intrinsics.checkNotNullParameter(items, "items");
                            Intrinsics.checkNotNullParameter(spans, "spans");
                            return new LazyMeasuredLine(i19, items, spans, z16, list.size(), lazyLayoutMeasureScope.getLayoutDirection(), i20, iMo347roundToPx0680j_46, null);
                        }
                    });
                    lazyGridState.setPrefetchInfoRetriever$foundation_release(new l() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // oc.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m630invokebKFJvoY(((LineIndex) obj).m665unboximpl());
                        }

                        @NotNull
                        /* JADX INFO: renamed from: invoke-bKFJvoY, reason: not valid java name */
                        public final ArrayList<Pair<Integer, Constraints>> m630invokebKFJvoY(int i19) {
                            LazyGridSpanLayoutProvider.LineConfiguration lineConfiguration = spanLayoutProvider.getLineConfiguration(i19);
                            int iM603constructorimpl = ItemIndex.m603constructorimpl(lineConfiguration.getFirstItemIndex());
                            ArrayList<Pair<Integer, Constraints>> arrayList = new ArrayList<>(lineConfiguration.getSpans().size());
                            List<GridItemSpan> spans = lineConfiguration.getSpans();
                            LazyMeasuredLineProvider lazyMeasuredLineProvider2 = lazyMeasuredLineProvider;
                            int size = spans.size();
                            int i20 = 0;
                            for (int i21 = 0; i21 < size; i21++) {
                                int iM597getCurrentLineSpanimpl = GridItemSpan.m597getCurrentLineSpanimpl(spans.get(i21).m600unboximpl());
                                arrayList.add(TuplesKt.to(Integer.valueOf(iM603constructorimpl), lazyMeasuredLineProvider2.getChildConstraints$foundation_release().invoke(Integer.valueOf(i20), Integer.valueOf(iM597getCurrentLineSpanimpl))));
                                iM603constructorimpl = ItemIndex.m603constructorimpl(iM603constructorimpl + 1);
                                i20 += iM597getCurrentLineSpanimpl;
                            }
                            return arrayList;
                        }
                    });
                    Snapshot.Companion companion = Snapshot.Companion;
                    LazyGridState lazyGridState2 = lazyGridState;
                    Snapshot snapshotCreateNonObservableSnapshot = companion.createNonObservableSnapshot();
                    try {
                        Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
                        try {
                            if (lazyGridState2.getFirstVisibleItemIndex() < itemCount || itemCount <= 0) {
                                int iM645getLineIndexOfItem_Ze7BM2 = spanLayoutProvider.m645getLineIndexOfItem_Ze7BM(lazyGridState2.getFirstVisibleItemIndex());
                                firstVisibleItemScrollOffset = lazyGridState2.getFirstVisibleItemScrollOffset();
                                iM645getLineIndexOfItem_Ze7BM = iM645getLineIndexOfItem_Ze7BM2;
                            } else {
                                iM645getLineIndexOfItem_Ze7BM = spanLayoutProvider.m645getLineIndexOfItem_Ze7BM(itemCount - 1);
                                firstVisibleItemScrollOffset = 0;
                            }
                            m mVar = m.f77947a;
                            snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                            snapshotCreateNonObservableSnapshot.dispose();
                            LazyGridMeasureResult lazyGridMeasureResultM633measureLazyGridzIfe3eg = LazyGridMeasureKt.m633measureLazyGridzIfe3eg(itemCount, lazyMeasuredLineProvider, lazyMeasuredItemProvider, iM4020getMaxHeightimpl, list.size(), i16, i17, iM645getLineIndexOfItem_Ze7BM, firstVisibleItemScrollOffset, lazyGridState.getScrollToBeConsumed$foundation_release(), jM4037offsetNN6EwU, z11, vertical3, horizontal3, z10, lazyLayoutMeasureScope, lazyGridItemPlacementAnimator, new q() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // oc.q
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    return invoke(((Number) obj).intValue(), ((Number) obj2).intValue(), (l) obj3);
                                }

                                @NotNull
                                public final MeasureResult invoke(int i19, int i20, @NotNull l placement) {
                                    Intrinsics.checkNotNullParameter(placement, "placement");
                                    return lazyLayoutMeasureScope.layout(ConstraintsKt.m4035constrainWidthK40F9xA(j10, i19 + i14), ConstraintsKt.m4034constrainHeightK40F9xA(j10, i20 + i13), o0.emptyMap(), placement);
                                }
                            });
                            LazyGridState lazyGridState3 = lazyGridState;
                            OverscrollEffect overscrollEffect2 = overscrollEffect;
                            lazyGridState3.applyMeasureResult$foundation_release(lazyGridMeasureResultM633measureLazyGridzIfe3eg);
                            LazyGridKt.refreshOverscrollInfo(overscrollEffect2, lazyGridMeasureResultM633measureLazyGridzIfe3eg);
                            return lazyGridMeasureResultM633measureLazyGridzIfe3eg;
                        } catch (Throwable th) {
                            snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        snapshotCreateNonObservableSnapshot.dispose();
                        throw th2;
                    }
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        p pVar2 = (p) objRememberedValue;
        composer.endReplaceableGroup();
        return pVar2;
    }
}
