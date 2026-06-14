package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.ranges.m;
import oc.l;
import oc.p;
import oc.q;
import oc.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class RowColumnImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final q MaxIntrinsicHeightMeasureBlock(LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? IntrinsicMeasureBlocks.INSTANCE.getHorizontalMaxHeight() : IntrinsicMeasureBlocks.INSTANCE.getVerticalMaxHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q MaxIntrinsicWidthMeasureBlock(LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? IntrinsicMeasureBlocks.INSTANCE.getHorizontalMaxWidth() : IntrinsicMeasureBlocks.INSTANCE.getVerticalMaxWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q MinIntrinsicHeightMeasureBlock(LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? IntrinsicMeasureBlocks.INSTANCE.getHorizontalMinHeight() : IntrinsicMeasureBlocks.INSTANCE.getVerticalMinHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q MinIntrinsicWidthMeasureBlock(LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? IntrinsicMeasureBlocks.INSTANCE.getHorizontalMinWidth() : IntrinsicMeasureBlocks.INSTANCE.getVerticalMinWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CrossAxisAlignment getCrossAxisAlignment(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.getCrossAxisAlignment();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RowColumnParentData getData(IntrinsicMeasurable intrinsicMeasurable) {
        Object parentData = intrinsicMeasurable.getParentData();
        if (parentData instanceof RowColumnParentData) {
            return (RowColumnParentData) parentData;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getFill(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.getFill();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float getWeight(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.getWeight();
        }
        return 0.0f;
    }

    private static final int intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> list, p pVar, p pVar2, int i10, int i11) {
        int iMin = Math.min((list.size() - 1) * i11, i10);
        int size = list.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            IntrinsicMeasurable intrinsicMeasurable = list.get(i12);
            float weight = getWeight(getData(intrinsicMeasurable));
            if (weight == 0.0f) {
                int iMin2 = Math.min(((Number) pVar.invoke(intrinsicMeasurable, Integer.MAX_VALUE)).intValue(), i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, ((Number) pVar2.invoke(intrinsicMeasurable, Integer.valueOf(iMin2))).intValue());
            } else if (weight > 0.0f) {
                f10 += weight;
            }
        }
        int iRoundToInt = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : kotlin.math.b.roundToInt(Math.max(i10 - iMin, 0) / f10);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            IntrinsicMeasurable intrinsicMeasurable2 = list.get(i13);
            float weight2 = getWeight(getData(intrinsicMeasurable2));
            if (weight2 > 0.0f) {
                iMax = Math.max(iMax, ((Number) pVar2.invoke(intrinsicMeasurable2, Integer.valueOf(iRoundToInt != Integer.MAX_VALUE ? kotlin.math.b.roundToInt(iRoundToInt * weight2) : Integer.MAX_VALUE))).intValue());
            }
        }
        return iMax;
    }

    private static final int intrinsicMainAxisSize(List<? extends IntrinsicMeasurable> list, p pVar, int i10, int i11) {
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            IntrinsicMeasurable intrinsicMeasurable = list.get(i13);
            float weight = getWeight(getData(intrinsicMeasurable));
            int iIntValue = ((Number) pVar.invoke(intrinsicMeasurable, Integer.valueOf(i10))).intValue();
            if (weight == 0.0f) {
                i12 += iIntValue;
            } else if (weight > 0.0f) {
                f10 += weight;
                iMax = Math.max(iMax, kotlin.math.b.roundToInt(iIntValue / weight));
            }
        }
        return kotlin.math.b.roundToInt(iMax * f10) + i12 + ((list.size() - 1) * i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int intrinsicSize(List<? extends IntrinsicMeasurable> list, p pVar, p pVar2, int i10, int i11, LayoutOrientation layoutOrientation, LayoutOrientation layoutOrientation2) {
        return layoutOrientation == layoutOrientation2 ? intrinsicMainAxisSize(list, pVar, i10, i11) : intrinsicCrossAxisSize(list, pVar2, pVar, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isRelative(RowColumnParentData rowColumnParentData) {
        CrossAxisAlignment crossAxisAlignment = getCrossAxisAlignment(rowColumnParentData);
        if (crossAxisAlignment != null) {
            return crossAxisAlignment.isRelative$foundation_layout_release();
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: rowColumnMeasurePolicy-TDGSqEk, reason: not valid java name */
    public static final MeasurePolicy m479rowColumnMeasurePolicyTDGSqEk(@NotNull final LayoutOrientation orientation, @NotNull final s arrangement, final float f10, @NotNull final SizeMode crossAxisSize, @NotNull final CrossAxisAlignment crossAxisAlignment) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(arrangement, "arrangement");
        Intrinsics.checkNotNullParameter(crossAxisSize, "crossAxisSize");
        Intrinsics.checkNotNullParameter(crossAxisAlignment, "crossAxisAlignment");
        return new MeasurePolicy() { // from class: androidx.compose.foundation.layout.RowColumnImplKt$rowColumnMeasurePolicy$1
            @Override // androidx.compose.ui.layout.MeasurePolicy
            public int maxIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull List<? extends IntrinsicMeasurable> measurables, int i10) {
                Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                return ((Number) RowColumnImplKt.MaxIntrinsicHeightMeasureBlock(orientation).invoke(measurables, Integer.valueOf(i10), Integer.valueOf(intrinsicMeasureScope.mo347roundToPx0680j_4(f10)))).intValue();
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public int maxIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull List<? extends IntrinsicMeasurable> measurables, int i10) {
                Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                return ((Number) RowColumnImplKt.MaxIntrinsicWidthMeasureBlock(orientation).invoke(measurables, Integer.valueOf(i10), Integer.valueOf(intrinsicMeasureScope.mo347roundToPx0680j_4(f10)))).intValue();
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            @NotNull
            /* JADX INFO: renamed from: measure-3p2s80s */
            public MeasureResult mo40measure3p2s80s(@NotNull final MeasureScope measure, @NotNull final List<? extends Measurable> list, long j10) {
                int i10;
                int iCoerceAtMost;
                float f11;
                int i11;
                int i12;
                int iMax;
                int i13;
                int i14;
                RowColumnParentData[] rowColumnParentDataArr;
                List<? extends Measurable> measurables = list;
                Intrinsics.checkNotNullParameter(measure, "$this$measure");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                OrientationIndependentConstraints orientationIndependentConstraints = new OrientationIndependentConstraints(j10, orientation, null);
                int iMo347roundToPx0680j_4 = measure.mo347roundToPx0680j_4(f10);
                int size = list.size();
                final Placeable[] placeableArr = new Placeable[size];
                int size2 = list.size();
                RowColumnParentData[] rowColumnParentDataArr2 = new RowColumnParentData[size2];
                for (int i15 = 0; i15 < size2; i15++) {
                    rowColumnParentDataArr2[i15] = RowColumnImplKt.getData(measurables.get(i15));
                }
                int size3 = list.size();
                int i16 = 0;
                int iMax2 = 0;
                int i17 = 0;
                int i18 = 0;
                int iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize = 0;
                boolean z10 = false;
                float f12 = 0.0f;
                while (true) {
                    if (i17 >= size3) {
                        break;
                    }
                    Measurable measurable = measurables.get(i17);
                    RowColumnParentData rowColumnParentData = rowColumnParentDataArr2[i17];
                    float weight = RowColumnImplKt.getWeight(rowColumnParentData);
                    if (weight > 0.0f) {
                        f12 += weight;
                        i18++;
                        i13 = i17;
                        i14 = size3;
                        rowColumnParentDataArr = rowColumnParentDataArr2;
                    } else {
                        int mainAxisMax = orientationIndependentConstraints.getMainAxisMax();
                        i13 = i17;
                        i14 = size3;
                        rowColumnParentDataArr = rowColumnParentDataArr2;
                        Placeable placeableMo3327measureBRTryo0 = measurable.mo3327measureBRTryo0(OrientationIndependentConstraints.copy$default(orientationIndependentConstraints, 0, mainAxisMax != Integer.MAX_VALUE ? mainAxisMax - iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize : Integer.MAX_VALUE, 0, 0, 8, null).m450toBoxConstraintsOenEA2s(orientation));
                        int iMin = Math.min(iMo347roundToPx0680j_4, (mainAxisMax - iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize) - RowColumnImplKt.rowColumnMeasurePolicy_TDGSqEk$mainAxisSize(placeableMo3327measureBRTryo0, orientation));
                        iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize += RowColumnImplKt.rowColumnMeasurePolicy_TDGSqEk$mainAxisSize(placeableMo3327measureBRTryo0, orientation) + iMin;
                        iMax2 = Math.max(iMax2, RowColumnImplKt.rowColumnMeasurePolicy_TDGSqEk$crossAxisSize(placeableMo3327measureBRTryo0, orientation));
                        boolean z11 = z10 || RowColumnImplKt.isRelative(rowColumnParentData);
                        placeableArr[i13] = placeableMo3327measureBRTryo0;
                        i16 = iMin;
                        z10 = z11;
                    }
                    i17 = i13 + 1;
                    rowColumnParentDataArr2 = rowColumnParentDataArr;
                    size3 = i14;
                }
                int i19 = iMax2;
                final RowColumnParentData[] rowColumnParentDataArr3 = rowColumnParentDataArr2;
                if (i18 == 0) {
                    iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize -= i16;
                    i10 = i19;
                    iCoerceAtMost = 0;
                } else {
                    int i20 = iMo347roundToPx0680j_4 * (i18 - 1);
                    int mainAxisMin = (((f12 <= 0.0f || orientationIndependentConstraints.getMainAxisMax() == Integer.MAX_VALUE) ? orientationIndependentConstraints.getMainAxisMin() : orientationIndependentConstraints.getMainAxisMax()) - iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize) - i20;
                    float f13 = f12 > 0.0f ? mainAxisMin / f12 : 0.0f;
                    int iRoundToInt = 0;
                    for (int i21 = 0; i21 < size2; i21++) {
                        iRoundToInt += kotlin.math.b.roundToInt(RowColumnImplKt.getWeight(rowColumnParentDataArr3[i21]) * f13);
                    }
                    int size4 = list.size();
                    int i22 = mainAxisMin - iRoundToInt;
                    i10 = i19;
                    int i23 = 0;
                    int iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize2 = 0;
                    while (i23 < size4) {
                        if (placeableArr[i23] == null) {
                            Measurable measurable2 = measurables.get(i23);
                            RowColumnParentData rowColumnParentData2 = rowColumnParentDataArr3[i23];
                            float weight2 = RowColumnImplKt.getWeight(rowColumnParentData2);
                            if (weight2 <= 0.0f) {
                                throw new IllegalStateException("All weights <= 0 should have placeables");
                            }
                            int sign = kotlin.math.b.getSign(i22);
                            int i24 = i22 - sign;
                            int iMax3 = Math.max(0, kotlin.math.b.roundToInt(weight2 * f13) + sign);
                            f11 = f13;
                            if (!RowColumnImplKt.getFill(rowColumnParentData2) || iMax3 == Integer.MAX_VALUE) {
                                i11 = size4;
                                i12 = 0;
                            } else {
                                i12 = iMax3;
                                i11 = size4;
                            }
                            Placeable placeableMo3327measureBRTryo02 = measurable2.mo3327measureBRTryo0(new OrientationIndependentConstraints(i12, iMax3, 0, orientationIndependentConstraints.getCrossAxisMax()).m450toBoxConstraintsOenEA2s(orientation));
                            iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize2 += RowColumnImplKt.rowColumnMeasurePolicy_TDGSqEk$mainAxisSize(placeableMo3327measureBRTryo02, orientation);
                            int iMax4 = Math.max(i10, RowColumnImplKt.rowColumnMeasurePolicy_TDGSqEk$crossAxisSize(placeableMo3327measureBRTryo02, orientation));
                            boolean z12 = z10 || RowColumnImplKt.isRelative(rowColumnParentData2);
                            placeableArr[i23] = placeableMo3327measureBRTryo02;
                            i10 = iMax4;
                            z10 = z12;
                            i22 = i24;
                        } else {
                            f11 = f13;
                            i11 = size4;
                        }
                        i23++;
                        measurables = list;
                        f13 = f11;
                        size4 = i11;
                    }
                    iCoerceAtMost = m.coerceAtMost(iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize2 + i20, orientationIndependentConstraints.getMainAxisMax() - iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize);
                }
                final Ref$IntRef ref$IntRef = new Ref$IntRef();
                if (z10) {
                    iMax = 0;
                    for (int i25 = 0; i25 < size; i25++) {
                        Placeable placeable = placeableArr[i25];
                        Intrinsics.checkNotNull(placeable);
                        CrossAxisAlignment crossAxisAlignment2 = RowColumnImplKt.getCrossAxisAlignment(rowColumnParentDataArr3[i25]);
                        Integer numCalculateAlignmentLinePosition$foundation_layout_release = crossAxisAlignment2 != null ? crossAxisAlignment2.calculateAlignmentLinePosition$foundation_layout_release(placeable) : null;
                        if (numCalculateAlignmentLinePosition$foundation_layout_release != null) {
                            int i26 = ref$IntRef.element;
                            int iIntValue = numCalculateAlignmentLinePosition$foundation_layout_release.intValue();
                            if (iIntValue == Integer.MIN_VALUE) {
                                iIntValue = 0;
                            }
                            ref$IntRef.element = Math.max(i26, iIntValue);
                            int iRowColumnMeasurePolicy_TDGSqEk$crossAxisSize = RowColumnImplKt.rowColumnMeasurePolicy_TDGSqEk$crossAxisSize(placeable, orientation);
                            LayoutOrientation layoutOrientation = orientation;
                            int iIntValue2 = numCalculateAlignmentLinePosition$foundation_layout_release.intValue();
                            if (iIntValue2 == Integer.MIN_VALUE) {
                                iIntValue2 = RowColumnImplKt.rowColumnMeasurePolicy_TDGSqEk$crossAxisSize(placeable, layoutOrientation);
                            }
                            iMax = Math.max(iMax, iRowColumnMeasurePolicy_TDGSqEk$crossAxisSize - iIntValue2);
                        }
                    }
                } else {
                    iMax = 0;
                }
                final int iMax5 = Math.max(iRowColumnMeasurePolicy_TDGSqEk$mainAxisSize + iCoerceAtMost, orientationIndependentConstraints.getMainAxisMin());
                final int iMax6 = (orientationIndependentConstraints.getCrossAxisMax() == Integer.MAX_VALUE || crossAxisSize != SizeMode.Expand) ? Math.max(i10, Math.max(orientationIndependentConstraints.getCrossAxisMin(), ref$IntRef.element + iMax)) : orientationIndependentConstraints.getCrossAxisMax();
                LayoutOrientation layoutOrientation2 = orientation;
                LayoutOrientation layoutOrientation3 = LayoutOrientation.Horizontal;
                int i27 = layoutOrientation2 == layoutOrientation3 ? iMax5 : iMax6;
                int i28 = layoutOrientation2 == layoutOrientation3 ? iMax6 : iMax5;
                int size5 = list.size();
                final int[] iArr = new int[size5];
                for (int i29 = 0; i29 < size5; i29++) {
                    iArr[i29] = 0;
                }
                final s sVar = arrangement;
                final LayoutOrientation layoutOrientation4 = orientation;
                final CrossAxisAlignment crossAxisAlignment3 = crossAxisAlignment;
                return MeasureScope.layout$default(measure, i27, i28, null, new l() { // from class: androidx.compose.foundation.layout.RowColumnImplKt$rowColumnMeasurePolicy$1$measure$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Placeable.PlacementScope) obj);
                        return kotlin.m.f77947a;
                    }

                    public final void invoke(@NotNull Placeable.PlacementScope layout) {
                        int[] iArr2;
                        int i30;
                        Intrinsics.checkNotNullParameter(layout, "$this$layout");
                        int size6 = list.size();
                        int[] iArr3 = new int[size6];
                        int i31 = 0;
                        for (int i32 = 0; i32 < size6; i32++) {
                            Placeable placeable2 = placeableArr[i32];
                            Intrinsics.checkNotNull(placeable2);
                            iArr3[i32] = RowColumnImplKt.rowColumnMeasurePolicy_TDGSqEk$mainAxisSize(placeable2, layoutOrientation4);
                        }
                        sVar.invoke(Integer.valueOf(iMax5), iArr3, measure.getLayoutDirection(), measure, iArr);
                        Placeable[] placeableArr2 = placeableArr;
                        RowColumnParentData[] rowColumnParentDataArr4 = rowColumnParentDataArr3;
                        CrossAxisAlignment crossAxisAlignment4 = crossAxisAlignment3;
                        int i33 = iMax6;
                        LayoutOrientation layoutOrientation5 = layoutOrientation4;
                        MeasureScope measureScope = measure;
                        Ref$IntRef ref$IntRef2 = ref$IntRef;
                        int[] iArr4 = iArr;
                        int length = placeableArr2.length;
                        int i34 = 0;
                        while (i31 < length) {
                            Placeable placeable3 = placeableArr2[i31];
                            int i35 = i34 + 1;
                            Intrinsics.checkNotNull(placeable3);
                            CrossAxisAlignment crossAxisAlignment5 = RowColumnImplKt.getCrossAxisAlignment(rowColumnParentDataArr4[i34]);
                            if (crossAxisAlignment5 == null) {
                                crossAxisAlignment5 = crossAxisAlignment4;
                            }
                            int iRowColumnMeasurePolicy_TDGSqEk$crossAxisSize2 = i33 - RowColumnImplKt.rowColumnMeasurePolicy_TDGSqEk$crossAxisSize(placeable3, layoutOrientation5);
                            LayoutOrientation layoutOrientation6 = LayoutOrientation.Horizontal;
                            Placeable[] placeableArr3 = placeableArr2;
                            int i36 = length;
                            int iAlign$foundation_layout_release = crossAxisAlignment5.align$foundation_layout_release(iRowColumnMeasurePolicy_TDGSqEk$crossAxisSize2, layoutOrientation5 == layoutOrientation6 ? LayoutDirection.Ltr : measureScope.getLayoutDirection(), placeable3, ref$IntRef2.element);
                            if (layoutOrientation5 == layoutOrientation6) {
                                iArr2 = iArr4;
                                i30 = i31;
                                Placeable.PlacementScope.place$default(layout, placeable3, iArr4[i34], iAlign$foundation_layout_release, 0.0f, 4, null);
                            } else {
                                iArr2 = iArr4;
                                i30 = i31;
                                Placeable.PlacementScope.place$default(layout, placeable3, iAlign$foundation_layout_release, iArr2[i34], 0.0f, 4, null);
                            }
                            i31 = i30 + 1;
                            i34 = i35;
                            length = i36;
                            placeableArr2 = placeableArr3;
                            iArr4 = iArr2;
                        }
                    }
                }, 4, null);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public int minIntrinsicHeight(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull List<? extends IntrinsicMeasurable> measurables, int i10) {
                Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                return ((Number) RowColumnImplKt.MinIntrinsicHeightMeasureBlock(orientation).invoke(measurables, Integer.valueOf(i10), Integer.valueOf(intrinsicMeasureScope.mo347roundToPx0680j_4(f10)))).intValue();
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public int minIntrinsicWidth(@NotNull IntrinsicMeasureScope intrinsicMeasureScope, @NotNull List<? extends IntrinsicMeasurable> measurables, int i10) {
                Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                return ((Number) RowColumnImplKt.MinIntrinsicWidthMeasureBlock(orientation).invoke(measurables, Integer.valueOf(i10), Integer.valueOf(intrinsicMeasureScope.mo347roundToPx0680j_4(f10)))).intValue();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int rowColumnMeasurePolicy_TDGSqEk$crossAxisSize(Placeable placeable, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? placeable.getHeight() : placeable.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int rowColumnMeasurePolicy_TDGSqEk$mainAxisSize(Placeable placeable, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? placeable.getWidth() : placeable.getHeight();
    }
}
