package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class LazyGridItemPlacementAnimator {
    private final boolean isVertical;

    @NotNull
    private Map<Object, Integer> keyToIndexMap;

    @NotNull
    private final Map<Object, ItemInfo> keyToItemInfoMap;

    @NotNull
    private final Set<Object> positionedKeys;

    @NotNull
    private final s scope;
    private int slotsPerLine;
    private int viewportEndItemIndex;
    private int viewportEndItemNotVisiblePartSize;
    private int viewportStartItemIndex;
    private int viewportStartItemNotVisiblePartSize;

    public LazyGridItemPlacementAnimator(@NotNull s scope, boolean z10) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.isVertical = z10;
        this.keyToItemInfoMap = new LinkedHashMap();
        this.keyToIndexMap = o0.emptyMap();
        this.viewportStartItemIndex = -1;
        this.viewportEndItemIndex = -1;
        this.positionedKeys = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: calculateExpectedOffset-tGxSNXI, reason: not valid java name */
    private final int m624calculateExpectedOffsettGxSNXI(int i10, int i11, int i12, long j10, boolean z10, int i13, int i14) {
        if (this.slotsPerLine == 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        boolean z11 = false;
        int i15 = this.viewportEndItemIndex;
        boolean z12 = z10 ? i15 > i10 : i15 < i10;
        if (z10 ? this.viewportStartItemIndex < i10 : this.viewportStartItemIndex > i10) {
            z11 = true;
        }
        if (z12) {
            int iAbs = Math.abs(i10 - this.viewportEndItemIndex);
            int i16 = this.slotsPerLine;
            return i13 + this.viewportEndItemNotVisiblePartSize + (i12 * ((((iAbs + i16) - 1) / i16) - 1)) + m625getMainAxisgyyYBs(j10);
        }
        if (!z11) {
            return i14;
        }
        int iAbs2 = Math.abs(this.viewportStartItemIndex - i10);
        int i17 = this.slotsPerLine;
        return ((this.viewportStartItemNotVisiblePartSize - i11) - (i12 * ((((iAbs2 + i17) - 1) / i17) - 1))) + m625getMainAxisgyyYBs(j10);
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    private final int m625getMainAxisgyyYBs(long j10) {
        return this.isVertical ? IntOffset.m4184getYimpl(j10) : IntOffset.m4183getXimpl(j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void startAnimationsIfNeeded(androidx.compose.foundation.lazy.grid.LazyGridPositionedItem r18, androidx.compose.foundation.lazy.grid.ItemInfo r19) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator.startAnimationsIfNeeded(androidx.compose.foundation.lazy.grid.LazyGridPositionedItem, androidx.compose.foundation.lazy.grid.ItemInfo):void");
    }

    /* JADX INFO: renamed from: toOffset-Bjo55l4, reason: not valid java name */
    private final long m626toOffsetBjo55l4(int i10) {
        boolean z10 = this.isVertical;
        int i11 = z10 ? 0 : i10;
        if (!z10) {
            i10 = 0;
        }
        return IntOffsetKt.IntOffset(i11, i10);
    }

    /* JADX INFO: renamed from: getAnimatedOffset-YT5a7pE, reason: not valid java name */
    public final long m627getAnimatedOffsetYT5a7pE(@NotNull Object key, int i10, int i11, int i12, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        ItemInfo itemInfo = this.keyToItemInfoMap.get(key);
        if (itemInfo == null) {
            return j10;
        }
        PlaceableInfo placeableInfo = itemInfo.getPlaceables().get(i10);
        long jM4192unboximpl = placeableInfo.getAnimatedOffset().getValue().m4192unboximpl();
        long jM614getNotAnimatableDeltanOccac = itemInfo.m614getNotAnimatableDeltanOccac();
        long jIntOffset = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM4192unboximpl) + IntOffset.m4183getXimpl(jM614getNotAnimatableDeltanOccac), IntOffset.m4184getYimpl(jM4192unboximpl) + IntOffset.m4184getYimpl(jM614getNotAnimatableDeltanOccac));
        long jM666getTargetOffsetnOccac = placeableInfo.m666getTargetOffsetnOccac();
        long jM614getNotAnimatableDeltanOccac2 = itemInfo.m614getNotAnimatableDeltanOccac();
        long jIntOffset2 = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM666getTargetOffsetnOccac) + IntOffset.m4183getXimpl(jM614getNotAnimatableDeltanOccac2), IntOffset.m4184getYimpl(jM666getTargetOffsetnOccac) + IntOffset.m4184getYimpl(jM614getNotAnimatableDeltanOccac2));
        if (placeableInfo.getInProgress() && ((m625getMainAxisgyyYBs(jIntOffset2) < i11 && m625getMainAxisgyyYBs(jIntOffset) < i11) || (m625getMainAxisgyyYBs(jIntOffset2) > i12 && m625getMainAxisgyyYBs(jIntOffset) > i12))) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new LazyGridItemPlacementAnimator$getAnimatedOffset$1(placeableInfo, null), 3, null);
        }
        return jIntOffset;
    }

    public final void onMeasured(int i10, int i11, int i12, int i13, boolean z10, @NotNull final List<LazyGridPositionedItem> positionedItems, @NotNull LazyMeasuredItemProvider measuredItemProvider) {
        boolean z11;
        boolean z12;
        int i14;
        int i15;
        long j10;
        ItemInfo itemInfo;
        LazyGridPositionedItem lazyGridPositionedItem;
        int iM624calculateExpectedOffsettGxSNXI;
        Intrinsics.checkNotNullParameter(positionedItems, "positionedItems");
        Intrinsics.checkNotNullParameter(measuredItemProvider, "measuredItemProvider");
        int size = positionedItems.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (positionedItems.get(i16).getHasAnimations()) {
                this.slotsPerLine = i13;
                int i17 = this.isVertical ? i12 : i11;
                long jM626toOffsetBjo55l4 = m626toOffsetBjo55l4(z10 ? -i10 : i10);
                LazyGridPositionedItem lazyGridPositionedItem2 = (LazyGridPositionedItem) b0.first((List) positionedItems);
                LazyGridPositionedItem lazyGridPositionedItem3 = (LazyGridPositionedItem) b0.last((List) positionedItems);
                int size2 = positionedItems.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    LazyGridPositionedItem lazyGridPositionedItem4 = positionedItems.get(i18);
                    ItemInfo itemInfo2 = this.keyToItemInfoMap.get(lazyGridPositionedItem4.getKey());
                    if (itemInfo2 != null) {
                        itemInfo2.setIndex(lazyGridPositionedItem4.getIndex());
                        itemInfo2.setCrossAxisSize(lazyGridPositionedItem4.getCrossAxisSize());
                        itemInfo2.setCrossAxisOffset(lazyGridPositionedItem4.getCrossAxisOffset());
                    }
                }
                l lVar = new l() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$averageLineMainAxisSize$1$lineOf$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Number) obj).intValue());
                    }

                    @NotNull
                    public final Integer invoke(int i19) {
                        return Integer.valueOf(this.$this_run.isVertical ? positionedItems.get(i19).getRow() : positionedItems.get(i19).getColumn());
                    }
                };
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                while (i19 < positionedItems.size()) {
                    int iIntValue = ((Number) lVar.invoke(Integer.valueOf(i19))).intValue();
                    if (iIntValue == -1) {
                        i19++;
                    } else {
                        int iMax = 0;
                        while (i19 < positionedItems.size() && ((Number) lVar.invoke(Integer.valueOf(i19))).intValue() == iIntValue) {
                            iMax = Math.max(iMax, positionedItems.get(i19).getMainAxisSizeWithSpacings());
                            i19++;
                        }
                        i20 += iMax;
                        i21++;
                    }
                }
                int i22 = i20 / i21;
                this.positionedKeys.clear();
                int i23 = 0;
                for (int size3 = positionedItems.size(); i23 < size3; size3 = i15) {
                    LazyGridPositionedItem lazyGridPositionedItem5 = positionedItems.get(i23);
                    this.positionedKeys.add(lazyGridPositionedItem5.getKey());
                    ItemInfo itemInfo3 = this.keyToItemInfoMap.get(lazyGridPositionedItem5.getKey());
                    if (itemInfo3 != null) {
                        i14 = i23;
                        i15 = size3;
                        if (lazyGridPositionedItem5.getHasAnimations()) {
                            long jM614getNotAnimatableDeltanOccac = itemInfo3.m614getNotAnimatableDeltanOccac();
                            itemInfo3.m615setNotAnimatableDeltagyyYBs(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM614getNotAnimatableDeltanOccac) + IntOffset.m4183getXimpl(jM626toOffsetBjo55l4), IntOffset.m4184getYimpl(jM614getNotAnimatableDeltanOccac) + IntOffset.m4184getYimpl(jM626toOffsetBjo55l4)));
                            startAnimationsIfNeeded(lazyGridPositionedItem5, itemInfo3);
                        } else {
                            this.keyToItemInfoMap.remove(lazyGridPositionedItem5.getKey());
                        }
                    } else if (lazyGridPositionedItem5.getHasAnimations()) {
                        ItemInfo itemInfo4 = new ItemInfo(lazyGridPositionedItem5.getIndex(), lazyGridPositionedItem5.getCrossAxisSize(), lazyGridPositionedItem5.getCrossAxisOffset());
                        Integer num = this.keyToIndexMap.get(lazyGridPositionedItem5.getKey());
                        long jM636getPlaceableOffsetnOccac = lazyGridPositionedItem5.m636getPlaceableOffsetnOccac();
                        if (num == null) {
                            iM624calculateExpectedOffsettGxSNXI = m625getMainAxisgyyYBs(jM636getPlaceableOffsetnOccac);
                            j10 = jM636getPlaceableOffsetnOccac;
                            itemInfo = itemInfo4;
                            lazyGridPositionedItem = lazyGridPositionedItem5;
                            i14 = i23;
                            i15 = size3;
                        } else {
                            j10 = jM636getPlaceableOffsetnOccac;
                            itemInfo = itemInfo4;
                            lazyGridPositionedItem = lazyGridPositionedItem5;
                            i14 = i23;
                            i15 = size3;
                            iM624calculateExpectedOffsettGxSNXI = m624calculateExpectedOffsettGxSNXI(num.intValue(), lazyGridPositionedItem5.getMainAxisSizeWithSpacings(), i22, jM626toOffsetBjo55l4, z10, i17, !z10 ? m625getMainAxisgyyYBs(jM636getPlaceableOffsetnOccac) : m625getMainAxisgyyYBs(jM636getPlaceableOffsetnOccac) - lazyGridPositionedItem5.getMainAxisSizeWithSpacings());
                        }
                        long jM4179copyiSbpLlY$default = this.isVertical ? IntOffset.m4179copyiSbpLlY$default(j10, 0, iM624calculateExpectedOffsettGxSNXI, 1, null) : IntOffset.m4179copyiSbpLlY$default(j10, iM624calculateExpectedOffsettGxSNXI, 0, 2, null);
                        int placeablesCount = lazyGridPositionedItem.getPlaceablesCount();
                        for (int i24 = 0; i24 < placeablesCount; i24++) {
                            itemInfo.getPlaceables().add(new PlaceableInfo(jM4179copyiSbpLlY$default, lazyGridPositionedItem.getMainAxisSize(i24), null));
                            m mVar = m.f77947a;
                        }
                        LazyGridPositionedItem lazyGridPositionedItem6 = lazyGridPositionedItem;
                        ItemInfo itemInfo5 = itemInfo;
                        this.keyToItemInfoMap.put(lazyGridPositionedItem6.getKey(), itemInfo5);
                        startAnimationsIfNeeded(lazyGridPositionedItem6, itemInfo5);
                    } else {
                        i14 = i23;
                        i15 = size3;
                    }
                    i23 = i14 + 1;
                }
                if (z10) {
                    this.viewportStartItemIndex = lazyGridPositionedItem3.getIndex();
                    this.viewportStartItemNotVisiblePartSize = (i17 - m625getMainAxisgyyYBs(lazyGridPositionedItem3.mo622getOffsetnOccac())) - lazyGridPositionedItem3.getLineMainAxisSize();
                    this.viewportEndItemIndex = lazyGridPositionedItem2.getIndex();
                    this.viewportEndItemNotVisiblePartSize = (-m625getMainAxisgyyYBs(lazyGridPositionedItem2.mo622getOffsetnOccac())) + (lazyGridPositionedItem2.getLineMainAxisSizeWithSpacings() - (this.isVertical ? IntSize.m4224getHeightimpl(lazyGridPositionedItem2.mo623getSizeYbymL2g()) : IntSize.m4225getWidthimpl(lazyGridPositionedItem2.mo623getSizeYbymL2g())));
                } else {
                    this.viewportStartItemIndex = lazyGridPositionedItem2.getIndex();
                    this.viewportStartItemNotVisiblePartSize = m625getMainAxisgyyYBs(lazyGridPositionedItem2.mo622getOffsetnOccac());
                    this.viewportEndItemIndex = lazyGridPositionedItem3.getIndex();
                    this.viewportEndItemNotVisiblePartSize = (m625getMainAxisgyyYBs(lazyGridPositionedItem3.mo622getOffsetnOccac()) + lazyGridPositionedItem3.getLineMainAxisSizeWithSpacings()) - i17;
                }
                Iterator<Map.Entry<Object, ItemInfo>> it = this.keyToItemInfoMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Object, ItemInfo> next = it.next();
                    if (!this.positionedKeys.contains(next.getKey())) {
                        ItemInfo value = next.getValue();
                        long jM614getNotAnimatableDeltanOccac2 = value.m614getNotAnimatableDeltanOccac();
                        value.m615setNotAnimatableDeltagyyYBs(IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM614getNotAnimatableDeltanOccac2) + IntOffset.m4183getXimpl(jM626toOffsetBjo55l4), IntOffset.m4184getYimpl(jM614getNotAnimatableDeltanOccac2) + IntOffset.m4184getYimpl(jM626toOffsetBjo55l4)));
                        Integer num2 = measuredItemProvider.getKeyToIndexMap().get(next.getKey());
                        List<PlaceableInfo> placeables = value.getPlaceables();
                        int size4 = placeables.size();
                        int i25 = 0;
                        while (true) {
                            if (i25 >= size4) {
                                z11 = false;
                                break;
                            }
                            PlaceableInfo placeableInfo = placeables.get(i25);
                            long jM666getTargetOffsetnOccac = placeableInfo.m666getTargetOffsetnOccac();
                            long jM614getNotAnimatableDeltanOccac3 = value.m614getNotAnimatableDeltanOccac();
                            long jIntOffset = IntOffsetKt.IntOffset(IntOffset.m4183getXimpl(jM666getTargetOffsetnOccac) + IntOffset.m4183getXimpl(jM614getNotAnimatableDeltanOccac3), IntOffset.m4184getYimpl(jM666getTargetOffsetnOccac) + IntOffset.m4184getYimpl(jM614getNotAnimatableDeltanOccac3));
                            if (m625getMainAxisgyyYBs(jIntOffset) + placeableInfo.getMainAxisSize() > 0 && m625getMainAxisgyyYBs(jIntOffset) < i17) {
                                z11 = true;
                                break;
                            }
                            i25++;
                        }
                        List<PlaceableInfo> placeables2 = value.getPlaceables();
                        int size5 = placeables2.size();
                        int i26 = 0;
                        while (true) {
                            if (i26 >= size5) {
                                z12 = false;
                                break;
                            } else {
                                if (placeables2.get(i26).getInProgress()) {
                                    z12 = true;
                                    break;
                                }
                                i26++;
                            }
                        }
                        if (!(z11 || z12) || num2 == null || value.getPlaceables().isEmpty()) {
                            it.remove();
                        } else {
                            LazyMeasuredItem lazyMeasuredItemM648getAndMeasureednRnyU$default = LazyMeasuredItemProvider.m648getAndMeasureednRnyU$default(measuredItemProvider, ItemIndex.m603constructorimpl(num2.intValue()), 0, this.isVertical ? Constraints.Companion.m4031fixedWidthOenEA2s(value.getCrossAxisSize()) : Constraints.Companion.m4030fixedHeightOenEA2s(value.getCrossAxisSize()), 2, null);
                            int iM624calculateExpectedOffsettGxSNXI2 = m624calculateExpectedOffsettGxSNXI(num2.intValue(), lazyMeasuredItemM648getAndMeasureednRnyU$default.getMainAxisSizeWithSpacings(), i22, jM626toOffsetBjo55l4, z10, i17, i17);
                            if (z10) {
                                iM624calculateExpectedOffsettGxSNXI2 = (i17 - iM624calculateExpectedOffsettGxSNXI2) - lazyMeasuredItemM648getAndMeasureednRnyU$default.getMainAxisSize();
                            }
                            LazyGridPositionedItem lazyGridPositionedItemPosition = lazyMeasuredItemM648getAndMeasureednRnyU$default.position(iM624calculateExpectedOffsettGxSNXI2, value.getCrossAxisOffset(), i11, i12, -1, -1, lazyMeasuredItemM648getAndMeasureednRnyU$default.getMainAxisSize());
                            positionedItems.add(lazyGridPositionedItemPosition);
                            startAnimationsIfNeeded(lazyGridPositionedItemPosition, value);
                        }
                    }
                }
                this.keyToIndexMap = measuredItemProvider.getKeyToIndexMap();
                return;
            }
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
