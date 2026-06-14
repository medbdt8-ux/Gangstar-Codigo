package androidx.compose.foundation.lazy;

import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class LazyListItemPlacementAnimator {
    private final boolean isVertical;

    @NotNull
    private Map<Object, Integer> keyToIndexMap;

    @NotNull
    private final Map<Object, ItemInfo> keyToItemInfoMap;

    @NotNull
    private final Set<Object> positionedKeys;

    @NotNull
    private final s scope;
    private int viewportEndItemIndex;
    private int viewportEndItemNotVisiblePartSize;
    private int viewportStartItemIndex;
    private int viewportStartItemNotVisiblePartSize;

    public LazyListItemPlacementAnimator(@NotNull s scope, boolean z10) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.isVertical = z10;
        this.keyToItemInfoMap = new LinkedHashMap();
        this.keyToIndexMap = o0.emptyMap();
        this.viewportStartItemIndex = -1;
        this.viewportEndItemIndex = -1;
        this.positionedKeys = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: calculateExpectedOffset-diAxcj4, reason: not valid java name */
    private final int m569calculateExpectedOffsetdiAxcj4(int i10, int i11, int i12, long j10, boolean z10, int i13, int i14, List<LazyListPositionedItem> list) {
        int itemSize = 0;
        int i15 = this.viewportEndItemIndex;
        boolean z11 = z10 ? i15 > i10 : i15 < i10;
        int i16 = this.viewportStartItemIndex;
        boolean z12 = z10 ? i16 < i10 : i16 > i10;
        if (z11) {
            IntRange intRangeUntil = !z10 ? m.until(this.viewportEndItemIndex + 1, i10) : m.until(i10 + 1, this.viewportEndItemIndex);
            int first = intRangeUntil.getFirst();
            int last = intRangeUntil.getLast();
            if (first <= last) {
                while (true) {
                    itemSize += getItemSize(list, first, i12);
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
            return i13 + this.viewportEndItemNotVisiblePartSize + itemSize + m570getMainAxisgyyYBs(j10);
        }
        if (!z12) {
            return i14;
        }
        IntRange intRangeUntil2 = !z10 ? m.until(i10 + 1, this.viewportStartItemIndex) : m.until(this.viewportStartItemIndex + 1, i10);
        int first2 = intRangeUntil2.getFirst();
        int last2 = intRangeUntil2.getLast();
        if (first2 <= last2) {
            while (true) {
                i11 += getItemSize(list, first2, i12);
                if (first2 == last2) {
                    break;
                }
                first2++;
            }
        }
        return (this.viewportStartItemNotVisiblePartSize - i11) + m570getMainAxisgyyYBs(j10);
    }

    private final int getItemSize(List<LazyListPositionedItem> list, int i10, int i11) {
        if (!list.isEmpty() && i10 >= ((LazyListPositionedItem) b0.first((List) list)).getIndex() && i10 <= ((LazyListPositionedItem) b0.last((List) list)).getIndex()) {
            if (i10 - ((LazyListPositionedItem) b0.first((List) list)).getIndex() >= ((LazyListPositionedItem) b0.last((List) list)).getIndex() - i10) {
                for (int lastIndex = b0.getLastIndex(list); -1 < lastIndex; lastIndex--) {
                    LazyListPositionedItem lazyListPositionedItem = list.get(lastIndex);
                    if (lazyListPositionedItem.getIndex() == i10) {
                        return lazyListPositionedItem.getSizeWithSpacings();
                    }
                    if (lazyListPositionedItem.getIndex() < i10) {
                        break;
                    }
                }
            } else {
                int size = list.size();
                for (int i12 = 0; i12 < size; i12++) {
                    LazyListPositionedItem lazyListPositionedItem2 = list.get(i12);
                    if (lazyListPositionedItem2.getIndex() == i10) {
                        return lazyListPositionedItem2.getSizeWithSpacings();
                    }
                    if (lazyListPositionedItem2.getIndex() > i10) {
                        break;
                    }
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    private final int m570getMainAxisgyyYBs(long j10) {
        return this.isVertical ? IntOffset.m4184getYimpl(j10) : IntOffset.m4183getXimpl(j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void startAnimationsIfNeeded(androidx.compose.foundation.lazy.LazyListPositionedItem r18, androidx.compose.foundation.lazy.ItemInfo r19) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListItemPlacementAnimator.startAnimationsIfNeeded(androidx.compose.foundation.lazy.LazyListPositionedItem, androidx.compose.foundation.lazy.ItemInfo):void");
    }

    /* JADX INFO: renamed from: toOffset-Bjo55l4, reason: not valid java name */
    private final long m571toOffsetBjo55l4(int i10) {
        boolean z10 = this.isVertical;
        int i11 = z10 ? 0 : i10;
        if (!z10) {
            i10 = 0;
        }
        return IntOffsetKt.IntOffset(i11, i10);
    }

    /* JADX INFO: renamed from: getAnimatedOffset-YT5a7pE, reason: not valid java name */
    public final long m572getAnimatedOffsetYT5a7pE(@NotNull Object key, int i10, int i11, int i12, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        ItemInfo itemInfo = this.keyToItemInfoMap.get(key);
        if (itemInfo == null) {
            return j10;
        }
        PlaceableInfo placeableInfo = itemInfo.getPlaceables().get(i10);
        long jM4192unboximpl = placeableInfo.getAnimatedOffset().getValue().m4192unboximpl();
        long jM559getNotAnimatableDeltanOccac = itemInfo.m559getNotAnimatableDeltanOccac();
        long jIntOffset = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM4192unboximpl) + IntOffset.m4183getXimpl(jM559getNotAnimatableDeltanOccac), IntOffset.m4184getYimpl(jM4192unboximpl) + IntOffset.m4184getYimpl(jM559getNotAnimatableDeltanOccac));
        long jM590getTargetOffsetnOccac = placeableInfo.m590getTargetOffsetnOccac();
        long jM559getNotAnimatableDeltanOccac2 = itemInfo.m559getNotAnimatableDeltanOccac();
        long jIntOffset2 = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM590getTargetOffsetnOccac) + IntOffset.m4183getXimpl(jM559getNotAnimatableDeltanOccac2), IntOffset.m4184getYimpl(jM590getTargetOffsetnOccac) + IntOffset.m4184getYimpl(jM559getNotAnimatableDeltanOccac2));
        if (placeableInfo.getInProgress() && ((m570getMainAxisgyyYBs(jIntOffset2) < i11 && m570getMainAxisgyyYBs(jIntOffset) < i11) || (m570getMainAxisgyyYBs(jIntOffset2) > i12 && m570getMainAxisgyyYBs(jIntOffset) > i12))) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new LazyListItemPlacementAnimator$getAnimatedOffset$1(placeableInfo, null), 3, null);
        }
        return jIntOffset;
    }

    public final void onMeasured(int i10, int i11, int i12, boolean z10, @NotNull List<LazyListPositionedItem> positionedItems, @NotNull LazyMeasuredItemProvider lazyMeasuredItemProvider) {
        boolean z11;
        boolean z12;
        int i13;
        int i14;
        long j10;
        ItemInfo itemInfo;
        LazyListPositionedItem lazyListPositionedItem;
        int iM569calculateExpectedOffsetdiAxcj4;
        LazyMeasuredItemProvider itemProvider = lazyMeasuredItemProvider;
        Intrinsics.checkNotNullParameter(positionedItems, "positionedItems");
        Intrinsics.checkNotNullParameter(itemProvider, "itemProvider");
        int size = positionedItems.size();
        int i15 = 0;
        int i16 = 0;
        while (i16 < size) {
            if (positionedItems.get(i16).getHasAnimations()) {
                int i17 = this.isVertical ? i12 : i11;
                long jM571toOffsetBjo55l4 = m571toOffsetBjo55l4(z10 ? -i10 : i10);
                LazyListPositionedItem lazyListPositionedItem2 = (LazyListPositionedItem) b0.first((List) positionedItems);
                LazyListPositionedItem lazyListPositionedItem3 = (LazyListPositionedItem) b0.last((List) positionedItems);
                int size2 = positionedItems.size();
                int i18 = i15;
                int sizeWithSpacings = i18;
                while (i18 < size2) {
                    LazyListPositionedItem lazyListPositionedItem4 = positionedItems.get(i18);
                    ItemInfo itemInfo2 = this.keyToItemInfoMap.get(lazyListPositionedItem4.getKey());
                    if (itemInfo2 != null) {
                        itemInfo2.setIndex(lazyListPositionedItem4.getIndex());
                    }
                    sizeWithSpacings += lazyListPositionedItem4.getSizeWithSpacings();
                    i18++;
                }
                int size3 = sizeWithSpacings / positionedItems.size();
                this.positionedKeys.clear();
                int size4 = positionedItems.size();
                int i19 = i15;
                while (i19 < size4) {
                    LazyListPositionedItem lazyListPositionedItem5 = positionedItems.get(i19);
                    this.positionedKeys.add(lazyListPositionedItem5.getKey());
                    ItemInfo itemInfo3 = this.keyToItemInfoMap.get(lazyListPositionedItem5.getKey());
                    if (itemInfo3 != null) {
                        i13 = i19;
                        i14 = size4;
                        if (lazyListPositionedItem5.getHasAnimations()) {
                            long jM559getNotAnimatableDeltanOccac = itemInfo3.m559getNotAnimatableDeltanOccac();
                            itemInfo3.m560setNotAnimatableDeltagyyYBs(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM559getNotAnimatableDeltanOccac) + IntOffset.m4183getXimpl(jM571toOffsetBjo55l4), IntOffset.m4184getYimpl(jM559getNotAnimatableDeltanOccac) + IntOffset.m4184getYimpl(jM571toOffsetBjo55l4)));
                            startAnimationsIfNeeded(lazyListPositionedItem5, itemInfo3);
                        } else {
                            this.keyToItemInfoMap.remove(lazyListPositionedItem5.getKey());
                        }
                    } else if (lazyListPositionedItem5.getHasAnimations()) {
                        ItemInfo itemInfo4 = new ItemInfo(lazyListPositionedItem5.getIndex());
                        Integer num = this.keyToIndexMap.get(lazyListPositionedItem5.getKey());
                        long jM579getOffsetBjo55l4 = lazyListPositionedItem5.m579getOffsetBjo55l4(i15);
                        int mainAxisSize = lazyListPositionedItem5.getMainAxisSize(i15);
                        if (num == null) {
                            iM569calculateExpectedOffsetdiAxcj4 = m570getMainAxisgyyYBs(jM579getOffsetBjo55l4);
                            j10 = jM579getOffsetBjo55l4;
                            itemInfo = itemInfo4;
                            lazyListPositionedItem = lazyListPositionedItem5;
                            i13 = i19;
                            i14 = size4;
                        } else {
                            j10 = jM579getOffsetBjo55l4;
                            itemInfo = itemInfo4;
                            lazyListPositionedItem = lazyListPositionedItem5;
                            i13 = i19;
                            i14 = size4;
                            iM569calculateExpectedOffsetdiAxcj4 = m569calculateExpectedOffsetdiAxcj4(num.intValue(), lazyListPositionedItem5.getSizeWithSpacings(), size3, jM571toOffsetBjo55l4, z10, i17, !z10 ? m570getMainAxisgyyYBs(jM579getOffsetBjo55l4) : (m570getMainAxisgyyYBs(jM579getOffsetBjo55l4) - lazyListPositionedItem5.getSizeWithSpacings()) + mainAxisSize, positionedItems) + (z10 ? lazyListPositionedItem.getSize() - mainAxisSize : i15);
                        }
                        long jM4179copyiSbpLlY$default = this.isVertical ? IntOffset.m4179copyiSbpLlY$default(j10, 0, iM569calculateExpectedOffsetdiAxcj4, 1, null) : IntOffset.m4179copyiSbpLlY$default(j10, iM569calculateExpectedOffsetdiAxcj4, 0, 2, null);
                        int placeablesCount = lazyListPositionedItem.getPlaceablesCount();
                        for (int i20 = i15; i20 < placeablesCount; i20++) {
                            LazyListPositionedItem lazyListPositionedItem6 = lazyListPositionedItem;
                            long jM579getOffsetBjo55l42 = lazyListPositionedItem6.m579getOffsetBjo55l4(i20);
                            long jIntOffset = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM579getOffsetBjo55l42) - IntOffset.m4183getXimpl(j10), IntOffset.m4184getYimpl(jM579getOffsetBjo55l42) - IntOffset.m4184getYimpl(j10));
                            itemInfo.getPlaceables().add(new PlaceableInfo(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM4179copyiSbpLlY$default) + IntOffset.m4183getXimpl(jIntOffset), IntOffset.m4184getYimpl(jM4179copyiSbpLlY$default) + IntOffset.m4184getYimpl(jIntOffset)), lazyListPositionedItem6.getMainAxisSize(i20), null));
                            kotlin.m mVar = kotlin.m.f77947a;
                        }
                        LazyListPositionedItem lazyListPositionedItem7 = lazyListPositionedItem;
                        ItemInfo itemInfo5 = itemInfo;
                        this.keyToItemInfoMap.put(lazyListPositionedItem7.getKey(), itemInfo5);
                        startAnimationsIfNeeded(lazyListPositionedItem7, itemInfo5);
                    } else {
                        i13 = i19;
                        i14 = size4;
                    }
                    i19 = i13 + 1;
                    size4 = i14;
                    i15 = 0;
                }
                if (z10) {
                    this.viewportStartItemIndex = lazyListPositionedItem3.getIndex();
                    this.viewportStartItemNotVisiblePartSize = (i17 - lazyListPositionedItem3.getOffset()) - lazyListPositionedItem3.getSize();
                    this.viewportEndItemIndex = lazyListPositionedItem2.getIndex();
                    this.viewportEndItemNotVisiblePartSize = (-lazyListPositionedItem2.getOffset()) + (lazyListPositionedItem2.getSizeWithSpacings() - lazyListPositionedItem2.getSize());
                } else {
                    this.viewportStartItemIndex = lazyListPositionedItem2.getIndex();
                    this.viewportStartItemNotVisiblePartSize = lazyListPositionedItem2.getOffset();
                    this.viewportEndItemIndex = lazyListPositionedItem3.getIndex();
                    this.viewportEndItemNotVisiblePartSize = (lazyListPositionedItem3.getOffset() + lazyListPositionedItem3.getSizeWithSpacings()) - i17;
                }
                Iterator<Map.Entry<Object, ItemInfo>> it = this.keyToItemInfoMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Object, ItemInfo> next = it.next();
                    if (this.positionedKeys.contains(next.getKey())) {
                        itemProvider = lazyMeasuredItemProvider;
                    } else {
                        ItemInfo value = next.getValue();
                        long jM559getNotAnimatableDeltanOccac2 = value.m559getNotAnimatableDeltanOccac();
                        value.m560setNotAnimatableDeltagyyYBs(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM559getNotAnimatableDeltanOccac2) + IntOffset.m4183getXimpl(jM571toOffsetBjo55l4), IntOffset.m4184getYimpl(jM559getNotAnimatableDeltanOccac2) + IntOffset.m4184getYimpl(jM571toOffsetBjo55l4)));
                        Integer num2 = lazyMeasuredItemProvider.getKeyToIndexMap().get(next.getKey());
                        List<PlaceableInfo> placeables = value.getPlaceables();
                        int size5 = placeables.size();
                        int i21 = 0;
                        while (true) {
                            if (i21 >= size5) {
                                z11 = false;
                                break;
                            }
                            PlaceableInfo placeableInfo = placeables.get(i21);
                            long jM590getTargetOffsetnOccac = placeableInfo.m590getTargetOffsetnOccac();
                            long jM559getNotAnimatableDeltanOccac3 = value.m559getNotAnimatableDeltanOccac();
                            long jIntOffset2 = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM590getTargetOffsetnOccac) + IntOffset.m4183getXimpl(jM559getNotAnimatableDeltanOccac3), IntOffset.m4184getYimpl(jM590getTargetOffsetnOccac) + IntOffset.m4184getYimpl(jM559getNotAnimatableDeltanOccac3));
                            if (m570getMainAxisgyyYBs(jIntOffset2) + placeableInfo.getSize() > 0 && m570getMainAxisgyyYBs(jIntOffset2) < i17) {
                                z11 = true;
                                break;
                            }
                            i21++;
                        }
                        List<PlaceableInfo> placeables2 = value.getPlaceables();
                        int size6 = placeables2.size();
                        int i22 = 0;
                        while (true) {
                            if (i22 >= size6) {
                                z12 = false;
                                break;
                            } else {
                                if (placeables2.get(i22).getInProgress()) {
                                    z12 = true;
                                    break;
                                }
                                i22++;
                            }
                        }
                        if (!(z11 || z12) || num2 == null || value.getPlaceables().isEmpty()) {
                            it.remove();
                        } else {
                            LazyMeasuredItem lazyMeasuredItemM588getAndMeasureZjPyQlc = itemProvider.m588getAndMeasureZjPyQlc(DataIndex.m547constructorimpl(num2.intValue()));
                            int iM569calculateExpectedOffsetdiAxcj42 = m569calculateExpectedOffsetdiAxcj4(num2.intValue(), lazyMeasuredItemM588getAndMeasureZjPyQlc.getSizeWithSpacings(), size3, jM571toOffsetBjo55l4, z10, i17, i17, positionedItems);
                            if (z10) {
                                iM569calculateExpectedOffsetdiAxcj42 = (i17 - iM569calculateExpectedOffsetdiAxcj42) - lazyMeasuredItemM588getAndMeasureZjPyQlc.getSize();
                            }
                            LazyListPositionedItem lazyListPositionedItemPosition = lazyMeasuredItemM588getAndMeasureZjPyQlc.position(iM569calculateExpectedOffsetdiAxcj42, i11, i12);
                            positionedItems.add(lazyListPositionedItemPosition);
                            startAnimationsIfNeeded(lazyListPositionedItemPosition, value);
                        }
                        itemProvider = lazyMeasuredItemProvider;
                    }
                }
                this.keyToIndexMap = lazyMeasuredItemProvider.getKeyToIndexMap();
                return;
            }
            i16++;
            itemProvider = lazyMeasuredItemProvider;
            i15 = 0;
        }
        reset();
    }

    public final void reset() {
        this.keyToItemInfoMap.clear();
        this.keyToIndexMap = o0.emptyMap();
        this.viewportStartItemIndex = -1;
        this.viewportStartItemNotVisiblePartSize = 0;
        this.viewportEndItemIndex = -1;
        this.viewportEndItemNotVisiblePartSize = 0;
    }
}
