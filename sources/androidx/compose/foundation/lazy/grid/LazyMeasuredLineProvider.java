package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class LazyMeasuredLineProvider {

    @NotNull
    private final p childConstraints;
    private final int gridItemsCount;
    private final boolean isVertical;

    @NotNull
    private final LazyMeasuredItemProvider measuredItemProvider;

    @NotNull
    private final MeasuredLineFactory measuredLineFactory;
    private final int spaceBetweenLines;

    @NotNull
    private final LazyGridSpanLayoutProvider spanLayoutProvider;

    public LazyMeasuredLineProvider(boolean z10, @NotNull final List<Integer> slotSizesSums, final int i10, int i11, int i12, @NotNull LazyMeasuredItemProvider measuredItemProvider, @NotNull LazyGridSpanLayoutProvider spanLayoutProvider, @NotNull MeasuredLineFactory measuredLineFactory) {
        Intrinsics.checkNotNullParameter(slotSizesSums, "slotSizesSums");
        Intrinsics.checkNotNullParameter(measuredItemProvider, "measuredItemProvider");
        Intrinsics.checkNotNullParameter(spanLayoutProvider, "spanLayoutProvider");
        Intrinsics.checkNotNullParameter(measuredLineFactory, "measuredLineFactory");
        this.isVertical = z10;
        this.gridItemsCount = i11;
        this.spaceBetweenLines = i12;
        this.measuredItemProvider = measuredItemProvider;
        this.spanLayoutProvider = spanLayoutProvider;
        this.measuredLineFactory = measuredLineFactory;
        this.childConstraints = new p() { // from class: androidx.compose.foundation.lazy.grid.LazyMeasuredLineProvider$childConstraints$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return Constraints.m4009boximpl(m652invokeJhjzzOo(((Number) obj).intValue(), ((Number) obj2).intValue()));
            }

            /* JADX INFO: renamed from: invoke-JhjzzOo, reason: not valid java name */
            public final long m652invokeJhjzzOo(int i13, int i14) {
                int iIntValue = (slotSizesSums.get((i13 + i14) - 1).intValue() - (i13 == 0 ? 0 : slotSizesSums.get(i13 - 1).intValue())) + (i10 * (i14 - 1));
                return this.isVertical ? Constraints.Companion.m4031fixedWidthOenEA2s(iIntValue) : Constraints.Companion.m4030fixedHeightOenEA2s(iIntValue);
            }
        };
    }

    @NotNull
    /* JADX INFO: renamed from: getAndMeasure-bKFJvoY, reason: not valid java name */
    public final LazyMeasuredLine m651getAndMeasurebKFJvoY(int i10) {
        LazyGridSpanLayoutProvider.LineConfiguration lineConfiguration = this.spanLayoutProvider.getLineConfiguration(i10);
        int size = lineConfiguration.getSpans().size();
        int i11 = (size == 0 || lineConfiguration.getFirstItemIndex() + size == this.gridItemsCount) ? 0 : this.spaceBetweenLines;
        LazyMeasuredItem[] lazyMeasuredItemArr = new LazyMeasuredItem[size];
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            int iM597getCurrentLineSpanimpl = GridItemSpan.m597getCurrentLineSpanimpl(lineConfiguration.getSpans().get(i13).m600unboximpl());
            LazyMeasuredItem lazyMeasuredItemM649getAndMeasureednRnyU = this.measuredItemProvider.m649getAndMeasureednRnyU(ItemIndex.m603constructorimpl(lineConfiguration.getFirstItemIndex() + i13), i11, ((Constraints) this.childConstraints.invoke(Integer.valueOf(i12), Integer.valueOf(iM597getCurrentLineSpanimpl))).m4027unboximpl());
            i12 += iM597getCurrentLineSpanimpl;
            m mVar = m.f77947a;
            lazyMeasuredItemArr[i13] = lazyMeasuredItemM649getAndMeasureednRnyU;
        }
        return this.measuredLineFactory.mo632createLineH9FfpSk(i10, lazyMeasuredItemArr, lineConfiguration.getSpans(), i11);
    }

    @NotNull
    public final p getChildConstraints$foundation_release() {
        return this.childConstraints;
    }

    @NotNull
    public final Map<Object, Integer> getKeyToIndexMap() {
        return this.measuredItemProvider.getKeyToIndexMap();
    }
}
