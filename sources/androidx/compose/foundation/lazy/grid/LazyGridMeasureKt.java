package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.b;
import kotlin.ranges.g;
import kotlin.ranges.m;
import oc.l;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class LazyGridMeasureKt {
    private static final List<LazyGridPositionedItem> calculateItemsOffsets(List<LazyMeasuredLine> list, int i10, int i11, int i12, int i13, int i14, boolean z10, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z11, Density density) {
        int i15 = z10 ? i11 : i10;
        boolean z12 = i12 < Math.min(i15, i13);
        if (z12 && i14 != 0) {
            throw new IllegalStateException("Check failed.");
        }
        int size = list.size();
        int length = 0;
        for (int i16 = 0; i16 < size; i16++) {
            length += list.get(i16).getItems().length;
        }
        ArrayList arrayList = new ArrayList(length);
        if (z12) {
            int size2 = list.size();
            int[] iArr = new int[size2];
            for (int i17 = 0; i17 < size2; i17++) {
                iArr[i17] = list.get(calculateItemsOffsets$reverseAware(i17, z11, size2)).getMainAxisSize();
            }
            int[] iArr2 = new int[size2];
            for (int i18 = 0; i18 < size2; i18++) {
                iArr2[i18] = 0;
            }
            if (z10) {
                if (vertical == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                vertical.arrange(density, i15, iArr, iArr2);
            } else {
                if (horizontal == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                horizontal.arrange(density, i15, iArr, LayoutDirection.Ltr, iArr2);
            }
            g indices = n.getIndices(iArr2);
            if (z11) {
                indices = m.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int mainAxisSize = iArr2[first];
                    LazyMeasuredLine lazyMeasuredLine = list.get(calculateItemsOffsets$reverseAware(first, z11, size2));
                    if (z11) {
                        mainAxisSize = (i15 - mainAxisSize) - lazyMeasuredLine.getMainAxisSize();
                    }
                    arrayList.addAll(lazyMeasuredLine.position(mainAxisSize, i10, i11));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size3 = list.size();
            int mainAxisSizeWithSpacings = i14;
            for (int i19 = 0; i19 < size3; i19++) {
                LazyMeasuredLine lazyMeasuredLine2 = list.get(i19);
                arrayList.addAll(lazyMeasuredLine2.position(mainAxisSizeWithSpacings, i10, i11));
                mainAxisSizeWithSpacings += lazyMeasuredLine2.getMainAxisSizeWithSpacings();
            }
        }
        return arrayList;
    }

    private static final int calculateItemsOffsets$reverseAware(int i10, boolean z10, int i11) {
        return !z10 ? i10 : (i11 - i10) - 1;
    }

    @NotNull
    /* JADX INFO: renamed from: measureLazyGrid-zIfe3eg, reason: not valid java name */
    public static final LazyGridMeasureResult m633measureLazyGridzIfe3eg(int i10, @NotNull LazyMeasuredLineProvider lazyMeasuredLineProvider, @NotNull LazyMeasuredItemProvider measuredItemProvider, int i11, int i12, int i13, int i14, int i15, int i16, float f10, long j10, boolean z10, @Nullable Arrangement.Vertical vertical, @Nullable Arrangement.Horizontal horizontal, boolean z11, @NotNull Density density, @NotNull LazyGridItemPlacementAnimator placementAnimator, @NotNull q layout) {
        int i17;
        int i18;
        int iM655constructorimpl;
        int i19;
        int i20;
        LazyMeasuredLine lazyMeasuredLine;
        int i21;
        LazyMeasuredLineProvider measuredLineProvider = lazyMeasuredLineProvider;
        Intrinsics.checkNotNullParameter(measuredLineProvider, "measuredLineProvider");
        Intrinsics.checkNotNullParameter(measuredItemProvider, "measuredItemProvider");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(placementAnimator, "placementAnimator");
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (i13 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i14 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i10 <= 0) {
            return new LazyGridMeasureResult(null, 0, false, 0.0f, (MeasureResult) layout.invoke(Integer.valueOf(Constraints.m4023getMinWidthimpl(j10)), Integer.valueOf(Constraints.m4022getMinHeightimpl(j10)), new l() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$1
                public final void invoke(@NotNull Placeable.PlacementScope invoke) {
                    Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Placeable.PlacementScope) obj);
                    return kotlin.m.f77947a;
                }
            }), b0.emptyList(), -i13, i11 + i14, 0, z11, z10 ? Orientation.Vertical : Orientation.Horizontal, i14);
        }
        int iRoundToInt = b.roundToInt(f10);
        int i22 = i16 - iRoundToInt;
        int iM655constructorimpl2 = i15;
        if (LineIndex.m658equalsimpl0(iM655constructorimpl2, LineIndex.m655constructorimpl(0)) && i22 < 0) {
            iRoundToInt += i22;
            i22 = 0;
        }
        ArrayList arrayList = new ArrayList();
        int mainAxisSizeWithSpacings = i22 - i13;
        int i23 = -i13;
        while (mainAxisSizeWithSpacings < 0 && iM655constructorimpl2 - LineIndex.m655constructorimpl(0) > 0) {
            iM655constructorimpl2 = LineIndex.m655constructorimpl(iM655constructorimpl2 - 1);
            LazyMeasuredLine lazyMeasuredLineM651getAndMeasurebKFJvoY = measuredLineProvider.m651getAndMeasurebKFJvoY(iM655constructorimpl2);
            arrayList.add(0, lazyMeasuredLineM651getAndMeasurebKFJvoY);
            mainAxisSizeWithSpacings += lazyMeasuredLineM651getAndMeasurebKFJvoY.getMainAxisSizeWithSpacings();
        }
        if (mainAxisSizeWithSpacings < i23) {
            i17 = iRoundToInt + mainAxisSizeWithSpacings;
            i18 = i23;
        } else {
            int i24 = mainAxisSizeWithSpacings;
            i17 = iRoundToInt;
            i18 = i24;
        }
        int i25 = i18 + i13;
        int i26 = i11 + i14;
        int i27 = iM655constructorimpl2;
        int iCoerceAtLeast = m.coerceAtLeast(i26, 0);
        int mainAxisSizeWithSpacings2 = -i25;
        int size = arrayList.size();
        int iM655constructorimpl3 = i27;
        int i28 = i26;
        for (int i29 = 0; i29 < size; i29++) {
            LazyMeasuredLine lazyMeasuredLine2 = (LazyMeasuredLine) arrayList.get(i29);
            iM655constructorimpl3 = LineIndex.m655constructorimpl(iM655constructorimpl3 + 1);
            mainAxisSizeWithSpacings2 += lazyMeasuredLine2.getMainAxisSizeWithSpacings();
        }
        int mainAxisSizeWithSpacings3 = i25;
        int iM655constructorimpl4 = iM655constructorimpl3;
        while (true) {
            if (mainAxisSizeWithSpacings2 > iCoerceAtLeast && !arrayList.isEmpty()) {
                break;
            }
            int i30 = iCoerceAtLeast;
            LazyMeasuredLine lazyMeasuredLineM651getAndMeasurebKFJvoY2 = measuredLineProvider.m651getAndMeasurebKFJvoY(iM655constructorimpl4);
            if (lazyMeasuredLineM651getAndMeasurebKFJvoY2.isEmpty()) {
                LineIndex.m655constructorimpl(iM655constructorimpl4 - 1);
                break;
            }
            int i31 = i23;
            int i32 = i28;
            mainAxisSizeWithSpacings2 += lazyMeasuredLineM651getAndMeasurebKFJvoY2.getMainAxisSizeWithSpacings();
            if (mainAxisSizeWithSpacings2 > i31 || ((LazyMeasuredItem) n.last(lazyMeasuredLineM651getAndMeasurebKFJvoY2.getItems())).m647getIndexVZbfaAc() == i10 - 1) {
                arrayList.add(lazyMeasuredLineM651getAndMeasurebKFJvoY2);
                iM655constructorimpl = i27;
            } else {
                iM655constructorimpl = LineIndex.m655constructorimpl(iM655constructorimpl4 + 1);
                mainAxisSizeWithSpacings3 -= lazyMeasuredLineM651getAndMeasurebKFJvoY2.getMainAxisSizeWithSpacings();
            }
            iM655constructorimpl4 = LineIndex.m655constructorimpl(iM655constructorimpl4 + 1);
            i27 = iM655constructorimpl;
            i23 = i31;
            iCoerceAtLeast = i30;
            i28 = i32;
            measuredLineProvider = lazyMeasuredLineProvider;
        }
        if (mainAxisSizeWithSpacings2 < i11) {
            int i33 = i11 - mainAxisSizeWithSpacings2;
            mainAxisSizeWithSpacings3 -= i33;
            mainAxisSizeWithSpacings2 += i33;
            int iM655constructorimpl5 = i27;
            while (true) {
                if (mainAxisSizeWithSpacings3 >= i13) {
                    i19 = i23;
                    i20 = 0;
                    break;
                }
                if (iM655constructorimpl5 - LineIndex.m655constructorimpl(0) <= 0) {
                    i20 = 0;
                    i19 = i23;
                    break;
                }
                iM655constructorimpl5 = LineIndex.m655constructorimpl(iM655constructorimpl5 - 1);
                int i34 = i23;
                LazyMeasuredLine lazyMeasuredLineM651getAndMeasurebKFJvoY3 = measuredLineProvider.m651getAndMeasurebKFJvoY(iM655constructorimpl5);
                arrayList.add(0, lazyMeasuredLineM651getAndMeasurebKFJvoY3);
                mainAxisSizeWithSpacings3 += lazyMeasuredLineM651getAndMeasurebKFJvoY3.getMainAxisSizeWithSpacings();
                i23 = i34;
            }
            i17 += i33;
            if (mainAxisSizeWithSpacings3 < 0) {
                i17 += mainAxisSizeWithSpacings3;
                mainAxisSizeWithSpacings2 += mainAxisSizeWithSpacings3;
                mainAxisSizeWithSpacings3 = i20;
            }
        } else {
            i19 = i23;
            i20 = 0;
        }
        float f11 = (b.getSign(b.roundToInt(f10)) != b.getSign(i17) || Math.abs(b.roundToInt(f10)) < Math.abs(i17)) ? f10 : i17;
        int i35 = -mainAxisSizeWithSpacings3;
        LazyMeasuredLine lazyMeasuredLine3 = (LazyMeasuredLine) b0.first((List) arrayList);
        if (i13 > 0) {
            int size2 = arrayList.size();
            int i36 = mainAxisSizeWithSpacings3;
            LazyMeasuredLine lazyMeasuredLine4 = lazyMeasuredLine3;
            int i37 = i20;
            while (i37 < size2) {
                int mainAxisSizeWithSpacings4 = ((LazyMeasuredLine) arrayList.get(i37)).getMainAxisSizeWithSpacings();
                if (i36 == 0 || mainAxisSizeWithSpacings4 > i36 || i37 == b0.getLastIndex(arrayList)) {
                    break;
                }
                i36 -= mainAxisSizeWithSpacings4;
                i37++;
                lazyMeasuredLine4 = (LazyMeasuredLine) arrayList.get(i37);
            }
            lazyMeasuredLine = lazyMeasuredLine4;
            i21 = i36;
        } else {
            lazyMeasuredLine = lazyMeasuredLine3;
            i21 = mainAxisSizeWithSpacings3;
        }
        int iM4021getMaxWidthimpl = z10 ? Constraints.m4021getMaxWidthimpl(j10) : ConstraintsKt.m4035constrainWidthK40F9xA(j10, mainAxisSizeWithSpacings2);
        int iM4034constrainHeightK40F9xA = z10 ? ConstraintsKt.m4034constrainHeightK40F9xA(j10, mainAxisSizeWithSpacings2) : Constraints.m4020getMaxHeightimpl(j10);
        int i38 = i28;
        float f12 = f11;
        int i39 = i19;
        final List<LazyGridPositionedItem> listCalculateItemsOffsets = calculateItemsOffsets(arrayList, iM4021getMaxWidthimpl, iM4034constrainHeightK40F9xA, mainAxisSizeWithSpacings2, i11, i35, z10, vertical, horizontal, z11, density);
        int i40 = mainAxisSizeWithSpacings2;
        placementAnimator.onMeasured((int) f12, iM4021getMaxWidthimpl, iM4034constrainHeightK40F9xA, i12, z11, listCalculateItemsOffsets, measuredItemProvider);
        return new LazyGridMeasureResult(lazyMeasuredLine, i21, i40 > i11, f12, (MeasureResult) layout.invoke(Integer.valueOf(iM4021getMaxWidthimpl), Integer.valueOf(iM4034constrainHeightK40F9xA), new l() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Placeable.PlacementScope) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull Placeable.PlacementScope invoke) {
                Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
                List<LazyGridPositionedItem> list = listCalculateItemsOffsets;
                int size3 = list.size();
                for (int i41 = 0; i41 < size3; i41++) {
                    list.get(i41).place(invoke);
                }
            }
        }), listCalculateItemsOffsets, i39, i38, i10, z11, z10 ? Orientation.Vertical : Orientation.Horizontal, i14);
    }
}
