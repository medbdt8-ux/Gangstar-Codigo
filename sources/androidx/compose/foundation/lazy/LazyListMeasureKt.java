package androidx.compose.foundation.lazy;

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
public final class LazyListMeasureKt {
    private static final List<LazyListPositionedItem> calculateItemsOffsets(List<LazyMeasuredItem> list, List<LazyMeasuredItem> list2, List<LazyMeasuredItem> list3, int i10, int i11, int i12, int i13, int i14, boolean z10, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z11, Density density) {
        int i15 = z10 ? i11 : i10;
        boolean z12 = i12 < Math.min(i15, i13);
        if (z12 && i14 != 0) {
            throw new IllegalStateException("Check failed.");
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (!z12) {
            int size = list2.size();
            int sizeWithSpacings = i14;
            for (int i16 = 0; i16 < size; i16++) {
                LazyMeasuredItem lazyMeasuredItem = list2.get(i16);
                sizeWithSpacings -= lazyMeasuredItem.getSizeWithSpacings();
                arrayList.add(lazyMeasuredItem.position(sizeWithSpacings, i10, i11));
            }
            int size2 = list.size();
            int sizeWithSpacings2 = i14;
            for (int i17 = 0; i17 < size2; i17++) {
                LazyMeasuredItem lazyMeasuredItem2 = list.get(i17);
                arrayList.add(lazyMeasuredItem2.position(sizeWithSpacings2, i10, i11));
                sizeWithSpacings2 += lazyMeasuredItem2.getSizeWithSpacings();
            }
            int size3 = list3.size();
            for (int i18 = 0; i18 < size3; i18++) {
                LazyMeasuredItem lazyMeasuredItem3 = list3.get(i18);
                arrayList.add(lazyMeasuredItem3.position(sizeWithSpacings2, i10, i11));
                sizeWithSpacings2 += lazyMeasuredItem3.getSizeWithSpacings();
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i19 = 0; i19 < size4; i19++) {
                iArr[i19] = list.get(calculateItemsOffsets$reverseAware(i19, z11, size4)).getSize();
            }
            int[] iArr2 = new int[size4];
            for (int i20 = 0; i20 < size4; i20++) {
                iArr2[i20] = 0;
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
                    int size5 = iArr2[first];
                    LazyMeasuredItem lazyMeasuredItem4 = list.get(calculateItemsOffsets$reverseAware(first, z11, size4));
                    if (z11) {
                        size5 = (i15 - size5) - lazyMeasuredItem4.getSize();
                    }
                    arrayList.add(lazyMeasuredItem4.position(size5, i10, i11));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    private static final int calculateItemsOffsets$reverseAware(int i10, boolean z10, int i11) {
        return !z10 ? i10 : (i11 - i10) - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: measureLazyList-7Xnphek, reason: not valid java name */
    public static final LazyListMeasureResult m577measureLazyList7Xnphek(int i10, @NotNull LazyMeasuredItemProvider itemProvider, int i11, int i12, int i13, int i14, int i15, float f10, long j10, boolean z10, @NotNull List<Integer> headerIndexes, @Nullable Arrangement.Vertical vertical, @Nullable Arrangement.Horizontal horizontal, boolean z11, @NotNull Density density, @NotNull LazyListItemPlacementAnimator placementAnimator, @NotNull LazyListBeyondBoundsInfo beyondBoundsInfo, @NotNull q layout) {
        int i16;
        int iM547constructorimpl;
        int i17;
        int i18;
        int i19;
        LazyMeasuredItem lazyMeasuredItem;
        List listEmptyList;
        List listEmptyList2;
        LazyMeasuredItem lazyMeasuredItem2;
        int i20;
        int i21;
        LazyListPositionedItem lazyListPositionedItemFindOrComposeLazyListHeader;
        List<LazyListPositionedItem> list;
        Intrinsics.checkNotNullParameter(itemProvider, "itemProvider");
        Intrinsics.checkNotNullParameter(headerIndexes, "headerIndexes");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(placementAnimator, "placementAnimator");
        Intrinsics.checkNotNullParameter(beyondBoundsInfo, "beyondBoundsInfo");
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (i12 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i10 <= 0) {
            return new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) layout.invoke(Integer.valueOf(Constraints.m4023getMinWidthimpl(j10)), Integer.valueOf(Constraints.m4022getMinHeightimpl(j10)), new l() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$1
                public final void invoke(@NotNull Placeable.PlacementScope invoke) {
                    Intrinsics.checkNotNullParameter(invoke, "$this$invoke");
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Placeable.PlacementScope) obj);
                    return kotlin.m.f77947a;
                }
            }), b0.emptyList(), -i12, i11 + i13, 0, z11, z10 ? Orientation.Vertical : Orientation.Horizontal, i13);
        }
        int iM547constructorimpl2 = i14;
        if (iM547constructorimpl2 >= i10) {
            iM547constructorimpl2 = DataIndex.m547constructorimpl(i10 - 1);
            i16 = 0;
        } else {
            i16 = i15;
        }
        int iRoundToInt = b.roundToInt(f10);
        int i22 = i16 - iRoundToInt;
        if (DataIndex.m550equalsimpl0(iM547constructorimpl2, DataIndex.m547constructorimpl(0)) && i22 < 0) {
            iRoundToInt += i22;
            i22 = 0;
        }
        ArrayList arrayList = new ArrayList();
        int sizeWithSpacings = i22 - i12;
        int i23 = -i12;
        int iMax = 0;
        while (sizeWithSpacings < 0 && iM547constructorimpl2 - DataIndex.m547constructorimpl(0) > 0) {
            int iM547constructorimpl3 = DataIndex.m547constructorimpl(iM547constructorimpl2 - 1);
            LazyMeasuredItem lazyMeasuredItemM588getAndMeasureZjPyQlc = itemProvider.m588getAndMeasureZjPyQlc(iM547constructorimpl3);
            arrayList.add(0, lazyMeasuredItemM588getAndMeasureZjPyQlc);
            iMax = Math.max(iMax, lazyMeasuredItemM588getAndMeasureZjPyQlc.getCrossAxisSize());
            sizeWithSpacings += lazyMeasuredItemM588getAndMeasureZjPyQlc.getSizeWithSpacings();
            iM547constructorimpl2 = iM547constructorimpl3;
        }
        if (sizeWithSpacings < i23) {
            iRoundToInt += sizeWithSpacings;
            sizeWithSpacings = i23;
        }
        int i24 = sizeWithSpacings + i12;
        int i25 = i11 + i13;
        int i26 = iM547constructorimpl2;
        int i27 = iMax;
        int iCoerceAtLeast = m.coerceAtLeast(i25, 0);
        int sizeWithSpacings2 = -i24;
        int size = arrayList.size();
        int iM547constructorimpl4 = i26;
        for (int i28 = 0; i28 < size; i28++) {
            LazyMeasuredItem lazyMeasuredItem3 = (LazyMeasuredItem) arrayList.get(i28);
            iM547constructorimpl4 = DataIndex.m547constructorimpl(iM547constructorimpl4 + 1);
            sizeWithSpacings2 += lazyMeasuredItem3.getSizeWithSpacings();
        }
        int sizeWithSpacings3 = i24;
        int i29 = i27;
        int sizeWithSpacings4 = sizeWithSpacings2;
        int iM547constructorimpl5 = iM547constructorimpl4;
        while (true) {
            if ((sizeWithSpacings4 > iCoerceAtLeast && !arrayList.isEmpty()) || iM547constructorimpl5 >= i10) {
                break;
            }
            int i30 = iCoerceAtLeast;
            LazyMeasuredItem lazyMeasuredItemM588getAndMeasureZjPyQlc2 = itemProvider.m588getAndMeasureZjPyQlc(iM547constructorimpl5);
            sizeWithSpacings4 += lazyMeasuredItemM588getAndMeasureZjPyQlc2.getSizeWithSpacings();
            int i31 = i23;
            if (sizeWithSpacings4 > i23 || iM547constructorimpl5 == i10 - 1) {
                int iMax2 = Math.max(i29, lazyMeasuredItemM588getAndMeasureZjPyQlc2.getCrossAxisSize());
                arrayList.add(lazyMeasuredItemM588getAndMeasureZjPyQlc2);
                i29 = iMax2;
                iM547constructorimpl = i26;
            } else {
                iM547constructorimpl = DataIndex.m547constructorimpl(iM547constructorimpl5 + 1);
                sizeWithSpacings3 -= lazyMeasuredItemM588getAndMeasureZjPyQlc2.getSizeWithSpacings();
            }
            iM547constructorimpl5 = DataIndex.m547constructorimpl(iM547constructorimpl5 + 1);
            i26 = iM547constructorimpl;
            iCoerceAtLeast = i30;
            i23 = i31;
        }
        int i32 = i23;
        if (sizeWithSpacings4 < i11) {
            int i33 = i11 - sizeWithSpacings4;
            sizeWithSpacings3 -= i33;
            sizeWithSpacings4 += i33;
            int iMax3 = i29;
            int iM547constructorimpl6 = i26;
            while (sizeWithSpacings3 < i12 && iM547constructorimpl6 - DataIndex.m547constructorimpl(0) > 0) {
                iM547constructorimpl6 = DataIndex.m547constructorimpl(iM547constructorimpl6 - 1);
                LazyMeasuredItem lazyMeasuredItemM588getAndMeasureZjPyQlc3 = itemProvider.m588getAndMeasureZjPyQlc(iM547constructorimpl6);
                arrayList.add(0, lazyMeasuredItemM588getAndMeasureZjPyQlc3);
                iMax3 = Math.max(iMax3, lazyMeasuredItemM588getAndMeasureZjPyQlc3.getCrossAxisSize());
                sizeWithSpacings3 += lazyMeasuredItemM588getAndMeasureZjPyQlc3.getSizeWithSpacings();
            }
            iRoundToInt += i33;
            if (sizeWithSpacings3 < 0) {
                iRoundToInt += sizeWithSpacings3;
                i29 = iMax3;
                i17 = sizeWithSpacings4 + sizeWithSpacings3;
                sizeWithSpacings3 = 0;
            } else {
                i29 = iMax3;
                i17 = sizeWithSpacings4;
            }
        } else {
            i17 = sizeWithSpacings4;
        }
        float f11 = (b.getSign(b.roundToInt(f10)) != b.getSign(iRoundToInt) || Math.abs(b.roundToInt(f10)) < Math.abs(iRoundToInt)) ? f10 : iRoundToInt;
        int i34 = -sizeWithSpacings3;
        LazyMeasuredItem lazyMeasuredItem4 = (LazyMeasuredItem) b0.first((List) arrayList);
        if (i12 > 0) {
            int size2 = arrayList.size();
            LazyMeasuredItem lazyMeasuredItem5 = lazyMeasuredItem4;
            int i35 = sizeWithSpacings3;
            int i36 = 0;
            while (i36 < size2) {
                int sizeWithSpacings5 = ((LazyMeasuredItem) arrayList.get(i36)).getSizeWithSpacings();
                if (i35 == 0 || sizeWithSpacings5 > i35) {
                    break;
                }
                i18 = i29;
                if (i36 == b0.getLastIndex(arrayList)) {
                    break;
                }
                i35 -= sizeWithSpacings5;
                i36++;
                lazyMeasuredItem5 = (LazyMeasuredItem) arrayList.get(i36);
                i29 = i18;
            }
            i18 = i29;
            i19 = i35;
            lazyMeasuredItem = lazyMeasuredItem5;
        } else {
            i18 = i29;
            i19 = sizeWithSpacings3;
            lazyMeasuredItem = lazyMeasuredItem4;
        }
        if (!beyondBoundsInfo.hasIntervals() || ((LazyMeasuredItem) b0.first((List) arrayList)).getIndex() <= measureLazyList_7Xnphek$startIndex(beyondBoundsInfo, i10)) {
            listEmptyList = b0.emptyList();
        } else {
            listEmptyList = new ArrayList();
            int index = ((LazyMeasuredItem) b0.first((List) arrayList)).getIndex() - 1;
            int iMeasureLazyList_7Xnphek$startIndex = measureLazyList_7Xnphek$startIndex(beyondBoundsInfo, i10);
            if (iMeasureLazyList_7Xnphek$startIndex <= index) {
                while (true) {
                    listEmptyList.add(itemProvider.m588getAndMeasureZjPyQlc(DataIndex.m547constructorimpl(index)));
                    if (index == iMeasureLazyList_7Xnphek$startIndex) {
                        break;
                    }
                    index--;
                }
            }
            kotlin.m mVar = kotlin.m.f77947a;
        }
        List list2 = listEmptyList;
        if (!beyondBoundsInfo.hasIntervals() || ((LazyMeasuredItem) b0.last((List) arrayList)).getIndex() >= measureLazyList_7Xnphek$endIndex(beyondBoundsInfo, i10)) {
            listEmptyList2 = b0.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            int index2 = ((LazyMeasuredItem) b0.last((List) arrayList)).getIndex();
            int iMeasureLazyList_7Xnphek$endIndex = measureLazyList_7Xnphek$endIndex(beyondBoundsInfo, i10);
            while (index2 < iMeasureLazyList_7Xnphek$endIndex) {
                index2++;
                arrayList2.add(itemProvider.m588getAndMeasureZjPyQlc(DataIndex.m547constructorimpl(index2)));
            }
            kotlin.m mVar2 = kotlin.m.f77947a;
            listEmptyList2 = arrayList2;
        }
        boolean z12 = Intrinsics.areEqual(lazyMeasuredItem, b0.first((List) arrayList)) && list2.isEmpty() && listEmptyList2.isEmpty();
        int iM4035constrainWidthK40F9xA = ConstraintsKt.m4035constrainWidthK40F9xA(j10, z10 ? i18 : i17);
        int iM4034constrainHeightK40F9xA = ConstraintsKt.m4034constrainHeightK40F9xA(j10, z10 ? i17 : i18);
        final List<LazyListPositionedItem> listCalculateItemsOffsets = calculateItemsOffsets(arrayList, list2, listEmptyList2, iM4035constrainWidthK40F9xA, iM4034constrainHeightK40F9xA, i17, i11, i34, z10, vertical, horizontal, z11, density);
        if (headerIndexes.isEmpty()) {
            lazyMeasuredItem2 = lazyMeasuredItem;
            i20 = 0;
            i21 = i32;
            lazyListPositionedItemFindOrComposeLazyListHeader = null;
        } else {
            lazyMeasuredItem2 = lazyMeasuredItem;
            i20 = 0;
            i21 = i32;
            lazyListPositionedItemFindOrComposeLazyListHeader = LazyListHeadersKt.findOrComposeLazyListHeader(listCalculateItemsOffsets, itemProvider, headerIndexes, i12, iM4035constrainWidthK40F9xA, iM4034constrainHeightK40F9xA);
        }
        final LazyListPositionedItem lazyListPositionedItem = lazyListPositionedItemFindOrComposeLazyListHeader;
        placementAnimator.onMeasured((int) f11, iM4035constrainWidthK40F9xA, iM4034constrainHeightK40F9xA, z11, listCalculateItemsOffsets, itemProvider);
        boolean z13 = i17 > i11 ? 1 : i20;
        MeasureResult measureResult = (MeasureResult) layout.invoke(Integer.valueOf(iM4035constrainWidthK40F9xA), Integer.valueOf(iM4034constrainHeightK40F9xA), new l() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$3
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
                List<LazyListPositionedItem> list3 = listCalculateItemsOffsets;
                LazyListPositionedItem lazyListPositionedItem2 = lazyListPositionedItem;
                int size3 = list3.size();
                for (int i37 = 0; i37 < size3; i37++) {
                    LazyListPositionedItem lazyListPositionedItem3 = list3.get(i37);
                    if (lazyListPositionedItem3 != lazyListPositionedItem2) {
                        lazyListPositionedItem3.place(invoke);
                    }
                }
                LazyListPositionedItem lazyListPositionedItem4 = lazyListPositionedItem;
                if (lazyListPositionedItem4 != null) {
                    lazyListPositionedItem4.place(invoke);
                }
            }
        });
        if (z12) {
            list = listCalculateItemsOffsets;
        } else {
            ArrayList arrayList3 = new ArrayList(listCalculateItemsOffsets.size());
            int size3 = listCalculateItemsOffsets.size();
            while (i20 < size3) {
                LazyListPositionedItem lazyListPositionedItem2 = listCalculateItemsOffsets.get(i20);
                LazyListPositionedItem lazyListPositionedItem3 = lazyListPositionedItem2;
                if ((lazyListPositionedItem3.getIndex() >= ((LazyMeasuredItem) b0.first((List) arrayList)).getIndex() && lazyListPositionedItem3.getIndex() <= ((LazyMeasuredItem) b0.last((List) arrayList)).getIndex()) || lazyListPositionedItem3 == lazyListPositionedItem) {
                    arrayList3.add(lazyListPositionedItem2);
                }
                i20++;
            }
            list = arrayList3;
        }
        return new LazyListMeasureResult(lazyMeasuredItem2, i19, z13, f11, measureResult, list, i21, i25, i10, z11, z10 ? Orientation.Vertical : Orientation.Horizontal, i13);
    }

    private static final int measureLazyList_7Xnphek$endIndex(LazyListBeyondBoundsInfo lazyListBeyondBoundsInfo, int i10) {
        return Math.min(lazyListBeyondBoundsInfo.getEnd(), i10 - 1);
    }

    private static final int measureLazyList_7Xnphek$startIndex(LazyListBeyondBoundsInfo lazyListBeyondBoundsInfo, int i10) {
        return Math.min(lazyListBeyondBoundsInfo.getStart(), i10 - 1);
    }
}
